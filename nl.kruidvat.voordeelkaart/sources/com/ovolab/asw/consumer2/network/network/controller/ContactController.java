package com.ovolab.asw.consumer2.network.network.controller;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.contact.ContactReasonsResponse;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.ContactService;
import gk0.y;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import ve0.c0;
import z30.l;

/* JADX INFO: compiled from: ContactController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JB\u0010\u000f\u001a$\u0012\u0006\b\u0001\u0012\u00020\f\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\f0\r0\u000bj\b\u0012\u0004\u0012\u00020\f`\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J`\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\r0\u000b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b2\f\b\u0002\u0010\u0017\u001a\u00060\bj\u0002`\u0016H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/ContactController;", "", "Lcom/ovolab/asw/consumer2/network/services/ContactService;", "service", "Landroid/content/Context;", "context", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/ContactService;Landroid/content/Context;)V", "", "lang", "type", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/contact/ContactReasonsResponse;", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "getContactReasons", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "secretKey", "consignmentId", "topic", "body", "to", "Lcom/ovolab/asw/consumer2/network/network/controller/UserId;", "userId", "Ll30/j0;", "contactSeller", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/ContactService;", "Landroid/content/Context;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ContactController {
    private final Context context;
    private final ContactService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ContactController$contactSeller$2, reason: invalid class name */
    /* JADX INFO: compiled from: ContactController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ContactController$contactSeller$2", f = "ContactController.kt", l = {R.styleable.AppCompatTheme_checkboxStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $body;
        final /* synthetic */ String $consignmentId;
        final /* synthetic */ String $secretKey;
        final /* synthetic */ String $to;
        final /* synthetic */ String $topic;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, String str3, String str4, String str5, String str6, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$consignmentId = str;
            this.$userId = str2;
            this.$secretKey = str3;
            this.$topic = str4;
            this.$body = str5;
            this.$to = str6;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ContactController.this.new AnonymousClass2(this.$consignmentId, this.$userId, this.$secretKey, this.$topic, this.$body, this.$to, continuation);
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
            String str = this.$topic;
            String str2 = this.$body;
            String str3 = this.$to;
            Map mapC = r0.c();
            if (str != null) {
            }
            if (str2 != null) {
            }
            if (str3 != null) {
                mapC.put("to", c0.Companion.n(c0.INSTANCE, str3, null, 1, null));
            }
            Map<String, c0> mapB = r0.b(mapC);
            ContactService contactService = ContactController.this.service;
            String str4 = this.$consignmentId;
            String str5 = this.$userId;
            String str6 = this.$secretKey;
            this.label = 1;
            Object objContactSeller = contactService.contactSeller(str4, str5, str6, mapB, this);
            return objContactSeller == objF ? objF : objContactSeller;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ContactController$getContactReasons$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ContactController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ContactController$getContactReasons$2", f = "ContactController.kt", l = {26}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/contact/ContactReasonsResponse;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16422 extends m implements l<Continuation<? super y<ContactReasonsResponse>>, Object> {
        final /* synthetic */ String $lang;
        final /* synthetic */ String $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16422(String str, String str2, Continuation<? super C16422> continuation) {
            super(1, continuation);
            this.$type = str;
            this.$lang = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ContactController.this.new C16422(this.$type, this.$lang, continuation);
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
            ContactService contactService = ContactController.this.service;
            String str = this.$type;
            String str2 = this.$lang;
            this.label = 1;
            Object contactReasons = contactService.getContactReasons(str, str2, this);
            return contactReasons == objF ? objF : contactReasons;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ContactReasonsResponse>> continuation) {
            return ((C16422) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public ContactController(ContactService service, Context context) {
        s.i(service, "service");
        s.i(context, "context");
        this.service = service;
        this.context = context;
    }

    public static /* synthetic */ Object contactSeller$default(ContactController contactController, String str, String str2, String str3, String str4, String str5, String str6, Continuation continuation, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            str5 = "SHOP";
        }
        String str7 = str5;
        if ((i11 & 32) != 0) {
            str6 = "current";
        }
        return contactController.contactSeller(str, str2, str3, str4, str7, str6, continuation);
    }

    public final Object contactSeller(String str, String str2, String str3, String str4, String str5, String str6, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str2, str6, str, str3, str4, str5, null), continuation);
    }

    public final Object getContactReasons(String str, String str2, Continuation<? super ResponseApi<? extends ContactReasonsResponse, ? extends y<? extends ContactReasonsResponse>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16422(str2, str, null), continuation);
    }
}
