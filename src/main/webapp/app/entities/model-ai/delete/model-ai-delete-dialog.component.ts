import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IModelAI } from '../model-ai.model';
import { ModelAIService } from '../service/model-ai.service';

@Component({
  templateUrl: './model-ai-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class ModelAIDeleteDialogComponent {
  modelAI?: IModelAI;

  protected modelAIService = inject(ModelAIService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.modelAIService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
