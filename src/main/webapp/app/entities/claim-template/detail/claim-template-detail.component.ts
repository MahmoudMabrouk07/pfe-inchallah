import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IClaimTemplate } from '../claim-template.model';

@Component({
  selector: 'jhi-claim-template-detail',
  templateUrl: './claim-template-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class ClaimTemplateDetailComponent {
  claimTemplate = input<IClaimTemplate | null>(null);

  previousState(): void {
    window.history.back();
  }
}
