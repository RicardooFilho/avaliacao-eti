import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Output, OnInit, Input } from '@angular/core';
import { FormBuilder, Validators, ReactiveFormsModule, FormGroup } from '@angular/forms';
import { ComodoService } from '../comodo/comodo.service';
import { Comodo } from '../model/comodo.type';
import { Imovel } from '../model/imovel.type';
import { ImovelService } from './imovel.service';

@Component({
  selector: 'app-imovel-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './imovel-form.component.html',
  styleUrls: []
})
export class ImovelFormComponent implements OnInit {

  @Input() imovel: Imovel | null = null;

  @Output() cancel = new EventEmitter<void>();
  @Output() created = new EventEmitter<void>();
  @Output() updated = new EventEmitter<void>();

  form!: FormGroup;

  avaiableComodos: Comodo[] = [];

  constructor(
    private formBuilder: FormBuilder,
    private service: ImovelService,
    private comodoService: ComodoService
  ) {
  }

  ngOnInit(): void {

    this.form = this.createForm();

    if (this.isEdit()) {
      this.form.patchValue(
        {id: this.imovel?.id, descricao: this.imovel?.descricao, dataCompra: this.imovel?.dataCompra, endereco: this.imovel?.endereco, comodos: this.imovel?.comodos}
      )
    }

    this.fetchUnlinkedComodos();
  }

  adicionarComodo(): void {

    const selectedId: number | null = this.form.value.selectedComodoId ?? null;
    if (selectedId == null) return;

    const selecionado = this.avaiableComodos.find(c => c.id === selectedId);
    if (!selecionado) return;

    const atuais: Comodo[] = this.form.value.comodos ?? [];

    if (atuais.some(c => c.id === selecionado.id)) {
      return;
    }

    const prox = [...atuais, { id: selecionado.id, nome: selecionado.nome, imovel: selecionado.imovel }];
    this.form.patchValue({ comodos: prox, selectedComodoId: null });
  }

  removerComodo(id: number): void {

    const atuais: Comodo[] = this.form.value.comodos ?? [];
    const prox = atuais.filter(c => c.id !== id);
    this.form.patchValue({ comodos: prox });
  }

  submit(): void {

    if (this.form.invalid) {
      return;
    }

    if (this.isEdit()) {

      this.service.update(this.imovel?.id!, this.buildPayload(this.form)).subscribe({
        next: () => {
          this.resetForm();
          this.updated.emit();
        }
      });

      return;
    }

    this.service.create(this.buildPayload(this.form)).subscribe({
      next: () => {
        this.resetForm();
        this.created.emit();
      }
    });

  }

  isEdit(): boolean {

    return !!this.imovel;
  }

  private createForm() {

    return this.formBuilder.group({
      id: [''],
      descricao: ['', [Validators.required]],
      dataCompra: ['', [Validators.required]],
      endereco: ['', [Validators.required]],
      comodos: [[]],
      selectedComodoId: [null]
    });
  }

  private resetForm(): void {

    this.imovel = null
    this.form.reset();
  }

  private fetchUnlinkedComodos() {

    this.comodoService.findAllUnlinked().subscribe({
      next: (comodos: Comodo[]) => {
        this.avaiableComodos = comodos;
      }
    });
  }

  private buildPayload(form: FormGroup): Imovel {

    if (this.isEdit()) {

      return {
        id: form.value.id,
        descricao: form.value.descricao,
        dataCompra: form.value.dataCompra,
        endereco: form.value.endereco,
        comodos: form.value.comodos
      };
    }

    return {
      descricao: form.value.descricao,
      dataCompra: form.value.dataCompra,
      endereco: form.value.endereco,
      comodos: form.value.comodos
    }
  }

}
