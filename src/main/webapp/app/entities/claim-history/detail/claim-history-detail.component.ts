import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { IClaimHistory } from '../claim-history.model';

@Component({
  selector: 'jhi-claim-history-detail',
  templateUrl: './claim-history-detail.component.html',
  imports: [SharedModule, RouterModule, FormatMediumDatetimePipe],
})
export class ClaimHistoryDetailComponent {
  claimHistory = input<IClaimHistory | null>(null);

  previousState(): void {
    window.history.back();
  }
}
