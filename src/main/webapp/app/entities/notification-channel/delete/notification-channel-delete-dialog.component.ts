import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { INotificationChannel } from '../notification-channel.model';
import { NotificationChannelService } from '../service/notification-channel.service';

@Component({
  templateUrl: './notification-channel-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class NotificationChannelDeleteDialogComponent {
  notificationChannel?: INotificationChannel;

  protected notificationChannelService = inject(NotificationChannelService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.notificationChannelService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
