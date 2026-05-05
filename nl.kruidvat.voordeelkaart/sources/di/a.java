package di;

import ai.MBWayComponentState;
import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.MBWayPaymentMethod;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ef.v;
import ei.MBWayInputData;
import f70.o0;
import i70.b0;
import i70.g;
import i70.r0;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import mf.d;
import of.ButtonComponentParams;
import ol.j;
import ol.w;
import pl.CountryModel;
import sf.b;
import x60.r;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: DefaultMBWayDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 .2\u00020\u0001:\u00013BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\r2\b\b\u0002\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0%H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u0010\u0017J9\u0010.\u001a\u00020\u00152\u0006\u0010*\u001a\u00020)2\u0006\u0010\u0014\u001a\u00020\u00132\u0018\u0010-\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0,\u0012\u0004\u0012\u00020\u00150+H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0015H\u0016¢\u0006\u0004\b0\u0010\u0019J#\u00103\u001a\u00020\u00152\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00150+H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001aH\u0001¢\u0006\u0004\b5\u0010\u001fJ\u0015\u00108\u001a\b\u0012\u0004\u0012\u00020706H\u0016¢\u0006\u0004\b8\u00109J\u0011\u0010:\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0015H\u0016¢\u0006\u0004\b<\u0010\u0019J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020=H\u0016¢\u0006\u0004\b@\u0010?J\u000f\u0010A\u001a\u00020\u0015H\u0016¢\u0006\u0004\bA\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010BR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010KR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010LR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010Q\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001a0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010SR \u0010W\u001a\b\u0012\u0004\u0012\u00020\u001a0%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u0010U\u001a\u0004\bV\u0010'R\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020\r0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010SR \u0010[\u001a\b\u0012\u0004\u0012\u00020\r0%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010U\u001a\u0004\bZ\u0010'R\u001c\u0010^\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\\0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010SR\"\u0010`\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\\0%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010U\u001a\u0004\bX\u0010'R \u0010b\u001a\b\u0012\u0004\u0012\u00020\r0%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010U\u001a\u0004\ba\u0010'R \u0010f\u001a\b\u0012\u0004\u0012\u00020c0%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bd\u0010U\u001a\u0004\be\u0010'R \u0010i\u001a\b\u0012\u0004\u0012\u00020g0%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010U\u001a\u0004\bh\u0010'R\u0014\u0010\u001d\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010\u001c¨\u0006j"}, d2 = {"Ldi/a;", "Ldi/b;", "Lef/v;", "observerRepository", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "Lof/e;", "componentParams", "Lff/b;", "analyticsManager", "Lol/w;", "Lai/b;", "submitHandler", "Lmf/d;", "sdkDataProvider", "<init>", "(Lef/v;Lcom/adyen/checkout/components/core/PaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lof/e;Lff/b;Lol/w;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "W", "(Lf70/o0;)V", "Y", "()V", "Lei/b;", i.f21753n, "()Lei/b;", "outputData", "b0", "(Lei/b;)V", "B", "(Lei/b;)Lai/b;", "componentState", "A", "(Lai/b;)V", "Li70/g;", m20.a.f49005b, "()Li70/g;", "q", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "d0", "Lei/a;", "update", "a", "(Lz30/l;)V", "e0", "", "Lpl/h;", "j", "()Ljava/util/List;", "i", "()Lpl/h;", "l", "", "o", "()Z", "T", "f", "Lef/v;", "b", "Lcom/adyen/checkout/components/core/PaymentMethod;", "c", "Lcom/adyen/checkout/components/core/OrderRequest;", "d", "Lof/e;", "e", "()Lof/e;", "Lff/b;", "Lol/w;", "g", "Lmf/d;", "h", "Lei/a;", "inputData", "Li70/b0;", "Li70/b0;", "_outputDataFlow", "Li70/g;", "getOutputDataFlow", "outputDataFlow", "k", "_componentStateFlow", "J", "componentStateFlow", "Lol/j;", "m", "_viewFlow", "n", "viewFlow", i.f21760u, "submitFlow", "Lol/v;", "p", "z", "uiStateFlow", "Lol/u;", "x", "uiEventFlow", "mbway_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements di.b {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final List<String> f24307x = u.q("PT", "ES");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final PaymentMethod paymentMethod;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ButtonComponentParams componentParams;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final w<MBWayComponentState> submitHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final MBWayInputData inputData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final b0<ei.b> _outputDataFlow;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final g<ei.b> outputDataFlow;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final b0<MBWayComponentState> _componentStateFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final g<MBWayComponentState> componentStateFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final g<j> viewFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final g<MBWayComponentState> submitFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final g<ol.v> uiStateFlow;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final g<ol.u> uiEventFlow;

    /* JADX INFO: compiled from: DefaultMBWayDelegate.kt */
    @f(c = "com.adyen.checkout.mbway.internal.ui.DefaultMBWayDelegate$getTrackedSubmitFlow$1", f = "DefaultMBWayDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lai/b;", "it", "Ll30/j0;", "<anonymous>", "(Lai/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends m implements p<MBWayComponentState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24325a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(MBWayComponentState mBWayComponentState, Continuation<? super j0> continuation) {
            return ((b) create(mBWayComponentState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f24325a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            ff.j jVar = ff.j.f30326a;
            String type = a.this.paymentMethod.getType();
            if (type == null) {
                type = "";
            }
            a.this.analyticsManager.b(jVar.k(type));
            return j0.f45804a;
        }
    }

    public a(v observerRepository, PaymentMethod paymentMethod, OrderRequest orderRequest, ButtonComponentParams componentParams, ff.b analyticsManager, w<MBWayComponentState> submitHandler, mf.d sdkDataProvider) {
        s.i(observerRepository, "observerRepository");
        s.i(paymentMethod, "paymentMethod");
        s.i(componentParams, "componentParams");
        s.i(analyticsManager, "analyticsManager");
        s.i(submitHandler, "submitHandler");
        s.i(sdkDataProvider, "sdkDataProvider");
        this.observerRepository = observerRepository;
        this.paymentMethod = paymentMethod;
        this.order = orderRequest;
        this.componentParams = componentParams;
        this.analyticsManager = analyticsManager;
        this.submitHandler = submitHandler;
        this.sdkDataProvider = sdkDataProvider;
        this.inputData = new MBWayInputData(null, null, 3, null);
        b0<ei.b> b0VarA = r0.a(H());
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        b0<MBWayComponentState> b0VarA2 = r0.a(E(this, null, 1, null));
        this._componentStateFlow = b0VarA2;
        this.componentStateFlow = b0VarA2;
        b0<j> b0VarA3 = r0.a(c.f24327a);
        this._viewFlow = b0VarA3;
        this.viewFlow = b0VarA3;
        this.submitFlow = S();
        this.uiStateFlow = submitHandler.f();
        this.uiEventFlow = submitHandler.e();
        e0(b());
    }

    private final void A(MBWayComponentState componentState) {
        this._componentStateFlow.a(componentState);
    }

    private final MBWayComponentState B(ei.b outputData) {
        return new MBWayComponentState(new PaymentComponentData(new MBWayPaymentMethod(MBWayPaymentMethod.PAYMENT_METHOD_TYPE, this.analyticsManager.a(), d.a.a(this.sdkDataProvider, null, 1, null), outputData.a().b()), this.order, getComponentParams().getAmount(), null, null, null, null, null, null, null, null, null, null, null, 16376, null), outputData.b(), true);
    }

    static /* synthetic */ MBWayComponentState E(a aVar, ei.b bVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bVar = aVar.b();
        }
        return aVar.B(bVar);
    }

    private final ei.b H() {
        String strN1 = r.n1(this.inputData.getLocalPhoneNumber(), '0');
        return new ei.b(this.inputData.getCountryCode() + strN1);
    }

    private final g<MBWayComponentState> S() {
        return i70.i.P(this.submitHandler.d(), new b(null));
    }

    private final void W(o0 coroutineScope) {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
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

    private final void Y() {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onInputDataChanged", null);
        }
        ei.b bVarH = H();
        b0(bVarH);
        e0(bVarH);
    }

    private final void b0(ei.b outputData) {
        this._outputDataFlow.a(outputData);
    }

    public g<MBWayComponentState> J() {
        return this.componentStateFlow;
    }

    public g<MBWayComponentState> L() {
        return this.submitFlow;
    }

    @Override // ol.g
    public boolean T() {
        return o() && getComponentParams().getIsSubmitButtonVisible();
    }

    @Override // di.b
    public void a(l<? super MBWayInputData, j0> update) {
        s.i(update, "update");
        update.invoke(this.inputData);
        Y();
    }

    @Override // di.b
    public ei.b b() {
        return this._outputDataFlow.getValue();
    }

    public void d0() {
        this.observerRepository.b();
    }

    public final void e0(ei.b outputData) {
        s.i(outputData, "outputData");
        A(B(outputData));
    }

    @Override // nf.b
    public void f() {
        d0();
        this.analyticsManager.c(this);
    }

    @Override // di.b
    public CountryModel i() {
        Object next;
        List<CountryModel> listJ = j();
        Iterator<T> it = listJ.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (s.e(((CountryModel) next).getIsoCode(), "PT")) {
                break;
            }
        }
        CountryModel countryModel = (CountryModel) next;
        return countryModel == null ? (CountryModel) u.u0(listJ) : countryModel;
    }

    @Override // di.b
    public List<CountryModel> j() {
        return rl.c.b(rl.c.f65952a, getComponentParams().getShopperLocale(), f24307x, null, 4, null);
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
        this.submitHandler.g(coroutineScope, J());
        W(coroutineScope);
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<MBWayComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(J(), null, L(), lifecycleOwner, coroutineScope, callback);
    }

    @Override // ol.b0
    public g<ol.u> x() {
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
