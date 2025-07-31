import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IGate } from '../gate.model';
import { GateService } from '../service/gate.service';

@Component({
  templateUrl: './gate-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class GateDeleteDialogComponent {
  gate?: IGate;

  protected gateService = inject(GateService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.gateService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
