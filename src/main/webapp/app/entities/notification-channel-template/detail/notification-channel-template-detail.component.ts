import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { INotificationChannelTemplate } from '../notification-channel-template.model';

@Component({
  selector: 'jhi-notification-channel-template-detail',
  templateUrl: './notification-channel-template-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class NotificationChannelTemplateDetailComponent {
  notificationChannelTemplate = input<INotificationChannelTemplate | null>(null);

  previousState(): void {
    window.history.back();
  }
}
