import { CommonModule } from '@angular/common';
import { Component, ElementRef, HostListener, OnInit, ViewChild } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { AvailableContentResponse, Component as ContentComponent, LearningPath, LearningPathEdge, LearningPathNode } from '../api/models';
import { LearningPathApiService } from '../services/learning-path-api.service';
import { SeedService } from '../services/seed.service';
import { firstValueFrom } from 'rxjs';

type Selection =
  | { kind: 'none' }
  | { kind: 'node'; nodeId: string }
  | { kind: 'edge'; edgeId: string };

@Component({
  selector: 'app-builder',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './builder.component.html',
  styleUrls: ['./builder.component.css'],
})
export class BuilderComponent implements OnInit {
  available: AvailableContentResponse | null = null;
  learningPath: LearningPath | null = null;

  selection: Selection = { kind: 'none' };

  zoom = 0.7;
  private draggingNodeId: string | null = null;
  private dragOffset = { x: 0, y: 0 };

  @ViewChild('canvasEl', { static: true }) canvasEl!: ElementRef<HTMLDivElement>;

  constructor(
    private readonly api: LearningPathApiService,
    private readonly seed: SeedService,
  ) {}

  async ngOnInit(): Promise<void> {
    await this.loadSidebar();
    await this.loadInitialLearningPath();
  }

  private async loadSidebar(): Promise<void> {
    try {
      this.available = await firstValueFrom(this.api.getComponents());
    } catch {
      this.available = await firstValueFrom(this.seed.getAvailableContent());
    }
  }

  private async loadInitialLearningPath(): Promise<void> {
    this.learningPath = await firstValueFrom(this.seed.getLearningPathExample());
    this.zoom = this.learningPath.canvas?.zoom ?? 0.7;
  }

  get nodes(): LearningPathNode[] {
    return this.learningPath?.nodes ?? [];
  }

  get edges(): LearningPathEdge[] {
    return this.learningPath?.edges ?? [];
  }

  get selectedNode(): LearningPathNode | null {
    const selection = this.selection;
    const learningPath = this.learningPath;
    if (selection.kind !== 'node' || !learningPath) return null;
    return learningPath.nodes.find((n) => n.id === selection.nodeId) ?? null;
  }

  get selectedEdge(): LearningPathEdge | null {
    const selection = this.selection;
    const learningPath = this.learningPath;
    if (selection.kind !== 'edge' || !learningPath) return null;
    return learningPath.edges.find((e) => e.id === selection.edgeId) ?? null;
  }

  selectNode(nodeId: string): void {
    if (this.learningPath) {
      const nodes = this.learningPath.nodes.map((n) =>
        n.id === nodeId && !n.config ? { ...n, config: {} } : n,
      );
      this.learningPath = { ...this.learningPath, nodes };
    }
    this.selection = { kind: 'node', nodeId };
  }

  selectEdge(edgeId: string): void {
    this.selection = { kind: 'edge', edgeId };
  }

  clearSelection(): void {
    this.selection = { kind: 'none' };
  }

  zoomIn(): void {
    this.zoom = Math.min(1.6, Math.round((this.zoom + 0.1) * 10) / 10);
    this.persistCanvas();
  }

  zoomOut(): void {
    this.zoom = Math.max(0.4, Math.round((this.zoom - 0.1) * 10) / 10);
    this.persistCanvas();
  }

  private persistCanvas(): void {
    if (!this.learningPath) return;
    this.learningPath = {
      ...this.learningPath,
      canvas: { ...(this.learningPath.canvas ?? {}), zoom: this.zoom },
    };
  }

  nodeClass(node: LearningPathNode): string {
    const base = 'node';
    const selected = this.selection.kind === 'node' && this.selection.nodeId === node.id ? ' selected' : '';
    const type = ` type-${node.type}`;
    return base + type + selected;
  }

  edgeStrokeClass(edge: LearningPathEdge): string {
    const selected = this.selection.kind === 'edge' && this.selection.edgeId === edge.id ? ' edge-selected' : '';
    const dashed = edge.isDefault ? '' : ' edge-dashed';
    return 'edge' + dashed + selected;
  }

  beginDragNode(ev: PointerEvent, node: LearningPathNode): void {
    if (!this.learningPath) return;
    ev.preventDefault();
    ev.stopPropagation();
    this.selectNode(node.id);
    this.draggingNodeId = node.id;

    const canvasRect = this.canvasEl.nativeElement.getBoundingClientRect();
    const pointerX = (ev.clientX - canvasRect.left) / this.zoom;
    const pointerY = (ev.clientY - canvasRect.top) / this.zoom;
    this.dragOffset = { x: pointerX - node.position.x, y: pointerY - node.position.y };
  }

  @HostListener('window:pointerup')
  endDrag(): void {
    this.draggingNodeId = null;
  }

  @HostListener('window:pointermove', ['$event'])
  moveDrag(ev: PointerEvent): void {
    if (!this.learningPath || !this.draggingNodeId) return;
    const canvasRect = this.canvasEl.nativeElement.getBoundingClientRect();
    const pointerX = (ev.clientX - canvasRect.left) / this.zoom;
    const pointerY = (ev.clientY - canvasRect.top) / this.zoom;

    const nextX = pointerX - this.dragOffset.x;
    const nextY = pointerY - this.dragOffset.y;

    const nodes = this.learningPath.nodes.map((n) =>
      n.id === this.draggingNodeId ? { ...n, position: { x: nextX, y: nextY } } : n,
    );
    this.learningPath = { ...this.learningPath, nodes };
  }

  canvasPointerDown(ev: PointerEvent): void {
    const target = ev.target as HTMLElement;
    if (target.closest('.node') || target.closest('.edge-hit')) return;
    this.clearSelection();
  }

  // Sidebar drag-drop (basic HTML5 DnD)
  onDragStart(ev: DragEvent, comp: ContentComponent): void {
    ev.dataTransfer?.setData('application/x-component-id', comp.id);
  }

  onCanvasDragOver(ev: DragEvent): void {
    ev.preventDefault();
  }

  onCanvasDrop(ev: DragEvent): void {
    ev.preventDefault();
    if (!this.learningPath) return;

    const componentId = ev.dataTransfer?.getData('application/x-component-id');
    if (!componentId) return;

    const canvasRect = this.canvasEl.nativeElement.getBoundingClientRect();
    const x = (ev.clientX - canvasRect.left) / this.zoom;
    const y = (ev.clientY - canvasRect.top) / this.zoom;

    const component = this.available?.items.find((c) => c.id === componentId);
    const newNode: LearningPathNode = {
      id: `node-${crypto.randomUUID()}`,
      componentId,
      type: component?.type ?? 'unit',
      label: component?.title ?? 'New Node',
      position: { x, y },
      config: { approximateDurationMinutes: component?.approximateDurationMinutes ?? 0 },
    };

    this.learningPath = { ...this.learningPath, nodes: [...this.learningPath.nodes, newNode] };
    this.selectNode(newNode.id);
  }

  // Edge drawing
  nodeCenter(nodeId: string): { x: number; y: number } | null {
    const node = this.nodes.find((n) => n.id === nodeId);
    if (!node) return null;
    return { x: node.position.x + 130, y: node.position.y + 34 };
  }

  edgePath(edge: LearningPathEdge): string {
    const s = this.nodeCenter(edge.sourceNodeId);
    const t = this.nodeCenter(edge.targetNodeId);
    if (!s || !t) return '';

    const dx = Math.max(80, Math.abs(t.x - s.x) * 0.5);
    const c1 = { x: s.x, y: s.y + dx * 0.15 };
    const c2 = { x: t.x, y: t.y - dx * 0.15 };
    return `M ${s.x} ${s.y} C ${c1.x} ${c1.y}, ${c2.x} ${c2.y}, ${t.x} ${t.y}`;
  }

  saveDraft(): void {
    if (!this.learningPath) return;
    const payload: LearningPath = { ...this.learningPath, status: 'draft', canvas: { ...(this.learningPath.canvas ?? {}), zoom: this.zoom } };
    void firstValueFrom(this.api.saveLearningPath(payload)).catch(() => {});
  }
}
