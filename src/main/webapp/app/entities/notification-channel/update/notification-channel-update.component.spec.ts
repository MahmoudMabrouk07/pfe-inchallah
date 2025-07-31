import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { ITemplateNotification } from 'app/entities/template-notification/template-notification.model';
import { TemplateNotificationService } from 'app/entities/template-notification/service/template-notification.service';
import { NotificationChannelService } from '../service/notification-channel.service';
import { INotificationChannel } from '../notification-channel.model';
import { NotificationChannelFormService } from './notification-channel-form.service';

import { NotificationChannelUpdateComponent } from './notification-channel-update.component';

describe('NotificationChannel Management Update Component', () => {
  let comp: NotificationChannelUpdateComponent;
  let fixture: ComponentFixture<NotificationChannelUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let notificationChannelFormService: NotificationChannelFormService;
  let notificationChannelService: NotificationChannelService;
  let templateNotificationService: TemplateNotificationService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [NotificationChannelUpdateComponent],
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
      .overrideTemplate(NotificationChannelUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(NotificationChannelUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    notificationChannelFormService = TestBed.inject(NotificationChannelFormService);
    notificationChannelService = TestBed.inject(NotificationChannelService);
    templateNotificationService = TestBed.inject(TemplateNotificationService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call TemplateNotification query and add missing value', () => {
      const notificationChannel: INotificationChannel = { id: 4406 };
      const templateNotification: ITemplateNotification = { id: 6795 };
      notificationChannel.templateNotification = templateNotification;

      const templateNotificationCollection: ITemplateNotification[] = [{ id: 6795 }];
      jest.spyOn(templateNotificationService, 'query').mockReturnValue(of(new HttpResponse({ body: templateNotificationCollection })));
      const additionalTemplateNotifications = [templateNotification];
      const expectedCollection: ITemplateNotification[] = [...additionalTemplateNotifications, ...templateNotificationCollection];
      jest.spyOn(templateNotificationService, 'addTemplateNotificationToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ notificationChannel });
      comp.ngOnInit();

      expect(templateNotificationService.query).toHaveBeenCalled();
      expect(templateNotificationService.addTemplateNotificationToCollectionIfMissing).toHaveBeenCalledWith(
        templateNotificationCollection,
        ...additionalTemplateNotifications.map(expect.objectContaining),
      );
      expect(comp.templateNotificationsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const notificationChannel: INotificationChannel = { id: 4406 };
      const templateNotification: ITemplateNotification = { id: 6795 };
      notificationChannel.templateNotification = templateNotification;

      activatedRoute.data = of({ notificationChannel });
      comp.ngOnInit();

      expect(comp.templateNotificationsSharedCollection).toContainEqual(templateNotification);
      expect(comp.notificationChannel).toEqual(notificationChannel);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<INotificationChannel>>();
      const notificationChannel = { id: 11605 };
      jest.spyOn(notificationChannelFormService, 'getNotificationChannel').mockReturnValue(notificationChannel);
      jest.spyOn(notificationChannelService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ notificationChannel });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: notificationChannel }));
      saveSubject.complete();

      // THEN
      expect(notificationChannelFormService.getNotificationChannel).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(notificationChannelService.update).toHaveBeenCalledWith(expect.objectContaining(notificationChannel));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<INotificationChannel>>();
      const notificationChannel = { id: 11605 };
      jest.spyOn(notificationChannelFormService, 'getNotificationChannel').mockReturnValue({ id: null });
      jest.spyOn(notificationChannelService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ notificationChannel: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: notificationChannel }));
      saveSubject.complete();

      // THEN
      expect(notificationChannelFormService.getNotificationChannel).toHaveBeenCalled();
      expect(notificationChannelService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<INotificationChannel>>();
      const notificationChannel = { id: 11605 };
      jest.spyOn(notificationChannelService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ notificationChannel });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(notificationChannelService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareTemplateNotification', () => {
      it('should forward to templateNotificationService', () => {
        const entity = { id: 6795 };
        const entity2 = { id: 6333 };
        jest.spyOn(templateNotificationService, 'compareTemplateNotification');
        comp.compareTemplateNotification(entity, entity2);
        expect(templateNotificationService.compareTemplateNotification).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
