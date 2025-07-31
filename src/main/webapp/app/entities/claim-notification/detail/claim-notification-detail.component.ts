import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { IClaimNotification } from '../claim-notification.model';

@Component({
  selector: 'jhi-claim-notification-detail',
  templateUrl: './claim-notification-detail.component.html',
  imports: [SharedModule, RouterModule, FormatMediumDatetimePipe],
})
export class ClaimNotificationDetailComponent {
  claimNotification = input<IClaimNotification | null>(null);

  previousState(): void {
    window.history.back();
  }
}
