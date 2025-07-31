import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IModelAI } from '../model-ai.model';

@Component({
  selector: 'jhi-model-ai-detail',
  templateUrl: './model-ai-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class ModelAIDetailComponent {
  modelAI = input<IModelAI | null>(null);

  previousState(): void {
    window.history.back();
  }
}
