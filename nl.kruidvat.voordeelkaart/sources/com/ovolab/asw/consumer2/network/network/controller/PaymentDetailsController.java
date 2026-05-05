package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.PaymentsDetailsResponse;
import com.ovolab.asw.consumer2.network.model.order.PaymentsInfosIframe;
import com.ovolab.asw.consumer2.network.model.order.payment.PaymentDetails;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.PaymentDetailsService;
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

/* JADX INFO: compiled from: PaymentDetailsController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JH\u0010\u000e\u001a$\u0012\u0006\b\u0001\u0012\u00020\u000b\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\f0\nj\b\u0012\u0004\u0012\u00020\u000b`\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJD\u0010\u0012\u001a$\u0012\u0006\b\u0001\u0012\u00020\u0011\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00110\f0\nj\b\u0012\u0004\u0012\u00020\u0011`\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J<\u0010\u0015\u001a$\u0012\u0006\b\u0001\u0012\u00020\u0014\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00140\f0\nj\b\u0012\u0004\u0012\u00020\u0014`\r2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016JD\u0010\u0018\u001a$\u0012\u0006\b\u0001\u0012\u00020\u0017\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00170\f0\nj\b\u0012\u0004\u0012\u00020\u0017`\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0018\u0010\u0013JD\u0010\u0019\u001a$\u0012\u0006\b\u0001\u0012\u00020\u0017\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00170\f0\nj\b\u0012\u0004\u0012\u00020\u0017`\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0019\u0010\u0013JL\u0010\u001c\u001a$\u0012\u0006\b\u0001\u0012\u00020\u0017\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00170\f0\nj\b\u0012\u0004\u0012\u00020\u0017`\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0086@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/PaymentDetailsController;", "", "Lcom/ovolab/asw/consumer2/network/services/PaymentDetailsService;", "paymentDetailsService", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/PaymentDetailsService;)V", "", "userId", "", "saved", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentsDetailsResponse;", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "getPaymentDetailsList", "(Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paymentDetailsId", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentsDetailsResponse$Payment;", "getPaymentDetails", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentsInfosIframe;", "getPaymentInfosIframeUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "updatePaymentDetails", "deletePaymentDetails", "Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentDetails;", "paymentDetails", "patchPaymentDetails", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentDetails;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/PaymentDetailsService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class PaymentDetailsController {
    private final PaymentDetailsService paymentDetailsService;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PaymentDetailsController$deletePaymentDetails$2, reason: invalid class name */
    /* JADX INFO: compiled from: PaymentDetailsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PaymentDetailsController$deletePaymentDetails$2", f = "PaymentDetailsController.kt", l = {R.styleable.AppCompatTheme_colorControlHighlight}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $paymentDetailsId;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$paymentDetailsId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PaymentDetailsController.this.new AnonymousClass2(this.$userId, this.$paymentDetailsId, continuation);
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
            PaymentDetailsService paymentDetailsService = PaymentDetailsController.this.paymentDetailsService;
            String str = this.$userId;
            String str2 = this.$paymentDetailsId;
            this.label = 1;
            Object objDeletePaymentDetails = paymentDetailsService.deletePaymentDetails(str, str2, this);
            return objDeletePaymentDetails == objF ? objF : objDeletePaymentDetails;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PaymentDetailsController$getPaymentDetails$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentDetailsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PaymentDetailsController$getPaymentDetails$2", f = "PaymentDetailsController.kt", l = {28}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentsDetailsResponse$Payment;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16942 extends m implements l<Continuation<? super y<PaymentsDetailsResponse.Payment>>, Object> {
        final /* synthetic */ String $paymentDetailsId;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16942(String str, String str2, Continuation<? super C16942> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$paymentDetailsId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PaymentDetailsController.this.new C16942(this.$userId, this.$paymentDetailsId, continuation);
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
            PaymentDetailsService paymentDetailsService = PaymentDetailsController.this.paymentDetailsService;
            String str = this.$userId;
            String str2 = this.$paymentDetailsId;
            this.label = 1;
            Object paymentDetails = paymentDetailsService.getPaymentDetails(str, str2, this);
            return paymentDetails == objF ? objF : paymentDetails;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<PaymentsDetailsResponse.Payment>> continuation) {
            return ((C16942) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PaymentDetailsController$getPaymentDetailsList$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentDetailsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PaymentDetailsController$getPaymentDetailsList$2", f = "PaymentDetailsController.kt", l = {19}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentsDetailsResponse;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16952 extends m implements l<Continuation<? super y<PaymentsDetailsResponse>>, Object> {
        final /* synthetic */ Boolean $saved;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16952(String str, Boolean bool, Continuation<? super C16952> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$saved = bool;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PaymentDetailsController.this.new C16952(this.$userId, this.$saved, continuation);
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
            PaymentDetailsService paymentDetailsService = PaymentDetailsController.this.paymentDetailsService;
            String str = this.$userId;
            Boolean bool = this.$saved;
            this.label = 1;
            Object paymentDetailsList = paymentDetailsService.getPaymentDetailsList(str, bool, this);
            return paymentDetailsList == objF ? objF : paymentDetailsList;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<PaymentsDetailsResponse>> continuation) {
            return ((C16952) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PaymentDetailsController$getPaymentInfosIframeUrl$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentDetailsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PaymentDetailsController$getPaymentInfosIframeUrl$2", f = "PaymentDetailsController.kt", l = {36}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentsInfosIframe;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16962 extends m implements l<Continuation<? super y<PaymentsInfosIframe>>, Object> {
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16962(String str, Continuation<? super C16962> continuation) {
            super(1, continuation);
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PaymentDetailsController.this.new C16962(this.$userId, continuation);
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
            PaymentDetailsService paymentDetailsService = PaymentDetailsController.this.paymentDetailsService;
            String str = this.$userId;
            this.label = 1;
            Object paymentInfosIframeUrl = paymentDetailsService.getPaymentInfosIframeUrl(str, this);
            return paymentInfosIframeUrl == objF ? objF : paymentInfosIframeUrl;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<PaymentsInfosIframe>> continuation) {
            return ((C16962) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PaymentDetailsController$patchPaymentDetails$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentDetailsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PaymentDetailsController$patchPaymentDetails$2", f = "PaymentDetailsController.kt", l = {64}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16972 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ PaymentDetails $paymentDetails;
        final /* synthetic */ String $paymentDetailsId;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16972(String str, String str2, PaymentDetails paymentDetails, Continuation<? super C16972> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$paymentDetailsId = str2;
            this.$paymentDetails = paymentDetails;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PaymentDetailsController.this.new C16972(this.$userId, this.$paymentDetailsId, this.$paymentDetails, continuation);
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
            PaymentDetailsService paymentDetailsService = PaymentDetailsController.this.paymentDetailsService;
            String str = this.$userId;
            String str2 = this.$paymentDetailsId;
            PaymentDetails paymentDetails = this.$paymentDetails;
            this.label = 1;
            Object objPatchPaymentDetails = paymentDetailsService.patchPaymentDetails(str, str2, paymentDetails, this);
            return objPatchPaymentDetails == objF ? objF : objPatchPaymentDetails;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C16972) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PaymentDetailsController$updatePaymentDetails$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentDetailsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PaymentDetailsController$updatePaymentDetails$2", f = "PaymentDetailsController.kt", l = {45}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16982 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $paymentDetailsId;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16982(String str, String str2, Continuation<? super C16982> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$paymentDetailsId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PaymentDetailsController.this.new C16982(this.$userId, this.$paymentDetailsId, continuation);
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
            PaymentDetailsService paymentDetailsService = PaymentDetailsController.this.paymentDetailsService;
            String str = this.$userId;
            String str2 = this.$paymentDetailsId;
            this.label = 1;
            Object objUpdatePaymentDetails = paymentDetailsService.updatePaymentDetails(str, str2, this);
            return objUpdatePaymentDetails == objF ? objF : objUpdatePaymentDetails;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C16982) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public PaymentDetailsController(PaymentDetailsService paymentDetailsService) {
        s.i(paymentDetailsService, "paymentDetailsService");
        this.paymentDetailsService = paymentDetailsService;
    }

    public static /* synthetic */ Object deletePaymentDetails$default(PaymentDetailsController paymentDetailsController, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return paymentDetailsController.deletePaymentDetails(str, str2, continuation);
    }

    public static /* synthetic */ Object getPaymentDetails$default(PaymentDetailsController paymentDetailsController, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return paymentDetailsController.getPaymentDetails(str, str2, continuation);
    }

    public static /* synthetic */ Object getPaymentDetailsList$default(PaymentDetailsController paymentDetailsController, String str, Boolean bool, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 2) != 0) {
            bool = null;
        }
        return paymentDetailsController.getPaymentDetailsList(str, bool, continuation);
    }

    public static /* synthetic */ Object getPaymentInfosIframeUrl$default(PaymentDetailsController paymentDetailsController, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return paymentDetailsController.getPaymentInfosIframeUrl(str, continuation);
    }

    public static /* synthetic */ Object patchPaymentDetails$default(PaymentDetailsController paymentDetailsController, String str, String str2, PaymentDetails paymentDetails, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return paymentDetailsController.patchPaymentDetails(str, str2, paymentDetails, continuation);
    }

    public static /* synthetic */ Object updatePaymentDetails$default(PaymentDetailsController paymentDetailsController, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return paymentDetailsController.updatePaymentDetails(str, str2, continuation);
    }

    public final Object deletePaymentDetails(String str, String str2, Continuation<? super ResponseApi<? extends j0, ? extends y<? extends j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, str2, null), continuation);
    }

    public final Object getPaymentDetails(String str, String str2, Continuation<? super ResponseApi<? extends PaymentsDetailsResponse.Payment, ? extends y<? extends PaymentsDetailsResponse.Payment>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16942(str, str2, null), continuation);
    }

    public final Object getPaymentDetailsList(String str, Boolean bool, Continuation<? super ResponseApi<? extends PaymentsDetailsResponse, ? extends y<? extends PaymentsDetailsResponse>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16952(str, bool, null), continuation);
    }

    public final Object getPaymentInfosIframeUrl(String str, Continuation<? super ResponseApi<? extends PaymentsInfosIframe, ? extends y<? extends PaymentsInfosIframe>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16962(str, null), continuation);
    }

    public final Object patchPaymentDetails(String str, String str2, PaymentDetails paymentDetails, Continuation<? super ResponseApi<? extends j0, ? extends y<? extends j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16972(str, str2, paymentDetails, null), continuation);
    }

    public final Object updatePaymentDetails(String str, String str2, Continuation<? super ResponseApi<? extends j0, ? extends y<? extends j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16982(str, str2, null), continuation);
    }
}
