import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { IWorkflowInstance } from '../workflow-instance.model';

@Component({
  selector: 'jhi-workflow-instance-detail',
  templateUrl: './workflow-instance-detail.component.html',
  imports: [SharedModule, RouterModule, FormatMediumDatetimePipe],
})
export class WorkflowInstanceDetailComponent {
  workflowInstance = input<IWorkflowInstance | null>(null);

  previousState(): void {
    window.history.back();
  }
}
