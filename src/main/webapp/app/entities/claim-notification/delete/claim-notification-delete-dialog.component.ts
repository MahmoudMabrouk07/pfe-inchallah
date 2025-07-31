import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IClaimNotification } from '../claim-notification.model';
import { ClaimNotificationService } from '../service/claim-notification.service';

@Component({
  templateUrl: './claim-notification-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class ClaimNotificationDeleteDialogComponent {
  claimNotification?: IClaimNotification;

  protected claimNotificationService = inject(ClaimNotificationService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.claimNotificationService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
