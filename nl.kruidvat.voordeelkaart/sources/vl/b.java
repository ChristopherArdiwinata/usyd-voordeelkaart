package vl;

import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.AppData;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.UPIPaymentMethod;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ef.v;
import f70.o0;
import i70.b0;
import i70.g;
import i70.r0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import mf.d;
import of.ButtonComponentParams;
import of.FieldState;
import of.t;
import ol.j;
import ol.u;
import ol.w;
import sf.b;
import sl.UPIComponentState;
import wl.UPIInputData;
import wl.b;
import wl.c;
import x60.r;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: DefaultUPIDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010$J5\u0010+\u001a\b\u0012\u0004\u0012\u00020)0!2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0!2\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b+\u0010,J\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020-0/2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b0\u00101J)\u00104\u001a\u00020\u001a2\u0006\u00103\u001a\u0002022\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00152\u0006\u00106\u001a\u00020\u001cH\u0002¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u00020\u00032\b\b\u0002\u00106\u001a\u00020\u001cH\u0002¢\u0006\u0004\b9\u0010:J\u0019\u0010;\u001a\u0004\u0018\u00010-2\u0006\u00106\u001a\u00020\u001cH\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u0004\u0018\u00010-2\u0006\u00106\u001a\u00020\u001cH\u0002¢\u0006\u0004\b=\u0010<J\u0019\u0010>\u001a\u0004\u0018\u00010-2\u0006\u00106\u001a\u00020\u001cH\u0002¢\u0006\u0004\b>\u0010<J\u0017\u0010@\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u0003H\u0002¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00030BH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bE\u0010\u0017J9\u0010K\u001a\u00020\u00152\u0006\u0010G\u001a\u00020F2\u0006\u0010\u0014\u001a\u00020\u00132\u0018\u0010J\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030I\u0012\u0004\u0012\u00020\u00150HH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0015H\u0016¢\u0006\u0004\bM\u0010\u0019J#\u0010O\u001a\u00020\u00152\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00150HH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u00152\u0006\u00106\u001a\u00020\u001cH\u0001¢\u0006\u0004\bQ\u00108J\u000f\u0010R\u001a\u00020\u0015H\u0016¢\u0006\u0004\bR\u0010\u0019J\u000f\u0010S\u001a\u00020-H\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0015H\u0016¢\u0006\u0004\bU\u0010\u0019J\u000f\u0010V\u001a\u00020\u001aH\u0016¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u001aH\u0016¢\u0006\u0004\bX\u0010WJ\u000f\u0010Y\u001a\u00020\u0015H\u0016¢\u0006\u0004\bY\u0010\u0019R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010ZR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010c\u001a\u0004\ba\u0010dR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020\u001c0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR \u0010o\u001a\b\u0012\u0004\u0012\u00020\u001c0B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\b]\u0010DR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00030i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010kR \u0010s\u001a\b\u0012\u0004\u0012\u00020\u00030B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u0010n\u001a\u0004\br\u0010DR\u001c\u0010v\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010t0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010kR\"\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010t0B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bw\u0010n\u001a\u0004\bp\u0010DR \u0010z\u001a\b\u0012\u0004\u0012\u00020\u00030B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010n\u001a\u0004\by\u0010DR \u0010}\u001a\b\u0012\u0004\u0012\u00020{0B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010n\u001a\u0004\b|\u0010DR!\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020~0B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010n\u001a\u0004\b\u007f\u0010DR\u0015\u00106\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b[\u0010\u0081\u0001¨\u0006\u0082\u0001"}, d2 = {"Lvl/b;", "Lvl/d;", "Lol/w;", "Lsl/f;", "submitHandler", "Lff/b;", "analyticsManager", "Lef/v;", "observerRepository", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "Lof/e;", "componentParams", "Lmf/d;", "sdkDataProvider", "<init>", "(Lol/w;Lff/b;Lef/v;Lcom/adyen/checkout/components/core/PaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lof/e;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "g0", "(Lf70/o0;)V", "h0", "()V", "", "includeValidationErrors", "Lwl/d;", i.f21760u, "(Z)Lwl/d;", "Lwl/a;", "inputData", "", "Lwl/c;", "B", "(Lwl/a;Lcom/adyen/checkout/components/core/PaymentMethod;)Ljava/util/List;", "Lcom/adyen/checkout/components/core/AppData;", "upiApps", "Lcom/adyen/checkout/core/Environment;", "environment", "Lwl/b;", "selectedUPIIntentItem", "J", "(Ljava/util/List;Lcom/adyen/checkout/core/Environment;Lwl/b;)Ljava/util/List;", "", "virtualPaymentAddress", "Lof/l;", "m0", "(Ljava/lang/String;)Lof/l;", "Lwl/e;", "selectedMode", "k0", "(Lwl/e;Lwl/b;Z)Z", "outputData", "i0", "(Lwl/d;)V", "E", "(Lwl/d;)Lsl/f;", "e0", "(Lwl/d;)Ljava/lang/String;", "Y", "f0", "componentState", "A", "(Lsl/f;)V", "Li70/g;", "d0", "()Li70/g;", "q", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "j0", "update", "a", "(Lz30/l;)V", "l0", "p", "X", "()Ljava/lang/String;", "l", "o", "()Z", "T", "f", "Lol/w;", "b", "Lff/b;", "c", "Lef/v;", "d", "Lcom/adyen/checkout/components/core/PaymentMethod;", "e", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lof/e;", "()Lof/e;", "g", "Lmf/d;", "h", "Lwl/a;", "Li70/b0;", "i", "Li70/b0;", "_outputDataFlow", "j", "Li70/g;", "outputDataFlow", "k", "_componentStateFlow", "W", "componentStateFlow", "Lol/j;", "m", "_viewFlow", "n", "viewFlow", "b0", "submitFlow", "Lol/v;", "z", "uiStateFlow", "Lol/u;", "x", "uiEventFlow", "()Lwl/d;", "upi_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final w<UPIComponentState> submitHandler;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final v observerRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final PaymentMethod paymentMethod;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ButtonComponentParams componentParams;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final UPIInputData inputData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final b0<wl.d> _outputDataFlow;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final g<wl.d> outputDataFlow;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final b0<UPIComponentState> _componentStateFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final g<UPIComponentState> componentStateFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final g<j> viewFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final g<UPIComponentState> submitFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final g<ol.v> uiStateFlow;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final g<u> uiEventFlow;

    /* JADX INFO: compiled from: DefaultUPIDelegate.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f81263a;

        static {
            int[] iArr = new int[wl.e.values().length];
            try {
                iArr[wl.e.INTENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[wl.e.VPA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f81263a = iArr;
        }
    }

    /* JADX INFO: renamed from: vl.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultUPIDelegate.kt */
    @f(c = "com.adyen.checkout.upi.internal.ui.DefaultUPIDelegate$getTrackedSubmitFlow$1", f = "DefaultUPIDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lsl/f;", "it", "Ll30/j0;", "<anonymous>", "(Lsl/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class C1203b extends m implements p<UPIComponentState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f81264a;

        C1203b(Continuation<? super C1203b> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(UPIComponentState uPIComponentState, Continuation<? super j0> continuation) {
            return ((C1203b) create(uPIComponentState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new C1203b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f81264a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            ff.j jVar = ff.j.f30326a;
            String type = b.this.paymentMethod.getType();
            if (type == null) {
                type = "";
            }
            b.this.analyticsManager.b(jVar.k(type));
            return j0.f45804a;
        }
    }

    public b(w<UPIComponentState> submitHandler, ff.b analyticsManager, v observerRepository, PaymentMethod paymentMethod, OrderRequest orderRequest, ButtonComponentParams componentParams, mf.d sdkDataProvider) {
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
        this.inputData = new UPIInputData(null, null, null, 7, null);
        b0<wl.d> b0VarA = r0.a(S(this, false, 1, null));
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        b0<UPIComponentState> b0VarA2 = r0.a(H(this, null, 1, null));
        this._componentStateFlow = b0VarA2;
        this.componentStateFlow = b0VarA2;
        b0<j> b0VarA3 = r0.a(c.f81266a);
        this._viewFlow = b0VarA3;
        this.viewFlow = b0VarA3;
        this.submitFlow = d0();
        this.uiStateFlow = submitHandler.f();
        this.uiEventFlow = submitHandler.e();
    }

    private final void A(UPIComponentState componentState) {
        this._componentStateFlow.a(componentState);
    }

    private final List<wl.c> B(UPIInputData inputData, PaymentMethod paymentMethod) {
        List<AppData> apps = paymentMethod.getApps();
        return (apps == null || apps.isEmpty()) ? kotlin.collections.u.e(c.b.f84311a) : kotlin.collections.u.q(new c.Intent(J(apps, getComponentParams().getEnvironment(), inputData.getSelectedUPIIntentItem())), c.b.f84311a);
    }

    private final UPIComponentState E(wl.d outputData) {
        return new UPIComponentState(new PaymentComponentData(new UPIPaymentMethod(e0(outputData), this.analyticsManager.a(), d.a.a(this.sdkDataProvider, null, 1, null), f0(outputData), Y(outputData)), this.order, getComponentParams().getAmount(), null, null, null, null, null, null, null, null, null, null, null, 16376, null), outputData.f(), true);
    }

    static /* synthetic */ UPIComponentState H(b bVar, wl.d dVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            dVar = bVar.b();
        }
        return bVar.E(dVar);
    }

    private final List<wl.b> J(List<AppData> upiApps, Environment environment, wl.b selectedUPIIntentItem) {
        b.PaymentApp paymentApp = selectedUPIIntentItem instanceof b.PaymentApp ? (b.PaymentApp) selectedUPIIntentItem : null;
        List<b.PaymentApp> listA = vl.a.a(upiApps, environment, paymentApp != null ? paymentApp.getId() : null);
        b.GenericApp genericApp = new b.GenericApp(selectedUPIIntentItem instanceof b.GenericApp);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listA);
        arrayList.add(genericApp);
        return arrayList;
    }

    private final wl.d L(boolean includeValidationErrors) {
        UPIInputData uPIInputData = this.inputData;
        List<wl.c> listB = B(uPIInputData, this.paymentMethod);
        wl.e selectedMode = uPIInputData.getSelectedMode();
        if (selectedMode == null) {
            selectedMode = wl.f.a((wl.c) kotlin.collections.u.s0(listB));
        }
        wl.e eVar = selectedMode;
        return new wl.d(listB, eVar, uPIInputData.getSelectedUPIIntentItem(), k0(eVar, uPIInputData.getSelectedUPIIntentItem(), includeValidationErrors), m0(uPIInputData.getVpaVirtualPaymentAddress()));
    }

    static /* synthetic */ wl.d S(b bVar, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return bVar.L(z11);
    }

    private final String Y(wl.d outputData) {
        if (outputData.getSelectedMode() == wl.e.INTENT) {
            wl.b selectedUPIIntentItem = outputData.getSelectedUPIIntentItem();
            b.PaymentApp paymentApp = selectedUPIIntentItem instanceof b.PaymentApp ? (b.PaymentApp) selectedUPIIntentItem : null;
            if (paymentApp != null) {
                return paymentApp.getId();
            }
        }
        return null;
    }

    private final g<UPIComponentState> d0() {
        return i70.i.P(this.submitHandler.d(), new C1203b(null));
    }

    private final String e0(wl.d outputData) {
        int i11 = a.f81263a[outputData.getSelectedMode().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                return "upi_collect";
            }
            throw new NoWhenBranchMatchedException();
        }
        wl.b selectedUPIIntentItem = outputData.getSelectedUPIIntentItem();
        if ((selectedUPIIntentItem instanceof b.PaymentApp) || (selectedUPIIntentItem instanceof b.GenericApp)) {
            return "upi_intent";
        }
        if (selectedUPIIntentItem == null) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String f0(wl.d outputData) {
        if (a.f81263a[outputData.getSelectedMode().ordinal()] == 2) {
            return outputData.e().b();
        }
        return null;
    }

    private final void g0(o0 coroutineScope) {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = b.class.getName();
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

    private final void h0() {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = b.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onInputDataChanged", null);
        }
        wl.d dVarS = S(this, false, 1, null);
        i0(dVarS);
        l0(dVarS);
    }

    private final void i0(wl.d outputData) {
        this._outputDataFlow.a(outputData);
    }

    private final boolean k0(wl.e selectedMode, wl.b selectedUPIIntentItem, boolean includeValidationErrors) {
        return includeValidationErrors && selectedMode == wl.e.INTENT && selectedUPIIntentItem == null;
    }

    private final FieldState<String> m0(String virtualPaymentAddress) {
        return !r.q0(virtualPaymentAddress) ? new FieldState<>(virtualPaymentAddress, t.b.f58004a) : new FieldState<>(virtualPaymentAddress, new t.Invalid(sl.c.f69233b, false, 2, null));
    }

    @Override // ol.g
    public boolean T() {
        return o() && getComponentParams().getIsSubmitButtonVisible();
    }

    public g<UPIComponentState> W() {
        return this.componentStateFlow;
    }

    @Override // nf.e
    public String X() {
        String type = this.paymentMethod.getType();
        return type == null ? "unknown" : type;
    }

    @Override // vl.d
    public void a(l<? super UPIInputData, j0> update) {
        s.i(update, "update");
        update.invoke(this.inputData);
        h0();
    }

    @Override // vl.d
    public wl.d b() {
        return this._outputDataFlow.getValue();
    }

    public g<UPIComponentState> b0() {
        return this.submitFlow;
    }

    @Override // vl.d
    public g<wl.d> c() {
        return this.outputDataFlow;
    }

    @Override // nf.b
    public void f() {
        j0();
        this.analyticsManager.c(this);
    }

    public void j0() {
        this.observerRepository.b();
    }

    @Override // ol.d0
    public g<j> k() {
        return this.viewFlow;
    }

    @Override // ol.g
    public void l() {
        this.submitHandler.i(this._componentStateFlow.getValue());
    }

    public final void l0(wl.d outputData) {
        s.i(outputData, "outputData");
        A(E(outputData));
    }

    @Override // ol.g
    public boolean o() {
        return this._viewFlow.getValue() instanceof ol.f;
    }

    @Override // vl.d
    public void p() {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = b.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "updating outputData to include validation", null);
        }
        i0(L(true));
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        this.submitHandler.g(coroutineScope, W());
        g0(coroutineScope);
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<UPIComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(W(), null, b0(), lifecycleOwner, coroutineScope, callback);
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
