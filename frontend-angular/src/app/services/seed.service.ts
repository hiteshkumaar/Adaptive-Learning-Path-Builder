import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { AvailableContentResponse, LearningPath } from '../api/models';

@Injectable({ providedIn: 'root' })
export class SeedService {
  constructor(private readonly http: HttpClient) {}

  getAvailableContent(): Observable<AvailableContentResponse> {
    return this.http.get<AvailableContentResponse>('/assets/seed/available-content.example.json');
  }

  getLearningPathExample(): Observable<LearningPath> {
    return this.http.get<LearningPath>('/assets/seed/learning-path.example.json');
  }
}

