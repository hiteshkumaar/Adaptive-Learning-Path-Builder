export type ComponentType = 'unit' | 'assessment';

export interface AssessmentMetadata {
  maxScore: number;
  passingScore: number;
}

export interface UnitMetadata {
  recommendedMinutes?: number;
}

export interface ComponentMetadata {
  assessment?: AssessmentMetadata;
  unit?: UnitMetadata;
}

export interface Component {
  id: string;
  title: string;
  shortDescription: string;
  type: ComponentType;
  approximateDurationMinutes: number;
  metadata?: ComponentMetadata;
}

export interface AvailableContentResponse {
  items: Component[];
  totalCount: number;
}

export type LearningPathStatus = 'draft' | 'published';
export type NodeType = 'start' | 'unit' | 'assessment' | 'end';

export interface CanvasState {
  zoom?: number;
  offsetX?: number;
  offsetY?: number;
}

export interface Position {
  x: number;
  y: number;
}

export interface NodeConfig {
  approximateDurationMinutes?: number;
  assessment?: AssessmentMetadata;
}

export interface LearningPathNode {
  id: string;
  componentId: string;
  type: NodeType;
  label: string;
  description?: string;
  position: Position;
  config?: NodeConfig;
}

export type ConditionsOperator = 'AND' | 'OR';
export type RuleSourceType = 'assessment' | 'unit';
export type RuleMetric =
  | 'completion'
  | 'passed'
  | 'score'
  | 'score_range'
  | 'time_spent_minutes'
  | 'percentage_completion';
export type RuleOperator = 'eq' | 'ne' | 'gt' | 'gte' | 'lt' | 'lte' | 'between';

export interface RuleRange {
  min: number;
  max: number;
  minInclusive?: boolean;
  maxInclusive?: boolean;
}

export interface Rule {
  id: string;
  sourceType: RuleSourceType;
  sourceNodeId: string;
  metric: RuleMetric;
  operator: RuleOperator;
  value?: boolean | number | string;
  range?: RuleRange;
}

export interface EdgeConditions {
  operator: ConditionsOperator;
  rules: Rule[];
}

export interface LearningPathEdge {
  id: string;
  sourceNodeId: string;
  targetNodeId: string;
  label?: string;
  priority?: number;
  isDefault?: boolean;
  conditions: EdgeConditions;
}

export interface LearningPath {
  id?: string;
  name: string;
  description?: string;
  status: LearningPathStatus;
  version?: number;
  canvas?: CanvasState;
  nodes: LearningPathNode[];
  edges: LearningPathEdge[];
}

