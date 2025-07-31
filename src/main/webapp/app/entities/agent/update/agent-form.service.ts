import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IAgent, NewAgent } from '../agent.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAgent for edit and NewAgentFormGroupInput for create.
 */
type AgentFormGroupInput = IAgent | PartialWithRequiredKeyOf<NewAgent>;

type AgentFormDefaults = Pick<NewAgent, 'id'>;

type AgentFormGroupContent = {
  id: FormControl<IAgent['id'] | NewAgent['id']>;
  firstName: FormControl<IAgent['firstName']>;
  lastName: FormControl<IAgent['lastName']>;
  email: FormControl<IAgent['email']>;
  password: FormControl<IAgent['password']>;
  phoneNumber: FormControl<IAgent['phoneNumber']>;
  role: FormControl<IAgent['role']>;
  user: FormControl<IAgent['user']>;
  organization: FormControl<IAgent['organization']>;
};

export type AgentFormGroup = FormGroup<AgentFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class AgentFormService {
  createAgentFormGroup(agent: AgentFormGroupInput = { id: null }): AgentFormGroup {
    const agentRawValue = {
      ...this.getFormDefaults(),
      ...agent,
    };
    return new FormGroup<AgentFormGroupContent>({
      id: new FormControl(
        { value: agentRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      firstName: new FormControl(agentRawValue.firstName, {
        validators: [Validators.required],
      }),
      lastName: new FormControl(agentRawValue.lastName, {
        validators: [Validators.required],
      }),
      email: new FormControl(agentRawValue.email, {
        validators: [Validators.required],
      }),
      password: new FormControl(agentRawValue.password, {
        validators: [Validators.required],
      }),
      phoneNumber: new FormControl(agentRawValue.phoneNumber),
      role: new FormControl(agentRawValue.role, {
        validators: [Validators.required],
      }),
      user: new FormControl(agentRawValue.user),
      organization: new FormControl(agentRawValue.organization),
    });
  }

  getAgent(form: AgentFormGroup): IAgent | NewAgent {
    return form.getRawValue() as IAgent | NewAgent;
  }

  resetForm(form: AgentFormGroup, agent: AgentFormGroupInput): void {
    const agentRawValue = { ...this.getFormDefaults(), ...agent };
    form.reset(
      {
        ...agentRawValue,
        id: { value: agentRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): AgentFormDefaults {
    return {
      id: null,
    };
  }
}
