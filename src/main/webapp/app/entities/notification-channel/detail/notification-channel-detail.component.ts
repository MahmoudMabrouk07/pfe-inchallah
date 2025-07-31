import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { INotificationChannel } from '../notification-channel.model';

@Component({
  selector: 'jhi-notification-channel-detail',
  templateUrl: './notification-channel-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class NotificationChannelDetailComponent {
  notificationChannel = input<INotificationChannel | null>(null);

  previousState(): void {
    window.history.back();
  }
}
