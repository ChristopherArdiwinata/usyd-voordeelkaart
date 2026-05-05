package de;

import ae.BlikComponentState;
import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.BlikPaymentMethod;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ee.BlikInputData;
import ef.v;
import f70.o0;
import i70.b0;
import i70.g;
import i70.r0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import mf.d;
import of.ButtonComponentParams;
import ol.j;
import ol.u;
import ol.w;
import sf.b;
import x60.r;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: DefaultBlikDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\r2\b\b\u0002\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\"H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b%\u0010\u0017J9\u0010+\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0014\u001a\u00020\u00132\u0018\u0010*\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0)\u0012\u0004\u0012\u00020\u00150(H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0015H\u0016¢\u0006\u0004\b-\u0010\u0019J#\u00100\u001a\u00020\u00152\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00150(H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001aH\u0001¢\u0006\u0004\b2\u0010\u001fJ\u000f\u00103\u001a\u00020\u0015H\u0016¢\u0006\u0004\b3\u0010\u0019J\u000f\u00105\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u000204H\u0016¢\u0006\u0004\b7\u00106J\u000f\u00108\u001a\u00020\u0015H\u0016¢\u0006\u0004\b8\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00109R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010BR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010CR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001a0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR \u0010P\u001a\b\u0012\u0004\u0012\u00020\u001a0\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010$R\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\r0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010KR \u0010T\u001a\b\u0012\u0004\u0012\u00020\r0\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u0010N\u001a\u0004\bS\u0010$R\u001c\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010U0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010KR\"\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010U0\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bX\u0010N\u001a\u0004\bQ\u0010$R \u0010[\u001a\b\u0012\u0004\u0012\u00020\r0\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u0010N\u001a\u0004\bZ\u0010$R \u0010_\u001a\b\u0012\u0004\u0012\u00020\\0\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010N\u001a\u0004\b^\u0010$R \u0010b\u001a\b\u0012\u0004\u0012\u00020`0\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010N\u001a\u0004\ba\u0010$R\u0014\u0010\u001d\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u001c¨\u0006c"}, d2 = {"Lde/d;", "Lde/b;", "Lef/v;", "observerRepository", "Lof/e;", "componentParams", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "Lff/b;", "analyticsManager", "Lol/w;", "Lae/b;", "submitHandler", "Lmf/d;", "sdkDataProvider", "<init>", "(Lef/v;Lof/e;Lcom/adyen/checkout/components/core/PaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lff/b;Lol/w;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", m20.a.f49005b, "(Lf70/o0;)V", "W", "()V", "Lee/b;", "E", "()Lee/b;", "outputData", "Y", "(Lee/b;)V", "A", "(Lee/b;)Lae/b;", "Li70/g;", i.f21760u, "()Li70/g;", "q", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "b0", "Lee/a;", "update", "a", "(Lz30/l;)V", "d0", "l", "", "o", "()Z", "T", "f", "Lef/v;", "b", "Lof/e;", "e", "()Lof/e;", "c", "Lcom/adyen/checkout/components/core/PaymentMethod;", "d", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lff/b;", "Lol/w;", "g", "Lmf/d;", "h", "Lee/a;", "inputData", "Li70/b0;", "i", "Li70/b0;", "_outputDataFlow", "j", "Li70/g;", "getOutputDataFlow", "outputDataFlow", "k", "_componentStateFlow", i.f21753n, "componentStateFlow", "Lol/j;", "m", "_viewFlow", "n", "viewFlow", "J", "submitFlow", "Lol/v;", "p", "z", "uiStateFlow", "Lol/u;", "x", "uiEventFlow", "blik_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ButtonComponentParams componentParams;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final PaymentMethod paymentMethod;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final w<BlikComponentState> submitHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final BlikInputData inputData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final b0<ee.b> _outputDataFlow;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final g<ee.b> outputDataFlow;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final b0<BlikComponentState> _componentStateFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final g<BlikComponentState> componentStateFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final g<j> viewFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final g<BlikComponentState> submitFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final g<ol.v> uiStateFlow;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final g<u> uiEventFlow;

    /* JADX INFO: compiled from: DefaultBlikDelegate.kt */
    @f(c = "com.adyen.checkout.blik.internal.ui.DefaultBlikDelegate$getTrackedSubmitFlow$1", f = "DefaultBlikDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lae/b;", "it", "Ll30/j0;", "<anonymous>", "(Lae/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends m implements p<BlikComponentState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24000a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(BlikComponentState blikComponentState, Continuation<? super j0> continuation) {
            return ((a) create(blikComponentState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f24000a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            ff.j jVar = ff.j.f30326a;
            String type = d.this.paymentMethod.getType();
            if (type == null) {
                type = "";
            }
            d.this.analyticsManager.b(jVar.k(type));
            return j0.f45804a;
        }
    }

    public d(v observerRepository, ButtonComponentParams componentParams, PaymentMethod paymentMethod, OrderRequest orderRequest, ff.b analyticsManager, w<BlikComponentState> submitHandler, mf.d sdkDataProvider) {
        s.i(observerRepository, "observerRepository");
        s.i(componentParams, "componentParams");
        s.i(paymentMethod, "paymentMethod");
        s.i(analyticsManager, "analyticsManager");
        s.i(submitHandler, "submitHandler");
        s.i(sdkDataProvider, "sdkDataProvider");
        this.observerRepository = observerRepository;
        this.componentParams = componentParams;
        this.paymentMethod = paymentMethod;
        this.order = orderRequest;
        this.analyticsManager = analyticsManager;
        this.submitHandler = submitHandler;
        this.sdkDataProvider = sdkDataProvider;
        this.inputData = new BlikInputData(null, 1, null);
        b0<ee.b> b0VarA = r0.a(E());
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        b0<BlikComponentState> b0VarA2 = r0.a(B(this, null, 1, null));
        this._componentStateFlow = b0VarA2;
        this.componentStateFlow = b0VarA2;
        b0<j> b0VarA3 = r0.a(de.a.f23979a);
        this._viewFlow = b0VarA3;
        this.viewFlow = b0VarA3;
        this.submitFlow = L();
        this.uiStateFlow = submitHandler.f();
        this.uiEventFlow = submitHandler.e();
        d0(b());
    }

    private final BlikComponentState A(ee.b outputData) {
        return new BlikComponentState(new PaymentComponentData(new BlikPaymentMethod(BlikPaymentMethod.PAYMENT_METHOD_TYPE, this.analyticsManager.a(), d.a.a(this.sdkDataProvider, null, 1, null), outputData.a().b(), null, 16, null), this.order, getComponentParams().getAmount(), null, null, null, null, null, null, null, null, null, null, null, 16376, null), outputData.c(), true);
    }

    static /* synthetic */ BlikComponentState B(d dVar, ee.b bVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bVar = dVar.b();
        }
        return dVar.A(bVar);
    }

    private final ee.b E() {
        return new ee.b(this.inputData.getBlikCode());
    }

    private final g<BlikComponentState> L() {
        return i70.i.P(this.submitHandler.d(), new a(null));
    }

    private final void S(o0 coroutineScope) {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = d.class.getName();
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
        this.analyticsManager.b(ff.j.h(jVar, type, null, null, null, 14, null));
    }

    private final void W() {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = d.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onInputDataChanged", null);
        }
        ee.b bVarE = E();
        Y(bVarE);
        d0(bVarE);
    }

    private final void Y(ee.b outputData) {
        this._outputDataFlow.a(outputData);
    }

    public g<BlikComponentState> H() {
        return this.componentStateFlow;
    }

    public g<BlikComponentState> J() {
        return this.submitFlow;
    }

    @Override // ol.g
    public boolean T() {
        return o() && getComponentParams().getIsSubmitButtonVisible();
    }

    @Override // de.b
    public void a(l<? super BlikInputData, j0> update) {
        s.i(update, "update");
        update.invoke(this.inputData);
        W();
    }

    @Override // de.b
    public ee.b b() {
        return this._outputDataFlow.getValue();
    }

    public void b0() {
        this.observerRepository.b();
    }

    public final void d0(ee.b outputData) {
        s.i(outputData, "outputData");
        this._componentStateFlow.a(A(outputData));
    }

    @Override // nf.b
    public void f() {
        b0();
        this.analyticsManager.c(this);
    }

    @Override // ol.d0
    public g<j> k() {
        return this.viewFlow;
    }

    @Override // ol.g
    public void l() {
        this.submitHandler.i(this._componentStateFlow.getValue());
    }

    @Override // ol.g
    public boolean o() {
        return this._viewFlow.getValue() instanceof ol.f;
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        this.submitHandler.g(coroutineScope, H());
        S(coroutineScope);
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<BlikComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(H(), null, J(), lifecycleOwner, coroutineScope, callback);
    }

    @Override // ol.b0
    public g<u> x() {
        return this.uiEventFlow;
    }

    @Override // ol.b0
    public g<ol.v> z() {
        return this.uiStateFlow;
    }

    @Override // nf.b
    /* JADX INFO: renamed from: e, reason: from getter */
    public ButtonComponentParams getComponentParams() {
        return this.componentParams;
    }
}
