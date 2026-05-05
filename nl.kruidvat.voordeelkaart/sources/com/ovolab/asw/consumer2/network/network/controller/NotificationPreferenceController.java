package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.notification.BasicNotificationPreferenceList;
import com.ovolab.asw.consumer2.network.model.notification.NotificationPreferenceList;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.NotificationPreferenceService;
import gk0.y;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.l;

/* JADX INFO: compiled from: NotificationPreferenceController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\n0\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ4\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\b2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/NotificationPreferenceController;", "", "Lcom/ovolab/asw/consumer2/network/services/NotificationPreferenceService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/NotificationPreferenceService;)V", "", "userId", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/notification/NotificationPreferenceList;", "Lgk0/y;", "getProductInterests", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/notification/BasicNotificationPreferenceList;", "preferences", "Ll30/j0;", "updateProductInterests", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/notification/BasicNotificationPreferenceList;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/NotificationPreferenceService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class NotificationPreferenceController {
    private final NotificationPreferenceService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.NotificationPreferenceController$getProductInterests$2, reason: invalid class name */
    /* JADX INFO: compiled from: NotificationPreferenceController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.NotificationPreferenceController$getProductInterests$2", f = "NotificationPreferenceController.kt", l = {18}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/notification/NotificationPreferenceList;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<NotificationPreferenceList>>, Object> {
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return NotificationPreferenceController.this.new AnonymousClass2(this.$userId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            NotificationPreferenceService notificationPreferenceService = NotificationPreferenceController.this.service;
            String str = this.$userId;
            this.label = 1;
            Object notificationPreferences = notificationPreferenceService.getNotificationPreferences(str, this);
            return notificationPreferences == objF ? objF : notificationPreferences;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<NotificationPreferenceList>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.NotificationPreferenceController$updateProductInterests$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationPreferenceController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.NotificationPreferenceController$updateProductInterests$2", f = "NotificationPreferenceController.kt", l = {29}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16762 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ BasicNotificationPreferenceList $preferences;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16762(String str, BasicNotificationPreferenceList basicNotificationPreferenceList, Continuation<? super C16762> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$preferences = basicNotificationPreferenceList;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return NotificationPreferenceController.this.new C16762(this.$userId, this.$preferences, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            NotificationPreferenceService notificationPreferenceService = NotificationPreferenceController.this.service;
            String str = this.$userId;
            BasicNotificationPreferenceList basicNotificationPreferenceList = this.$preferences;
            this.label = 1;
            Object objUpdateProductInterests = notificationPreferenceService.updateProductInterests(str, basicNotificationPreferenceList, this);
            return objUpdateProductInterests == objF ? objF : objUpdateProductInterests;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C16762) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public NotificationPreferenceController(NotificationPreferenceService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object getProductInterests$default(NotificationPreferenceController notificationPreferenceController, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return notificationPreferenceController.getProductInterests(str, continuation);
    }

    public static /* synthetic */ Object updateProductInterests$default(NotificationPreferenceController notificationPreferenceController, String str, BasicNotificationPreferenceList basicNotificationPreferenceList, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return notificationPreferenceController.updateProductInterests(str, basicNotificationPreferenceList, continuation);
    }

    public final Object getProductInterests(String str, Continuation<? super ResponseApi<NotificationPreferenceList, y<NotificationPreferenceList>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, null), continuation);
    }

    public final Object updateProductInterests(String str, BasicNotificationPreferenceList basicNotificationPreferenceList, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16762(str, basicNotificationPreferenceList, null), continuation);
    }
}
