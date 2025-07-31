import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { ITemplateNotification } from '../template-notification.model';

@Component({
  selector: 'jhi-template-notification-detail',
  templateUrl: './template-notification-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class TemplateNotificationDetailComponent {
  templateNotification = input<ITemplateNotification | null>(null);

  previousState(): void {
    window.history.back();
  }
}
