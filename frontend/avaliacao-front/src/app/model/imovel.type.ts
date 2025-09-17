import { Comodo } from './comodo.type';

export interface Imovel {
  id?: number;
  descricao?: string;
  dataCompra?: string;
  endereco?: string;
  comodos?: Comodo[];
}
