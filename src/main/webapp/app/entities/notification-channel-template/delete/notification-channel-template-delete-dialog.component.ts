import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { INotificationChannelTemplate } from '../notification-channel-template.model';
import { NotificationChannelTemplateService } from '../service/notification-channel-template.service';

@Component({
  templateUrl: './notification-channel-template-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class NotificationChannelTemplateDeleteDialogComponent {
  notificationChannelTemplate?: INotificationChannelTemplate;

  protected notificationChannelTemplateService = inject(NotificationChannelTemplateService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.notificationChannelTemplateService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
