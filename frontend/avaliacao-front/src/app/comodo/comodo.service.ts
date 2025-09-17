import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Comodo } from '../model/comodo.type';

@Injectable({
  providedIn: 'root'
})
export class ComodoService {

  resource = 'http://localhost:8080/api/comodos';

  constructor(private http: HttpClient) {}

  findAll(): Observable<Comodo[]> {
    return this.http.get<Comodo[]>(this.resource);
  }

  findAllUnlinked(): Observable<Comodo[]> {
    return this.http.get<Comodo[]>(`${this.resource}/unlinked`);
  }

  create(payload: Comodo): Observable<Comodo> {
    return this.http.post<Comodo>(this.resource, payload);
  }

  update(id: number, payload: Comodo) {
    return this.http.put<Comodo>(`${this.resource}/${id}`, payload);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.resource}/${id}`);
  }

}
