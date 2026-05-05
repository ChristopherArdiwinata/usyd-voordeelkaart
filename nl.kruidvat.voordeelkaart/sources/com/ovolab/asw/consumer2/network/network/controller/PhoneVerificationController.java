package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.phoneVerification.VerificationRequest;
import com.ovolab.asw.consumer2.network.model.phoneVerification.VerificationResponse;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.PhoneVerificationService;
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

/* JADX INFO: compiled from: PhoneVerificationController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000b0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\f\u0010\rJB\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000b0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/PhoneVerificationController;", "", "Lcom/ovolab/asw/consumer2/network/services/PhoneVerificationService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/PhoneVerificationService;)V", "", "phoneNumber", "countryCode", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/phoneVerification/VerificationResponse;", "Lgk0/y;", "phoneVerification", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pin", "verificationResponse", "phoneValidation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/phoneVerification/VerificationResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/PhoneVerificationService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class PhoneVerificationController {
    private final PhoneVerificationService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PhoneVerificationController$phoneValidation$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneVerificationController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PhoneVerificationController$phoneValidation$2", f = "PhoneVerificationController.kt", l = {33}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/phoneVerification/VerificationResponse;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<VerificationResponse>>, Object> {
        final /* synthetic */ String $countryCode;
        final /* synthetic */ String $phoneNumber;
        final /* synthetic */ String $pin;
        final /* synthetic */ VerificationResponse $verificationResponse;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, String str3, VerificationResponse verificationResponse, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$phoneNumber = str;
            this.$countryCode = str2;
            this.$pin = str3;
            this.$verificationResponse = verificationResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PhoneVerificationController.this.new AnonymousClass2(this.$phoneNumber, this.$countryCode, this.$pin, this.$verificationResponse, continuation);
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
            PhoneVerificationService phoneVerificationService = PhoneVerificationController.this.service;
            VerificationRequest verificationRequest = new VerificationRequest();
            String str = this.$phoneNumber;
            String str2 = this.$countryCode;
            String str3 = this.$pin;
            VerificationResponse verificationResponse = this.$verificationResponse;
            VerificationRequest.CheckRequest checkRequest = new VerificationRequest.CheckRequest();
            checkRequest.setCode(str3);
            VerificationResponse.Result result = verificationResponse.getResult();
            checkRequest.setReference(result != null ? result.getReference() : null);
            verificationRequest.setCheckRequest(checkRequest);
            verificationRequest.setPhoneNumber(str);
            verificationRequest.setCountryCode(str2);
            this.label = 1;
            Object objPhoneValidation = phoneVerificationService.phoneValidation(verificationRequest, this);
            return objPhoneValidation == objF ? objF : objPhoneValidation;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<VerificationResponse>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PhoneVerificationController$phoneVerification$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhoneVerificationController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PhoneVerificationController$phoneVerification$2", f = "PhoneVerificationController.kt", l = {18}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/phoneVerification/VerificationResponse;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16992 extends m implements l<Continuation<? super y<VerificationResponse>>, Object> {
        final /* synthetic */ String $countryCode;
        final /* synthetic */ String $phoneNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16992(String str, String str2, Continuation<? super C16992> continuation) {
            super(1, continuation);
            this.$phoneNumber = str;
            this.$countryCode = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PhoneVerificationController.this.new C16992(this.$phoneNumber, this.$countryCode, continuation);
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
            PhoneVerificationService phoneVerificationService = PhoneVerificationController.this.service;
            VerificationRequest verificationRequest = new VerificationRequest();
            String str = this.$phoneNumber;
            String str2 = this.$countryCode;
            verificationRequest.setCheckRequest(null);
            verificationRequest.setPhoneNumber(str);
            verificationRequest.setCountryCode(str2);
            this.label = 1;
            Object objPhoneVerification = phoneVerificationService.phoneVerification(verificationRequest, this);
            return objPhoneVerification == objF ? objF : objPhoneVerification;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<VerificationResponse>> continuation) {
            return ((C16992) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public PhoneVerificationController(PhoneVerificationService service) {
        s.i(service, "service");
        this.service = service;
    }

    public final Object phoneValidation(String str, String str2, String str3, VerificationResponse verificationResponse, Continuation<? super ResponseApi<VerificationResponse, y<VerificationResponse>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, str2, str3, verificationResponse, null), continuation);
    }

    public final Object phoneVerification(String str, String str2, Continuation<? super ResponseApi<VerificationResponse, y<VerificationResponse>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16992(str, str2, null), continuation);
    }
}
