import { Component } from '@angular/core';
import { RouterOutlet, RouterLink } from '@angular/router';
import { Header } from './shared/header/header'; 

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, RouterLink, Header], 
  templateUrl: './app.html', // <--- CAMBIA ESTO: Quita el ".component"
  styleUrls: ['./app.css']    // <--- VERIFICA TAMBIÉN: Que diga app.css y no app.component.css
})
export class AppComponent { }