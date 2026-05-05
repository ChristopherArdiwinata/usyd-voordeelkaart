package vk;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.u;

/* JADX INFO: compiled from: SessionRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0086@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010H\u0086@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015J,\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ0\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\f2\u0006\u0010\t\u001a\u00020\b2\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0086@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ$\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\f2\u0006\u0010\t\u001a\u00020\bH\u0086@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b!\u0010\"J,\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b$\u0010\u000fJ,\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u0004H\u0086@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010*\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006+"}, d2 = {"Lvk/a;", "", "Lvk/b;", "sessionService", "", "clientKey", "<init>", "(Lvk/b;Ljava/lang/String;)V", "Lcom/adyen/checkout/sessions/core/SessionModel;", "sessionModel", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "Ll30/u;", "Lcom/adyen/checkout/sessions/core/SessionSetupResponse;", "e", "(Lcom/adyen/checkout/sessions/core/SessionModel;Lcom/adyen/checkout/components/core/OrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/components/core/PaymentComponentData;", "Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "paymentComponentData", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionPaymentsResponse;", "g", "(Lcom/adyen/checkout/sessions/core/SessionModel;Lcom/adyen/checkout/components/core/PaymentComponentData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/components/core/ActionComponentData;", "actionComponentData", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionDetailsResponse;", "f", "(Lcom/adyen/checkout/sessions/core/SessionModel;Lcom/adyen/checkout/components/core/ActionComponentData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ldf/o;", "paymentComponentState", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionBalanceResponse;", "b", "(Lcom/adyen/checkout/sessions/core/SessionModel;Ldf/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionOrderResponse;", "c", "(Lcom/adyen/checkout/sessions/core/SessionModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionCancelOrderResponse;", "a", "storedPaymentMethodId", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionDisableTokenResponse;", "d", "(Lcom/adyen/checkout/sessions/core/SessionModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lvk/b;", "Ljava/lang/String;", "sessions-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final vk.b sessionService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String clientKey;

    /* JADX INFO: renamed from: vk.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SessionRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.data.api.SessionRepository", f = "SessionRepository.kt", l = {110}, m = "cancelOrder-0E7RQCE")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C1201a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f81188a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f81190c;

        C1201a(Continuation<? super C1201a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f81188a = obj;
            this.f81190c |= Integer.MIN_VALUE;
            Object objA = a.this.a(null, null, this);
            return objA == q30.b.f() ? objA : u.a(objA);
        }
    }

    /* JADX INFO: compiled from: SessionRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.data.api.SessionRepository", f = "SessionRepository.kt", l = {R.styleable.AppCompatTheme_popupMenuStyle}, m = "checkBalance-0E7RQCE")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f81191a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f81193c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f81191a = obj;
            this.f81193c |= Integer.MIN_VALUE;
            Object objB = a.this.b(null, null, this);
            return objB == q30.b.f() ? objB : u.a(objB);
        }
    }

    /* JADX INFO: compiled from: SessionRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.data.api.SessionRepository", f = "SessionRepository.kt", l = {R.styleable.AppCompatTheme_selectableItemBackgroundBorderless}, m = "createOrder-gIAlu-s")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f81194a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f81196c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f81194a = obj;
            this.f81196c |= Integer.MIN_VALUE;
            Object objC = a.this.c(null, this);
            return objC == q30.b.f() ? objC : u.a(objC);
        }
    }

    /* JADX INFO: compiled from: SessionRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.data.api.SessionRepository", f = "SessionRepository.kt", l = {R.styleable.AppCompatTheme_windowFixedWidthMajor}, m = "disableToken-0E7RQCE")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f81197a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f81199c;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f81197a = obj;
            this.f81199c |= Integer.MIN_VALUE;
            Object objD = a.this.d(null, null, this);
            return objD == q30.b.f() ? objD : u.a(objD);
        }
    }

    /* JADX INFO: compiled from: SessionRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.data.api.SessionRepository", f = "SessionRepository.kt", l = {45}, m = "setupSession-0E7RQCE")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f81200a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f81202c;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f81200a = obj;
            this.f81202c |= Integer.MIN_VALUE;
            Object objE = a.this.e(null, null, this);
            return objE == q30.b.f() ? objE : u.a(objE);
        }
    }

    /* JADX INFO: compiled from: SessionRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.data.api.SessionRepository", f = "SessionRepository.kt", l = {R.styleable.AppCompatTheme_listChoiceBackgroundIndicator}, m = "submitDetails-0E7RQCE")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f81203a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f81205c;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f81203a = obj;
            this.f81205c |= Integer.MIN_VALUE;
            Object objF = a.this.f(null, null, this);
            return objF == q30.b.f() ? objF : u.a(objF);
        }
    }

    /* JADX INFO: compiled from: SessionRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.data.api.SessionRepository", f = "SessionRepository.kt", l = {R.styleable.AppCompatTheme_colorPrimary}, m = "submitPayment-0E7RQCE")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f81206a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f81208c;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f81206a = obj;
            this.f81208c |= Integer.MIN_VALUE;
            Object objG = a.this.g(null, null, this);
            return objG == q30.b.f() ? objG : u.a(objG);
        }
    }

    public a(vk.b sessionService, String clientKey) {
        s.i(sessionService, "sessionService");
        s.i(clientKey, "clientKey");
        this.sessionService = sessionService;
        this.clientKey = clientKey;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(com.adyen.checkout.sessions.core.SessionModel r5, com.adyen.checkout.components.core.OrderRequest r6, kotlin.coroutines.Continuation<? super l30.u<com.adyen.checkout.sessions.core.internal.data.model.SessionCancelOrderResponse>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof vk.a.C1201a
            if (r0 == 0) goto L13
            r0 = r7
            vk.a$a r0 = (vk.a.C1201a) r0
            int r1 = r0.f81190c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f81190c = r1
            goto L18
        L13:
            vk.a$a r0 = new vk.a$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f81188a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f81190c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            l30.v.b(r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            goto L58
        L29:
            r5 = move-exception
            goto L5f
        L2b:
            r5 = move-exception
            goto L6a
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            l30.v.b(r7)
            l30.u$a r7 = l30.u.INSTANCE     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            com.adyen.checkout.sessions.core.internal.data.model.SessionCancelOrderRequest r7 = new com.adyen.checkout.sessions.core.internal.data.model.SessionCancelOrderRequest     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r2 = r5.getSessionData()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r2 != 0) goto L44
            java.lang.String r2 = ""
        L44:
            r7.<init>(r2, r6)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            vk.b r6 = r4.sessionService     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r5 = r5.getId()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r2 = r4.clientKey     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            r0.f81190c = r3     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r7 = r6.b(r7, r5, r2, r0)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r7 != r1) goto L58
            return r1
        L58:
            com.adyen.checkout.sessions.core.internal.data.model.SessionCancelOrderResponse r7 = (com.adyen.checkout.sessions.core.internal.data.model.SessionCancelOrderResponse) r7     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r5 = l30.u.b(r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            return r5
        L5f:
            l30.u$a r6 = l30.u.INSTANCE
            java.lang.Object r5 = l30.v.a(r5)
            java.lang.Object r5 = l30.u.b(r5)
            return r5
        L6a:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vk.a.a(com.adyen.checkout.sessions.core.SessionModel, com.adyen.checkout.components.core.OrderRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(com.adyen.checkout.sessions.core.SessionModel r6, df.o<?> r7, kotlin.coroutines.Continuation<? super l30.u<com.adyen.checkout.sessions.core.internal.data.model.SessionBalanceResponse>> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof vk.a.b
            if (r0 == 0) goto L13
            r0 = r8
            vk.a$b r0 = (vk.a.b) r0
            int r1 = r0.f81193c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f81193c = r1
            goto L18
        L13:
            vk.a$b r0 = new vk.a$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f81191a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f81193c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            l30.v.b(r8)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            goto L68
        L29:
            r6 = move-exception
            goto L6f
        L2b:
            r6 = move-exception
            goto L7a
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            l30.v.b(r8)
            l30.u$a r8 = l30.u.INSTANCE     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            com.adyen.checkout.sessions.core.internal.data.model.SessionBalanceRequest r8 = new com.adyen.checkout.sessions.core.internal.data.model.SessionBalanceRequest     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r2 = r6.getSessionData()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r2 != 0) goto L44
            java.lang.String r2 = ""
        L44:
            com.adyen.checkout.components.core.PaymentComponentData r4 = r7.getData()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails r4 = r4.getPaymentMethod()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            com.adyen.checkout.components.core.PaymentComponentData r7 = r7.getData()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            com.adyen.checkout.components.core.Amount r7 = r7.getAmount()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            r8.<init>(r2, r4, r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            vk.b r7 = r5.sessionService     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r6 = r6.getId()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r2 = r5.clientKey     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            r0.f81193c = r3     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r8 = r7.c(r8, r6, r2, r0)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r8 != r1) goto L68
            return r1
        L68:
            com.adyen.checkout.sessions.core.internal.data.model.SessionBalanceResponse r8 = (com.adyen.checkout.sessions.core.internal.data.model.SessionBalanceResponse) r8     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r6 = l30.u.b(r8)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            return r6
        L6f:
            l30.u$a r7 = l30.u.INSTANCE
            java.lang.Object r6 = l30.v.a(r6)
            java.lang.Object r6 = l30.u.b(r6)
            return r6
        L7a:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vk.a.b(com.adyen.checkout.sessions.core.SessionModel, df.o, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(com.adyen.checkout.sessions.core.SessionModel r6, kotlin.coroutines.Continuation<? super l30.u<com.adyen.checkout.sessions.core.internal.data.model.SessionOrderResponse>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof vk.a.c
            if (r0 == 0) goto L13
            r0 = r7
            vk.a$c r0 = (vk.a.c) r0
            int r1 = r0.f81196c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f81196c = r1
            goto L18
        L13:
            vk.a$c r0 = new vk.a$c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f81194a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f81196c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            l30.v.b(r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            goto L58
        L29:
            r6 = move-exception
            goto L5f
        L2b:
            r6 = move-exception
            goto L6a
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            l30.v.b(r7)
            l30.u$a r7 = l30.u.INSTANCE     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            com.adyen.checkout.sessions.core.internal.data.model.SessionOrderRequest r7 = new com.adyen.checkout.sessions.core.internal.data.model.SessionOrderRequest     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r2 = r6.getSessionData()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r2 != 0) goto L44
            java.lang.String r2 = ""
        L44:
            r7.<init>(r2)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            vk.b r2 = r5.sessionService     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r6 = r6.getId()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r4 = r5.clientKey     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            r0.f81196c = r3     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r7 = r2.d(r7, r6, r4, r0)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r7 != r1) goto L58
            return r1
        L58:
            com.adyen.checkout.sessions.core.internal.data.model.SessionOrderResponse r7 = (com.adyen.checkout.sessions.core.internal.data.model.SessionOrderResponse) r7     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r6 = l30.u.b(r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            return r6
        L5f:
            l30.u$a r7 = l30.u.INSTANCE
            java.lang.Object r6 = l30.v.a(r6)
            java.lang.Object r6 = l30.u.b(r6)
            return r6
        L6a:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vk.a.c(com.adyen.checkout.sessions.core.SessionModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(com.adyen.checkout.sessions.core.SessionModel r5, java.lang.String r6, kotlin.coroutines.Continuation<? super l30.u<com.adyen.checkout.sessions.core.internal.data.model.SessionDisableTokenResponse>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof vk.a.d
            if (r0 == 0) goto L13
            r0 = r7
            vk.a$d r0 = (vk.a.d) r0
            int r1 = r0.f81199c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f81199c = r1
            goto L18
        L13:
            vk.a$d r0 = new vk.a$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f81197a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f81199c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            l30.v.b(r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            goto L58
        L29:
            r5 = move-exception
            goto L5f
        L2b:
            r5 = move-exception
            goto L6a
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            l30.v.b(r7)
            l30.u$a r7 = l30.u.INSTANCE     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            com.adyen.checkout.sessions.core.internal.data.model.SessionDisableTokenRequest r7 = new com.adyen.checkout.sessions.core.internal.data.model.SessionDisableTokenRequest     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r2 = r5.getSessionData()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r2 != 0) goto L44
            java.lang.String r2 = ""
        L44:
            r7.<init>(r2, r6)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            vk.b r6 = r4.sessionService     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r5 = r5.getId()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r2 = r4.clientKey     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            r0.f81199c = r3     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r7 = r6.e(r7, r5, r2, r0)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r7 != r1) goto L58
            return r1
        L58:
            com.adyen.checkout.sessions.core.internal.data.model.SessionDisableTokenResponse r7 = (com.adyen.checkout.sessions.core.internal.data.model.SessionDisableTokenResponse) r7     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r5 = l30.u.b(r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            return r5
        L5f:
            l30.u$a r6 = l30.u.INSTANCE
            java.lang.Object r5 = l30.v.a(r5)
            java.lang.Object r5 = l30.u.b(r5)
            return r5
        L6a:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vk.a.d(com.adyen.checkout.sessions.core.SessionModel, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(com.adyen.checkout.sessions.core.SessionModel r5, com.adyen.checkout.components.core.OrderRequest r6, kotlin.coroutines.Continuation<? super l30.u<com.adyen.checkout.sessions.core.SessionSetupResponse>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof vk.a.e
            if (r0 == 0) goto L13
            r0 = r7
            vk.a$e r0 = (vk.a.e) r0
            int r1 = r0.f81202c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f81202c = r1
            goto L18
        L13:
            vk.a$e r0 = new vk.a$e
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f81200a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f81202c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            l30.v.b(r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            goto L58
        L29:
            r5 = move-exception
            goto L5f
        L2b:
            r5 = move-exception
            goto L6a
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            l30.v.b(r7)
            l30.u$a r7 = l30.u.INSTANCE     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            com.adyen.checkout.sessions.core.internal.data.model.SessionSetupRequest r7 = new com.adyen.checkout.sessions.core.internal.data.model.SessionSetupRequest     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r2 = r5.getSessionData()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r2 != 0) goto L44
            java.lang.String r2 = ""
        L44:
            r7.<init>(r2, r6)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            vk.b r6 = r4.sessionService     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r5 = r5.getId()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r2 = r4.clientKey     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            r0.f81202c = r3     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r7 = r6.f(r7, r5, r2, r0)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r7 != r1) goto L58
            return r1
        L58:
            com.adyen.checkout.sessions.core.SessionSetupResponse r7 = (com.adyen.checkout.sessions.core.SessionSetupResponse) r7     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r5 = l30.u.b(r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            return r5
        L5f:
            l30.u$a r6 = l30.u.INSTANCE
            java.lang.Object r5 = l30.v.a(r5)
            java.lang.Object r5 = l30.u.b(r5)
            return r5
        L6a:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vk.a.e(com.adyen.checkout.sessions.core.SessionModel, com.adyen.checkout.components.core.OrderRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(com.adyen.checkout.sessions.core.SessionModel r6, com.adyen.checkout.components.core.ActionComponentData r7, kotlin.coroutines.Continuation<? super l30.u<com.adyen.checkout.sessions.core.internal.data.model.SessionDetailsResponse>> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof vk.a.f
            if (r0 == 0) goto L13
            r0 = r8
            vk.a$f r0 = (vk.a.f) r0
            int r1 = r0.f81205c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f81205c = r1
            goto L18
        L13:
            vk.a$f r0 = new vk.a$f
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f81203a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f81205c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            l30.v.b(r8)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            goto L60
        L29:
            r6 = move-exception
            goto L67
        L2b:
            r6 = move-exception
            goto L72
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            l30.v.b(r8)
            l30.u$a r8 = l30.u.INSTANCE     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            com.adyen.checkout.sessions.core.internal.data.model.SessionDetailsRequest r8 = new com.adyen.checkout.sessions.core.internal.data.model.SessionDetailsRequest     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r2 = r6.getSessionData()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r2 != 0) goto L44
            java.lang.String r2 = ""
        L44:
            java.lang.String r4 = r7.getPaymentData()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            org.json.JSONObject r7 = r7.getDetails()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            r8.<init>(r2, r4, r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            vk.b r7 = r5.sessionService     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r6 = r6.getId()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r2 = r5.clientKey     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            r0.f81205c = r3     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r8 = r7.g(r8, r6, r2, r0)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r8 != r1) goto L60
            return r1
        L60:
            com.adyen.checkout.sessions.core.internal.data.model.SessionDetailsResponse r8 = (com.adyen.checkout.sessions.core.internal.data.model.SessionDetailsResponse) r8     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r6 = l30.u.b(r8)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            return r6
        L67:
            l30.u$a r7 = l30.u.INSTANCE
            java.lang.Object r6 = l30.v.a(r6)
            java.lang.Object r6 = l30.u.b(r6)
            return r6
        L72:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vk.a.f(com.adyen.checkout.sessions.core.SessionModel, com.adyen.checkout.components.core.ActionComponentData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(com.adyen.checkout.sessions.core.SessionModel r5, com.adyen.checkout.components.core.PaymentComponentData<? extends com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails> r6, kotlin.coroutines.Continuation<? super l30.u<com.adyen.checkout.sessions.core.internal.data.model.SessionPaymentsResponse>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof vk.a.g
            if (r0 == 0) goto L13
            r0 = r7
            vk.a$g r0 = (vk.a.g) r0
            int r1 = r0.f81208c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f81208c = r1
            goto L18
        L13:
            vk.a$g r0 = new vk.a$g
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f81206a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f81208c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            l30.v.b(r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            goto L58
        L29:
            r5 = move-exception
            goto L5f
        L2b:
            r5 = move-exception
            goto L6a
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            l30.v.b(r7)
            l30.u$a r7 = l30.u.INSTANCE     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            com.adyen.checkout.sessions.core.internal.data.model.SessionPaymentsRequest r7 = new com.adyen.checkout.sessions.core.internal.data.model.SessionPaymentsRequest     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r2 = r5.getSessionData()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r2 != 0) goto L44
            java.lang.String r2 = ""
        L44:
            r7.<init>(r2, r6)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            vk.b r6 = r4.sessionService     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r5 = r5.getId()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r2 = r4.clientKey     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            r0.f81208c = r3     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r7 = r6.h(r7, r5, r2, r0)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r7 != r1) goto L58
            return r1
        L58:
            com.adyen.checkout.sessions.core.internal.data.model.SessionPaymentsResponse r7 = (com.adyen.checkout.sessions.core.internal.data.model.SessionPaymentsResponse) r7     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r5 = l30.u.b(r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            return r5
        L5f:
            l30.u$a r6 = l30.u.INSTANCE
            java.lang.Object r5 = l30.v.a(r5)
            java.lang.Object r5 = l30.u.b(r5)
            return r5
        L6a:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vk.a.g(com.adyen.checkout.sessions.core.SessionModel, com.adyen.checkout.components.core.PaymentComponentData, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
