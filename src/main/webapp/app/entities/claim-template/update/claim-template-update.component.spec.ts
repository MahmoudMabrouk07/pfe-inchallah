import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { ClaimTemplateService } from '../service/claim-template.service';
import { IClaimTemplate } from '../claim-template.model';
import { ClaimTemplateFormService } from './claim-template-form.service';

import { ClaimTemplateUpdateComponent } from './claim-template-update.component';

describe('ClaimTemplate Management Update Component', () => {
  let comp: ClaimTemplateUpdateComponent;
  let fixture: ComponentFixture<ClaimTemplateUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let claimTemplateFormService: ClaimTemplateFormService;
  let claimTemplateService: ClaimTemplateService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [ClaimTemplateUpdateComponent],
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
      .overrideTemplate(ClaimTemplateUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(ClaimTemplateUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    claimTemplateFormService = TestBed.inject(ClaimTemplateFormService);
    claimTemplateService = TestBed.inject(ClaimTemplateService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const claimTemplate: IClaimTemplate = { id: 12390 };

      activatedRoute.data = of({ claimTemplate });
      comp.ngOnInit();

      expect(comp.claimTemplate).toEqual(claimTemplate);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IClaimTemplate>>();
      const claimTemplate = { id: 27213 };
      jest.spyOn(claimTemplateFormService, 'getClaimTemplate').mockReturnValue(claimTemplate);
      jest.spyOn(claimTemplateService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ claimTemplate });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: claimTemplate }));
      saveSubject.complete();

      // THEN
      expect(claimTemplateFormService.getClaimTemplate).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(claimTemplateService.update).toHaveBeenCalledWith(expect.objectContaining(claimTemplate));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IClaimTemplate>>();
      const claimTemplate = { id: 27213 };
      jest.spyOn(claimTemplateFormService, 'getClaimTemplate').mockReturnValue({ id: null });
      jest.spyOn(claimTemplateService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ claimTemplate: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: claimTemplate }));
      saveSubject.complete();

      // THEN
      expect(claimTemplateFormService.getClaimTemplate).toHaveBeenCalled();
      expect(claimTemplateService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IClaimTemplate>>();
      const claimTemplate = { id: 27213 };
      jest.spyOn(claimTemplateService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ claimTemplate });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(claimTemplateService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
