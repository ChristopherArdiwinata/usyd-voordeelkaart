package ui;

import android.content.Context;
import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.Issuer;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.IssuerListPaymentMethod;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import df.o;
import f70.o0;
import i70.b0;
import i70.r0;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import mf.d;
import of.ButtonComponentParams;
import ol.j;
import ol.u;
import ol.v;
import ol.w;
import sf.b;
import vi.OnlineBankingInputData;
import vi.OnlineBankingModel;
import vi.OnlineBankingOutputData;
import x60.r;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: DefaultOnlineBankingDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B\u0091\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\u0012$\u0010\u001c\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00028\u00010\u0019\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u00028\u00012\b\b\u0002\u0010+\u001a\u00020(H\u0002¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00010.H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b1\u0010%J9\u00107\u001a\u00020#2\u0006\u00103\u001a\u0002022\u0006\u0010\"\u001a\u00020!2\u0018\u00106\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000105\u0012\u0004\u0012\u00020#04H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020#H\u0016¢\u0006\u0004\b9\u0010'J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0013H\u0016¢\u0006\u0004\b>\u0010?J#\u0010B\u001a\u00020#2\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020#04H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020#2\u0006\u0010+\u001a\u00020(H\u0001¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020#2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020#H\u0016¢\u0006\u0004\bJ\u0010'J\u000f\u0010K\u001a\u00020\u001bH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u001bH\u0016¢\u0006\u0004\bM\u0010LJ\u000f\u0010N\u001a\u00020#H\u0016¢\u0006\u0004\bN\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010OR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001c\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bV\u0010XR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010YR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010ZR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R2\u0010\u001c\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00028\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010d\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010cR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020(0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00028\u00010e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010gR \u0010m\u001a\b\u0012\u0004\u0012\u00028\u00010.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010k\u001a\u0004\bl\u00100R\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020o0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR \u0010t\u001a\b\u0012\u0004\u0012\u00020o0.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010k\u001a\u0004\bs\u00100R\u001c\u0010v\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010u0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010gR\"\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010u0.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bw\u0010k\u001a\u0004\ba\u00100R \u0010{\u001a\b\u0012\u0004\u0012\u00028\u00010.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\by\u0010k\u001a\u0004\bz\u00100R \u0010~\u001a\b\u0012\u0004\u0012\u00020|0.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010k\u001a\u0004\b}\u00100R\"\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f0.8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0080\u0001\u0010k\u001a\u0004\bw\u00100R\u0014\u0010+\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010*¨\u0006\u0082\u0001"}, d2 = {"Lui/a;", "Lcom/adyen/checkout/components/core/paymentmethod/IssuerListPaymentMethod;", "IssuerListPaymentMethodT", "Ldf/o;", "ComponentStateT", "Lui/c;", "Lef/v;", "observerRepository", "Lrl/i;", "pdfOpener", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "Lof/e;", "componentParams", "Lff/b;", "analyticsManager", "", "termsAndConditionsUrl", "Lol/w;", "submitHandler", "Lkotlin/Function0;", "paymentMethodFactory", "Lkotlin/Function3;", "Lcom/adyen/checkout/components/core/PaymentComponentData;", "", "componentStateFactory", "Lmf/d;", "sdkDataProvider", "<init>", "(Lef/v;Lrl/i;Lcom/adyen/checkout/components/core/PaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lof/e;Lff/b;Ljava/lang/String;Lol/w;Lz30/a;Lz30/q;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", m20.a.f49005b, "(Lf70/o0;)V", "W", "()V", "Lvi/c;", "E", "()Lvi/c;", "outputData", "A", "(Lvi/c;)Ldf/o;", "Li70/g;", i.f21760u, "()Li70/g;", "q", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "Y", "", "Lvi/b;", "g", "()Ljava/util/List;", "X", "()Ljava/lang/String;", "Lvi/a;", "update", "a", "(Lz30/l;)V", "b0", "(Lvi/c;)V", "Landroid/content/Context;", "context", "U", "(Landroid/content/Context;)V", "l", "o", "()Z", "T", "f", "Lef/v;", "b", "Lrl/i;", "c", "Lcom/adyen/checkout/components/core/PaymentMethod;", "d", "Lcom/adyen/checkout/components/core/OrderRequest;", "e", "Lof/e;", "()Lof/e;", "Lff/b;", "Ljava/lang/String;", "h", "Lol/w;", "i", "Lz30/a;", "j", "Lz30/q;", "k", "Lmf/d;", "Lvi/a;", "inputData", "Li70/b0;", "m", "Li70/b0;", "_outputDataFlow", "n", "_componentStateFlow", "Li70/g;", i.f21753n, "componentStateFlow", "Lh70/g;", "Lcom/adyen/checkout/core/exception/CheckoutException;", "p", "Lh70/g;", "exceptionChannel", "w", "exceptionFlow", "Lol/j;", "_viewFlow", "x", "viewFlow", "y", "J", "submitFlow", "Lol/v;", "z", "uiStateFlow", "Lol/u;", "B", "uiEventFlow", "online-banking-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a<IssuerListPaymentMethodT extends IssuerListPaymentMethod, ComponentStateT extends o<IssuerListPaymentMethodT>> implements c<IssuerListPaymentMethodT, ComponentStateT> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final i70.g<v> uiStateFlow;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final i70.g<u> uiEventFlow;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ef.v observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final rl.i pdfOpener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final PaymentMethod paymentMethod;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ButtonComponentParams componentParams;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String termsAndConditionsUrl;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final w<ComponentStateT> submitHandler;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final z30.a<IssuerListPaymentMethodT> paymentMethodFactory;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final q<PaymentComponentData<IssuerListPaymentMethodT>, Boolean, Boolean, ComponentStateT> componentStateFactory;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final OnlineBankingInputData inputData;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final b0<OnlineBankingOutputData> _outputDataFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final b0<ComponentStateT> _componentStateFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final i70.g<ComponentStateT> componentStateFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final h70.g<CheckoutException> exceptionChannel;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final i70.g<CheckoutException> exceptionFlow;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final i70.g<j> viewFlow;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final i70.g<ComponentStateT> submitFlow;

    /* JADX INFO: renamed from: ui.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultOnlineBankingDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.onlinebankingcore.internal.ui.DefaultOnlineBankingDelegate$getTrackedSubmitFlow$1", f = "DefaultOnlineBankingDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0001H\u008a@"}, d2 = {"Lcom/adyen/checkout/components/core/paymentmethod/IssuerListPaymentMethod;", "IssuerListPaymentMethodT", "Ldf/o;", "ComponentStateT", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    static final class C1136a extends m implements p<ComponentStateT, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f76198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a<IssuerListPaymentMethodT, ComponentStateT> f76199b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1136a(a<IssuerListPaymentMethodT, ComponentStateT> aVar, Continuation<? super C1136a> continuation) {
            super(2, continuation);
            this.f76199b = aVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ComponentStateT componentstatet, Continuation<? super j0> continuation) {
            return ((C1136a) create(componentstatet, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new C1136a(this.f76199b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f76198a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            ff.j jVar = ff.j.f30326a;
            String type = ((a) this.f76199b).paymentMethod.getType();
            if (type == null) {
                type = "";
            }
            ((a) this.f76199b).analyticsManager.b(jVar.k(type));
            return j0.f45804a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(ef.v observerRepository, rl.i pdfOpener, PaymentMethod paymentMethod, OrderRequest orderRequest, ButtonComponentParams componentParams, ff.b analyticsManager, String termsAndConditionsUrl, w<ComponentStateT> submitHandler, z30.a<? extends IssuerListPaymentMethodT> paymentMethodFactory, q<? super PaymentComponentData<IssuerListPaymentMethodT>, ? super Boolean, ? super Boolean, ? extends ComponentStateT> componentStateFactory, mf.d sdkDataProvider) {
        s.i(observerRepository, "observerRepository");
        s.i(pdfOpener, "pdfOpener");
        s.i(paymentMethod, "paymentMethod");
        s.i(componentParams, "componentParams");
        s.i(analyticsManager, "analyticsManager");
        s.i(termsAndConditionsUrl, "termsAndConditionsUrl");
        s.i(submitHandler, "submitHandler");
        s.i(paymentMethodFactory, "paymentMethodFactory");
        s.i(componentStateFactory, "componentStateFactory");
        s.i(sdkDataProvider, "sdkDataProvider");
        this.observerRepository = observerRepository;
        this.pdfOpener = pdfOpener;
        this.paymentMethod = paymentMethod;
        this.order = orderRequest;
        this.componentParams = componentParams;
        this.analyticsManager = analyticsManager;
        this.termsAndConditionsUrl = termsAndConditionsUrl;
        this.submitHandler = submitHandler;
        this.paymentMethodFactory = paymentMethodFactory;
        this.componentStateFactory = componentStateFactory;
        this.sdkDataProvider = sdkDataProvider;
        this.inputData = new OnlineBankingInputData(null, 1, null);
        b0<OnlineBankingOutputData> b0VarA = r0.a(E());
        this._outputDataFlow = b0VarA;
        b0<ComponentStateT> b0VarA2 = r0.a(B(this, null, 1, null));
        this._componentStateFlow = b0VarA2;
        this.componentStateFlow = b0VarA2;
        h70.g<CheckoutException> gVarA = pf.c.a();
        this.exceptionChannel = gVarA;
        this.exceptionFlow = i70.i.S(gVarA);
        b0<j> b0VarA3 = r0.a(b.f76200a);
        this._viewFlow = b0VarA3;
        this.viewFlow = b0VarA3;
        this.submitFlow = L();
        this.uiStateFlow = submitHandler.f();
        this.uiEventFlow = submitHandler.e();
        OnlineBankingOutputData onlineBankingOutputData = new OnlineBankingOutputData(null, 1, null);
        b0VarA.a(onlineBankingOutputData);
        b0(onlineBankingOutputData);
    }

    private final ComponentStateT A(OnlineBankingOutputData outputData) {
        IssuerListPaymentMethodT issuerlistpaymentmethodtInvoke = this.paymentMethodFactory.invoke();
        issuerlistpaymentmethodtInvoke.setType(X());
        issuerlistpaymentmethodtInvoke.setCheckoutAttemptId(this.analyticsManager.a());
        issuerlistpaymentmethodtInvoke.setSdkData(d.a.a(this.sdkDataProvider, null, 1, null));
        OnlineBankingModel selectedIssuer = outputData.getSelectedIssuer();
        issuerlistpaymentmethodtInvoke.setIssuer(selectedIssuer != null ? selectedIssuer.getId() : null);
        return this.componentStateFactory.invoke(new PaymentComponentData<>(issuerlistpaymentmethodtInvoke, this.order, getComponentParams().getAmount(), null, null, null, null, null, null, null, null, null, null, null, 16376, null), Boolean.valueOf(outputData.c()), Boolean.TRUE);
    }

    static /* synthetic */ o B(a aVar, OnlineBankingOutputData onlineBankingOutputData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            onlineBankingOutputData = aVar.b();
        }
        return aVar.A(onlineBankingOutputData);
    }

    private final OnlineBankingOutputData E() {
        return new OnlineBankingOutputData(this.inputData.getSelectedIssuer());
    }

    private final i70.g<ComponentStateT> L() {
        return i70.i.P(this.submitHandler.d(), new C1136a(this, null));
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
        OnlineBankingOutputData onlineBankingOutputDataE = E();
        this._outputDataFlow.a(onlineBankingOutputDataE);
        b0(onlineBankingOutputDataE);
    }

    public i70.g<ComponentStateT> H() {
        return this.componentStateFlow;
    }

    public i70.g<ComponentStateT> J() {
        return this.submitFlow;
    }

    @Override // ol.g
    public boolean T() {
        return o() && getComponentParams().getIsSubmitButtonVisible();
    }

    @Override // ui.c
    public void U(Context context) {
        s.i(context, "context");
        try {
            this.pdfOpener.a(context, this.termsAndConditionsUrl);
        } catch (IllegalStateException e11) {
            h70.g<CheckoutException> gVar = this.exceptionChannel;
            String message = e11.getMessage();
            if (message == null) {
                message = "";
            }
            gVar.a(new CheckoutException(message, e11.getCause()));
        }
    }

    @Override // nf.e
    public String X() {
        String type = this.paymentMethod.getType();
        return type == null ? "unknown" : type;
    }

    public void Y() {
        this.observerRepository.b();
    }

    @Override // ui.c
    public void a(l<? super OnlineBankingInputData, j0> update) {
        s.i(update, "update");
        update.invoke(this.inputData);
        W();
    }

    @Override // ui.c
    public OnlineBankingOutputData b() {
        return this._outputDataFlow.getValue();
    }

    public final void b0(OnlineBankingOutputData outputData) {
        s.i(outputData, "outputData");
        this._componentStateFlow.a((ComponentStateT) A(outputData));
    }

    @Override // nf.b
    public void f() {
        Y();
        this.analyticsManager.c(this);
    }

    @Override // ui.c
    public List<OnlineBankingModel> g() {
        List<OnlineBankingModel> listB;
        List<Issuer> issuers = this.paymentMethod.getIssuers();
        return (issuers == null || (listB = wi.a.b(issuers)) == null) ? wi.a.a(this.paymentMethod.getDetails()) : listB;
    }

    @Override // ol.d0
    public i70.g<j> k() {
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
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<ComponentStateT>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(H(), w(), J(), lifecycleOwner, coroutineScope, callback);
    }

    public i70.g<CheckoutException> w() {
        return this.exceptionFlow;
    }

    @Override // ol.b0
    public i70.g<u> x() {
        return this.uiEventFlow;
    }

    @Override // ol.b0
    public i70.g<v> z() {
        return this.uiStateFlow;
    }

    @Override // nf.b
    /* JADX INFO: renamed from: e, reason: from getter */
    public ButtonComponentParams getComponentParams() {
        return this.componentParams;
    }
}
