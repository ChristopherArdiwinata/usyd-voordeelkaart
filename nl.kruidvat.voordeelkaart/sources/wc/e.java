package wc;

import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.ACHDirectDebitPaymentMethod;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ef.v;
import f70.o0;
import i70.b0;
import i70.g;
import i70.h;
import i70.l0;
import i70.p0;
import i70.r0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.m;
import l30.n;
import mf.d;
import of.AddressInputModel;
import of.FieldState;
import of.t;
import ol.j;
import pl.AddressOutputData;
import sf.b;
import tc.ACHDirectDebitComponentState;
import x60.r;
import xc.ACHDirectDebitComponentParams;
import xc.ACHDirectDebitInputData;
import xc.ACHDirectDebitOutputData;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: StoredACHDirectDebitDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u0014J#\u0010\"\u001a\u00020\u00122\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00120\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0012H\u0016¢\u0006\u0004\b$\u0010%J9\u0010*\u001a\u00020\u00122\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010)\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150(\u0012\u0004\u0012\u00020\u00120\u001fH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0012H\u0016¢\u0006\u0004\b,\u0010%J#\u0010.\u001a\u00020\u00122\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00120\u001fH\u0016¢\u0006\u0004\b.\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010:R\u0014\u0010=\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001b0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R \u0010F\u001a\b\u0012\u0004\u0012\u00020\u001b0B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b2\u0010ER\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00150>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010@R \u0010K\u001a\b\u0012\u0004\u0012\u00020\u00150B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010ER\u001c\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010@R\"\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u0010D\u001a\u0004\bI\u0010ER\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020R0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR \u0010X\u001a\b\u0012\u0004\u0012\u00020R0B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010D\u001a\u0004\bW\u0010ER\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00150Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010TR \u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00150B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010D\u001a\u0004\b[\u0010ER!\u0010`\u001a\b\u0012\u0004\u0012\u00020]0B8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b*\u0010^\u001a\u0004\b_\u0010ER\u0018\u0010b\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010aR\u0014\u0010\u0011\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0014\u0010e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u001dR\u0014\u0010h\u001a\u00020]8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bf\u0010g¨\u0006i"}, d2 = {"Lwc/e;", "Lwc/b;", "Lef/v;", "observerRepository", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "Lff/b;", "analyticsManager", "Lxc/a;", "componentParams", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "Lmf/d;", "sdkDataProvider", "<init>", "(Lef/v;Lcom/adyen/checkout/components/core/StoredPaymentMethod;Lff/b;Lxc/a;Lcom/adyen/checkout/components/core/OrderRequest;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", i.f21760u, "(Lf70/o0;)V", "Ltc/c;", "achDirectDebitComponentState", m20.a.f49005b, "(Ltc/c;)V", "x", "()Ltc/c;", "Lxc/d;", "z", "()Lxc/d;", "q", "Lkotlin/Function1;", "Lxc/c;", "update", "a", "(Lz30/l;)V", "f", "()V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "T", "Lof/a;", "y", "Lef/v;", "b", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "c", "Lff/b;", "d", "Lxc/a;", "A", "()Lxc/a;", "e", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lmf/d;", "g", "Lxc/c;", "inputData", "Li70/b0;", "h", "Li70/b0;", "_outputDataFlow", "Li70/g;", "i", "Li70/g;", "()Li70/g;", "outputDataFlow", "j", "_componentStateFlow", "k", "B", "componentStateFlow", "Lol/j;", "l", "_viewFlow", "m", "viewFlow", "Lh70/g;", "Lcom/adyen/checkout/core/exception/CheckoutException;", "n", "Lh70/g;", "exceptionChannel", "o", "w", "exceptionFlow", "p", "submitChannel", i.f21753n, "submitFlow", "Lpl/f;", "Ll30/m;", "b0", "addressOutputDataFlow", "Lf70/o0;", "_coroutineScope", "E", "()Lf70/o0;", "outputData", "J", "()Lpl/f;", "addressOutputData", "ach_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements wc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final StoredPaymentMethod storedPaymentMethod;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ACHDirectDebitComponentParams componentParams;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ACHDirectDebitInputData inputData;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final b0<ACHDirectDebitOutputData> _outputDataFlow;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final g<ACHDirectDebitOutputData> outputDataFlow;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final b0<ACHDirectDebitComponentState> _componentStateFlow;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final g<ACHDirectDebitComponentState> componentStateFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final g<j> viewFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final h70.g<CheckoutException> exceptionChannel;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final g<CheckoutException> exceptionFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final h70.g<ACHDirectDebitComponentState> submitChannel;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final g<ACHDirectDebitComponentState> submitFlow;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final m addressOutputDataFlow;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private o0 _coroutineScope;

    /* JADX INFO: compiled from: StoredACHDirectDebitDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Li70/p0;", "Lpl/f;", "a", "()Li70/p0;"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements z30.a<p0<? extends AddressOutputData>> {

        /* JADX INFO: renamed from: wc.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1247a implements g<AddressOutputData> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ g f83928a;

            /* JADX INFO: renamed from: wc.e$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C1248a<T> implements h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ h f83929a;

                /* JADX INFO: renamed from: wc.e$a$a$a$a, reason: collision with other inner class name */
                @f(c = "com.adyen.checkout.ach.internal.ui.StoredACHDirectDebitDelegate$addressOutputDataFlow$2$invoke$$inlined$map$1$2", f = "StoredACHDirectDebitDelegate.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                public static final class C1249a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f83930a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f83931b;

                    public C1249a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f83930a = obj;
                        this.f83931b |= Integer.MIN_VALUE;
                        return C1248a.this.emit(null, this);
                    }
                }

                public C1248a(h hVar) {
                    this.f83929a = hVar;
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
                        boolean r0 = r6 instanceof wc.e.a.C1247a.C1248a.C1249a
                        if (r0 == 0) goto L13
                        r0 = r6
                        wc.e$a$a$a$a r0 = (wc.e.a.C1247a.C1248a.C1249a) r0
                        int r1 = r0.f83931b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f83931b = r1
                        goto L18
                    L13:
                        wc.e$a$a$a$a r0 = new wc.e$a$a$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f83930a
                        java.lang.Object r1 = q30.b.f()
                        int r2 = r0.f83931b
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        l30.v.b(r6)
                        goto L45
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        l30.v.b(r6)
                        i70.h r6 = r4.f83929a
                        xc.d r5 = (xc.ACHDirectDebitOutputData) r5
                        pl.f r5 = r5.getAddressState()
                        r0.f83931b = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L45
                        return r1
                    L45:
                        l30.j0 r5 = l30.j0.f45804a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: wc.e.a.C1247a.C1248a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C1247a(g gVar) {
                this.f83928a = gVar;
            }

            @Override // i70.g
            public Object collect(h<? super AddressOutputData> hVar, Continuation continuation) {
                Object objCollect = this.f83928a.collect(new C1248a(hVar), continuation);
                return objCollect == q30.b.f() ? objCollect : j0.f45804a;
            }
        }

        a() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p0<AddressOutputData> invoke() {
            return i70.i.V(new C1247a(e.this.c()), e.this.E(), l0.INSTANCE.d(), e.this.b().getAddressState());
        }
    }

    /* JADX INFO: compiled from: StoredACHDirectDebitDelegate.kt */
    @f(c = "com.adyen.checkout.ach.internal.ui.StoredACHDirectDebitDelegate$initialize$1", f = "StoredACHDirectDebitDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ltc/c;", "it", "Ll30/j0;", "<anonymous>", "(Ltc/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<ACHDirectDebitComponentState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f83934b;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ACHDirectDebitComponentState aCHDirectDebitComponentState, Continuation<? super j0> continuation) {
            return ((b) create(aCHDirectDebitComponentState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = e.this.new b(continuation);
            bVar.f83934b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f83933a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            e.this.S((ACHDirectDebitComponentState) this.f83934b);
            return j0.f45804a;
        }
    }

    public e(v observerRepository, StoredPaymentMethod storedPaymentMethod, ff.b analyticsManager, ACHDirectDebitComponentParams componentParams, OrderRequest orderRequest, mf.d sdkDataProvider) {
        s.i(observerRepository, "observerRepository");
        s.i(storedPaymentMethod, "storedPaymentMethod");
        s.i(analyticsManager, "analyticsManager");
        s.i(componentParams, "componentParams");
        s.i(sdkDataProvider, "sdkDataProvider");
        this.observerRepository = observerRepository;
        this.storedPaymentMethod = storedPaymentMethod;
        this.analyticsManager = analyticsManager;
        this.componentParams = componentParams;
        this.order = orderRequest;
        this.sdkDataProvider = sdkDataProvider;
        this.inputData = new ACHDirectDebitInputData(null, null, null, null, false, 31, null);
        b0<ACHDirectDebitOutputData> b0VarA = r0.a(z());
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        b0<ACHDirectDebitComponentState> b0VarA2 = r0.a(x());
        this._componentStateFlow = b0VarA2;
        this.componentStateFlow = b0VarA2;
        b0<j> b0VarA3 = r0.a(null);
        this._viewFlow = b0VarA3;
        this.viewFlow = b0VarA3;
        h70.g<CheckoutException> gVarA = pf.c.a();
        this.exceptionChannel = gVarA;
        this.exceptionFlow = i70.i.S(gVarA);
        h70.g<ACHDirectDebitComponentState> gVarA2 = pf.c.a();
        this.submitChannel = gVarA2;
        this.submitFlow = i70.i.S(gVarA2);
        this.addressOutputDataFlow = n.b(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final o0 E() {
        o0 o0Var = this._coroutineScope;
        if (o0Var != null) {
            return o0Var;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final void L(o0 coroutineScope) {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = e.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "setupAnalytics", null);
        }
        this.analyticsManager.d(this, coroutineScope);
        ff.j jVar = ff.j.f30326a;
        String type = this.storedPaymentMethod.getType();
        if (type == null) {
            type = "";
        }
        this.analyticsManager.b(ff.j.h(jVar, type, Boolean.TRUE, null, null, 12, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S(ACHDirectDebitComponentState achDirectDebitComponentState) {
        if (achDirectDebitComponentState.isValid()) {
            ff.j jVar = ff.j.f30326a;
            String type = this.storedPaymentMethod.getType();
            if (type == null) {
                type = "";
            }
            this.analyticsManager.b(jVar.k(type));
            this.submitChannel.a(achDirectDebitComponentState);
        }
    }

    private final ACHDirectDebitComponentState x() {
        return new ACHDirectDebitComponentState(new PaymentComponentData(new ACHDirectDebitPaymentMethod(ACHDirectDebitPaymentMethod.PAYMENT_METHOD_TYPE, this.analyticsManager.a(), d.a.a(this.sdkDataProvider, null, 1, null), null, null, null, this.storedPaymentMethod.getId(), 56, null), this.order, getComponentParams().getAmount(), null, null, null, null, null, null, null, null, null, null, null, 16376, null), true, true);
    }

    private final ACHDirectDebitOutputData z() {
        ACHDirectDebitInputData aCHDirectDebitInputData = this.inputData;
        String bankAccountNumber = aCHDirectDebitInputData.getBankAccountNumber();
        t.b bVar = t.b.f58004a;
        return new ACHDirectDebitOutputData(new FieldState(bankAccountNumber, bVar), new FieldState(aCHDirectDebitInputData.getBankLocationId(), bVar), new FieldState(aCHDirectDebitInputData.getOwnerName(), bVar), rl.b.f65950a.a(this.inputData.getAddress()), ol.b.NONE, aCHDirectDebitInputData.getIsStorePaymentMethodSwitchChecked(), false);
    }

    @Override // nf.b
    /* JADX INFO: renamed from: A, reason: from getter */
    public ACHDirectDebitComponentParams getComponentParams() {
        return this.componentParams;
    }

    public g<ACHDirectDebitComponentState> B() {
        return this.componentStateFlow;
    }

    public g<ACHDirectDebitComponentState> H() {
        return this.submitFlow;
    }

    @Override // ol.a
    public AddressOutputData J() {
        return b().getAddressState();
    }

    public void T() {
        this.observerRepository.b();
    }

    @Override // wc.b
    public void a(l<? super ACHDirectDebitInputData, j0> update) {
        s.i(update, "update");
        sf.a aVar = sf.a.ERROR;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = e.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "updateInputData should not be called in StoredACHDirectDebitDelegate", null);
        }
    }

    @Override // wc.b
    public ACHDirectDebitOutputData b() {
        return this._outputDataFlow.getValue();
    }

    @Override // ol.a
    public g<AddressOutputData> b0() {
        return (g) this.addressOutputDataFlow.getValue();
    }

    @Override // wc.b
    public g<ACHDirectDebitOutputData> c() {
        return this.outputDataFlow;
    }

    @Override // nf.b
    public void f() {
        T();
        this._coroutineScope = null;
        this.analyticsManager.c(this);
    }

    @Override // ol.d0
    public g<j> k() {
        return this.viewFlow;
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        this._coroutineScope = coroutineScope;
        L(coroutineScope);
        i70.i.K(i70.i.P(B(), new b(null)), coroutineScope);
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<ACHDirectDebitComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(B(), w(), H(), lifecycleOwner, coroutineScope, callback);
    }

    public g<CheckoutException> w() {
        return this.exceptionFlow;
    }

    @Override // ol.a
    public void y(l<? super AddressInputModel, j0> update) {
        s.i(update, "update");
        sf.a aVar = sf.a.ERROR;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = e.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "updateAddressInputData should not be called in StoredACHDirectDebitDelegate", null);
        }
    }
}
