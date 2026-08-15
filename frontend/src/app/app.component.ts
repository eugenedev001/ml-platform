import { Component } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { MenubarModule } from 'primeng/menubar';
import { ToastModule } from 'primeng/toast';
import { ConfirmDialogModule } from 'primeng/confirmdialog';
import { MenuItem } from 'primeng/api';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, RouterLink, RouterLinkActive, MenubarModule, ToastModule, ConfirmDialogModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.scss'
})
export class AppComponent {
  title = 'Plateforme de gestion de datasets et de modèles ML';

  menuItems: MenuItem[] = [
    { label: 'Datasets', icon: 'pi pi-database', routerLink: '/datasets' },
    { label: 'Modèles ML', icon: 'pi pi-cog', routerLink: '/modeles' },
    { label: 'Expérimentations', icon: 'pi pi-chart-line', routerLink: '/experimentations' }
  ];
}
