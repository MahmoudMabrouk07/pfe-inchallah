import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IWorkflowInstance, NewWorkflowInstance } from '../workflow-instance.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IWorkflowInstance for edit and NewWorkflowInstanceFormGroupInput for create.
 */
type WorkflowInstanceFormGroupInput = IWorkflowInstance | PartialWithRequiredKeyOf<NewWorkflowInstance>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IWorkflowInstance | NewWorkflowInstance> = Omit<T, 'startDate' | 'endDate'> & {
  startDate?: string | null;
  endDate?: string | null;
};

type WorkflowInstanceFormRawValue = FormValueOf<IWorkflowInstance>;

type NewWorkflowInstanceFormRawValue = FormValueOf<NewWorkflowInstance>;

type WorkflowInstanceFormDefaults = Pick<NewWorkflowInstance, 'id' | 'startDate' | 'endDate'>;

type WorkflowInstanceFormGroupContent = {
  id: FormControl<WorkflowInstanceFormRawValue['id'] | NewWorkflowInstance['id']>;
  currentStep: FormControl<WorkflowInstanceFormRawValue['currentStep']>;
  startDate: FormControl<WorkflowInstanceFormRawValue['startDate']>;
  endDate: FormControl<WorkflowInstanceFormRawValue['endDate']>;
  description: FormControl<WorkflowInstanceFormRawValue['description']>;
  claim: FormControl<WorkflowInstanceFormRawValue['claim']>;
};

export type WorkflowInstanceFormGroup = FormGroup<WorkflowInstanceFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class WorkflowInstanceFormService {
  createWorkflowInstanceFormGroup(workflowInstance: WorkflowInstanceFormGroupInput = { id: null }): WorkflowInstanceFormGroup {
    const workflowInstanceRawValue = this.convertWorkflowInstanceToWorkflowInstanceRawValue({
      ...this.getFormDefaults(),
      ...workflowInstance,
    });
    return new FormGroup<WorkflowInstanceFormGroupContent>({
      id: new FormControl(
        { value: workflowInstanceRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      currentStep: new FormControl(workflowInstanceRawValue.currentStep, {
        validators: [Validators.required],
      }),
      startDate: new FormControl(workflowInstanceRawValue.startDate, {
        validators: [Validators.required],
      }),
      endDate: new FormControl(workflowInstanceRawValue.endDate),
      description: new FormControl(workflowInstanceRawValue.description),
      claim: new FormControl(workflowInstanceRawValue.claim),
    });
  }

  getWorkflowInstance(form: WorkflowInstanceFormGroup): IWorkflowInstance | NewWorkflowInstance {
    return this.convertWorkflowInstanceRawValueToWorkflowInstance(
      form.getRawValue() as WorkflowInstanceFormRawValue | NewWorkflowInstanceFormRawValue,
    );
  }

  resetForm(form: WorkflowInstanceFormGroup, workflowInstance: WorkflowInstanceFormGroupInput): void {
    const workflowInstanceRawValue = this.convertWorkflowInstanceToWorkflowInstanceRawValue({
      ...this.getFormDefaults(),
      ...workflowInstance,
    });
    form.reset(
      {
        ...workflowInstanceRawValue,
        id: { value: workflowInstanceRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): WorkflowInstanceFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      startDate: currentTime,
      endDate: currentTime,
    };
  }

  private convertWorkflowInstanceRawValueToWorkflowInstance(
    rawWorkflowInstance: WorkflowInstanceFormRawValue | NewWorkflowInstanceFormRawValue,
  ): IWorkflowInstance | NewWorkflowInstance {
    return {
      ...rawWorkflowInstance,
      startDate: dayjs(rawWorkflowInstance.startDate, DATE_TIME_FORMAT),
      endDate: dayjs(rawWorkflowInstance.endDate, DATE_TIME_FORMAT),
    };
  }

  private convertWorkflowInstanceToWorkflowInstanceRawValue(
    workflowInstance: IWorkflowInstance | (Partial<NewWorkflowInstance> & WorkflowInstanceFormDefaults),
  ): WorkflowInstanceFormRawValue | PartialWithRequiredKeyOf<NewWorkflowInstanceFormRawValue> {
    return {
      ...workflowInstance,
      startDate: workflowInstance.startDate ? workflowInstance.startDate.format(DATE_TIME_FORMAT) : undefined,
      endDate: workflowInstance.endDate ? workflowInstance.endDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
