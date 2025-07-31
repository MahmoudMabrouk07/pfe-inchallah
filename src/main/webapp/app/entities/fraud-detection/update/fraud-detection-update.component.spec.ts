import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IModelAI } from 'app/entities/model-ai/model-ai.model';
import { ModelAIService } from 'app/entities/model-ai/service/model-ai.service';
import { FraudDetectionService } from '../service/fraud-detection.service';
import { IFraudDetection } from '../fraud-detection.model';
import { FraudDetectionFormService } from './fraud-detection-form.service';

import { FraudDetectionUpdateComponent } from './fraud-detection-update.component';

describe('FraudDetection Management Update Component', () => {
  let comp: FraudDetectionUpdateComponent;
  let fixture: ComponentFixture<FraudDetectionUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let fraudDetectionFormService: FraudDetectionFormService;
  let fraudDetectionService: FraudDetectionService;
  let modelAIService: ModelAIService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [FraudDetectionUpdateComponent],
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
      .overrideTemplate(FraudDetectionUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(FraudDetectionUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    fraudDetectionFormService = TestBed.inject(FraudDetectionFormService);
    fraudDetectionService = TestBed.inject(FraudDetectionService);
    modelAIService = TestBed.inject(ModelAIService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call ModelAI query and add missing value', () => {
      const fraudDetection: IFraudDetection = { id: 17926 };
      const modelAI: IModelAI = { id: 6418 };
      fraudDetection.modelAI = modelAI;

      const modelAICollection: IModelAI[] = [{ id: 6418 }];
      jest.spyOn(modelAIService, 'query').mockReturnValue(of(new HttpResponse({ body: modelAICollection })));
      const additionalModelAIS = [modelAI];
      const expectedCollection: IModelAI[] = [...additionalModelAIS, ...modelAICollection];
      jest.spyOn(modelAIService, 'addModelAIToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ fraudDetection });
      comp.ngOnInit();

      expect(modelAIService.query).toHaveBeenCalled();
      expect(modelAIService.addModelAIToCollectionIfMissing).toHaveBeenCalledWith(
        modelAICollection,
        ...additionalModelAIS.map(expect.objectContaining),
      );
      expect(comp.modelAISSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const fraudDetection: IFraudDetection = { id: 17926 };
      const modelAI: IModelAI = { id: 6418 };
      fraudDetection.modelAI = modelAI;

      activatedRoute.data = of({ fraudDetection });
      comp.ngOnInit();

      expect(comp.modelAISSharedCollection).toContainEqual(modelAI);
      expect(comp.fraudDetection).toEqual(fraudDetection);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IFraudDetection>>();
      const fraudDetection = { id: 14195 };
      jest.spyOn(fraudDetectionFormService, 'getFraudDetection').mockReturnValue(fraudDetection);
      jest.spyOn(fraudDetectionService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ fraudDetection });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: fraudDetection }));
      saveSubject.complete();

      // THEN
      expect(fraudDetectionFormService.getFraudDetection).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(fraudDetectionService.update).toHaveBeenCalledWith(expect.objectContaining(fraudDetection));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IFraudDetection>>();
      const fraudDetection = { id: 14195 };
      jest.spyOn(fraudDetectionFormService, 'getFraudDetection').mockReturnValue({ id: null });
      jest.spyOn(fraudDetectionService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ fraudDetection: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: fraudDetection }));
      saveSubject.complete();

      // THEN
      expect(fraudDetectionFormService.getFraudDetection).toHaveBeenCalled();
      expect(fraudDetectionService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IFraudDetection>>();
      const fraudDetection = { id: 14195 };
      jest.spyOn(fraudDetectionService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ fraudDetection });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(fraudDetectionService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareModelAI', () => {
      it('should forward to modelAIService', () => {
        const entity = { id: 6418 };
        const entity2 = { id: 2494 };
        jest.spyOn(modelAIService, 'compareModelAI');
        comp.compareModelAI(entity, entity2);
        expect(modelAIService.compareModelAI).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
