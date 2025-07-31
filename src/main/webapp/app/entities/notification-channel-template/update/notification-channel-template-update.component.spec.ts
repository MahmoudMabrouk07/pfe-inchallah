import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { INotificationChannel } from 'app/entities/notification-channel/notification-channel.model';
import { NotificationChannelService } from 'app/entities/notification-channel/service/notification-channel.service';
import { ITemplateNotification } from 'app/entities/template-notification/template-notification.model';
import { TemplateNotificationService } from 'app/entities/template-notification/service/template-notification.service';
import { IClaimNotification } from 'app/entities/claim-notification/claim-notification.model';
import { ClaimNotificationService } from 'app/entities/claim-notification/service/claim-notification.service';
import { INotificationChannelTemplate } from '../notification-channel-template.model';
import { NotificationChannelTemplateService } from '../service/notification-channel-template.service';
import { NotificationChannelTemplateFormService } from './notification-channel-template-form.service';

import { NotificationChannelTemplateUpdateComponent } from './notification-channel-template-update.component';

describe('NotificationChannelTemplate Management Update Component', () => {
  let comp: NotificationChannelTemplateUpdateComponent;
  let fixture: ComponentFixture<NotificationChannelTemplateUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let notificationChannelTemplateFormService: NotificationChannelTemplateFormService;
  let notificationChannelTemplateService: NotificationChannelTemplateService;
  let notificationChannelService: NotificationChannelService;
  let templateNotificationService: TemplateNotificationService;
  let claimNotificationService: ClaimNotificationService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [NotificationChannelTemplateUpdateComponent],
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
      .overrideTemplate(NotificationChannelTemplateUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(NotificationChannelTemplateUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    notificationChannelTemplateFormService = TestBed.inject(NotificationChannelTemplateFormService);
    notificationChannelTemplateService = TestBed.inject(NotificationChannelTemplateService);
    notificationChannelService = TestBed.inject(NotificationChannelService);
    templateNotificationService = TestBed.inject(TemplateNotificationService);
    claimNotificationService = TestBed.inject(ClaimNotificationService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call NotificationChannel query and add missing value', () => {
      const notificationChannelTemplate: INotificationChannelTemplate = { id: 21338 };
      const notificationChannel: INotificationChannel = { id: 11605 };
      notificationChannelTemplate.notificationChannel = notificationChannel;

      const notificationChannelCollection: INotificationChannel[] = [{ id: 11605 }];
      jest.spyOn(notificationChannelService, 'query').mockReturnValue(of(new HttpResponse({ body: notificationChannelCollection })));
      const additionalNotificationChannels = [notificationChannel];
      const expectedCollection: INotificationChannel[] = [...additionalNotificationChannels, ...notificationChannelCollection];
      jest.spyOn(notificationChannelService, 'addNotificationChannelToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ notificationChannelTemplate });
      comp.ngOnInit();

      expect(notificationChannelService.query).toHaveBeenCalled();
      expect(notificationChannelService.addNotificationChannelToCollectionIfMissing).toHaveBeenCalledWith(
        notificationChannelCollection,
        ...additionalNotificationChannels.map(expect.objectContaining),
      );
      expect(comp.notificationChannelsSharedCollection).toEqual(expectedCollection);
    });

    it('should call TemplateNotification query and add missing value', () => {
      const notificationChannelTemplate: INotificationChannelTemplate = { id: 21338 };
      const templateNotification: ITemplateNotification = { id: 6795 };
      notificationChannelTemplate.templateNotification = templateNotification;

      const templateNotificationCollection: ITemplateNotification[] = [{ id: 6795 }];
      jest.spyOn(templateNotificationService, 'query').mockReturnValue(of(new HttpResponse({ body: templateNotificationCollection })));
      const additionalTemplateNotifications = [templateNotification];
      const expectedCollection: ITemplateNotification[] = [...additionalTemplateNotifications, ...templateNotificationCollection];
      jest.spyOn(templateNotificationService, 'addTemplateNotificationToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ notificationChannelTemplate });
      comp.ngOnInit();

      expect(templateNotificationService.query).toHaveBeenCalled();
      expect(templateNotificationService.addTemplateNotificationToCollectionIfMissing).toHaveBeenCalledWith(
        templateNotificationCollection,
        ...additionalTemplateNotifications.map(expect.objectContaining),
      );
      expect(comp.templateNotificationsSharedCollection).toEqual(expectedCollection);
    });

    it('should call ClaimNotification query and add missing value', () => {
      const notificationChannelTemplate: INotificationChannelTemplate = { id: 21338 };
      const claimNotification: IClaimNotification = { id: 13124 };
      notificationChannelTemplate.claimNotification = claimNotification;

      const claimNotificationCollection: IClaimNotification[] = [{ id: 13124 }];
      jest.spyOn(claimNotificationService, 'query').mockReturnValue(of(new HttpResponse({ body: claimNotificationCollection })));
      const additionalClaimNotifications = [claimNotification];
      const expectedCollection: IClaimNotification[] = [...additionalClaimNotifications, ...claimNotificationCollection];
      jest.spyOn(claimNotificationService, 'addClaimNotificationToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ notificationChannelTemplate });
      comp.ngOnInit();

      expect(claimNotificationService.query).toHaveBeenCalled();
      expect(claimNotificationService.addClaimNotificationToCollectionIfMissing).toHaveBeenCalledWith(
        claimNotificationCollection,
        ...additionalClaimNotifications.map(expect.objectContaining),
      );
      expect(comp.claimNotificationsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const notificationChannelTemplate: INotificationChannelTemplate = { id: 21338 };
      const notificationChannel: INotificationChannel = { id: 11605 };
      notificationChannelTemplate.notificationChannel = notificationChannel;
      const templateNotification: ITemplateNotification = { id: 6795 };
      notificationChannelTemplate.templateNotification = templateNotification;
      const claimNotification: IClaimNotification = { id: 13124 };
      notificationChannelTemplate.claimNotification = claimNotification;

      activatedRoute.data = of({ notificationChannelTemplate });
      comp.ngOnInit();

      expect(comp.notificationChannelsSharedCollection).toContainEqual(notificationChannel);
      expect(comp.templateNotificationsSharedCollection).toContainEqual(templateNotification);
      expect(comp.claimNotificationsSharedCollection).toContainEqual(claimNotification);
      expect(comp.notificationChannelTemplate).toEqual(notificationChannelTemplate);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<INotificationChannelTemplate>>();
      const notificationChannelTemplate = { id: 25957 };
      jest.spyOn(notificationChannelTemplateFormService, 'getNotificationChannelTemplate').mockReturnValue(notificationChannelTemplate);
      jest.spyOn(notificationChannelTemplateService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ notificationChannelTemplate });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: notificationChannelTemplate }));
      saveSubject.complete();

      // THEN
      expect(notificationChannelTemplateFormService.getNotificationChannelTemplate).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(notificationChannelTemplateService.update).toHaveBeenCalledWith(expect.objectContaining(notificationChannelTemplate));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<INotificationChannelTemplate>>();
      const notificationChannelTemplate = { id: 25957 };
      jest.spyOn(notificationChannelTemplateFormService, 'getNotificationChannelTemplate').mockReturnValue({ id: null });
      jest.spyOn(notificationChannelTemplateService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ notificationChannelTemplate: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: notificationChannelTemplate }));
      saveSubject.complete();

      // THEN
      expect(notificationChannelTemplateFormService.getNotificationChannelTemplate).toHaveBeenCalled();
      expect(notificationChannelTemplateService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<INotificationChannelTemplate>>();
      const notificationChannelTemplate = { id: 25957 };
      jest.spyOn(notificationChannelTemplateService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ notificationChannelTemplate });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(notificationChannelTemplateService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareNotificationChannel', () => {
      it('should forward to notificationChannelService', () => {
        const entity = { id: 11605 };
        const entity2 = { id: 4406 };
        jest.spyOn(notificationChannelService, 'compareNotificationChannel');
        comp.compareNotificationChannel(entity, entity2);
        expect(notificationChannelService.compareNotificationChannel).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareTemplateNotification', () => {
      it('should forward to templateNotificationService', () => {
        const entity = { id: 6795 };
        const entity2 = { id: 6333 };
        jest.spyOn(templateNotificationService, 'compareTemplateNotification');
        comp.compareTemplateNotification(entity, entity2);
        expect(templateNotificationService.compareTemplateNotification).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareClaimNotification', () => {
      it('should forward to claimNotificationService', () => {
        const entity = { id: 13124 };
        const entity2 = { id: 26064 };
        jest.spyOn(claimNotificationService, 'compareClaimNotification');
        comp.compareClaimNotification(entity, entity2);
        expect(claimNotificationService.compareClaimNotification).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
