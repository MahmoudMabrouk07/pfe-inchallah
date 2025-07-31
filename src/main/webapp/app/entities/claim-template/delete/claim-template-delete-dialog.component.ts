import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IClaimTemplate } from '../claim-template.model';
import { ClaimTemplateService } from '../service/claim-template.service';

@Component({
  templateUrl: './claim-template-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class ClaimTemplateDeleteDialogComponent {
  claimTemplate?: IClaimTemplate;

  protected claimTemplateService = inject(ClaimTemplateService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.claimTemplateService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
