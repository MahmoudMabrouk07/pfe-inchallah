import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IWorkflowInstance } from 'app/entities/workflow-instance/workflow-instance.model';
import { WorkflowInstanceService } from 'app/entities/workflow-instance/service/workflow-instance.service';
import { GateService } from '../service/gate.service';
import { IGate } from '../gate.model';
import { GateFormService } from './gate-form.service';

import { GateUpdateComponent } from './gate-update.component';

describe('Gate Management Update Component', () => {
  let comp: GateUpdateComponent;
  let fixture: ComponentFixture<GateUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let gateFormService: GateFormService;
  let gateService: GateService;
  let workflowInstanceService: WorkflowInstanceService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [GateUpdateComponent],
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
      .overrideTemplate(GateUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(GateUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    gateFormService = TestBed.inject(GateFormService);
    gateService = TestBed.inject(GateService);
    workflowInstanceService = TestBed.inject(WorkflowInstanceService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call WorkflowInstance query and add missing value', () => {
      const gate: IGate = { id: 29499 };
      const workflowInstance: IWorkflowInstance = { id: 15006 };
      gate.workflowInstance = workflowInstance;

      const workflowInstanceCollection: IWorkflowInstance[] = [{ id: 15006 }];
      jest.spyOn(workflowInstanceService, 'query').mockReturnValue(of(new HttpResponse({ body: workflowInstanceCollection })));
      const additionalWorkflowInstances = [workflowInstance];
      const expectedCollection: IWorkflowInstance[] = [...additionalWorkflowInstances, ...workflowInstanceCollection];
      jest.spyOn(workflowInstanceService, 'addWorkflowInstanceToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ gate });
      comp.ngOnInit();

      expect(workflowInstanceService.query).toHaveBeenCalled();
      expect(workflowInstanceService.addWorkflowInstanceToCollectionIfMissing).toHaveBeenCalledWith(
        workflowInstanceCollection,
        ...additionalWorkflowInstances.map(expect.objectContaining),
      );
      expect(comp.workflowInstancesSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const gate: IGate = { id: 29499 };
      const workflowInstance: IWorkflowInstance = { id: 15006 };
      gate.workflowInstance = workflowInstance;

      activatedRoute.data = of({ gate });
      comp.ngOnInit();

      expect(comp.workflowInstancesSharedCollection).toContainEqual(workflowInstance);
      expect(comp.gate).toEqual(gate);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IGate>>();
      const gate = { id: 30952 };
      jest.spyOn(gateFormService, 'getGate').mockReturnValue(gate);
      jest.spyOn(gateService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ gate });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: gate }));
      saveSubject.complete();

      // THEN
      expect(gateFormService.getGate).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(gateService.update).toHaveBeenCalledWith(expect.objectContaining(gate));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IGate>>();
      const gate = { id: 30952 };
      jest.spyOn(gateFormService, 'getGate').mockReturnValue({ id: null });
      jest.spyOn(gateService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ gate: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: gate }));
      saveSubject.complete();

      // THEN
      expect(gateFormService.getGate).toHaveBeenCalled();
      expect(gateService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IGate>>();
      const gate = { id: 30952 };
      jest.spyOn(gateService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ gate });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(gateService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareWorkflowInstance', () => {
      it('should forward to workflowInstanceService', () => {
        const entity = { id: 15006 };
        const entity2 = { id: 21506 };
        jest.spyOn(workflowInstanceService, 'compareWorkflowInstance');
        comp.compareWorkflowInstance(entity, entity2);
        expect(workflowInstanceService.compareWorkflowInstance).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
