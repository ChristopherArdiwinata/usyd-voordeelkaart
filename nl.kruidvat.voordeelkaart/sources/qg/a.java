package qg;

import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import df.o;
import ef.v;
import f70.o0;
import i70.b0;
import i70.g;
import i70.r0;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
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
import pl.CountryModel;
import rg.EContextInputData;
import rg.EContextOutputData;
import sf.b;
import x60.r;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: DefaultEContextDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B\u0081\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012$\u0010\u0018\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00028\u00010\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00028\u00012\b\b\u0002\u0010'\u001a\u00020$H\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020*0,2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.J\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020*0,2\u0006\u0010/\u001a\u00020*H\u0002¢\u0006\u0004\b0\u0010.J%\u00103\u001a\b\u0012\u0004\u0012\u00020*0,2\u0006\u00101\u001a\u00020*2\u0006\u00102\u001a\u00020*H\u0002¢\u0006\u0004\b3\u00104J\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020*0,2\u0006\u00105\u001a\u00020*H\u0002¢\u0006\u0004\b6\u0010.J\u0015\u00108\u001a\b\u0012\u0004\u0012\u00028\u000107H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b:\u0010!J#\u0010>\u001a\u00020\u001f2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u001f0;H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020$H\u0001¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020*H\u0016¢\u0006\u0004\bB\u0010CJ9\u0010H\u001a\u00020\u001f2\u0006\u0010E\u001a\u00020D2\u0006\u0010\u001e\u001a\u00020\u001d2\u0018\u0010G\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010F\u0012\u0004\u0012\u00020\u001f0;H\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u001fH\u0016¢\u0006\u0004\bJ\u0010#J\u000f\u0010K\u001a\u00020\u001fH\u0016¢\u0006\u0004\bK\u0010#J\u000f\u0010L\u001a\u00020\u001fH\u0016¢\u0006\u0004\bL\u0010#J\u0015\u0010O\u001a\b\u0012\u0004\u0012\u00020N0MH\u0016¢\u0006\u0004\bO\u0010PJ\u0011\u0010Q\u001a\u0004\u0018\u00010NH\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0017H\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0017H\u0016¢\u0006\u0004\bU\u0010TR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010VR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001c\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010_R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010`R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR2\u0010\u0018\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00028\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010eR\u0014\u0010g\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010fR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020$0h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR \u0010n\u001a\b\u0012\u0004\u0012\u00020$078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010l\u001a\u0004\bm\u00109R\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00028\u00010h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010jR \u0010s\u001a\b\u0012\u0004\u0012\u00028\u0001078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bq\u0010l\u001a\u0004\br\u00109R\u001c\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010t0h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010jR\"\u0010w\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010t078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bv\u0010l\u001a\u0004\bi\u00109R \u0010y\u001a\b\u0012\u0004\u0012\u00028\u0001078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010l\u001a\u0004\bx\u00109R \u0010|\u001a\b\u0012\u0004\u0012\u00020z078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010l\u001a\u0004\b{\u00109R \u0010\u007f\u001a\b\u0012\u0004\u0012\u00020}078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b~\u0010l\u001a\u0004\b~\u00109R\u0014\u0010'\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010&¨\u0006\u0080\u0001"}, d2 = {"Lqg/a;", "Lcom/adyen/checkout/components/core/paymentmethod/EContextPaymentMethod;", "EContextPaymentMethodT", "Ldf/o;", "EContextComponentStateT", "Lqg/c;", "Lef/v;", "observerRepository", "Lof/e;", "componentParams", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "Lff/b;", "analyticsManager", "Lol/w;", "submitHandler", "Lkotlin/Function0;", "typedPaymentMethodFactory", "Lkotlin/Function3;", "Lcom/adyen/checkout/components/core/PaymentComponentData;", "", "componentStateFactory", "Lmf/d;", "sdkDataProvider", "<init>", "(Lef/v;Lof/e;Lcom/adyen/checkout/components/core/PaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lff/b;Lol/w;Lz30/a;Lz30/q;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", m20.a.f49005b, "(Lf70/o0;)V", "W", "()V", "Lrg/b;", "E", "()Lrg/b;", "outputData", "A", "(Lrg/b;)Ldf/o;", "", EContextPaymentMethod.FIRST_NAME, "Lof/l;", "e0", "(Ljava/lang/String;)Lof/l;", EContextPaymentMethod.LAST_NAME, "f0", "phoneNumber", "countryCode", "g0", "(Ljava/lang/String;Ljava/lang/String;)Lof/l;", "emailAddress", "d0", "Li70/g;", i.f21760u, "()Li70/g;", "q", "Lkotlin/Function1;", "Lrg/a;", "update", "a", "(Lz30/l;)V", "b0", "(Lrg/b;)V", "X", "()Ljava/lang/String;", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "Y", "f", "l", "", "Lpl/h;", "j", "()Ljava/util/List;", "i", "()Lpl/h;", "o", "()Z", "T", "Lef/v;", "b", "Lof/e;", "e", "()Lof/e;", "c", "Lcom/adyen/checkout/components/core/PaymentMethod;", "d", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lff/b;", "Lol/w;", "g", "Lz30/a;", "h", "Lz30/q;", "Lmf/d;", "Lrg/a;", "inputData", "Li70/b0;", "k", "Li70/b0;", "_outputDataFlow", "Li70/g;", "getOutputDataFlow", "outputDataFlow", "m", "_componentStateFlow", "n", i.f21753n, "componentStateFlow", "Lol/j;", "_viewFlow", "p", "viewFlow", "J", "submitFlow", "Lol/v;", "z", "uiStateFlow", "Lol/u;", "x", "uiEventFlow", "econtext_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a<EContextPaymentMethodT extends EContextPaymentMethod, EContextComponentStateT extends o<EContextPaymentMethodT>> implements c<EContextPaymentMethodT, EContextComponentStateT> {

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
    private final w<EContextComponentStateT> submitHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final z30.a<EContextPaymentMethodT> typedPaymentMethodFactory;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final q<PaymentComponentData<EContextPaymentMethodT>, Boolean, Boolean, EContextComponentStateT> componentStateFactory;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final EContextInputData inputData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final b0<EContextOutputData> _outputDataFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final g<EContextOutputData> outputDataFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final b0<EContextComponentStateT> _componentStateFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final g<EContextComponentStateT> componentStateFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final g<j> viewFlow;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final g<EContextComponentStateT> submitFlow;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final g<ol.v> uiStateFlow;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final g<u> uiEventFlow;

    /* JADX INFO: renamed from: qg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultEContextDelegate.kt */
    @f(c = "com.adyen.checkout.econtext.internal.ui.DefaultEContextDelegate$getTrackedSubmitFlow$1", f = "DefaultEContextDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0001H\u008a@"}, d2 = {"Lcom/adyen/checkout/components/core/paymentmethod/EContextPaymentMethod;", "EContextPaymentMethodT", "Ldf/o;", "EContextComponentStateT", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    static final class C0981a extends m implements p<EContextComponentStateT, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a<EContextPaymentMethodT, EContextComponentStateT> f63188b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0981a(a<EContextPaymentMethodT, EContextComponentStateT> aVar, Continuation<? super C0981a> continuation) {
            super(2, continuation);
            this.f63188b = aVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(EContextComponentStateT econtextcomponentstatet, Continuation<? super j0> continuation) {
            return ((C0981a) create(econtextcomponentstatet, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new C0981a(this.f63188b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f63187a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            ff.j jVar = ff.j.f30326a;
            String type = ((a) this.f63188b).paymentMethod.getType();
            if (type == null) {
                type = "";
            }
            ((a) this.f63188b).analyticsManager.b(jVar.k(type));
            return j0.f45804a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(v observerRepository, ButtonComponentParams componentParams, PaymentMethod paymentMethod, OrderRequest orderRequest, ff.b analyticsManager, w<EContextComponentStateT> submitHandler, z30.a<? extends EContextPaymentMethodT> typedPaymentMethodFactory, q<? super PaymentComponentData<EContextPaymentMethodT>, ? super Boolean, ? super Boolean, ? extends EContextComponentStateT> componentStateFactory, mf.d sdkDataProvider) {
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
        this.inputData = new EContextInputData(null, null, null, null, null, 31, null);
        b0<EContextOutputData> b0VarA = r0.a(E());
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        b0<EContextComponentStateT> b0VarA2 = r0.a(B(this, null, 1, null));
        this._componentStateFlow = b0VarA2;
        this.componentStateFlow = b0VarA2;
        b0<j> b0VarA3 = r0.a(b.f63189a);
        this._viewFlow = b0VarA3;
        this.viewFlow = b0VarA3;
        this.submitFlow = L();
        this.uiStateFlow = submitHandler.f();
        this.uiEventFlow = submitHandler.e();
    }

    private final EContextComponentStateT A(EContextOutputData outputData) {
        EContextPaymentMethodT econtextpaymentmethodtInvoke = this.typedPaymentMethodFactory.invoke();
        econtextpaymentmethodtInvoke.setType(X());
        econtextpaymentmethodtInvoke.setCheckoutAttemptId(this.analyticsManager.a());
        econtextpaymentmethodtInvoke.setSdkData(d.a.a(this.sdkDataProvider, null, 1, null));
        econtextpaymentmethodtInvoke.setFirstName(outputData.b().b());
        econtextpaymentmethodtInvoke.setLastName(outputData.c().b());
        econtextpaymentmethodtInvoke.setTelephoneNumber(outputData.d().b());
        econtextpaymentmethodtInvoke.setShopperEmail(outputData.a().b());
        boolean zE = outputData.e();
        return this.componentStateFactory.invoke(new PaymentComponentData<>(econtextpaymentmethodtInvoke, this.order, getComponentParams().getAmount(), null, null, null, null, null, null, null, null, null, null, null, 16376, null), Boolean.valueOf(zE), Boolean.TRUE);
    }

    static /* synthetic */ o B(a aVar, EContextOutputData eContextOutputData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            eContextOutputData = aVar.b();
        }
        return aVar.A(eContextOutputData);
    }

    private final EContextOutputData E() {
        return new EContextOutputData(e0(this.inputData.getFirstName()), f0(this.inputData.getLastName()), g0(this.inputData.getMobileNumber(), this.inputData.getCountryCode()), d0(this.inputData.getEmailAddress()));
    }

    private final g<EContextComponentStateT> L() {
        return i70.i.P(this.submitHandler.d(), new C0981a(this, null));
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
        EContextOutputData eContextOutputDataE = E();
        this._outputDataFlow.a(eContextOutputDataE);
        b0(eContextOutputDataE);
    }

    private final FieldState<String> d0(String emailAddress) {
        return new FieldState<>(emailAddress, (emailAddress.length() <= 0 || !pf.p.f61449a.b(emailAddress)) ? new t.Invalid(mg.c.f49843d, false, 2, null) : t.b.f58004a);
    }

    private final FieldState<String> e0(String firstName) {
        return new FieldState<>(firstName, !r.q0(firstName) ? t.b.f58004a : new t.Invalid(mg.c.f49840a, false, 2, null));
    }

    private final FieldState<String> f0(String lastName) {
        return new FieldState<>(lastName, !r.q0(lastName) ? t.b.f58004a : new t.Invalid(mg.c.f49841b, false, 2, null));
    }

    private final FieldState<String> g0(String phoneNumber, String countryCode) {
        String str = countryCode + r.n1(phoneNumber, '0');
        return new FieldState<>(str, (str.length() <= 0 || !pf.p.f61449a.c(str)) ? new t.Invalid(mg.c.f49842c, false, 2, null) : t.b.f58004a);
    }

    public g<EContextComponentStateT> H() {
        return this.componentStateFlow;
    }

    public g<EContextComponentStateT> J() {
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

    public void Y() {
        this.observerRepository.b();
    }

    @Override // qg.c
    public void a(l<? super EContextInputData, j0> update) {
        s.i(update, "update");
        update.invoke(this.inputData);
        W();
    }

    @Override // qg.c
    public EContextOutputData b() {
        return this._outputDataFlow.getValue();
    }

    public final void b0(EContextOutputData outputData) {
        s.i(outputData, "outputData");
        this._componentStateFlow.a((EContextComponentStateT) A(outputData));
    }

    @Override // nf.b
    public void f() {
        Y();
        this.analyticsManager.c(this);
    }

    @Override // qg.c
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
            if (s.e(((CountryModel) next).getIsoCode(), Locale.JAPAN.getCountry())) {
                break;
            }
        }
        CountryModel countryModel = (CountryModel) next;
        return countryModel == null ? (CountryModel) kotlin.collections.u.u0(listJ) : countryModel;
    }

    @Override // qg.c
    public List<CountryModel> j() {
        return rl.c.b(rl.c.f65952a, getComponentParams().getShopperLocale(), null, null, 6, null);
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
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<EContextComponentStateT>, j0> callback) {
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
