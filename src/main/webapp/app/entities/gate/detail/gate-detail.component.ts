import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IGate } from '../gate.model';

@Component({
  selector: 'jhi-gate-detail',
  templateUrl: './gate-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class GateDetailComponent {
  gate = input<IGate | null>(null);

  previousState(): void {
    window.history.back();
  }
}
