import { Routes } from '@angular/router';
import { ComodoListComponent } from './comodo/comodo-list.component';
import { ImovelListComponent } from './imovel/imovel-list.component';

export const routes: Routes = [
  { path: '', pathMatch: 'full', redirectTo: 'imovel' },
  { path: 'imovel', component: ImovelListComponent },
  { path: 'comodo', component: ComodoListComponent },
];
