import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Imovel } from '../model/imovel.type';

@Injectable({
  providedIn: 'root'
})
export class ImovelService {

  resource = 'http://localhost:8080/api/imoveis';

  constructor(private http: HttpClient) {}

  findAll(): Observable<Imovel[]> {
    return this.http.get<Imovel[]>(this.resource);
  }

  create(payload: Imovel): Observable<Imovel> {
    return this.http.post<Imovel>(this.resource, payload);
  }

  update(id: number, payload: Imovel) {
    return this.http.put<Imovel>(`${this.resource}/${id}`, payload);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.resource}/${id}`);
  }

}
