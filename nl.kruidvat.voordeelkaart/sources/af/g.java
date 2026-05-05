package af;

import androidx.view.LifecycleOwner;
import bf.CashAppPayComponentParams;
import bf.CashAppPayInputData;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.CashAppPayPaymentMethod;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import ef.v;
import f70.o0;
import i70.b0;
import i70.i;
import i70.r0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import mf.d;
import ol.j;
import sf.b;
import x60.r;
import xe.CashAppPayComponentState;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: StoredCashAppPayDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u0014J9\u0010!\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010 \u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001f\u0012\u0004\u0012\u00020\u00120\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010$J#\u0010'\u001a\u00020\u00122\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00120\u001eH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0012H\u0016¢\u0006\u0004\b)\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00105R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u0015068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R \u0010?\u001a\b\u0012\u0004\u0012\u00020\u00150:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00108R\"\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010<\u001a\u0004\bD\u0010>R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00150F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010GR \u0010K\u001a\b\u0012\u0004\u0012\u00020\u00150:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010<\u001a\u0004\bJ\u0010>¨\u0006L"}, d2 = {"Laf/g;", "Laf/c;", "Lff/b;", "analyticsManager", "Lef/v;", "observerRepository", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "Lbf/b;", "componentParams", "Lmf/d;", "sdkDataProvider", "<init>", "(Lff/b;Lef/v;Lcom/adyen/checkout/components/core/StoredPaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lbf/b;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "A", "(Lf70/o0;)V", "Lxe/b;", "componentState", "B", "(Lxe/b;)V", "o", "()Lxe/b;", "q", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "E", "()V", "Lbf/d;", "update", "a", "(Lz30/l;)V", "f", "Lff/b;", "b", "Lef/v;", "c", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "d", "Lcom/adyen/checkout/components/core/OrderRequest;", "e", "Lbf/b;", "x", "()Lbf/b;", "Lmf/d;", "Li70/b0;", "g", "Li70/b0;", "_componentStateFlow", "Li70/g;", "h", "Li70/g;", "y", "()Li70/g;", "componentStateFlow", "Lol/j;", "i", "_viewFlow", "j", "k", "viewFlow", "Lh70/g;", "Lh70/g;", "submitChannel", "l", "z", "submitFlow", "cashapppay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final v observerRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final StoredPaymentMethod paymentMethod;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final CashAppPayComponentParams componentParams;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final b0<CashAppPayComponentState> _componentStateFlow;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final i70.g<CashAppPayComponentState> componentStateFlow;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final i70.g<j> viewFlow;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final h70.g<CashAppPayComponentState> submitChannel;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final i70.g<CashAppPayComponentState> submitFlow;

    /* JADX INFO: compiled from: StoredCashAppPayDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.cashapppay.internal.ui.StoredCashAppPayDelegate$initialize$1", f = "StoredCashAppPayDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lxe/b;", "it", "Ll30/j0;", "<anonymous>", "(Lxe/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends m implements p<CashAppPayComponentState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f2093b;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CashAppPayComponentState cashAppPayComponentState, Continuation<? super j0> continuation) {
            return ((a) create(cashAppPayComponentState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = g.this.new a(continuation);
            aVar.f2093b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f2092a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            g.this.B((CashAppPayComponentState) this.f2093b);
            return j0.f45804a;
        }
    }

    public g(ff.b analyticsManager, v observerRepository, StoredPaymentMethod paymentMethod, OrderRequest orderRequest, CashAppPayComponentParams componentParams, mf.d sdkDataProvider) {
        s.i(analyticsManager, "analyticsManager");
        s.i(observerRepository, "observerRepository");
        s.i(paymentMethod, "paymentMethod");
        s.i(componentParams, "componentParams");
        s.i(sdkDataProvider, "sdkDataProvider");
        this.analyticsManager = analyticsManager;
        this.observerRepository = observerRepository;
        this.paymentMethod = paymentMethod;
        this.order = orderRequest;
        this.componentParams = componentParams;
        this.sdkDataProvider = sdkDataProvider;
        b0<CashAppPayComponentState> b0VarA = r0.a(o());
        this._componentStateFlow = b0VarA;
        this.componentStateFlow = b0VarA;
        b0<j> b0VarA2 = r0.a(null);
        this._viewFlow = b0VarA2;
        this.viewFlow = b0VarA2;
        h70.g<CashAppPayComponentState> gVarA = pf.c.a();
        this.submitChannel = gVarA;
        this.submitFlow = i.S(gVarA);
    }

    private final void A(o0 coroutineScope) {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = g.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "initializeAnalytics", null);
        }
        this.analyticsManager.d(this, coroutineScope);
        ff.j jVar = ff.j.f30326a;
        String type = this.paymentMethod.getType();
        if (type == null) {
            type = "";
        }
        this.analyticsManager.b(ff.j.h(jVar, type, Boolean.TRUE, null, null, 12, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(CashAppPayComponentState componentState) {
        if (componentState.isValid()) {
            ff.j jVar = ff.j.f30326a;
            String type = this.paymentMethod.getType();
            if (type == null) {
                type = "";
            }
            this.analyticsManager.b(jVar.k(type));
            this.submitChannel.a(componentState);
        }
    }

    private final CashAppPayComponentState o() {
        return new CashAppPayComponentState(new PaymentComponentData(new CashAppPayPaymentMethod(this.paymentMethod.getType(), this.analyticsManager.a(), d.a.a(this.sdkDataProvider, null, 1, null), null, null, null, null, this.paymentMethod.getId(), R.styleable.AppCompatTheme_windowFixedHeightMajor, null), this.order, getComponentParams().getAmount(), null, null, null, null, null, null, null, null, null, null, null, 16376, null), true, true);
    }

    public void E() {
        this.observerRepository.b();
    }

    @Override // af.c
    public void a(l<? super CashAppPayInputData, j0> update) {
        s.i(update, "update");
        sf.a aVar = sf.a.WARN;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = g.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "updateInputData should not be called for stored Cash App Pay", null);
        }
    }

    @Override // nf.b
    public void f() {
        E();
        this.analyticsManager.c(this);
    }

    @Override // ol.d0
    public i70.g<j> k() {
        return this.viewFlow;
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        A(coroutineScope);
        i.K(i.P(y(), new a(null)), coroutineScope);
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<CashAppPayComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(y(), null, z(), lifecycleOwner, coroutineScope, callback);
    }

    @Override // nf.b
    /* JADX INFO: renamed from: x, reason: from getter */
    public CashAppPayComponentParams getComponentParams() {
        return this.componentParams;
    }

    public i70.g<CashAppPayComponentState> y() {
        return this.componentStateFlow;
    }

    public i70.g<CashAppPayComponentState> z() {
        return this.submitFlow;
    }
}
