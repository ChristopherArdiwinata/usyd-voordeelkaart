package uk;

import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.OrderResponse;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.sessions.core.SessionModel;
import com.adyen.checkout.sessions.core.internal.data.model.SessionDetailsResponse;
import com.adyen.checkout.sessions.core.internal.data.model.SessionPaymentsResponse;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import i70.b0;
import i70.r0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import tk.SessionPaymentResult;
import uk.b;

/* JADX INFO: compiled from: SessionInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\u000f\u001a\u00020\u000e2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u0006*\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u0006*\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u0006*\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u001c\u0010\u001e\u001a\u00020\u001d2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0082@¢\u0006\u0004\b\u001e\u0010\u0010J\u0010\u0010 \u001a\u00020\u001fH\u0082@¢\u0006\u0004\b \u0010!J\u0018\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0082@¢\u0006\u0004\b%\u0010&Jl\u00101\u001a\u00028\u0000\"\b\b\u0000\u0010(*\u00020'2\u001c\u0010+\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060*\u0012\u0006\u0012\u0004\u0018\u00010\u00010)2\u001c\u0010,\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000*\u0012\u0006\u0012\u0004\u0018\u00010\u00010)2\u0006\u0010.\u001a\u00020-2\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/H\u0082@¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u0002042\u0006\u00103\u001a\u00020-H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u0002082\u0006\u00107\u001a\u00020\u0011H\u0002¢\u0006\u0004\b9\u0010:J\u0013\u0010<\u001a\u00020;*\u00020\u0011H\u0002¢\u0006\u0004\b<\u0010=J\u0013\u0010?\u001a\u00020;*\u00020>H\u0002¢\u0006\u0004\b?\u0010@JB\u0010B\u001a\u00020\u000e\"\f\b\u0000\u0010(*\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\r\u001a\u00028\u00002\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060)2\u0006\u0010A\u001a\u00020-H\u0086@¢\u0006\u0004\bB\u0010CJ4\u0010D\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00060)2\u0006\u0010A\u001a\u00020-H\u0086@¢\u0006\u0004\bD\u0010EJ<\u0010F\u001a\u00020\u001d2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0016\u0010+\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f\u0012\u0004\u0012\u00020\u00060)2\u0006\u0010A\u001a\u00020-H\u0086@¢\u0006\u0004\bF\u0010CJ&\u0010G\u001a\u00020\u001f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060/2\u0006\u0010A\u001a\u00020-H\u0086@¢\u0006\u0004\bG\u0010HJ4\u0010I\u001a\u00020$2\u0006\u0010#\u001a\u00020\"2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00060)2\u0006\u0010A\u001a\u00020-H\u0086@¢\u0006\u0004\bI\u0010JJ\u001c\u0010L\u001a\u00020K2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0015H\u0086@¢\u0006\u0004\bL\u0010MJ\u0018\u0010P\u001a\u00020O2\u0006\u0010N\u001a\u00020-H\u0086@¢\u0006\u0004\bP\u0010QR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR*\u0010\u0007\u001a\u00020\u00062\u0006\u0010V\u001a\u00020\u00068\u0000@BX\u0081\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u0012\u0004\b[\u0010\\\u001a\u0004\bY\u0010ZR\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00040]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u001d\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00040a8\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bg\u0010h¨\u0006i"}, d2 = {"Luk/c;", "", "Lvk/a;", "sessionRepository", "Lcom/adyen/checkout/sessions/core/SessionModel;", "sessionModel", "", "isFlowTakenOver", "Lff/b;", "analyticsManager", "<init>", "(Lvk/a;Lcom/adyen/checkout/sessions/core/SessionModel;ZLff/b;)V", "Ldf/o;", "paymentComponentState", "Luk/b$e;", "t", "(Ldf/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionPaymentsResponse;", "o", "(Lcom/adyen/checkout/sessions/core/internal/data/model/SessionPaymentsResponse;)Z", "n", "Lcom/adyen/checkout/components/core/OrderResponse;", "m", "(Lcom/adyen/checkout/components/core/OrderResponse;)Z", "Lcom/adyen/checkout/components/core/ActionComponentData;", "actionComponentData", "Luk/b$d;", "s", "(Lcom/adyen/checkout/components/core/ActionComponentData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luk/b$a;", "q", "Luk/b$c;", "r", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "Luk/b$b;", "p", "(Lcom/adyen/checkout/components/core/OrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luk/b;", "T", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "merchantCall", "internalCall", "", "merchantMethodName", "Lkotlin/Function0;", "takenOverFactory", "i", "(Lz30/l;Lz30/l;Ljava/lang/String;Lz30/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sessionData", "Ll30/j0;", "B", "(Ljava/lang/String;)V", "response", "Luk/b$e$d;", "x", "(Lcom/adyen/checkout/sessions/core/internal/data/model/SessionPaymentsResponse;)Luk/b$e$d;", "Ltk/d;", "v", "(Lcom/adyen/checkout/sessions/core/internal/data/model/SessionPaymentsResponse;)Ltk/d;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionDetailsResponse;", "u", "(Lcom/adyen/checkout/sessions/core/internal/data/model/SessionDetailsResponse;)Ltk/d;", "merchantCallName", "y", "(Ldf/o;Lz30/l;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w", "(Lcom/adyen/checkout/components/core/ActionComponentData;Lz30/l;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "j", "(Lz30/a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lcom/adyen/checkout/components/core/OrderRequest;Lz30/l;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luk/b$g;", "A", "(Lcom/adyen/checkout/components/core/OrderResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storedPaymentMethodId", "Luk/b$f;", "z", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lvk/a;", "b", "Lff/b;", "<set-?>", "c", "Z", "isFlowTakenOver$sessions_core_release", "()Z", "isFlowTakenOver$sessions_core_release$annotations", "()V", "Li70/b0;", "d", "Li70/b0;", "_sessionFlow", "Li70/g;", "e", "Li70/g;", "k", "()Li70/g;", "sessionFlow", "l", "()Lcom/adyen/checkout/sessions/core/SessionModel;", "sessions-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final vk.a sessionRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isFlowTakenOver;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final b0<SessionModel> _sessionFlow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.g<SessionModel> sessionFlow;

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor$cancelOrder$2", f = "SessionInteractor.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f76257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<OrderRequest, Boolean> f76258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ OrderRequest f76259c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z30.l<? super OrderRequest, Boolean> lVar, OrderRequest orderRequest, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f76258b = lVar;
            this.f76259c = orderRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new a(this.f76258b, this.f76259c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f76257a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            return this.f76258b.invoke(this.f76259c);
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((a) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor$cancelOrder$3", f = "SessionInteractor.kt", l = {199}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Luk/b$b;", "<anonymous>", "()Luk/b$b;"}, k = 3, mv = {1, 9, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super b.AbstractC1140b>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f76260a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ OrderRequest f76262c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(OrderRequest orderRequest, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f76262c = orderRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return c.this.new b(this.f76262c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f76260a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return obj;
            }
            l30.v.b(obj);
            c cVar = c.this;
            OrderRequest orderRequest = this.f76262c;
            this.f76260a = 1;
            Object objP = cVar.p(orderRequest, this);
            return objP == objF ? objF : objP;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super b.AbstractC1140b> continuation) {
            return ((b) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: uk.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SessionInteractor.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Luk/b$b;", "a", "()Luk/b$b;"}, k = 3, mv = {1, 9, 0})
    static final class C1150c extends kotlin.jvm.internal.u implements z30.a<b.AbstractC1140b> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C1150c f76263b = new C1150c();

        C1150c() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b.AbstractC1140b invoke() {
            return b.AbstractC1140b.c.f76233a;
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor$checkBalance$2", f = "SessionInteractor.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f76264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<df.o<?>, Boolean> f76265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ df.o<?> f76266c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(z30.l<? super df.o<?>, Boolean> lVar, df.o<?> oVar, Continuation<? super d> continuation) {
            super(1, continuation);
            this.f76265b = lVar;
            this.f76266c = oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new d(this.f76265b, this.f76266c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f76264a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            return this.f76265b.invoke(this.f76266c);
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((d) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor$checkBalance$3", f = "SessionInteractor.kt", l = {140}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Luk/b$a;", "<anonymous>", "()Luk/b$a;"}, k = 3, mv = {1, 9, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super b.a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f76267a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ df.o<?> f76269c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(df.o<?> oVar, Continuation<? super e> continuation) {
            super(1, continuation);
            this.f76269c = oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return c.this.new e(this.f76269c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f76267a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return obj;
            }
            l30.v.b(obj);
            c cVar = c.this;
            df.o<?> oVar = this.f76269c;
            this.f76267a = 1;
            Object objQ = cVar.q(oVar, this);
            return objQ == objF ? objF : objQ;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super b.a> continuation) {
            return ((e) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Luk/b$a;", "a", "()Luk/b$a;"}, k = 3, mv = {1, 9, 0})
    static final class f extends kotlin.jvm.internal.u implements z30.a<b.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f76270b = new f();

        f() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b.a invoke() {
            return b.a.c.f76230a;
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor", f = "SessionInteractor.kt", l = {271, 279}, m = "checkIfCallWasHandled")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g<T extends uk.b> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f76271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f76272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f76273c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f76274d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f76275e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f76277g;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f76275e = obj;
            this.f76277g |= Integer.MIN_VALUE;
            return c.this.i(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor$createOrder$2", f = "SessionInteractor.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f76278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<Boolean> f76279b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(z30.a<Boolean> aVar, Continuation<? super h> continuation) {
            super(1, continuation);
            this.f76279b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new h(this.f76279b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f76278a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            return this.f76279b.invoke();
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((h) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor$createOrder$3", f = "SessionInteractor.kt", l = {166}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Luk/b$c;", "<anonymous>", "()Luk/b$c;"}, k = 3, mv = {1, 9, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super b.c>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f76280a;

        i(Continuation<? super i> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return c.this.new i(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f76280a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return obj;
            }
            l30.v.b(obj);
            c cVar = c.this;
            this.f76280a = 1;
            Object objR = cVar.r(this);
            return objR == objF ? objF : objR;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super b.c> continuation) {
            return ((i) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Luk/b$c;", "a", "()Luk/b$c;"}, k = 3, mv = {1, 9, 0})
    static final class j extends kotlin.jvm.internal.u implements z30.a<b.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final j f76282b = new j();

        j() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b.c invoke() {
            return b.c.C1143c.f76236a;
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor", f = "SessionInteractor.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY}, m = "makeCancelOrderCallInternal")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class k extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f76283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f76284b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f76286d;

        k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f76284b = obj;
            this.f76286d |= Integer.MIN_VALUE;
            return c.this.p(null, this);
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor", f = "SessionInteractor.kt", l = {148}, m = "makeCheckBalanceCallInternal")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class l extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f76287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f76288b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f76290d;

        l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f76288b = obj;
            this.f76290d |= Integer.MIN_VALUE;
            return c.this.q(null, this);
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor", f = "SessionInteractor.kt", l = {173}, m = "makeCreateOrderInternal")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class m extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f76291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f76292b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f76294d;

        m(Continuation<? super m> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f76292b = obj;
            this.f76294d |= Integer.MIN_VALUE;
            return c.this.r(this);
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor", f = "SessionInteractor.kt", l = {R.styleable.AppCompatTheme_windowActionBar}, m = "makeDetailsCallInternal")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class n extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f76295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f76296b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f76298d;

        n(Continuation<? super n> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f76296b = obj;
            this.f76298d |= Integer.MIN_VALUE;
            return c.this.s(null, this);
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor", f = "SessionInteractor.kt", l = {R.styleable.AppCompatTheme_dropdownListPreferredItemHeight}, m = "makePaymentsCallInternal")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class o extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f76299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f76300b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f76301c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f76303e;

        o(Continuation<? super o> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f76301c = obj;
            this.f76303e |= Integer.MIN_VALUE;
            return c.this.t(null, this);
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor$onDetailsCallRequested$2", f = "SessionInteractor.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class p extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f76304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<ActionComponentData, Boolean> f76305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ActionComponentData f76306c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        p(z30.l<? super ActionComponentData, Boolean> lVar, ActionComponentData actionComponentData, Continuation<? super p> continuation) {
            super(1, continuation);
            this.f76305b = lVar;
            this.f76306c = actionComponentData;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new p(this.f76305b, this.f76306c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f76304a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            return this.f76305b.invoke(this.f76306c);
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((p) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor$onDetailsCallRequested$3", f = "SessionInteractor.kt", l = {110}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Luk/b$d;", "<anonymous>", "()Luk/b$d;"}, k = 3, mv = {1, 9, 0})
    static final class q extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super b.d>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f76307a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ActionComponentData f76309c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(ActionComponentData actionComponentData, Continuation<? super q> continuation) {
            super(1, continuation);
            this.f76309c = actionComponentData;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return c.this.new q(this.f76309c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f76307a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return obj;
            }
            l30.v.b(obj);
            c cVar = c.this;
            ActionComponentData actionComponentData = this.f76309c;
            this.f76307a = 1;
            Object objS = cVar.s(actionComponentData, this);
            return objS == objF ? objF : objS;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super b.d> continuation) {
            return ((q) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Luk/b$d;", "a", "()Luk/b$d;"}, k = 3, mv = {1, 9, 0})
    static final class r extends kotlin.jvm.internal.u implements z30.a<b.d> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final r f76310b = new r();

        r() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b.d invoke() {
            return b.d.C1145d.f76240a;
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor$onPaymentsCallRequested$2", f = "SessionInteractor.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldf/o;", "T", "", "<anonymous>", "()Z"}, k = 3, mv = {1, 9, 0})
    static final class s extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f76311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<T, Boolean> f76312b;

        /* JADX INFO: Incorrect field signature: TT; */
        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ df.o f76313c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Incorrect types in method signature: (Lz30/l<-TT;Ljava/lang/Boolean;>;TT;Lkotlin/coroutines/Continuation<-Luk/c$s;>;)V */
        s(z30.l lVar, df.o oVar, Continuation continuation) {
            super(1, continuation);
            this.f76312b = lVar;
            this.f76313c = oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new s(this.f76312b, this.f76313c, continuation);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f76311a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            return this.f76312b.invoke((T) this.f76313c);
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((s) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor$onPaymentsCallRequested$3", f = "SessionInteractor.kt", l = {R.styleable.AppCompatTheme_colorPrimaryDark}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldf/o;", "T", "Luk/b$e;", "<anonymous>", "()Luk/b$e;"}, k = 3, mv = {1, 9, 0})
    static final class t extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super b.e>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f76314a;

        /* JADX INFO: Incorrect field signature: TT; */
        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ df.o f76316c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Incorrect types in method signature: (Luk/c;TT;Lkotlin/coroutines/Continuation<-Luk/c$t;>;)V */
        t(df.o oVar, Continuation continuation) {
            super(1, continuation);
            this.f76316c = oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return c.this.new t(this.f76316c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f76314a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return obj;
            }
            l30.v.b(obj);
            c cVar = c.this;
            df.o oVar = this.f76316c;
            this.f76314a = 1;
            Object objT = cVar.t(oVar, this);
            return objT == objF ? objF : objT;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super b.e> continuation) {
            return ((t) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldf/o;", "T", "Luk/b$e;", "a", "()Luk/b$e;"}, k = 3, mv = {1, 9, 0})
    static final class u extends kotlin.jvm.internal.u implements z30.a<b.e> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final u f76317b = new u();

        u() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b.e invoke() {
            return b.e.f.f76246a;
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor", f = "SessionInteractor.kt", l = {252}, m = "removeStoredPaymentMethod")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class v extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f76318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f76319b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f76321d;

        v(Continuation<? super v> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f76319b = obj;
            this.f76321d |= Integer.MIN_VALUE;
            return c.this.z(null, this);
        }
    }

    /* JADX INFO: compiled from: SessionInteractor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.SessionInteractor", f = "SessionInteractor.kt", l = {229}, m = "updatePaymentMethods")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class w extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f76322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f76323b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f76324c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f76326e;

        w(Continuation<? super w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f76324c = obj;
            this.f76326e |= Integer.MIN_VALUE;
            return c.this.A(null, this);
        }
    }

    public c(vk.a sessionRepository, SessionModel sessionModel, boolean z11, ff.b bVar) {
        kotlin.jvm.internal.s.i(sessionRepository, "sessionRepository");
        kotlin.jvm.internal.s.i(sessionModel, "sessionModel");
        this.sessionRepository = sessionRepository;
        this.analyticsManager = bVar;
        this.isFlowTakenOver = z11;
        b0<SessionModel> b0VarA = r0.a(sessionModel);
        this._sessionFlow = b0VarA;
        this.sessionFlow = b0VarA;
    }

    private final void B(String sessionData) {
        SessionModel value;
        b0<SessionModel> b0Var = this._sessionFlow;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, SessionModel.copy$default(value, null, sessionData, 1, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T extends uk.b> java.lang.Object i(z30.l<? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r6, z30.l<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r7, java.lang.String r8, z30.a<? extends T> r9, kotlin.coroutines.Continuation<? super T> r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof uk.c.g
            if (r0 == 0) goto L13
            r0 = r10
            uk.c$g r0 = (uk.c.g) r0
            int r1 = r0.f76277g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76277g = r1
            goto L18
        L13:
            uk.c$g r0 = new uk.c$g
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f76275e
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f76277g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4b
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            l30.v.b(r10)
            return r10
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.f76274d
            r9 = r6
            z30.a r9 = (z30.a) r9
            java.lang.Object r6 = r0.f76273c
            r8 = r6
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r6 = r0.f76272b
            r7 = r6
            z30.l r7 = (z30.l) r7
            java.lang.Object r6 = r0.f76271a
            uk.c r6 = (uk.c) r6
            l30.v.b(r10)
            goto L60
        L4b:
            l30.v.b(r10)
            r0.f76271a = r5
            r0.f76272b = r7
            r0.f76273c = r8
            r0.f76274d = r9
            r0.f76277g = r4
            java.lang.Object r10 = r6.invoke(r0)
            if (r10 != r1) goto L5f
            goto L7d
        L5f:
            r6 = r5
        L60:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 != 0) goto L9b
            boolean r6 = r6.isFlowTakenOver
            r9 = 0
            if (r6 != 0) goto L7f
            r0.f76271a = r9
            r0.f76272b = r9
            r0.f76273c = r9
            r0.f76274d = r9
            r0.f76277g = r3
            java.lang.Object r6 = r7.invoke(r0)
            if (r6 != r1) goto L7e
        L7d:
            return r1
        L7e:
            return r6
        L7f:
            com.adyen.checkout.core.exception.MethodNotImplementedException r6 = new com.adyen.checkout.core.exception.MethodNotImplementedException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r10 = "Sessions flow was already taken over in a previous call, "
            r7.append(r10)
            r7.append(r8)
            java.lang.String r8 = " should be implemented"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7, r9, r3, r9)
            throw r6
        L9b:
            boolean r7 = r6.isFlowTakenOver
            if (r7 != 0) goto La1
            r6.isFlowTakenOver = r4
        La1:
            java.lang.Object r6 = r9.invoke()
            uk.b r6 = (uk.b) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.c.i(z30.l, z30.l, java.lang.String, z30.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final SessionModel l() {
        return this._sessionFlow.getValue();
    }

    private final boolean m(OrderResponse orderResponse) {
        Amount remainingAmount;
        return ((orderResponse == null || (remainingAmount = orderResponse.getRemainingAmount()) == null) ? 0L : remainingAmount.getValue()) > 0;
    }

    private final boolean n(SessionPaymentsResponse sessionPaymentsResponse) {
        return x60.r.H(sessionPaymentsResponse.getResultCode(), "refused", true);
    }

    private final boolean o(SessionPaymentsResponse sessionPaymentsResponse) {
        return n(sessionPaymentsResponse) && m(sessionPaymentsResponse.getOrder());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(com.adyen.checkout.components.core.OrderRequest r5, kotlin.coroutines.Continuation<? super uk.b.AbstractC1140b> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof uk.c.k
            if (r0 == 0) goto L13
            r0 = r6
            uk.c$k r0 = (uk.c.k) r0
            int r1 = r0.f76286d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76286d = r1
            goto L18
        L13:
            uk.c$k r0 = new uk.c$k
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f76284b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f76286d
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r5 = r0.f76283a
            uk.c r5 = (uk.c) r5
            l30.v.b(r6)
            l30.u r6 = (l30.u) r6
            java.lang.Object r6 = r6.getValue()
            goto L50
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            l30.v.b(r6)
            vk.a r6 = r4.sessionRepository
            com.adyen.checkout.sessions.core.SessionModel r2 = r4.l()
            r0.f76283a = r4
            r0.f76286d = r3
            java.lang.Object r6 = r6.a(r2, r5, r0)
            if (r6 != r1) goto L4f
            return r1
        L4f:
            r5 = r4
        L50:
            java.lang.Throwable r0 = l30.u.e(r6)
            if (r0 != 0) goto L62
            com.adyen.checkout.sessions.core.internal.data.model.SessionCancelOrderResponse r6 = (com.adyen.checkout.sessions.core.internal.data.model.SessionCancelOrderResponse) r6
            java.lang.String r6 = r6.getSessionData()
            r5.B(r6)
            uk.b$b$b r5 = uk.b.AbstractC1140b.C1141b.f76232a
            return r5
        L62:
            uk.b$b$a r5 = new uk.b$b$a
            r5.<init>(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.c.p(com.adyen.checkout.components.core.OrderRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(df.o<?> r5, kotlin.coroutines.Continuation<? super uk.b.a> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof uk.c.l
            if (r0 == 0) goto L13
            r0 = r6
            uk.c$l r0 = (uk.c.l) r0
            int r1 = r0.f76290d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76290d = r1
            goto L18
        L13:
            uk.c$l r0 = new uk.c$l
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f76288b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f76290d
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r5 = r0.f76287a
            uk.c r5 = (uk.c) r5
            l30.v.b(r6)
            l30.u r6 = (l30.u) r6
            java.lang.Object r6 = r6.getValue()
            goto L50
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            l30.v.b(r6)
            vk.a r6 = r4.sessionRepository
            com.adyen.checkout.sessions.core.SessionModel r2 = r4.l()
            r0.f76287a = r4
            r0.f76290d = r3
            java.lang.Object r6 = r6.b(r2, r5, r0)
            if (r6 != r1) goto L4f
            return r1
        L4f:
            r5 = r4
        L50:
            java.lang.Throwable r0 = l30.u.e(r6)
            if (r0 != 0) goto L72
            com.adyen.checkout.sessions.core.internal.data.model.SessionBalanceResponse r6 = (com.adyen.checkout.sessions.core.internal.data.model.SessionBalanceResponse) r6
            java.lang.String r0 = r6.getSessionData()
            r5.B(r0)
            com.adyen.checkout.components.core.BalanceResult r5 = new com.adyen.checkout.components.core.BalanceResult
            com.adyen.checkout.components.core.Amount r0 = r6.getBalance()
            com.adyen.checkout.components.core.Amount r6 = r6.getTransactionLimit()
            r5.<init>(r0, r6)
            uk.b$a$b r6 = new uk.b$a$b
            r6.<init>(r5)
            return r6
        L72:
            uk.b$a$a r5 = new uk.b$a$a
            r5.<init>(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.c.q(df.o, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(kotlin.coroutines.Continuation<? super uk.b.c> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof uk.c.m
            if (r0 == 0) goto L13
            r0 = r5
            uk.c$m r0 = (uk.c.m) r0
            int r1 = r0.f76294d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76294d = r1
            goto L18
        L13:
            uk.c$m r0 = new uk.c$m
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f76292b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f76294d
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r0 = r0.f76291a
            uk.c r0 = (uk.c) r0
            l30.v.b(r5)
            l30.u r5 = (l30.u) r5
            java.lang.Object r5 = r5.getValue()
            goto L50
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L3b:
            l30.v.b(r5)
            vk.a r5 = r4.sessionRepository
            com.adyen.checkout.sessions.core.SessionModel r2 = r4.l()
            r0.f76291a = r4
            r0.f76294d = r3
            java.lang.Object r5 = r5.c(r2, r0)
            if (r5 != r1) goto L4f
            return r1
        L4f:
            r0 = r4
        L50:
            java.lang.Throwable r1 = l30.u.e(r5)
            if (r1 != 0) goto L73
            com.adyen.checkout.sessions.core.internal.data.model.SessionOrderResponse r5 = (com.adyen.checkout.sessions.core.internal.data.model.SessionOrderResponse) r5
            java.lang.String r1 = r5.getSessionData()
            r0.B(r1)
            com.adyen.checkout.components.core.OrderResponse r0 = new com.adyen.checkout.components.core.OrderResponse
            java.lang.String r1 = r5.getPspReference()
            java.lang.String r5 = r5.getOrderData()
            r2 = 0
            r0.<init>(r1, r5, r2, r2)
            uk.b$c$b r5 = new uk.b$c$b
            r5.<init>(r0)
            return r5
        L73:
            uk.b$c$a r5 = new uk.b$c$a
            r5.<init>(r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.c.r(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(com.adyen.checkout.components.core.ActionComponentData r5, kotlin.coroutines.Continuation<? super uk.b.d> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof uk.c.n
            if (r0 == 0) goto L13
            r0 = r6
            uk.c$n r0 = (uk.c.n) r0
            int r1 = r0.f76298d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76298d = r1
            goto L18
        L13:
            uk.c$n r0 = new uk.c$n
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f76296b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f76298d
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r5 = r0.f76295a
            uk.c r5 = (uk.c) r5
            l30.v.b(r6)
            l30.u r6 = (l30.u) r6
            java.lang.Object r6 = r6.getValue()
            goto L50
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            l30.v.b(r6)
            vk.a r6 = r4.sessionRepository
            com.adyen.checkout.sessions.core.SessionModel r2 = r4.l()
            r0.f76295a = r4
            r0.f76298d = r3
            java.lang.Object r6 = r6.f(r2, r5, r0)
            if (r6 != r1) goto L4f
            return r1
        L4f:
            r5 = r4
        L50:
            java.lang.Throwable r0 = l30.u.e(r6)
            if (r0 != 0) goto L75
            com.adyen.checkout.sessions.core.internal.data.model.SessionDetailsResponse r6 = (com.adyen.checkout.sessions.core.internal.data.model.SessionDetailsResponse) r6
            java.lang.String r0 = r6.getSessionData()
            r5.B(r0)
            com.adyen.checkout.components.core.action.Action r0 = r6.getAction()
            if (r0 != 0) goto L6f
            uk.b$d$c r0 = new uk.b$d$c
            tk.d r5 = r5.u(r6)
            r0.<init>(r5)
            return r0
        L6f:
            uk.b$d$a r5 = new uk.b$d$a
            r5.<init>(r0)
            return r5
        L75:
            uk.b$d$b r5 = new uk.b$d$b
            r5.<init>(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.c.s(com.adyen.checkout.components.core.ActionComponentData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(df.o<?> r10, kotlin.coroutines.Continuation<? super uk.b.e> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof uk.c.o
            if (r0 == 0) goto L13
            r0 = r11
            uk.c$o r0 = (uk.c.o) r0
            int r1 = r0.f76303e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76303e = r1
            goto L18
        L13:
            uk.c$o r0 = new uk.c$o
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f76301c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f76303e
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r10 = r0.f76300b
            df.o r10 = (df.o) r10
            java.lang.Object r0 = r0.f76299a
            uk.c r0 = (uk.c) r0
            l30.v.b(r11)
            l30.u r11 = (l30.u) r11
            java.lang.Object r11 = r11.getValue()
            goto L5a
        L37:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3f:
            l30.v.b(r11)
            vk.a r11 = r9.sessionRepository
            com.adyen.checkout.sessions.core.SessionModel r2 = r9.l()
            com.adyen.checkout.components.core.PaymentComponentData r4 = r10.getData()
            r0.f76299a = r9
            r0.f76300b = r10
            r0.f76303e = r3
            java.lang.Object r11 = r11.g(r2, r4, r0)
            if (r11 != r1) goto L59
            return r1
        L59:
            r0 = r9
        L5a:
            java.lang.Throwable r1 = l30.u.e(r11)
            if (r1 != 0) goto L9e
            com.adyen.checkout.sessions.core.internal.data.model.SessionPaymentsResponse r11 = (com.adyen.checkout.sessions.core.internal.data.model.SessionPaymentsResponse) r11
            java.lang.String r10 = r11.getSessionData()
            r0.B(r10)
            com.adyen.checkout.components.core.action.Action r10 = r11.getAction()
            boolean r1 = r0.o(r11)
            if (r1 == 0) goto L7d
            uk.b$e$e r10 = new uk.b$e$e
            tk.d r11 = r0.v(r11)
            r10.<init>(r11)
            return r10
        L7d:
            if (r10 == 0) goto L85
            uk.b$e$a r11 = new uk.b$e$a
            r11.<init>(r10)
            return r11
        L85:
            com.adyen.checkout.components.core.OrderResponse r10 = r11.getOrder()
            boolean r10 = r0.m(r10)
            if (r10 == 0) goto L94
            uk.b$e$d r10 = r0.x(r11)
            return r10
        L94:
            uk.b$e$c r10 = new uk.b$e$c
            tk.d r11 = r0.v(r11)
            r10.<init>(r11)
            return r10
        L9e:
            com.adyen.checkout.components.core.PaymentComponentData r10 = r10.getData()
            com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails r10 = r10.getPaymentMethod()
            if (r10 == 0) goto Lc2
            java.lang.String r3 = r10.getType()
            if (r3 == 0) goto Lc2
            ff.j r2 = ff.j.f30326a
            ff.i r4 = ff.i.API_PAYMENTS
            r7 = 12
            r8 = 0
            r5 = 0
            r6 = 0
            ff.a$a r10 = ff.j.f(r2, r3, r4, r5, r6, r7, r8)
            ff.b r11 = r0.analyticsManager
            if (r11 == 0) goto Lc2
            r11.b(r10)
        Lc2:
            uk.b$e$b r10 = new uk.b$e$b
            r10.<init>(r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.c.t(df.o, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final SessionPaymentResult u(SessionDetailsResponse sessionDetailsResponse) {
        return new SessionPaymentResult(l().getId(), sessionDetailsResponse.getSessionResult(), sessionDetailsResponse.getSessionData(), sessionDetailsResponse.getResultCode(), sessionDetailsResponse.getOrder());
    }

    private final SessionPaymentResult v(SessionPaymentsResponse sessionPaymentsResponse) {
        return new SessionPaymentResult(l().getId(), sessionPaymentsResponse.getSessionResult(), sessionPaymentsResponse.getSessionData(), sessionPaymentsResponse.getResultCode(), sessionPaymentsResponse.getOrder());
    }

    private final b.e.NotFullyPaidOrder x(SessionPaymentsResponse response) {
        if (response.getOrder() != null) {
            return new b.e.NotFullyPaidOrder(v(response));
        }
        throw new CheckoutException("Order cannot be null.", null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object A(com.adyen.checkout.components.core.OrderResponse r7, kotlin.coroutines.Continuation<? super uk.b.g> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof uk.c.w
            if (r0 == 0) goto L13
            r0 = r8
            uk.c$w r0 = (uk.c.w) r0
            int r1 = r0.f76326e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76326e = r1
            goto L18
        L13:
            uk.c$w r0 = new uk.c$w
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f76324c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f76326e
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r7 = r0.f76323b
            com.adyen.checkout.components.core.OrderResponse r7 = (com.adyen.checkout.components.core.OrderResponse) r7
            java.lang.Object r0 = r0.f76322a
            uk.c r0 = (uk.c) r0
            l30.v.b(r8)
            l30.u r8 = (l30.u) r8
            java.lang.Object r8 = r8.getValue()
            goto L68
        L38:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L40:
            l30.v.b(r8)
            if (r7 == 0) goto L53
            com.adyen.checkout.components.core.OrderRequest r8 = new com.adyen.checkout.components.core.OrderRequest
            java.lang.String r2 = r7.getPspReference()
            java.lang.String r5 = r7.getOrderData()
            r8.<init>(r2, r5)
            goto L54
        L53:
            r8 = r4
        L54:
            vk.a r2 = r6.sessionRepository
            com.adyen.checkout.sessions.core.SessionModel r5 = r6.l()
            r0.f76322a = r6
            r0.f76323b = r7
            r0.f76326e = r3
            java.lang.Object r8 = r2.e(r5, r8, r0)
            if (r8 != r1) goto L67
            return r1
        L67:
            r0 = r6
        L68:
            java.lang.Throwable r1 = l30.u.e(r8)
            if (r1 != 0) goto L91
            com.adyen.checkout.sessions.core.SessionSetupResponse r8 = (com.adyen.checkout.sessions.core.SessionSetupResponse) r8
            java.lang.String r1 = r8.getSessionData()
            r0.B(r1)
            com.adyen.checkout.components.core.PaymentMethodsApiResponse r8 = r8.getPaymentMethodsApiResponse()
            if (r8 == 0) goto L83
            uk.b$g$b r0 = new uk.b$g$b
            r0.<init>(r8, r7)
            return r0
        L83:
            uk.b$g$a r7 = new uk.b$g$a
            com.adyen.checkout.core.exception.CheckoutException r8 = new com.adyen.checkout.core.exception.CheckoutException
            java.lang.String r0 = "Payment methods should not be null"
            r1 = 2
            r8.<init>(r0, r4, r1, r4)
            r7.<init>(r8)
            return r7
        L91:
            uk.b$g$a r7 = new uk.b$g$a
            r7.<init>(r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.c.A(com.adyen.checkout.components.core.OrderResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object g(OrderRequest orderRequest, z30.l<? super OrderRequest, Boolean> lVar, String str, Continuation<? super b.AbstractC1140b> continuation) {
        return i(new a(lVar, orderRequest, null), new b(orderRequest, null), str, C1150c.f76263b, continuation);
    }

    public final Object h(df.o<?> oVar, z30.l<? super df.o<?>, Boolean> lVar, String str, Continuation<? super b.a> continuation) {
        return i(new d(lVar, oVar, null), new e(oVar, null), str, f.f76270b, continuation);
    }

    public final Object j(z30.a<Boolean> aVar, String str, Continuation<? super b.c> continuation) {
        return i(new h(aVar, null), new i(null), str, j.f76282b, continuation);
    }

    public final i70.g<SessionModel> k() {
        return this.sessionFlow;
    }

    public final Object w(ActionComponentData actionComponentData, z30.l<? super ActionComponentData, Boolean> lVar, String str, Continuation<? super b.d> continuation) {
        return i(new p(lVar, actionComponentData, null), new q(actionComponentData, null), str, r.f76310b, continuation);
    }

    public final <T extends df.o<?>> Object y(T t11, z30.l<? super T, Boolean> lVar, String str, Continuation<? super b.e> continuation) {
        return i(new s(lVar, t11, null), new t(t11, null), str, u.f76317b, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z(java.lang.String r5, kotlin.coroutines.Continuation<? super uk.b.f> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof uk.c.v
            if (r0 == 0) goto L13
            r0 = r6
            uk.c$v r0 = (uk.c.v) r0
            int r1 = r0.f76321d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76321d = r1
            goto L18
        L13:
            uk.c$v r0 = new uk.c$v
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f76319b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f76321d
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r5 = r0.f76318a
            uk.c r5 = (uk.c) r5
            l30.v.b(r6)
            l30.u r6 = (l30.u) r6
            java.lang.Object r6 = r6.getValue()
            goto L50
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            l30.v.b(r6)
            vk.a r6 = r4.sessionRepository
            com.adyen.checkout.sessions.core.SessionModel r2 = r4.l()
            r0.f76318a = r4
            r0.f76321d = r3
            java.lang.Object r6 = r6.d(r2, r5, r0)
            if (r6 != r1) goto L4f
            return r1
        L4f:
            r5 = r4
        L50:
            java.lang.Throwable r0 = l30.u.e(r6)
            if (r0 != 0) goto L62
            com.adyen.checkout.sessions.core.internal.data.model.SessionDisableTokenResponse r6 = (com.adyen.checkout.sessions.core.internal.data.model.SessionDisableTokenResponse) r6
            java.lang.String r6 = r6.getSessionData()
            r5.B(r6)
            uk.b$f$b r5 = uk.b.f.C1148b.f76248a
            return r5
        L62:
            uk.b$f$a r5 = new uk.b$f$a
            r5.<init>(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.c.z(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
