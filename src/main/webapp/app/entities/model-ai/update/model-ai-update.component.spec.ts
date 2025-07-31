import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { ModelAIService } from '../service/model-ai.service';
import { IModelAI } from '../model-ai.model';
import { ModelAIFormService } from './model-ai-form.service';

import { ModelAIUpdateComponent } from './model-ai-update.component';

describe('ModelAI Management Update Component', () => {
  let comp: ModelAIUpdateComponent;
  let fixture: ComponentFixture<ModelAIUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let modelAIFormService: ModelAIFormService;
  let modelAIService: ModelAIService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [ModelAIUpdateComponent],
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
      .overrideTemplate(ModelAIUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(ModelAIUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    modelAIFormService = TestBed.inject(ModelAIFormService);
    modelAIService = TestBed.inject(ModelAIService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const modelAI: IModelAI = { id: 2494 };

      activatedRoute.data = of({ modelAI });
      comp.ngOnInit();

      expect(comp.modelAI).toEqual(modelAI);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IModelAI>>();
      const modelAI = { id: 6418 };
      jest.spyOn(modelAIFormService, 'getModelAI').mockReturnValue(modelAI);
      jest.spyOn(modelAIService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ modelAI });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: modelAI }));
      saveSubject.complete();

      // THEN
      expect(modelAIFormService.getModelAI).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(modelAIService.update).toHaveBeenCalledWith(expect.objectContaining(modelAI));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IModelAI>>();
      const modelAI = { id: 6418 };
      jest.spyOn(modelAIFormService, 'getModelAI').mockReturnValue({ id: null });
      jest.spyOn(modelAIService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ modelAI: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: modelAI }));
      saveSubject.complete();

      // THEN
      expect(modelAIFormService.getModelAI).toHaveBeenCalled();
      expect(modelAIService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IModelAI>>();
      const modelAI = { id: 6418 };
      jest.spyOn(modelAIService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ modelAI });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(modelAIService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
