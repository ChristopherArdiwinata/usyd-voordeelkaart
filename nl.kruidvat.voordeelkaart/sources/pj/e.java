package pj;

import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.PayByBankUSPaymentMethod;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import ef.v;
import f70.o0;
import i70.b0;
import i70.g;
import i70.i;
import i70.r0;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import mf.d;
import nj.PayByBankUSComponentState;
import of.ButtonComponentParams;
import ol.j;
import rj.PayByBankUSOutputData;
import sf.b;
import x60.r;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: StoredPayByBankUSDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u0014J\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J9\u0010'\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010&\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150%\u0012\u0004\u0012\u00020\u00120$H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0012H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0012H\u0016¢\u0006\u0004\b+\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00106R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00107R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0019088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R \u0010A\u001a\b\u0012\u0004\u0012\u00020\u00190<8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u0015088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010:R \u0010F\u001a\b\u0012\u0004\u0012\u00020\u00150<8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u0010>\u001a\u0004\bE\u0010@R\u001c\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010G088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010:R\"\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010G0<8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010>\u001a\u0004\bH\u0010@R\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00150L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR \u0010R\u001a\b\u0012\u0004\u0012\u00020\u00150<8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010>\u001a\u0004\bQ\u0010@R\u0014\u0010S\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u001b¨\u0006T"}, d2 = {"Lpj/e;", "Lpj/c;", "Lef/v;", "observerRepository", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "Lof/e;", "componentParams", "Lff/b;", "analyticsManager", "Lmf/d;", "sdkDataProvider", "<init>", "(Lef/v;Lcom/adyen/checkout/components/core/StoredPaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lof/e;Lff/b;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "A", "(Lf70/o0;)V", "Lnj/b;", "payByBankUSComponentState", "B", "(Lnj/b;)V", "Lrj/b;", "x", "()Lrj/b;", "o", "()Lnj/b;", "q", "", "X", "()Ljava/lang/String;", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "E", "()V", "f", "a", "Lef/v;", "b", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "c", "Lcom/adyen/checkout/components/core/OrderRequest;", "d", "Lof/e;", "e", "()Lof/e;", "Lff/b;", "Lmf/d;", "Li70/b0;", "g", "Li70/b0;", "_outputDataFlow", "Li70/g;", "h", "Li70/g;", "getOutputDataFlow", "()Li70/g;", "outputDataFlow", "i", "_componentStateFlow", "j", "y", "componentStateFlow", "Lol/j;", "k", "_viewFlow", "l", "viewFlow", "Lh70/g;", "m", "Lh70/g;", "submitChannel", "n", "z", "submitFlow", "outputData", "paybybank-us_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final StoredPaymentMethod storedPaymentMethod;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ButtonComponentParams componentParams;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final b0<PayByBankUSOutputData> _outputDataFlow;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final g<PayByBankUSOutputData> outputDataFlow;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final b0<PayByBankUSComponentState> _componentStateFlow;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final g<PayByBankUSComponentState> componentStateFlow;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final g<j> viewFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final h70.g<PayByBankUSComponentState> submitChannel;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final g<PayByBankUSComponentState> submitFlow;

    /* JADX INFO: compiled from: StoredPayByBankUSDelegate.kt */
    @f(c = "com.adyen.checkout.paybybankus.internal.StoredPayByBankUSDelegate$initialize$1", f = "StoredPayByBankUSDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lnj/b;", "it", "Ll30/j0;", "<anonymous>", "(Lnj/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends m implements p<PayByBankUSComponentState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f61578b;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(PayByBankUSComponentState payByBankUSComponentState, Continuation<? super j0> continuation) {
            return ((a) create(payByBankUSComponentState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = e.this.new a(continuation);
            aVar.f61578b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f61577a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            e.this.B((PayByBankUSComponentState) this.f61578b);
            return j0.f45804a;
        }
    }

    public e(v observerRepository, StoredPaymentMethod storedPaymentMethod, OrderRequest orderRequest, ButtonComponentParams componentParams, ff.b analyticsManager, mf.d sdkDataProvider) {
        s.i(observerRepository, "observerRepository");
        s.i(storedPaymentMethod, "storedPaymentMethod");
        s.i(componentParams, "componentParams");
        s.i(analyticsManager, "analyticsManager");
        s.i(sdkDataProvider, "sdkDataProvider");
        this.observerRepository = observerRepository;
        this.storedPaymentMethod = storedPaymentMethod;
        this.order = orderRequest;
        this.componentParams = componentParams;
        this.analyticsManager = analyticsManager;
        this.sdkDataProvider = sdkDataProvider;
        b0<PayByBankUSOutputData> b0VarA = r0.a(x());
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        b0<PayByBankUSComponentState> b0VarA2 = r0.a(o());
        this._componentStateFlow = b0VarA2;
        this.componentStateFlow = b0VarA2;
        b0<j> b0VarA3 = r0.a(null);
        this._viewFlow = b0VarA3;
        this.viewFlow = b0VarA3;
        h70.g<PayByBankUSComponentState> gVarA = pf.c.a();
        this.submitChannel = gVarA;
        this.submitFlow = i.S(gVarA);
    }

    private final void A(o0 coroutineScope) {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = e.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "initializeAnalytics", null);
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
    public final void B(PayByBankUSComponentState payByBankUSComponentState) {
        if (payByBankUSComponentState.isValid()) {
            ff.j jVar = ff.j.f30326a;
            String type = this.storedPaymentMethod.getType();
            if (type == null) {
                type = "";
            }
            this.analyticsManager.b(jVar.k(type));
            this.submitChannel.a(payByBankUSComponentState);
        }
    }

    private final PayByBankUSComponentState o() {
        return new PayByBankUSComponentState(new PaymentComponentData(new PayByBankUSPaymentMethod(X(), this.analyticsManager.a(), d.a.a(this.sdkDataProvider, null, 1, null), this.storedPaymentMethod.getId()), this.order, getComponentParams().getAmount(), null, null, null, null, null, null, null, null, null, null, null, 16376, null), true, true);
    }

    private final PayByBankUSOutputData x() {
        return new PayByBankUSOutputData(u.n());
    }

    public void E() {
        this.observerRepository.b();
    }

    @Override // nf.e
    public String X() {
        String type = this.storedPaymentMethod.getType();
        return type == null ? "unknown" : type;
    }

    @Override // pj.c
    /* JADX INFO: renamed from: b */
    public PayByBankUSOutputData getOutputData() {
        return this._outputDataFlow.getValue();
    }

    @Override // nf.b
    public void f() {
        E();
        this.analyticsManager.c(this);
    }

    @Override // ol.d0
    public g<j> k() {
        return this.viewFlow;
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        A(coroutineScope);
        i.K(i.P(y(), new a(null)), coroutineScope);
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<PayByBankUSComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(y(), null, z(), lifecycleOwner, coroutineScope, callback);
    }

    public g<PayByBankUSComponentState> y() {
        return this.componentStateFlow;
    }

    public g<PayByBankUSComponentState> z() {
        return this.submitFlow;
    }

    @Override // nf.b
    /* JADX INFO: renamed from: e, reason: from getter */
    public ButtonComponentParams getComponentParams() {
        return this.componentParams;
    }
}
