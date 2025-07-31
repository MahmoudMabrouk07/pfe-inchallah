import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IFieldTemplate } from '../field-template.model';
import { FieldTemplateService } from '../service/field-template.service';

@Component({
  templateUrl: './field-template-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class FieldTemplateDeleteDialogComponent {
  fieldTemplate?: IFieldTemplate;

  protected fieldTemplateService = inject(FieldTemplateService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.fieldTemplateService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
