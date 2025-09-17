import { Component, signal } from '@angular/core';
import {Router, RouterOutlet} from '@angular/router';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('avaliacao-front');

  constructor(
    private router: Router
  ) {

  }

  redirect(path: string): void {

    this.router.navigate([`/${path}`]);
  }

  isActive(path: string): boolean {

    return this.router.url.startsWith(path);
  }
}
