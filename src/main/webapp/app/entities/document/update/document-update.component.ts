import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IClaim } from 'app/entities/claim/claim.model';
import { ClaimService } from 'app/entities/claim/service/claim.service';
import { IDocument } from '../document.model';
import { DocumentService } from '../service/document.service';
import { DocumentFormGroup, DocumentFormService } from './document-form.service';

@Component({
  selector: 'jhi-document-update',
  templateUrl: './document-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class DocumentUpdateComponent implements OnInit {
  isSaving = false;
  document: IDocument | null = null;

  claimsSharedCollection: IClaim[] = [];

  protected documentService = inject(DocumentService);
  protected documentFormService = inject(DocumentFormService);
  protected claimService = inject(ClaimService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: DocumentFormGroup = this.documentFormService.createDocumentFormGroup();

  compareClaim = (o1: IClaim | null, o2: IClaim | null): boolean => this.claimService.compareClaim(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ document }) => {
      this.document = document;
      if (document) {
        this.updateForm(document);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const document = this.documentFormService.getDocument(this.editForm);
    if (document.id !== null) {
      this.subscribeToSaveResponse(this.documentService.update(document));
    } else {
      this.subscribeToSaveResponse(this.documentService.create(document));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IDocument>>): void {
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

  protected updateForm(document: IDocument): void {
    this.document = document;
    this.documentFormService.resetForm(this.editForm, document);

    this.claimsSharedCollection = this.claimService.addClaimToCollectionIfMissing<IClaim>(this.claimsSharedCollection, document.claim);
  }

  protected loadRelationshipsOptions(): void {
    this.claimService
      .query()
      .pipe(map((res: HttpResponse<IClaim[]>) => res.body ?? []))
      .pipe(map((claims: IClaim[]) => this.claimService.addClaimToCollectionIfMissing<IClaim>(claims, this.document?.claim)))
      .subscribe((claims: IClaim[]) => (this.claimsSharedCollection = claims));
  }
}
