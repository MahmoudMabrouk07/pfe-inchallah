import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IClaimTemplate } from 'app/entities/claim-template/claim-template.model';
import { ClaimTemplateService } from 'app/entities/claim-template/service/claim-template.service';
import { ICustomer } from 'app/entities/customer/customer.model';
import { CustomerService } from 'app/entities/customer/service/customer.service';
import { IAgent } from 'app/entities/agent/agent.model';
import { AgentService } from 'app/entities/agent/service/agent.service';
import { IAdministrator } from 'app/entities/administrator/administrator.model';
import { AdministratorService } from 'app/entities/administrator/service/administrator.service';
import { IModelAI } from 'app/entities/model-ai/model-ai.model';
import { ModelAIService } from 'app/entities/model-ai/service/model-ai.service';
import { ClaimPriority } from 'app/entities/enumerations/claim-priority.model';
import { ClaimStatus } from 'app/entities/enumerations/claim-status.model';
import { ClaimService } from '../service/claim.service';
import { IClaim } from '../claim.model';
import { ClaimFormGroup, ClaimFormService } from './claim-form.service';

@Component({
  selector: 'jhi-claim-update',
  templateUrl: './claim-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class ClaimUpdateComponent implements OnInit {
  isSaving = false;
  claim: IClaim | null = null;
  claimPriorityValues = Object.keys(ClaimPriority);
  claimStatusValues = Object.keys(ClaimStatus);

  claimTemplatesCollection: IClaimTemplate[] = [];
  customersSharedCollection: ICustomer[] = [];
  agentsSharedCollection: IAgent[] = [];
  administratorsSharedCollection: IAdministrator[] = [];
  modelAISSharedCollection: IModelAI[] = [];

  protected claimService = inject(ClaimService);
  protected claimFormService = inject(ClaimFormService);
  protected claimTemplateService = inject(ClaimTemplateService);
  protected customerService = inject(CustomerService);
  protected agentService = inject(AgentService);
  protected administratorService = inject(AdministratorService);
  protected modelAIService = inject(ModelAIService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: ClaimFormGroup = this.claimFormService.createClaimFormGroup();

  compareClaimTemplate = (o1: IClaimTemplate | null, o2: IClaimTemplate | null): boolean =>
    this.claimTemplateService.compareClaimTemplate(o1, o2);

  compareCustomer = (o1: ICustomer | null, o2: ICustomer | null): boolean => this.customerService.compareCustomer(o1, o2);

  compareAgent = (o1: IAgent | null, o2: IAgent | null): boolean => this.agentService.compareAgent(o1, o2);

  compareAdministrator = (o1: IAdministrator | null, o2: IAdministrator | null): boolean =>
    this.administratorService.compareAdministrator(o1, o2);

  compareModelAI = (o1: IModelAI | null, o2: IModelAI | null): boolean => this.modelAIService.compareModelAI(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ claim }) => {
      this.claim = claim;
      if (claim) {
        this.updateForm(claim);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const claim = this.claimFormService.getClaim(this.editForm);
    if (claim.id !== null) {
      this.subscribeToSaveResponse(this.claimService.update(claim));
    } else {
      this.subscribeToSaveResponse(this.claimService.create(claim));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IClaim>>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving = false;
  }

  protected updateForm(claim: IClaim): void {
    this.claim = claim;
    this.claimFormService.resetForm(this.editForm, claim);

    this.claimTemplatesCollection = this.claimTemplateService.addClaimTemplateToCollectionIfMissing<IClaimTemplate>(
      this.claimTemplatesCollection,
      claim.claimTemplate,
    );
    this.customersSharedCollection = this.customerService.addCustomerToCollectionIfMissing<ICustomer>(
      this.customersSharedCollection,
      claim.customer,
    );
    this.agentsSharedCollection = this.agentService.addAgentToCollectionIfMissing<IAgent>(this.agentsSharedCollection, claim.agent);
    this.administratorsSharedCollection = this.administratorService.addAdministratorToCollectionIfMissing<IAdministrator>(
      this.administratorsSharedCollection,
      claim.administrator,
    );
    this.modelAISSharedCollection = this.modelAIService.addModelAIToCollectionIfMissing<IModelAI>(
      this.modelAISSharedCollection,
      claim.modelAI,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.claimTemplateService
      .query({ 'claimId.specified': 'false' })
      .pipe(map((res: HttpResponse<IClaimTemplate[]>) => res.body ?? []))
      .pipe(
        map((claimTemplates: IClaimTemplate[]) =>
          this.claimTemplateService.addClaimTemplateToCollectionIfMissing<IClaimTemplate>(claimTemplates, this.claim?.claimTemplate),
        ),
      )
      .subscribe((claimTemplates: IClaimTemplate[]) => (this.claimTemplatesCollection = claimTemplates));

    this.customerService
      .query()
      .pipe(map((res: HttpResponse<ICustomer[]>) => res.body ?? []))
      .pipe(
        map((customers: ICustomer[]) => this.customerService.addCustomerToCollectionIfMissing<ICustomer>(customers, this.claim?.customer)),
      )
      .subscribe((customers: ICustomer[]) => (this.customersSharedCollection = customers));

    this.agentService
      .query()
      .pipe(map((res: HttpResponse<IAgent[]>) => res.body ?? []))
      .pipe(map((agents: IAgent[]) => this.agentService.addAgentToCollectionIfMissing<IAgent>(agents, this.claim?.agent)))
      .subscribe((agents: IAgent[]) => (this.agentsSharedCollection = agents));

    this.administratorService
      .query()
      .pipe(map((res: HttpResponse<IAdministrator[]>) => res.body ?? []))
      .pipe(
        map((administrators: IAdministrator[]) =>
          this.administratorService.addAdministratorToCollectionIfMissing<IAdministrator>(administrators, this.claim?.administrator),
        ),
      )
      .subscribe((administrators: IAdministrator[]) => (this.administratorsSharedCollection = administrators));

    this.modelAIService
      .query()
      .pipe(map((res: HttpResponse<IModelAI[]>) => res.body ?? []))
      .pipe(map((modelAIS: IModelAI[]) => this.modelAIService.addModelAIToCollectionIfMissing<IModelAI>(modelAIS, this.claim?.modelAI)))
      .subscribe((modelAIS: IModelAI[]) => (this.modelAISSharedCollection = modelAIS));
  }
}
