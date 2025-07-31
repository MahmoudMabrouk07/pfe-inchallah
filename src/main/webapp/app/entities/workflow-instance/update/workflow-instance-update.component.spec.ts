import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IClaim } from 'app/entities/claim/claim.model';
import { ClaimService } from 'app/entities/claim/service/claim.service';
import { WorkflowInstanceService } from '../service/workflow-instance.service';
import { IWorkflowInstance } from '../workflow-instance.model';
import { WorkflowInstanceFormService } from './workflow-instance-form.service';

import { WorkflowInstanceUpdateComponent } from './workflow-instance-update.component';

describe('WorkflowInstance Management Update Component', () => {
  let comp: WorkflowInstanceUpdateComponent;
  let fixture: ComponentFixture<WorkflowInstanceUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let workflowInstanceFormService: WorkflowInstanceFormService;
  let workflowInstanceService: WorkflowInstanceService;
  let claimService: ClaimService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [WorkflowInstanceUpdateComponent],
      providers: [
        provideHttpClient(),
        FormBuilder,
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    })
      .overrideTemplate(WorkflowInstanceUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(WorkflowInstanceUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    workflowInstanceFormService = TestBed.inject(WorkflowInstanceFormService);
    workflowInstanceService = TestBed.inject(WorkflowInstanceService);
    claimService = TestBed.inject(ClaimService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Claim query and add missing value', () => {
      const workflowInstance: IWorkflowInstance = { id: 21506 };
      const claim: IClaim = { id: 19124 };
      workflowInstance.claim = claim;

      const claimCollection: IClaim[] = [{ id: 19124 }];
      jest.spyOn(claimService, 'query').mockReturnValue(of(new HttpResponse({ body: claimCollection })));
      const additionalClaims = [claim];
      const expectedCollection: IClaim[] = [...additionalClaims, ...claimCollection];
      jest.spyOn(claimService, 'addClaimToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ workflowInstance });
      comp.ngOnInit();

      expect(claimService.query).toHaveBeenCalled();
      expect(claimService.addClaimToCollectionIfMissing).toHaveBeenCalledWith(
        claimCollection,
        ...additionalClaims.map(expect.objectContaining),
      );
      expect(comp.claimsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const workflowInstance: IWorkflowInstance = { id: 21506 };
      const claim: IClaim = { id: 19124 };
      workflowInstance.claim = claim;

      activatedRoute.data = of({ workflowInstance });
      comp.ngOnInit();

      expect(comp.claimsSharedCollection).toContainEqual(claim);
      expect(comp.workflowInstance).toEqual(workflowInstance);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IWorkflowInstance>>();
      const workflowInstance = { id: 15006 };
      jest.spyOn(workflowInstanceFormService, 'getWorkflowInstance').mockReturnValue(workflowInstance);
      jest.spyOn(workflowInstanceService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ workflowInstance });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: workflowInstance }));
      saveSubject.complete();

      // THEN
      expect(workflowInstanceFormService.getWorkflowInstance).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(workflowInstanceService.update).toHaveBeenCalledWith(expect.objectContaining(workflowInstance));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IWorkflowInstance>>();
      const workflowInstance = { id: 15006 };
      jest.spyOn(workflowInstanceFormService, 'getWorkflowInstance').mockReturnValue({ id: null });
      jest.spyOn(workflowInstanceService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ workflowInstance: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: workflowInstance }));
      saveSubject.complete();

      // THEN
      expect(workflowInstanceFormService.getWorkflowInstance).toHaveBeenCalled();
      expect(workflowInstanceService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IWorkflowInstance>>();
      const workflowInstance = { id: 15006 };
      jest.spyOn(workflowInstanceService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ workflowInstance });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(workflowInstanceService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareClaim', () => {
      it('should forward to claimService', () => {
        const entity = { id: 19124 };
        const entity2 = { id: 9987 };
        jest.spyOn(claimService, 'compareClaim');
        comp.compareClaim(entity, entity2);
        expect(claimService.compareClaim).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
