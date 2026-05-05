package hl;

import al.TwintComponentState;
import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.action.SdkAction;
import com.adyen.checkout.components.core.paymentmethod.TwintPaymentMethod;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ef.v;
import f70.o0;
import i70.b0;
import i70.r0;
import il.TwintComponentParams;
import il.TwintInputData;
import il.TwintOutputData;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import mf.d;
import ol.g;
import ol.j;
import ol.w;
import sf.b;
import x60.r;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: DefaultTwintDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 92\u00020\u00012\u00020\u0002:\u00013BG\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040$H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0016H\u0002¢\u0006\u0004\b'\u0010\u001aJ\u0017\u0010(\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b(\u0010\u0018J9\u0010.\u001a\u00020\u00162\u0006\u0010*\u001a\u00020)2\u0006\u0010\u0015\u001a\u00020\u00142\u0018\u0010-\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040,\u0012\u0004\u0012\u00020\u00160+H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0016H\u0016¢\u0006\u0004\b0\u0010\u001aJ#\u00103\u001a\u00020\u00162\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00160+H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001bH\u0001¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0016H\u0016¢\u0006\u0004\b7\u0010\u001aJ\u000f\u00109\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u000208H\u0016¢\u0006\u0004\b;\u0010:J\u000f\u0010<\u001a\u00020\u0016H\u0016¢\u0006\u0004\b<\u0010\u001aR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010F\u001a\u0004\bG\u0010HR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010M\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00040P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR \u0010W\u001a\b\u0012\u0004\u0012\u00020\u00040$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010&R\u001c\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010X0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010RR\"\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010X0$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bZ\u0010U\u001a\u0004\bT\u0010&R \u0010^\u001a\b\u0012\u0004\u0012\u00020\u00040$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\\\u0010U\u001a\u0004\b]\u0010&¨\u0006_"}, d2 = {"Lhl/a;", "Lhl/e;", "Lol/g;", "Lol/w;", "Lal/e;", "submitHandler", "Lff/b;", "analyticsManager", "Lef/v;", "observerRepository", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "Lil/a;", "componentParams", "Lmf/d;", "sdkDataProvider", "<init>", "(Lol/w;Lff/b;Lef/v;Lcom/adyen/checkout/components/core/PaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lil/a;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", m20.a.f49005b, "(Lf70/o0;)V", "Y", "()V", "Lil/d;", "A", "()Lil/d;", "outputData", "y", "(Lil/d;)Lal/e;", "", "J", "()Ljava/lang/String;", "Li70/g;", i.f21760u, "()Li70/g;", "W", "q", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "b0", "Lil/c;", "update", "a", "(Lz30/l;)V", "d0", "(Lil/d;)V", "l", "", "o", "()Z", "T", "f", "Lol/w;", "b", "Lff/b;", "c", "Lef/v;", "d", "Lcom/adyen/checkout/components/core/PaymentMethod;", "e", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lil/a;", "B", "()Lil/a;", "g", "Lmf/d;", "h", "Lil/c;", "inputData", "i", "Lil/d;", "Li70/b0;", "j", "Li70/b0;", "_componentStateFlow", "k", "Li70/g;", "E", "componentStateFlow", "Lol/j;", "_viewFlow", "m", "viewFlow", "n", i.f21753n, "submitFlow", "twint_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements e, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final w<TwintComponentState> submitHandler;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final v observerRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final PaymentMethod paymentMethod;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final TwintComponentParams componentParams;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final TwintInputData inputData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private TwintOutputData outputData;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final b0<TwintComponentState> _componentStateFlow;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final i70.g<TwintComponentState> componentStateFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final i70.g<j> viewFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final i70.g<TwintComponentState> submitFlow;

    /* JADX INFO: compiled from: DefaultTwintDelegate.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35348a;

        static {
            int[] iArr = new int[df.b.values().length];
            try {
                iArr[df.b.PREFER_NATIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[df.b.PREFER_WEB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f35348a = iArr;
        }
    }

    /* JADX INFO: compiled from: DefaultTwintDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.twint.internal.ui.DefaultTwintDelegate$getTrackedSubmitFlow$1", f = "DefaultTwintDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lal/e;", "it", "Ll30/j0;", "<anonymous>", "(Lal/e;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<TwintComponentState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f35349a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(TwintComponentState twintComponentState, Continuation<? super j0> continuation) {
            return ((c) create(twintComponentState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f35349a != 0) {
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

    public a(w<TwintComponentState> submitHandler, ff.b analyticsManager, v observerRepository, PaymentMethod paymentMethod, OrderRequest orderRequest, TwintComponentParams componentParams, mf.d sdkDataProvider) {
        s.i(submitHandler, "submitHandler");
        s.i(analyticsManager, "analyticsManager");
        s.i(observerRepository, "observerRepository");
        s.i(paymentMethod, "paymentMethod");
        s.i(componentParams, "componentParams");
        s.i(sdkDataProvider, "sdkDataProvider");
        this.submitHandler = submitHandler;
        this.analyticsManager = analyticsManager;
        this.observerRepository = observerRepository;
        this.paymentMethod = paymentMethod;
        this.order = orderRequest;
        this.componentParams = componentParams;
        this.sdkDataProvider = sdkDataProvider;
        this.inputData = new TwintInputData(false, 1, null);
        this.outputData = A();
        b0<TwintComponentState> b0VarA = r0.a(z(this, null, 1, null));
        this._componentStateFlow = b0VarA;
        this.componentStateFlow = b0VarA;
        b0<j> b0VarA2 = r0.a(d.f35366a);
        this._viewFlow = b0VarA2;
        this.viewFlow = b0VarA2;
        this.submitFlow = L();
    }

    private final TwintOutputData A() {
        return new TwintOutputData(this.inputData.getIsStorePaymentSelected());
    }

    private final String J() {
        int i11 = b.f35348a[getComponentParams().getActionHandlingMethod().ordinal()];
        if (i11 == 1) {
            return SdkAction.ACTION_TYPE;
        }
        if (i11 == 2) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final i70.g<TwintComponentState> L() {
        return i70.i.P(this.submitHandler.d(), new c(null));
    }

    private final void S(o0 coroutineScope) {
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

    private final void W() {
        this._viewFlow.a(hl.b.f35351a);
        this.submitHandler.i(this._componentStateFlow.getValue());
    }

    private final void Y() {
        TwintOutputData twintOutputDataA = A();
        this.outputData = twintOutputDataA;
        d0(twintOutputDataA);
    }

    private final TwintComponentState y(TwintOutputData outputData) {
        return new TwintComponentState(new PaymentComponentData(new TwintPaymentMethod(this.paymentMethod.getType(), this.analyticsManager.a(), d.a.a(this.sdkDataProvider, null, 1, null), J(), null, 16, null), this.order, getComponentParams().getAmount(), getComponentParams().getShowStorePaymentField() ? Boolean.valueOf(outputData.getIsStorePaymentSelected()) : null, null, null, null, null, null, null, null, null, null, null, 16368, null), outputData.getIsValid(), true);
    }

    static /* synthetic */ TwintComponentState z(a aVar, TwintOutputData twintOutputData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            twintOutputData = aVar.outputData;
        }
        return aVar.y(twintOutputData);
    }

    @Override // nf.b
    /* JADX INFO: renamed from: B, reason: from getter */
    public TwintComponentParams getComponentParams() {
        return this.componentParams;
    }

    public i70.g<TwintComponentState> E() {
        return this.componentStateFlow;
    }

    public i70.g<TwintComponentState> H() {
        return this.submitFlow;
    }

    @Override // ol.g
    public boolean T() {
        return o() && getComponentParams().getIsSubmitButtonVisible();
    }

    @Override // hl.e
    public void a(l<? super TwintInputData, j0> update) {
        s.i(update, "update");
        update.invoke(this.inputData);
        Y();
    }

    public void b0() {
        this.observerRepository.b();
    }

    public final void d0(TwintOutputData outputData) {
        s.i(outputData, "outputData");
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "updateComponentState", null);
        }
        this._componentStateFlow.a(y(outputData));
    }

    @Override // nf.b
    public void f() {
        b0();
        this.analyticsManager.c(this);
    }

    @Override // ol.d0
    public i70.g<j> k() {
        return this.viewFlow;
    }

    @Override // ol.g
    public void l() {
        if (o()) {
            W();
        }
    }

    @Override // ol.g
    public boolean o() {
        return (this._viewFlow.getValue() instanceof ol.f) && getComponentParams().getShowStorePaymentField();
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        this.submitHandler.g(coroutineScope, E());
        S(coroutineScope);
        if (o()) {
            return;
        }
        W();
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<TwintComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(E(), null, H(), lifecycleOwner, coroutineScope, callback);
    }
}
