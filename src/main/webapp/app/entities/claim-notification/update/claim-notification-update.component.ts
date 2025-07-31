import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IClaim } from 'app/entities/claim/claim.model';
import { ClaimService } from 'app/entities/claim/service/claim.service';
import { ICustomer } from 'app/entities/customer/customer.model';
import { CustomerService } from 'app/entities/customer/service/customer.service';
import { IAgent } from 'app/entities/agent/agent.model';
import { AgentService } from 'app/entities/agent/service/agent.service';
import { IAdministrator } from 'app/entities/administrator/administrator.model';
import { AdministratorService } from 'app/entities/administrator/service/administrator.service';
import { ClaimNotificationService } from '../service/claim-notification.service';
import { IClaimNotification } from '../claim-notification.model';
import { ClaimNotificationFormGroup, ClaimNotificationFormService } from './claim-notification-form.service';

@Component({
  selector: 'jhi-claim-notification-update',
  templateUrl: './claim-notification-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class ClaimNotificationUpdateComponent implements OnInit {
  isSaving = false;
  claimNotification: IClaimNotification | null = null;

  claimsSharedCollection: IClaim[] = [];
  customersSharedCollection: ICustomer[] = [];
  agentsSharedCollection: IAgent[] = [];
  administratorsSharedCollection: IAdministrator[] = [];

  protected claimNotificationService = inject(ClaimNotificationService);
  protected claimNotificationFormService = inject(ClaimNotificationFormService);
  protected claimService = inject(ClaimService);
  protected customerService = inject(CustomerService);
  protected agentService = inject(AgentService);
  protected administratorService = inject(AdministratorService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: ClaimNotificationFormGroup = this.claimNotificationFormService.createClaimNotificationFormGroup();

  compareClaim = (o1: IClaim | null, o2: IClaim | null): boolean => this.claimService.compareClaim(o1, o2);

  compareCustomer = (o1: ICustomer | null, o2: ICustomer | null): boolean => this.customerService.compareCustomer(o1, o2);

  compareAgent = (o1: IAgent | null, o2: IAgent | null): boolean => this.agentService.compareAgent(o1, o2);

  compareAdministrator = (o1: IAdministrator | null, o2: IAdministrator | null): boolean =>
    this.administratorService.compareAdministrator(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ claimNotification }) => {
      this.claimNotification = claimNotification;
      if (claimNotification) {
        this.updateForm(claimNotification);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const claimNotification = this.claimNotificationFormService.getClaimNotification(this.editForm);
    if (claimNotification.id !== null) {
      this.subscribeToSaveResponse(this.claimNotificationService.update(claimNotification));
    } else {
      this.subscribeToSaveResponse(this.claimNotificationService.create(claimNotification));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IClaimNotification>>): void {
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

  protected updateForm(claimNotification: IClaimNotification): void {
    this.claimNotification = claimNotification;
    this.claimNotificationFormService.resetForm(this.editForm, claimNotification);

    this.claimsSharedCollection = this.claimService.addClaimToCollectionIfMissing<IClaim>(
      this.claimsSharedCollection,
      claimNotification.claim,
    );
    this.customersSharedCollection = this.customerService.addCustomerToCollectionIfMissing<ICustomer>(
      this.customersSharedCollection,
      claimNotification.customer,
    );
    this.agentsSharedCollection = this.agentService.addAgentToCollectionIfMissing<IAgent>(
      this.agentsSharedCollection,
      claimNotification.agent,
    );
    this.administratorsSharedCollection = this.administratorService.addAdministratorToCollectionIfMissing<IAdministrator>(
      this.administratorsSharedCollection,
      claimNotification.administrator,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.claimService
      .query()
      .pipe(map((res: HttpResponse<IClaim[]>) => res.body ?? []))
      .pipe(map((claims: IClaim[]) => this.claimService.addClaimToCollectionIfMissing<IClaim>(claims, this.claimNotification?.claim)))
      .subscribe((claims: IClaim[]) => (this.claimsSharedCollection = claims));

    this.customerService
      .query()
      .pipe(map((res: HttpResponse<ICustomer[]>) => res.body ?? []))
      .pipe(
        map((customers: ICustomer[]) =>
          this.customerService.addCustomerToCollectionIfMissing<ICustomer>(customers, this.claimNotification?.customer),
        ),
      )
      .subscribe((customers: ICustomer[]) => (this.customersSharedCollection = customers));

    this.agentService
      .query()
      .pipe(map((res: HttpResponse<IAgent[]>) => res.body ?? []))
      .pipe(map((agents: IAgent[]) => this.agentService.addAgentToCollectionIfMissing<IAgent>(agents, this.claimNotification?.agent)))
      .subscribe((agents: IAgent[]) => (this.agentsSharedCollection = agents));

    this.administratorService
      .query()
      .pipe(map((res: HttpResponse<IAdministrator[]>) => res.body ?? []))
      .pipe(
        map((administrators: IAdministrator[]) =>
          this.administratorService.addAdministratorToCollectionIfMissing<IAdministrator>(
            administrators,
            this.claimNotification?.administrator,
          ),
        ),
      )
      .subscribe((administrators: IAdministrator[]) => (this.administratorsSharedCollection = administrators));
  }
}
