import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { ClaimHistoryService } from '../service/claim-history.service';
import { IClaimHistory } from '../claim-history.model';
import { ClaimHistoryFormService } from './claim-history-form.service';

import { ClaimHistoryUpdateComponent } from './claim-history-update.component';

describe('ClaimHistory Management Update Component', () => {
  let comp: ClaimHistoryUpdateComponent;
  let fixture: ComponentFixture<ClaimHistoryUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let claimHistoryFormService: ClaimHistoryFormService;
  let claimHistoryService: ClaimHistoryService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [ClaimHistoryUpdateComponent],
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
      .overrideTemplate(ClaimHistoryUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(ClaimHistoryUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    claimHistoryFormService = TestBed.inject(ClaimHistoryFormService);
    claimHistoryService = TestBed.inject(ClaimHistoryService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const claimHistory: IClaimHistory = { id: 1351 };

      activatedRoute.data = of({ claimHistory });
      comp.ngOnInit();

      expect(comp.claimHistory).toEqual(claimHistory);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IClaimHistory>>();
      const claimHistory = { id: 15108 };
      jest.spyOn(claimHistoryFormService, 'getClaimHistory').mockReturnValue(claimHistory);
      jest.spyOn(claimHistoryService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ claimHistory });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: claimHistory }));
      saveSubject.complete();

      // THEN
      expect(claimHistoryFormService.getClaimHistory).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(claimHistoryService.update).toHaveBeenCalledWith(expect.objectContaining(claimHistory));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IClaimHistory>>();
      const claimHistory = { id: 15108 };
      jest.spyOn(claimHistoryFormService, 'getClaimHistory').mockReturnValue({ id: null });
      jest.spyOn(claimHistoryService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ claimHistory: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: claimHistory }));
      saveSubject.complete();

      // THEN
      expect(claimHistoryFormService.getClaimHistory).toHaveBeenCalled();
      expect(claimHistoryService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IClaimHistory>>();
      const claimHistory = { id: 15108 };
      jest.spyOn(claimHistoryService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ claimHistory });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(claimHistoryService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
