import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { ClaimStatus } from 'app/entities/enumerations/claim-status.model';
import { IClaimHistory } from '../claim-history.model';
import { ClaimHistoryService } from '../service/claim-history.service';
import { ClaimHistoryFormGroup, ClaimHistoryFormService } from './claim-history-form.service';

@Component({
  selector: 'jhi-claim-history-update',
  templateUrl: './claim-history-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class ClaimHistoryUpdateComponent implements OnInit {
  isSaving = false;
  claimHistory: IClaimHistory | null = null;
  claimStatusValues = Object.keys(ClaimStatus);

  protected claimHistoryService = inject(ClaimHistoryService);
  protected claimHistoryFormService = inject(ClaimHistoryFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: ClaimHistoryFormGroup = this.claimHistoryFormService.createClaimHistoryFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ claimHistory }) => {
      this.claimHistory = claimHistory;
      if (claimHistory) {
        this.updateForm(claimHistory);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const claimHistory = this.claimHistoryFormService.getClaimHistory(this.editForm);
    if (claimHistory.id !== null) {
      this.subscribeToSaveResponse(this.claimHistoryService.update(claimHistory));
    } else {
      this.subscribeToSaveResponse(this.claimHistoryService.create(claimHistory));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IClaimHistory>>): void {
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

  protected updateForm(claimHistory: IClaimHistory): void {
    this.claimHistory = claimHistory;
    this.claimHistoryFormService.resetForm(this.editForm, claimHistory);
  }
}
