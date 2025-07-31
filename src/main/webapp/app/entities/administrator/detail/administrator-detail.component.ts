import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IAdministrator } from '../administrator.model';

@Component({
  selector: 'jhi-administrator-detail',
  templateUrl: './administrator-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class AdministratorDetailComponent {
  administrator = input<IAdministrator | null>(null);

  previousState(): void {
    window.history.back();
  }
}
