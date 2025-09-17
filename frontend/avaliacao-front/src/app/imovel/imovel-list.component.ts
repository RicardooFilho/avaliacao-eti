import { Component, OnInit } from '@angular/core';
import { Imovel } from '../model/imovel.type';
import { ImovelFormComponent } from './imovel-form.component';
import { ImovelService } from './imovel.service';
import { DatePipe } from '@angular/common';

@Component({
  selector: 'app-imoveis-list',
  templateUrl: './imovel-list.component.html',
  styleUrls: [],
  imports: [
    ImovelFormComponent,
    DatePipe,
  ],
})
export class ImovelListComponent implements OnInit {

  imoveis: Imovel[] = [];

  showForm = false;

  editItem: Imovel | null = null;

  constructor(
    private service: ImovelService
  ) {

  }

  ngOnInit(): void {

    this.getImoveis();
  }

  onNew(): void {

    this.showForm = true;
  }

  onCancel(): void {

    this.showForm = false;
  }

  onCreated(): void {

    this.showForm = false;
    this.getImoveis();
  }

  onUpdated(): void {

    this.showForm = false;
    this.editItem = null;
    this.getImoveis();
  }

  onEdit(item: Imovel): void {
    this.editItem = item;
    this.showForm = true;
  }

  onDelete(id: number): void {

    this.service.delete(id).subscribe({
      next: () => {
        this.getImoveis();
      }
    });
  }

  private getImoveis() {

    this.service.findAll().subscribe({
      next: (imoveis: Imovel[]) => {
        this.imoveis = imoveis
      },
    });
  }
}
