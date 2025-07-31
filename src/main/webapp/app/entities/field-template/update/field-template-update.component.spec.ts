import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IClaimTemplate } from 'app/entities/claim-template/claim-template.model';
import { ClaimTemplateService } from 'app/entities/claim-template/service/claim-template.service';
import { FieldTemplateService } from '../service/field-template.service';
import { IFieldTemplate } from '../field-template.model';
import { FieldTemplateFormService } from './field-template-form.service';

import { FieldTemplateUpdateComponent } from './field-template-update.component';

describe('FieldTemplate Management Update Component', () => {
  let comp: FieldTemplateUpdateComponent;
  let fixture: ComponentFixture<FieldTemplateUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let fieldTemplateFormService: FieldTemplateFormService;
  let fieldTemplateService: FieldTemplateService;
  let claimTemplateService: ClaimTemplateService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [FieldTemplateUpdateComponent],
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
      .overrideTemplate(FieldTemplateUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(FieldTemplateUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    fieldTemplateFormService = TestBed.inject(FieldTemplateFormService);
    fieldTemplateService = TestBed.inject(FieldTemplateService);
    claimTemplateService = TestBed.inject(ClaimTemplateService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call ClaimTemplate query and add missing value', () => {
      const fieldTemplate: IFieldTemplate = { id: 15210 };
      const claimTemplate: IClaimTemplate = { id: 27213 };
      fieldTemplate.claimTemplate = claimTemplate;

      const claimTemplateCollection: IClaimTemplate[] = [{ id: 27213 }];
      jest.spyOn(claimTemplateService, 'query').mockReturnValue(of(new HttpResponse({ body: claimTemplateCollection })));
      const additionalClaimTemplates = [claimTemplate];
      const expectedCollection: IClaimTemplate[] = [...additionalClaimTemplates, ...claimTemplateCollection];
      jest.spyOn(claimTemplateService, 'addClaimTemplateToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ fieldTemplate });
      comp.ngOnInit();

      expect(claimTemplateService.query).toHaveBeenCalled();
      expect(claimTemplateService.addClaimTemplateToCollectionIfMissing).toHaveBeenCalledWith(
        claimTemplateCollection,
        ...additionalClaimTemplates.map(expect.objectContaining),
      );
      expect(comp.claimTemplatesSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const fieldTemplate: IFieldTemplate = { id: 15210 };
      const claimTemplate: IClaimTemplate = { id: 27213 };
      fieldTemplate.claimTemplate = claimTemplate;

      activatedRoute.data = of({ fieldTemplate });
      comp.ngOnInit();

      expect(comp.claimTemplatesSharedCollection).toContainEqual(claimTemplate);
      expect(comp.fieldTemplate).toEqual(fieldTemplate);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IFieldTemplate>>();
      const fieldTemplate = { id: 9115 };
      jest.spyOn(fieldTemplateFormService, 'getFieldTemplate').mockReturnValue(fieldTemplate);
      jest.spyOn(fieldTemplateService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ fieldTemplate });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: fieldTemplate }));
      saveSubject.complete();

      // THEN
      expect(fieldTemplateFormService.getFieldTemplate).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(fieldTemplateService.update).toHaveBeenCalledWith(expect.objectContaining(fieldTemplate));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IFieldTemplate>>();
      const fieldTemplate = { id: 9115 };
      jest.spyOn(fieldTemplateFormService, 'getFieldTemplate').mockReturnValue({ id: null });
      jest.spyOn(fieldTemplateService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ fieldTemplate: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: fieldTemplate }));
      saveSubject.complete();

      // THEN
      expect(fieldTemplateFormService.getFieldTemplate).toHaveBeenCalled();
      expect(fieldTemplateService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IFieldTemplate>>();
      const fieldTemplate = { id: 9115 };
      jest.spyOn(fieldTemplateService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ fieldTemplate });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(fieldTemplateService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareClaimTemplate', () => {
      it('should forward to claimTemplateService', () => {
        const entity = { id: 27213 };
        const entity2 = { id: 12390 };
        jest.spyOn(claimTemplateService, 'compareClaimTemplate');
        comp.compareClaimTemplate(entity, entity2);
        expect(claimTemplateService.compareClaimTemplate).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
