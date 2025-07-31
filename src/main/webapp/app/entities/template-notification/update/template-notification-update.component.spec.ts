import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { TemplateNotificationService } from '../service/template-notification.service';
import { ITemplateNotification } from '../template-notification.model';
import { TemplateNotificationFormService } from './template-notification-form.service';

import { TemplateNotificationUpdateComponent } from './template-notification-update.component';

describe('TemplateNotification Management Update Component', () => {
  let comp: TemplateNotificationUpdateComponent;
  let fixture: ComponentFixture<TemplateNotificationUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let templateNotificationFormService: TemplateNotificationFormService;
  let templateNotificationService: TemplateNotificationService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TemplateNotificationUpdateComponent],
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
      .overrideTemplate(TemplateNotificationUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(TemplateNotificationUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    templateNotificationFormService = TestBed.inject(TemplateNotificationFormService);
    templateNotificationService = TestBed.inject(TemplateNotificationService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const templateNotification: ITemplateNotification = { id: 6333 };

      activatedRoute.data = of({ templateNotification });
      comp.ngOnInit();

      expect(comp.templateNotification).toEqual(templateNotification);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ITemplateNotification>>();
      const templateNotification = { id: 6795 };
      jest.spyOn(templateNotificationFormService, 'getTemplateNotification').mockReturnValue(templateNotification);
      jest.spyOn(templateNotificationService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ templateNotification });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: templateNotification }));
      saveSubject.complete();

      // THEN
      expect(templateNotificationFormService.getTemplateNotification).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(templateNotificationService.update).toHaveBeenCalledWith(expect.objectContaining(templateNotification));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ITemplateNotification>>();
      const templateNotification = { id: 6795 };
      jest.spyOn(templateNotificationFormService, 'getTemplateNotification').mockReturnValue({ id: null });
      jest.spyOn(templateNotificationService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ templateNotification: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: templateNotification }));
      saveSubject.complete();

      // THEN
      expect(templateNotificationFormService.getTemplateNotification).toHaveBeenCalled();
      expect(templateNotificationService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ITemplateNotification>>();
      const templateNotification = { id: 6795 };
      jest.spyOn(templateNotificationService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ templateNotification });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(templateNotificationService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
