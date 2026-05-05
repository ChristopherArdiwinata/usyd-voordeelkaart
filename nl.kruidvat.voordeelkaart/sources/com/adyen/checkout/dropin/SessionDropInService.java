package com.adyen.checkout.dropin;

import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.OrderResponse;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.dropin.a;
import com.adyen.checkout.dropin.b;
import com.adyen.checkout.dropin.c;
import com.adyen.checkout.dropin.d;
import com.adyen.checkout.dropin.e;
import com.adyen.checkout.dropin.f;
import com.adyen.checkout.sessions.core.SessionModel;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import df.o;
import eg.ErrorDialog;
import eg.l;
import f70.k;
import f70.o0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import sf.b;
import uk.b;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: SessionDropInService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0005J5\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\b2\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u00020\b2\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001c¢\u0006\u0004\b$\u0010\u001fJ\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010\u0005J\u001d\u0010(\u001a\u00020\b2\u0006\u0010\f\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\b2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010/R$\u0010\u0017\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u00168\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u00102\u001a\u0004\b\u0017\u00103¨\u00064"}, d2 = {"Lcom/adyen/checkout/dropin/SessionDropInService;", "Lig/a;", "Lig/c;", "Lcom/adyen/checkout/dropin/e;", "<init>", "()V", "", "sessionData", "Ll30/j0;", i.f21760u, "(Ljava/lang/String;)V", "Lcom/adyen/checkout/components/core/OrderResponse;", "order", "Lcom/adyen/checkout/dropin/b;", "M", "(Lcom/adyen/checkout/components/core/OrderResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K", "Lcom/adyen/checkout/sessions/core/SessionModel;", "sessionModel", "clientKey", "Lcom/adyen/checkout/core/Environment;", "environment", "", "isFlowTakenOver", "Lff/b;", "analyticsManager", "d", "(Lcom/adyen/checkout/sessions/core/SessionModel;Ljava/lang/String;Lcom/adyen/checkout/core/Environment;ZLff/b;)V", "Ldf/o;", "paymentComponentState", "i", "(Ldf/o;)V", "Lcom/adyen/checkout/components/core/ActionComponentData;", "actionComponentData", "j", "(Lcom/adyen/checkout/components/core/ActionComponentData;)V", "m", "g", "Lcom/adyen/checkout/components/core/OrderRequest;", "isDropInCancelledByUser", "h", "(Lcom/adyen/checkout/components/core/OrderRequest;Z)V", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "u", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)V", "Luk/c;", "Luk/c;", "sessionInteractor", "<set-?>", "Z", "()Z", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class SessionDropInService extends ig.a implements ig.c, com.adyen.checkout.dropin.e {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private uk.c sessionInteractor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean isFlowTakenOver;

    /* JADX INFO: compiled from: SessionDropInService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.SessionDropInService$initialize$1", f = "SessionDropInService.kt", l = {R.styleable.AppCompatTheme_listChoiceBackgroundIndicator}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13474a;

        /* JADX INFO: renamed from: com.adyen.checkout.dropin.SessionDropInService$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SessionDropInService.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Ll30/j0;", "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0})
        static final class C0210a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SessionDropInService f13476a;

            C0210a(SessionDropInService sessionDropInService) {
                this.f13476a = sessionDropInService;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, Continuation<? super j0> continuation) {
                this.f13476a.L(str);
                return j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class b implements i70.g<String> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.g f13477a;

            /* JADX INFO: renamed from: com.adyen.checkout.dropin.SessionDropInService$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0211a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ i70.h f13478a;

                /* JADX INFO: renamed from: com.adyen.checkout.dropin.SessionDropInService$a$b$a$a, reason: collision with other inner class name */
                @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.SessionDropInService$initialize$1$invokeSuspend$$inlined$mapNotNull$1$2", f = "SessionDropInService.kt", l = {R.styleable.AppCompatTheme_colorButtonNormal}, m = "emit")
                @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                public static final class C0212a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f13479a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f13480b;

                    public C0212a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f13479a = obj;
                        this.f13480b |= Integer.MIN_VALUE;
                        return C0211a.this.emit(null, this);
                    }
                }

                public C0211a(i70.h hVar) {
                    this.f13478a = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // i70.h
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.adyen.checkout.dropin.SessionDropInService.a.b.C0211a.C0212a
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.adyen.checkout.dropin.SessionDropInService$a$b$a$a r0 = (com.adyen.checkout.dropin.SessionDropInService.a.b.C0211a.C0212a) r0
                        int r1 = r0.f13480b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f13480b = r1
                        goto L18
                    L13:
                        com.adyen.checkout.dropin.SessionDropInService$a$b$a$a r0 = new com.adyen.checkout.dropin.SessionDropInService$a$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f13479a
                        java.lang.Object r1 = q30.b.f()
                        int r2 = r0.f13480b
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        l30.v.b(r6)
                        goto L47
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        l30.v.b(r6)
                        i70.h r6 = r4.f13478a
                        com.adyen.checkout.sessions.core.SessionModel r5 = (com.adyen.checkout.sessions.core.SessionModel) r5
                        java.lang.String r5 = r5.getSessionData()
                        if (r5 == 0) goto L47
                        r0.f13480b = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L47
                        return r1
                    L47:
                        l30.j0 r5 = l30.j0.f45804a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adyen.checkout.dropin.SessionDropInService.a.b.C0211a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(i70.g gVar) {
                this.f13477a = gVar;
            }

            @Override // i70.g
            public Object collect(i70.h<? super String> hVar, Continuation continuation) {
                Object objCollect = this.f13477a.collect(new C0211a(hVar), continuation);
                return objCollect == q30.b.f() ? objCollect : j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return SessionDropInService.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f13474a;
            if (i11 == 0) {
                v.b(obj);
                uk.c cVar = SessionDropInService.this.sessionInteractor;
                if (cVar == null) {
                    s.y("sessionInteractor");
                    cVar = null;
                }
                b bVar = new b(cVar.k());
                C0210a c0210a = new C0210a(SessionDropInService.this);
                this.f13474a = 1;
                if (bVar.collect(c0210a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SessionDropInService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.SessionDropInService$onRemoveStoredPaymentMethod$1", f = "SessionDropInService.kt", l = {232}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f13482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f13483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ StoredPaymentMethod f13484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SessionDropInService f13485d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(StoredPaymentMethod storedPaymentMethod, SessionDropInService sessionDropInService, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f13484c = storedPaymentMethod;
            this.f13485d = sessionDropInService;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f13484c, this.f13485d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            String str;
            com.adyen.checkout.dropin.d aVar;
            Object objF = q30.b.f();
            int i11 = this.f13483b;
            if (i11 == 0) {
                v.b(obj);
                String id2 = this.f13484c.getId();
                if (id2 == null) {
                    id2 = "";
                }
                uk.c cVar = this.f13485d.sessionInteractor;
                if (cVar == null) {
                    s.y("sessionInteractor");
                    cVar = null;
                }
                this.f13482a = id2;
                this.f13483b = 1;
                Object objZ = cVar.z(id2, this);
                if (objZ == objF) {
                    return objF;
                }
                str = id2;
                obj = objZ;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.f13482a;
                v.b(obj);
            }
            b.f fVar = (b.f) obj;
            if (s.e(fVar, b.f.C1148b.f76248a)) {
                aVar = new d.b(str);
            } else {
                if (!(fVar instanceof b.f.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                aVar = new d.a(new ErrorDialog(null, this.f13485d.getString(l.A), 1, null), ((b.f.Error) fVar).getThrowable().getMessage(), false, 4, null);
            }
            this.f13485d.x(aVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SessionDropInService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.SessionDropInService$requestBalanceCall$1", f = "SessionDropInService.kt", l = {148}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13486a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o<?> f13488c;

        /* JADX INFO: compiled from: SessionDropInService.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.l<o<?>, Boolean> {
            a(Object obj) {
                super(1, obj, SessionDropInService.class, "onBalanceCheck", "onBalanceCheck(Lcom/adyen/checkout/components/core/PaymentComponentState;)Z", 0);
            }

            @Override // z30.l
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(o<?> p02) {
                s.i(p02, "p0");
                return Boolean.valueOf(((SessionDropInService) this.receiver).G(p02));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(o<?> oVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f13488c = oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return SessionDropInService.this.new c(this.f13488c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            com.adyen.checkout.dropin.a c0213a;
            Object objF = q30.b.f();
            int i11 = this.f13486a;
            if (i11 == 0) {
                v.b(obj);
                uk.c cVar = SessionDropInService.this.sessionInteractor;
                if (cVar == null) {
                    s.y("sessionInteractor");
                    cVar = null;
                }
                o<?> oVar = this.f13488c;
                a aVar = new a(SessionDropInService.this);
                this.f13486a = 1;
                obj = cVar.h(oVar, aVar, "onBalanceCheck", this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            b.a aVar2 = (b.a) obj;
            if (aVar2 instanceof b.a.Error) {
                c0213a = new a.b(new ErrorDialog(null, SessionDropInService.this.getString(l.f26467x), 1, null), ((b.a.Error) aVar2).getThrowable().getMessage(), false, 4, null);
            } else {
                if (!(aVar2 instanceof b.a.Successful)) {
                    if (!s.e(aVar2, b.a.c.f76230a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    SessionDropInService.this.K();
                    return j0.f45804a;
                }
                c0213a = new a.C0213a(((b.a.Successful) aVar2).getBalanceResult());
            }
            SessionDropInService.this.v(c0213a);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SessionDropInService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.SessionDropInService$requestCancelOrder$1", f = "SessionDropInService.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_GEO_RULE_ENABLED, 216}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13489a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ OrderRequest f13491c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f13492d;

        /* JADX INFO: compiled from: SessionDropInService.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/adyen/checkout/components/core/OrderRequest;", "it", "", "a", "(Lcom/adyen/checkout/components/core/OrderRequest;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
        static final class a extends u implements z30.l<OrderRequest, Boolean> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ SessionDropInService f13493b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f13494c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(SessionDropInService sessionDropInService, boolean z11) {
                super(1);
                this.f13493b = sessionDropInService;
                this.f13494c = z11;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(OrderRequest it) {
                s.i(it, "it");
                return Boolean.valueOf(this.f13493b.H(it, this.f13494c));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(OrderRequest orderRequest, boolean z11, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f13491c = orderRequest;
            this.f13492d = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return SessionDropInService.this.new d(this.f13491c, this.f13492d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0084, code lost:
        
            if (r12 == r0) goto L27;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r11.f13489a
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                l30.v.b(r12)
                goto L87
            L14:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1c:
                l30.v.b(r12)
                goto L47
            L20:
                l30.v.b(r12)
                com.adyen.checkout.dropin.SessionDropInService r12 = com.adyen.checkout.dropin.SessionDropInService.this
                uk.c r12 = com.adyen.checkout.dropin.SessionDropInService.B(r12)
                if (r12 != 0) goto L31
                java.lang.String r12 = "sessionInteractor"
                kotlin.jvm.internal.s.y(r12)
                r12 = r4
            L31:
                com.adyen.checkout.components.core.OrderRequest r1 = r11.f13491c
                com.adyen.checkout.dropin.SessionDropInService$d$a r5 = new com.adyen.checkout.dropin.SessionDropInService$d$a
                com.adyen.checkout.dropin.SessionDropInService r6 = com.adyen.checkout.dropin.SessionDropInService.this
                boolean r7 = r11.f13492d
                r5.<init>(r6, r7)
                r11.f13489a = r3
                java.lang.String r6 = "onOrderCancel"
                java.lang.Object r12 = r12.g(r1, r5, r6, r11)
                if (r12 != r0) goto L47
                goto L86
            L47:
                uk.b$b r12 = (uk.b.AbstractC1140b) r12
                boolean r1 = r12 instanceof uk.b.AbstractC1140b.Error
                if (r1 == 0) goto L6d
                com.adyen.checkout.dropin.b$b r5 = new com.adyen.checkout.dropin.b$b
                eg.h r6 = new eg.h
                com.adyen.checkout.dropin.SessionDropInService r0 = com.adyen.checkout.dropin.SessionDropInService.this
                int r1 = eg.l.A
                java.lang.String r0 = r0.getString(r1)
                r6.<init>(r4, r0, r3, r4)
                uk.b$b$a r12 = (uk.b.AbstractC1140b.Error) r12
                java.lang.Throwable r12 = r12.getThrowable()
                java.lang.String r7 = r12.getMessage()
                r9 = 4
                r10 = 0
                r8 = 0
                r5.<init>(r6, r7, r8, r9, r10)
                goto L8a
            L6d:
                uk.b$b$b r1 = uk.b.AbstractC1140b.C1141b.f76232a
                boolean r1 = kotlin.jvm.internal.s.e(r12, r1)
                if (r1 == 0) goto L92
                boolean r12 = r11.f13492d
                if (r12 != 0) goto L7c
                l30.j0 r12 = l30.j0.f45804a
                return r12
            L7c:
                com.adyen.checkout.dropin.SessionDropInService r12 = com.adyen.checkout.dropin.SessionDropInService.this
                r11.f13489a = r2
                java.lang.Object r12 = com.adyen.checkout.dropin.SessionDropInService.N(r12, r4, r11, r3, r4)
                if (r12 != r0) goto L87
            L86:
                return r0
            L87:
                r5 = r12
                com.adyen.checkout.dropin.b r5 = (com.adyen.checkout.dropin.b) r5
            L8a:
                com.adyen.checkout.dropin.SessionDropInService r12 = com.adyen.checkout.dropin.SessionDropInService.this
                r12.y(r5)
                l30.j0 r12 = l30.j0.f45804a
                return r12
            L92:
                uk.b$b$c r0 = uk.b.AbstractC1140b.c.f76233a
                boolean r12 = kotlin.jvm.internal.s.e(r12, r0)
                if (r12 == 0) goto La2
                com.adyen.checkout.dropin.SessionDropInService r12 = com.adyen.checkout.dropin.SessionDropInService.this
                com.adyen.checkout.dropin.SessionDropInService.C(r12)
                l30.j0 r12 = l30.j0.f45804a
                return r12
            La2:
                kotlin.NoWhenBranchMatchedException r12 = new kotlin.NoWhenBranchMatchedException
                r12.<init>()
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adyen.checkout.dropin.SessionDropInService.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: SessionDropInService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.SessionDropInService$requestDetailsCall$1", f = "SessionDropInService.kt", l = {R.styleable.AppCompatTheme_windowFixedHeightMajor}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13495a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ActionComponentData f13497c;

        /* JADX INFO: compiled from: SessionDropInService.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.l<ActionComponentData, Boolean> {
            a(Object obj) {
                super(1, obj, SessionDropInService.class, "onAdditionalDetails", "onAdditionalDetails(Lcom/adyen/checkout/components/core/ActionComponentData;)Z", 0);
            }

            @Override // z30.l
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(ActionComponentData p02) {
                s.i(p02, "p0");
                return Boolean.valueOf(((SessionDropInService) this.receiver).F(p02));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(ActionComponentData actionComponentData, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f13497c = actionComponentData;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return SessionDropInService.this.new e(this.f13497c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            eg.c aVar;
            Object objF = q30.b.f();
            int i11 = this.f13495a;
            if (i11 == 0) {
                v.b(obj);
                uk.c cVar = SessionDropInService.this.sessionInteractor;
                if (cVar == null) {
                    s.y("sessionInteractor");
                    cVar = null;
                }
                ActionComponentData actionComponentData = this.f13497c;
                a aVar2 = new a(SessionDropInService.this);
                this.f13495a = 1;
                obj = cVar.w(actionComponentData, aVar2, "onAdditionalDetails", this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            b.d dVar = (b.d) obj;
            if (dVar instanceof b.d.Action) {
                aVar = new b.a(((b.d.Action) dVar).getAction());
            } else if (dVar instanceof b.d.Error) {
                aVar = new b.C0214b(new ErrorDialog(null, SessionDropInService.this.getString(l.f26467x), 1, null), ((b.d.Error) dVar).getThrowable().getMessage(), true);
            } else {
                if (!(dVar instanceof b.d.Finished)) {
                    if (!s.e(dVar, b.d.C1145d.f76240a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    SessionDropInService.this.K();
                    return j0.f45804a;
                }
                aVar = new f.a(((b.d.Finished) dVar).getResult());
            }
            SessionDropInService.this.o(aVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SessionDropInService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.SessionDropInService$requestOrdersCall$1", f = "SessionDropInService.kt", l = {174}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class f extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13498a;

        /* JADX INFO: compiled from: SessionDropInService.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.a<Boolean> {
            a(Object obj) {
                super(0, obj, SessionDropInService.class, "onOrderRequest", "onOrderRequest()Z", 0);
            }

            @Override // z30.a
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(((SessionDropInService) this.receiver).I());
            }
        }

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return SessionDropInService.this.new f(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            com.adyen.checkout.dropin.c bVar;
            Object objF = q30.b.f();
            int i11 = this.f13498a;
            if (i11 == 0) {
                v.b(obj);
                uk.c cVar = SessionDropInService.this.sessionInteractor;
                if (cVar == null) {
                    s.y("sessionInteractor");
                    cVar = null;
                }
                a aVar = new a(SessionDropInService.this);
                this.f13498a = 1;
                obj = cVar.j(aVar, "onOrderRequest", this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            b.c cVar2 = (b.c) obj;
            if (cVar2 instanceof b.c.Error) {
                bVar = new c.a(new ErrorDialog(null, SessionDropInService.this.getString(l.f26467x), 1, null), ((b.c.Error) cVar2).getThrowable().getMessage(), true);
            } else {
                if (!(cVar2 instanceof b.c.Successful)) {
                    if (!s.e(cVar2, b.c.C1143c.f76236a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    SessionDropInService.this.K();
                    return j0.f45804a;
                }
                bVar = new c.b(((b.c.Successful) cVar2).getOrder());
            }
            SessionDropInService.this.w(bVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SessionDropInService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.SessionDropInService$requestPaymentsCall$1", f = "SessionDropInService.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingStart, 101}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class g extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13500a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o<?> f13502c;

        /* JADX INFO: compiled from: SessionDropInService.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.l<o<?>, Boolean> {
            a(Object obj) {
                super(1, obj, SessionDropInService.class, "onSubmit", "onSubmit(Lcom/adyen/checkout/components/core/PaymentComponentState;)Z", 0);
            }

            @Override // z30.l
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(o<?> p02) {
                s.i(p02, "p0");
                return Boolean.valueOf(((SessionDropInService) this.receiver).J(p02));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(o<?> oVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f13502c = oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return SessionDropInService.this.new g(this.f13502c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x009e, code lost:
        
            if (r12 == r0) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 219
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adyen.checkout.dropin.SessionDropInService.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: SessionDropInService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.SessionDropInService", f = "SessionDropInService.kt", l = {251}, m = "updatePaymentMethods")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f13503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13504b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f13506d;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f13504b = obj;
            this.f13506d |= Integer.MIN_VALUE;
            return SessionDropInService.this.M(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K() {
        if (this.isFlowTakenOver) {
            return;
        }
        this.isFlowTakenOver = true;
        sf.a aVar = sf.a.INFO;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "Flow was taken over, sending update to drop-in", null);
        }
        o(new f.SessionTakenOverUpdated(true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L(String sessionData) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "Sending session data changed result - " + sessionData, null);
        }
        o(new f.SessionDataChanged(sessionData));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(com.adyen.checkout.components.core.OrderResponse r6, kotlin.coroutines.Continuation<? super com.adyen.checkout.dropin.b> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.adyen.checkout.dropin.SessionDropInService.h
            if (r0 == 0) goto L13
            r0 = r7
            com.adyen.checkout.dropin.SessionDropInService$h r0 = (com.adyen.checkout.dropin.SessionDropInService.h) r0
            int r1 = r0.f13506d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13506d = r1
            goto L18
        L13:
            com.adyen.checkout.dropin.SessionDropInService$h r0 = new com.adyen.checkout.dropin.SessionDropInService$h
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f13504b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f13506d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r6 = r0.f13503a
            com.adyen.checkout.dropin.SessionDropInService r6 = (com.adyen.checkout.dropin.SessionDropInService) r6
            l30.v.b(r7)
            goto L4f
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            l30.v.b(r7)
            uk.c r7 = r5.sessionInteractor
            if (r7 != 0) goto L43
            java.lang.String r7 = "sessionInteractor"
            kotlin.jvm.internal.s.y(r7)
            r7 = r3
        L43:
            r0.f13503a = r5
            r0.f13506d = r4
            java.lang.Object r7 = r7.A(r6, r0)
            if (r7 != r1) goto L4e
            return r1
        L4e:
            r6 = r5
        L4f:
            uk.b$g r7 = (uk.b.g) r7
            boolean r0 = r7 instanceof uk.b.g.Successful
            if (r0 == 0) goto L65
            com.adyen.checkout.dropin.b$e r6 = new com.adyen.checkout.dropin.b$e
            uk.b$g$b r7 = (uk.b.g.Successful) r7
            com.adyen.checkout.components.core.PaymentMethodsApiResponse r0 = r7.getPaymentMethods()
            com.adyen.checkout.components.core.OrderResponse r7 = r7.getOrder()
            r6.<init>(r0, r7)
            return r6
        L65:
            boolean r0 = r7 instanceof uk.b.g.Error
            if (r0 == 0) goto L84
            com.adyen.checkout.dropin.b$b r0 = new com.adyen.checkout.dropin.b$b
            eg.h r1 = new eg.h
            int r2 = eg.l.f26467x
            java.lang.String r6 = r6.getString(r2)
            r1.<init>(r3, r6, r4, r3)
            uk.b$g$a r7 = (uk.b.g.Error) r7
            java.lang.Throwable r6 = r7.getThrowable()
            java.lang.String r6 = r6.getMessage()
            r0.<init>(r1, r6, r4)
            return r0
        L84:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adyen.checkout.dropin.SessionDropInService.M(com.adyen.checkout.components.core.OrderResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object N(SessionDropInService sessionDropInService, OrderResponse orderResponse, Continuation continuation, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updatePaymentMethods");
        }
        if ((i11 & 1) != 0) {
            orderResponse = null;
        }
        return sessionDropInService.M(orderResponse, continuation);
    }

    public boolean F(ActionComponentData actionComponentData) {
        return e.a.a(this, actionComponentData);
    }

    public boolean G(o<?> oVar) {
        return e.a.b(this, oVar);
    }

    public boolean H(OrderRequest orderRequest, boolean z11) {
        return e.a.c(this, orderRequest, z11);
    }

    public boolean I() {
        return e.a.d(this);
    }

    public boolean J(o<?> oVar) {
        return e.a.e(this, oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ig.c
    public final void d(SessionModel sessionModel, String clientKey, Environment environment, boolean isFlowTakenOver, ff.b analyticsManager) {
        s.i(sessionModel, "sessionModel");
        s.i(clientKey, "clientKey");
        s.i(environment, "environment");
        s.i(analyticsManager, "analyticsManager");
        this.sessionInteractor = new uk.c(new vk.a(new vk.b(tf.d.f73714a.b(environment), null, 2, 0 == true ? 1 : 0), clientKey), sessionModel, isFlowTakenOver, analyticsManager);
        this.isFlowTakenOver = isFlowTakenOver;
        k.d(this, null, null, new a(null), 3, null);
    }

    @Override // ig.b
    public final void g() {
        k.d(this, null, null, new f(null), 3, null);
    }

    @Override // ig.b
    public final void h(OrderRequest order, boolean isDropInCancelledByUser) {
        s.i(order, "order");
        k.d(this, null, null, new d(order, !isDropInCancelledByUser, null), 3, null);
    }

    @Override // ig.b
    public final void i(o<?> paymentComponentState) {
        s.i(paymentComponentState, "paymentComponentState");
        k.d(this, null, null, new g(paymentComponentState, null), 3, null);
    }

    @Override // ig.b
    public final void j(ActionComponentData actionComponentData) {
        s.i(actionComponentData, "actionComponentData");
        k.d(this, null, null, new e(actionComponentData, null), 3, null);
    }

    @Override // ig.b
    public final void m(o<?> paymentComponentState) {
        s.i(paymentComponentState, "paymentComponentState");
        k.d(this, null, null, new c(paymentComponentState, null), 3, null);
    }

    @Override // ig.a
    public void u(StoredPaymentMethod storedPaymentMethod) {
        s.i(storedPaymentMethod, "storedPaymentMethod");
        k.d(this, null, null, new b(storedPaymentMethod, this, null), 3, null);
    }
}
