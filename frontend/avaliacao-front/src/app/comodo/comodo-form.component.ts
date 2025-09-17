import { CommonModule } from '@angular/common';
import { Component, OnInit, Input, Output, EventEmitter } from '@angular/core';
import { ReactiveFormsModule, FormGroup, FormBuilder, Validators } from '@angular/forms';
import { Comodo } from '../model/comodo.type';
import { Imovel } from '../model/imovel.type';
import { ComodoService } from './comodo.service';

@Component({
  selector: 'app-comodo-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './comodo-form.component.html',
  styleUrls: []
})
export class ComodoFormComponent implements OnInit {

  @Input() comodo: Comodo | null = null;

  @Output() cancel: EventEmitter<void> = new EventEmitter<void>();
  @Output() created: EventEmitter<void> = new EventEmitter<void>();
  @Output() updated: EventEmitter<void> = new EventEmitter<void>();

  form!: FormGroup;

  constructor(
    private formBuilder: FormBuilder,
    private service: ComodoService
  ) {

  }

  ngOnInit(): void {

    this.form = this.createForm();

    if (this.isEdit()) {

      this.form.patchValue({ id: this.comodo?.id, nome: this.comodo?.nome, imovel: this.comodo?.imovel });
    }
  }

  submit(): void {
    if (this.form.invalid) {
      return;
    }

    if (this.isEdit()) {

      this.service.update(this.comodo?.id!, this.buildPayload(this.form)).subscribe({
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

    return !!this.comodo
  }

  private buildPayload(form: FormGroup): Comodo {

    if (this.isEdit()) {

      return {
        id: form.value.id,
        nome: form.value.nome,
        imovel: form.value.imovel,
      }
    }

    return {
      nome: form.value.nome,
    }
  }

  private resetForm(): void {

    this.comodo = null
    this.form.reset();
  }

  private createForm() {
    return this.formBuilder.group({
      id: [''],
      nome: ['', [Validators.required]],
      imovel: [''],
    });
  }

}
