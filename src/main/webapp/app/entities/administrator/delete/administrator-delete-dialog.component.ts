import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IAdministrator } from '../administrator.model';
import { AdministratorService } from '../service/administrator.service';

@Component({
  templateUrl: './administrator-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class AdministratorDeleteDialogComponent {
  administrator?: IAdministrator;

  protected administratorService = inject(AdministratorService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.administratorService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
