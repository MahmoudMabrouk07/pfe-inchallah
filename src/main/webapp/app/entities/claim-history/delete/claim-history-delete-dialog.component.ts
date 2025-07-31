import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IClaimHistory } from '../claim-history.model';
import { ClaimHistoryService } from '../service/claim-history.service';

@Component({
  templateUrl: './claim-history-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class ClaimHistoryDeleteDialogComponent {
  claimHistory?: IClaimHistory;

  protected claimHistoryService = inject(ClaimHistoryService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.claimHistoryService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
