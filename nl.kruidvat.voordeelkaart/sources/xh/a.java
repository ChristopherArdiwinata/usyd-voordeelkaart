package xh;

import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.Issuer;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.IssuerListPaymentMethod;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import df.o;
import ef.v;
import f70.o0;
import i70.b0;
import i70.g;
import i70.r0;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import mf.d;
import ol.j;
import ol.u;
import ol.w;
import sf.b;
import x60.r;
import xh.b;
import yh.IssuerListComponentParams;
import yh.IssuerListInputData;
import yh.IssuerListOutputData;
import yh.IssuerModel;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: DefaultIssuerListDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 w*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005:\u0001?B\u0081\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012$\u0010\u0018\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00028\u00010\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00010%H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u001fH\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00028\u00012\b\b\u0002\u0010-\u001a\u00020*H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b0\u0010!J9\u00106\u001a\u00020\u001f2\u0006\u00102\u001a\u0002012\u0006\u0010\u001e\u001a\u00020\u001d2\u0018\u00105\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000104\u0012\u0004\u0012\u00020\u001f03H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u001fH\u0016¢\u0006\u0004\b8\u0010)J\u0015\u0010;\u001a\b\u0012\u0004\u0012\u00020:09H\u0016¢\u0006\u0004\b;\u0010<J#\u0010?\u001a\u00020\u001f2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u001f03H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u001fH\u0016¢\u0006\u0004\bA\u0010)J\u0017\u0010B\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020*H\u0001¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0017H\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0017H\u0016¢\u0006\u0004\bI\u0010HJ\u000f\u0010J\u001a\u00020\u001fH\u0016¢\u0006\u0004\bJ\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010KR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001c\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010TR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010UR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010VR2\u0010\u0018\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00028\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010]\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020*0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R \u0010d\u001a\b\u0012\u0004\u0012\u00020*0%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010b\u001a\u0004\bc\u0010'R\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00028\u00010^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010`R \u0010i\u001a\b\u0012\u0004\u0012\u00028\u00010%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bg\u0010b\u001a\u0004\bh\u0010'R\u001c\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010j0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010`R\"\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010j0%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bl\u0010b\u001a\u0004\b_\u0010'R \u0010o\u001a\b\u0012\u0004\u0012\u00028\u00010%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010b\u001a\u0004\bn\u0010'R \u0010r\u001a\b\u0012\u0004\u0012\u00020p0%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u0010b\u001a\u0004\bq\u0010'R \u0010u\u001a\b\u0012\u0004\u0012\u00020s0%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bt\u0010b\u001a\u0004\bt\u0010'R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010,¨\u0006x"}, d2 = {"Lxh/a;", "Lcom/adyen/checkout/components/core/paymentmethod/IssuerListPaymentMethod;", "IssuerListPaymentMethodT", "Ldf/o;", "ComponentStateT", "Lxh/c;", "Lef/v;", "observerRepository", "Lyh/a;", "componentParams", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "Lff/b;", "analyticsManager", "Lol/w;", "submitHandler", "Lkotlin/Function0;", "typedPaymentMethodFactory", "Lkotlin/Function3;", "Lcom/adyen/checkout/components/core/PaymentComponentData;", "", "componentStateFactory", "Lmf/d;", "sdkDataProvider", "<init>", "(Lef/v;Lyh/a;Lcom/adyen/checkout/components/core/PaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lff/b;Lol/w;Lz30/a;Lz30/q;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "Y", "(Lf70/o0;)V", "Lxh/b;", "J", "()Lxh/b;", "Li70/g;", "W", "()Li70/g;", "b0", "()V", "Lyh/d;", "E", "()Lyh/d;", "outputData", "A", "(Lyh/d;)Ldf/o;", "q", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "d0", "", "Lyh/e;", "g", "()Ljava/util/List;", "Lyh/c;", "update", "a", "(Lz30/l;)V", "l", "e0", "(Lyh/d;)V", "", "X", "()Ljava/lang/String;", "o", "()Z", "T", "f", "Lef/v;", "b", "Lyh/a;", "e", "()Lyh/a;", "c", "Lcom/adyen/checkout/components/core/PaymentMethod;", "d", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lff/b;", "Lol/w;", "Lz30/a;", "h", "Lz30/q;", "i", "Lmf/d;", "j", "Lyh/c;", "inputData", "Li70/b0;", "k", "Li70/b0;", "_outputDataFlow", "Li70/g;", "getOutputDataFlow", "outputDataFlow", "m", "_componentStateFlow", "n", i.f21753n, "componentStateFlow", "Lol/j;", "_viewFlow", "p", "viewFlow", m20.a.f49005b, "submitFlow", "Lol/v;", "z", "uiStateFlow", "Lol/u;", "x", "uiEventFlow", i.f21760u, "y", "issuer-list_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a<IssuerListPaymentMethodT extends IssuerListPaymentMethod, ComponentStateT extends o<IssuerListPaymentMethodT>> implements xh.c<IssuerListPaymentMethodT, ComponentStateT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final IssuerListComponentParams componentParams;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final PaymentMethod paymentMethod;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final w<ComponentStateT> submitHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final z30.a<IssuerListPaymentMethodT> typedPaymentMethodFactory;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final q<PaymentComponentData<IssuerListPaymentMethodT>, Boolean, Boolean, ComponentStateT> componentStateFactory;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final IssuerListInputData inputData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final b0<IssuerListOutputData> _outputDataFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final g<IssuerListOutputData> outputDataFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final b0<ComponentStateT> _componentStateFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final g<ComponentStateT> componentStateFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final g<j> viewFlow;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final g<ComponentStateT> submitFlow;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final g<ol.v> uiStateFlow;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final g<u> uiEventFlow;

    /* JADX INFO: compiled from: DefaultIssuerListDelegate.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f87440a;

        static {
            int[] iArr = new int[th.a.values().length];
            try {
                iArr[th.a.RECYCLER_VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[th.a.SPINNER_VIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f87440a = iArr;
        }
    }

    /* JADX INFO: compiled from: DefaultIssuerListDelegate.kt */
    @f(c = "com.adyen.checkout.issuerlist.internal.ui.DefaultIssuerListDelegate$getTrackedSubmitFlow$1", f = "DefaultIssuerListDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0001H\u008a@"}, d2 = {"Lcom/adyen/checkout/components/core/paymentmethod/IssuerListPaymentMethod;", "IssuerListPaymentMethodT", "Ldf/o;", "ComponentStateT", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<ComponentStateT, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f87441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a<IssuerListPaymentMethodT, ComponentStateT> f87442b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(a<IssuerListPaymentMethodT, ComponentStateT> aVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f87442b = aVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ComponentStateT componentstatet, Continuation<? super j0> continuation) {
            return ((c) create(componentstatet, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f87442b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f87441a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            ff.j jVar = ff.j.f30326a;
            String type = ((a) this.f87442b).paymentMethod.getType();
            if (type == null) {
                type = "";
            }
            ((a) this.f87442b).analyticsManager.b(jVar.k(type));
            return j0.f45804a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(v observerRepository, IssuerListComponentParams componentParams, PaymentMethod paymentMethod, OrderRequest orderRequest, ff.b analyticsManager, w<ComponentStateT> submitHandler, z30.a<? extends IssuerListPaymentMethodT> typedPaymentMethodFactory, q<? super PaymentComponentData<IssuerListPaymentMethodT>, ? super Boolean, ? super Boolean, ? extends ComponentStateT> componentStateFactory, mf.d sdkDataProvider) {
        s.i(observerRepository, "observerRepository");
        s.i(componentParams, "componentParams");
        s.i(paymentMethod, "paymentMethod");
        s.i(analyticsManager, "analyticsManager");
        s.i(submitHandler, "submitHandler");
        s.i(typedPaymentMethodFactory, "typedPaymentMethodFactory");
        s.i(componentStateFactory, "componentStateFactory");
        s.i(sdkDataProvider, "sdkDataProvider");
        this.observerRepository = observerRepository;
        this.componentParams = componentParams;
        this.paymentMethod = paymentMethod;
        this.order = orderRequest;
        this.analyticsManager = analyticsManager;
        this.submitHandler = submitHandler;
        this.typedPaymentMethodFactory = typedPaymentMethodFactory;
        this.componentStateFactory = componentStateFactory;
        this.sdkDataProvider = sdkDataProvider;
        this.inputData = new IssuerListInputData(null, 1, null);
        b0<IssuerListOutputData> b0VarA = r0.a(E());
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        b0<ComponentStateT> b0VarA2 = r0.a(B(this, null, 1, null));
        this._componentStateFlow = b0VarA2;
        this.componentStateFlow = b0VarA2;
        b0<j> b0VarA3 = r0.a(J());
        this._viewFlow = b0VarA3;
        this.viewFlow = b0VarA3;
        this.submitFlow = W();
        this.uiStateFlow = submitHandler.f();
        this.uiEventFlow = submitHandler.e();
    }

    private final ComponentStateT A(IssuerListOutputData outputData) {
        IssuerListPaymentMethodT issuerlistpaymentmethodtInvoke = this.typedPaymentMethodFactory.invoke();
        issuerlistpaymentmethodtInvoke.setType(X());
        issuerlistpaymentmethodtInvoke.setCheckoutAttemptId(this.analyticsManager.a());
        issuerlistpaymentmethodtInvoke.setSdkData(d.a.a(this.sdkDataProvider, null, 1, null));
        IssuerModel selectedIssuer = outputData.getSelectedIssuer();
        String id2 = selectedIssuer != null ? selectedIssuer.getId() : null;
        if (id2 == null) {
            id2 = "";
        }
        issuerlistpaymentmethodtInvoke.setIssuer(id2);
        return this.componentStateFactory.invoke(new PaymentComponentData<>(issuerlistpaymentmethodtInvoke, this.order, getComponentParams().getAmount(), null, null, null, null, null, null, null, null, null, null, null, 16376, null), Boolean.valueOf(outputData.getIsValid()), Boolean.TRUE);
    }

    static /* synthetic */ o B(a aVar, IssuerListOutputData issuerListOutputData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            issuerListOutputData = aVar.L();
        }
        return aVar.A(issuerListOutputData);
    }

    private final IssuerListOutputData E() {
        return new IssuerListOutputData(this.inputData.getSelectedIssuer());
    }

    private final xh.b J() {
        int i11 = b.f87440a[getComponentParams().getViewType().ordinal()];
        if (i11 == 1) {
            return b.a.f87444b;
        }
        if (i11 == 2) {
            return b.C1293b.f87445b;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final g<ComponentStateT> W() {
        return i70.i.P(this.submitHandler.d(), new c(this, null));
    }

    private final void Y(o0 coroutineScope) {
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

    private final void b0() {
        IssuerListOutputData issuerListOutputDataE = E();
        this._outputDataFlow.a(issuerListOutputDataE);
        e0(issuerListOutputDataE);
        ff.j jVar = ff.j.f30326a;
        String type = this.paymentMethod.getType();
        if (type == null) {
            type = "";
        }
        IssuerModel selectedIssuer = issuerListOutputDataE.getSelectedIssuer();
        String name = selectedIssuer != null ? selectedIssuer.getName() : null;
        this.analyticsManager.b(ff.j.j(jVar, type, "list", name == null ? "" : name, null, 8, null));
    }

    public g<ComponentStateT> H() {
        return this.componentStateFlow;
    }

    public IssuerListOutputData L() {
        return this._outputDataFlow.getValue();
    }

    public g<ComponentStateT> S() {
        return this.submitFlow;
    }

    @Override // ol.g
    public boolean T() {
        return o() && getComponentParams().getIsSubmitButtonVisible();
    }

    @Override // nf.e
    public String X() {
        String type = this.paymentMethod.getType();
        return type == null ? "unknown" : type;
    }

    @Override // xh.c
    public void a(l<? super IssuerListInputData, j0> update) {
        s.i(update, "update");
        update.invoke(this.inputData);
        b0();
    }

    public void d0() {
        this.observerRepository.b();
    }

    public final void e0(IssuerListOutputData outputData) {
        s.i(outputData, "outputData");
        this._componentStateFlow.a((ComponentStateT) A(outputData));
    }

    @Override // nf.b
    public void f() {
        d0();
        this.analyticsManager.c(this);
    }

    @Override // xh.c
    public List<IssuerModel> g() {
        List<IssuerModel> listB;
        List<Issuer> issuers = this.paymentMethod.getIssuers();
        return (issuers == null || (listB = e.b(issuers, getComponentParams().getEnvironment())) == null) ? e.a(this.paymentMethod.getDetails(), getComponentParams().getEnvironment()) : listB;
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
        Y(coroutineScope);
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<ComponentStateT>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(H(), null, S(), lifecycleOwner, coroutineScope, callback);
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
    public IssuerListComponentParams getComponentParams() {
        return this.componentParams;
    }
}
