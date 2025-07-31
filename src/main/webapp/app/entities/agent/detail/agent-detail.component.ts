import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IAgent } from '../agent.model';

@Component({
  selector: 'jhi-agent-detail',
  templateUrl: './agent-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class AgentDetailComponent {
  agent = input<IAgent | null>(null);

  previousState(): void {
    window.history.back();
  }
}
