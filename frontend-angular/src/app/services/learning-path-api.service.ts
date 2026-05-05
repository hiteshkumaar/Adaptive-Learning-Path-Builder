import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { AvailableContentResponse, LearningPath } from '../api/models';

@Injectable({ providedIn: 'root' })
export class LearningPathApiService {
  constructor(private readonly http: HttpClient) {}

  getComponents(): Observable<AvailableContentResponse> {
    return this.http.get<AvailableContentResponse>('/api/components');
  }

  listLearningPaths(): Observable<LearningPath[]> {
    return this.http.get<LearningPath[]>('/api/learning-paths');
  }

  getLearningPath(id: string): Observable<LearningPath> {
    return this.http.get<LearningPath>(`/api/learning-paths/${encodeURIComponent(id)}`);
  }

  saveLearningPath(payload: LearningPath): Observable<LearningPath> {
    return this.http.post<LearningPath>('/api/learning-paths', payload);
  }
}

