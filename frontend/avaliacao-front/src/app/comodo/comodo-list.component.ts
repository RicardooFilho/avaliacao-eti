import { Component, OnInit } from '@angular/core';
import { Comodo } from '../model/comodo.type';
import { ComodoFormComponent } from './comodo-form.component';
import { ComodoService } from './comodo.service';

@Component({
  selector: 'app-comodos-list',
  templateUrl: './comodo-list.component.html',
  styleUrls: [],
  imports: [
    ComodoFormComponent,
  ],
})
export class ComodoListComponent implements OnInit {

  comodos: Comodo[] = [];

  showForm: boolean = false;

  editItem: Comodo | null = null;

  constructor(
    private service: ComodoService
  ) {

  }

  ngOnInit(): void {

    this.getComodos();
  }

  onNew(): void {

    this.showForm = true;
  }

  onCancel(): void {

    this.showForm = false;
  }

  onCreated(): void {

    this.showForm = false;
    this.getComodos();
  }

  onUpdated(): void {

    this.showForm = false;
    this.editItem = null;
    this.getComodos();
  }

  onEdit(item: Comodo): void {

    this.editItem = item;
    this.showForm = true;
  }

  onDelete(id: number): void {

    this.service.delete(id).subscribe({
      next: () => {
        this.getComodos();
      }
    });
  }

  getImovelDescription(comodo: Comodo): string {

    if (comodo?.imovel) {

      return `${comodo.imovel?.id} - ${comodo.imovel?.descricao}`;
    }

    return '';
  }

  private getComodos(): void {

    this.service.findAll().subscribe({
      next: (comodos: Comodo[]) => {
        this.comodos = comodos
      },
    });
  }

}
