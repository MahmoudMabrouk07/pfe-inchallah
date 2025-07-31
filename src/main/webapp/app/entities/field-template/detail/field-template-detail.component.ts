import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IFieldTemplate } from '../field-template.model';

@Component({
  selector: 'jhi-field-template-detail',
  templateUrl: './field-template-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class FieldTemplateDetailComponent {
  fieldTemplate = input<IFieldTemplate | null>(null);

  previousState(): void {
    window.history.back();
  }
}
