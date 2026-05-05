package af;

import androidx.view.LifecycleOwner;
import app.cash.paykit.core.exceptions.CashAppPayIntegrationException;
import app.cash.paykit.core.models.response.CustomerProfile;
import app.cash.paykit.core.models.response.CustomerResponseData;
import app.cash.paykit.core.models.response.Grant;
import app.cash.paykit.core.models.response.GrantType;
import app.cash.paykit.core.models.sdk.CashAppPayCurrency;
import bf.CashAppPayAuthorizationData;
import bf.CashAppPayComponentParams;
import bf.CashAppPayInputData;
import bf.CashAppPayOnFileData;
import bf.CashAppPayOneTimeData;
import bf.CashAppPayOutputData;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.CashAppPayPaymentMethod;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ef.v;
import f70.k;
import f70.k0;
import f70.o0;
import hb.a;
import hb.f;
import i70.b0;
import i70.r0;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import mf.d;
import ol.j;
import ol.w;
import qb.a;
import sf.b;
import x60.r;
import xe.CashAppPayComponentState;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: DefaultCashAppPayDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BY\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u00020\u00052\b\b\u0002\u0010&\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050)H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u001eH\u0002¢\u0006\u0004\b,\u0010\"J\u0011\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b.\u0010/J\u0019\u00101\u001a\u0004\u0018\u0001002\u0006\u0010&\u001a\u00020#H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00106\u001a\u0002052\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u001eH\u0002¢\u0006\u0004\b8\u0010\"J\u0017\u00109\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b9\u0010 J9\u0010?\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020:2\u0006\u0010\u001d\u001a\u00020\u001c2\u0018\u0010>\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050=\u0012\u0004\u0012\u00020\u001e0<H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u001eH\u0016¢\u0006\u0004\bA\u0010\"J#\u0010D\u001a\u00020\u001e2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u001e0<H\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020#H\u0001¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u001eH\u0016¢\u0006\u0004\bH\u0010\"J\u0017\u0010K\u001a\u00020\u001e2\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020MH\u0016¢\u0006\u0004\bP\u0010OJ\u000f\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u001eH\u0016¢\u0006\u0004\bT\u0010\"R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010UR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010^\u001a\u0004\b_\u0010`R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010cR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010h\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00050k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010lR \u0010q\u001a\b\u0012\u0004\u0012\u00020\u00050)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010+R\u001c\u0010t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010r0k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010lR\"\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010r0)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010o\u001a\u0004\bi\u0010+R\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020w0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u001d\u0010|\u001a\b\u0012\u0004\u0012\u00020w0)8\u0006¢\u0006\f\n\u0004\b9\u0010o\u001a\u0004\b{\u0010+R \u0010~\u001a\b\u0012\u0004\u0012\u00020\u00050)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010o\u001a\u0004\b}\u0010+R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0019\u0010\u0084\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0016\u0010\u001d\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001¨\u0006\u0087\u0001"}, d2 = {"Laf/e;", "Laf/c;", "Lol/g;", "Lhb/e;", "Lol/w;", "Lxe/b;", "submitHandler", "Lff/b;", "analyticsManager", "Lef/v;", "observerRepository", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "Lbf/b;", "componentParams", "Lhb/b;", "cashAppPayFactory", "Lf70/k0;", "coroutineDispatcher", "Lmf/d;", "sdkDataProvider", "<init>", "(Lol/w;Lff/b;Lef/v;Lcom/adyen/checkout/components/core/PaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lbf/b;Lhb/b;Lf70/k0;Lmf/d;)V", "Lhb/a;", "f0", "()Lhb/a;", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "g0", "(Lf70/o0;)V", "i0", "()V", "Lbf/g;", "J", "()Lbf/g;", "outputData", "E", "(Lbf/g;)Lxe/b;", "Li70/g;", "e0", "()Li70/g;", "h0", "Lqb/a$b;", "b0", "()Lqb/a$b;", "Lqb/a$a;", "Y", "(Lbf/g;)Lqb/a$a;", "Lapp/cash/paykit/core/models/response/CustomerResponseData;", "customerResponseData", "Lbf/a;", "B", "(Lapp/cash/paykit/core/models/response/CustomerResponseData;)Lbf/a;", "k0", "q", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "j0", "Lbf/d;", "update", "a", "(Lz30/l;)V", "l0", "(Lbf/g;)V", "l", "Lhb/f;", "newState", "h", "(Lhb/f;)V", "", "o", "()Z", "T", "", "X", "()Ljava/lang/String;", "f", "Lol/w;", "b", "Lff/b;", "c", "Lef/v;", "d", "Lcom/adyen/checkout/components/core/PaymentMethod;", "e", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lbf/b;", i.f21760u, "()Lbf/b;", "g", "Lhb/b;", "Lf70/k0;", "i", "Lmf/d;", "j", "Lbf/d;", "inputData", "k", "Lbf/g;", "Li70/b0;", "Li70/b0;", "_componentStateFlow", "m", "Li70/g;", m20.a.f49005b, "componentStateFlow", "Lol/j;", "n", "_viewFlow", "viewFlow", "Lh70/g;", "Lcom/adyen/checkout/core/exception/CheckoutException;", "p", "Lh70/g;", "exceptionChannel", "getExceptionFlow", "exceptionFlow", "d0", "submitFlow", "x", "Lf70/o0;", "_coroutineScope", "y", "Lhb/a;", "cashAppPay", "W", "()Lf70/o0;", "cashapppay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements af.c, ol.g, hb.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final w<CashAppPayComponentState> submitHandler;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final v observerRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final PaymentMethod paymentMethod;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final CashAppPayComponentParams componentParams;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final hb.b cashAppPayFactory;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final k0 coroutineDispatcher;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final CashAppPayInputData inputData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private CashAppPayOutputData outputData;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final b0<CashAppPayComponentState> _componentStateFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final i70.g<CashAppPayComponentState> componentStateFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final i70.g<j> viewFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final h70.g<CheckoutException> exceptionChannel;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final i70.g<CheckoutException> exceptionFlow;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final i70.g<CashAppPayComponentState> submitFlow;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private o0 _coroutineScope;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private hb.a cashAppPay;

    /* JADX INFO: compiled from: DefaultCashAppPayDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbf/d;", "Ll30/j0;", "a", "(Lbf/d;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements l<CashAppPayInputData, j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ hb.f f2072c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(hb.f fVar) {
            super(1);
            this.f2072c = fVar;
        }

        public final void a(CashAppPayInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.c(e.this.B(((f.a) this.f2072c).getResponseData()));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CashAppPayInputData cashAppPayInputData) {
            a(cashAppPayInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultCashAppPayDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.cashapppay.internal.ui.DefaultCashAppPayDelegate$getTrackedSubmitFlow$1", f = "DefaultCashAppPayDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lxe/b;", "it", "Ll30/j0;", "<anonymous>", "(Lxe/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends m implements p<CashAppPayComponentState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2073a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CashAppPayComponentState cashAppPayComponentState, Continuation<? super j0> continuation) {
            return ((b) create(cashAppPayComponentState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return e.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f2073a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            ff.j jVar = ff.j.f30326a;
            String type = e.this.paymentMethod.getType();
            if (type == null) {
                type = "";
            }
            e.this.analyticsManager.b(jVar.k(type));
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultCashAppPayDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.cashapppay.internal.ui.DefaultCashAppPayDelegate$initiatePayment$1", f = "DefaultCashAppPayDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2075a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List<qb.a> f2077c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(List<? extends qb.a> list, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f2077c = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return e.this.new c(this.f2077c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f2075a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            hb.a aVar = e.this.cashAppPay;
            if (aVar == null) {
                s.y("cashAppPay");
                aVar = null;
            }
            a.C0487a.a(aVar, this.f2077c, e.this.getComponentParams().getReturnUrl(), null, 4, null);
            return j0.f45804a;
        }
    }

    public e(w<CashAppPayComponentState> submitHandler, ff.b analyticsManager, v observerRepository, PaymentMethod paymentMethod, OrderRequest orderRequest, CashAppPayComponentParams componentParams, hb.b cashAppPayFactory, k0 coroutineDispatcher, mf.d sdkDataProvider) {
        s.i(submitHandler, "submitHandler");
        s.i(analyticsManager, "analyticsManager");
        s.i(observerRepository, "observerRepository");
        s.i(paymentMethod, "paymentMethod");
        s.i(componentParams, "componentParams");
        s.i(cashAppPayFactory, "cashAppPayFactory");
        s.i(coroutineDispatcher, "coroutineDispatcher");
        s.i(sdkDataProvider, "sdkDataProvider");
        this.submitHandler = submitHandler;
        this.analyticsManager = analyticsManager;
        this.observerRepository = observerRepository;
        this.paymentMethod = paymentMethod;
        this.order = orderRequest;
        this.componentParams = componentParams;
        this.cashAppPayFactory = cashAppPayFactory;
        this.coroutineDispatcher = coroutineDispatcher;
        this.sdkDataProvider = sdkDataProvider;
        this.inputData = new CashAppPayInputData(false, null, 3, null);
        this.outputData = J();
        b0<CashAppPayComponentState> b0VarA = r0.a(H(this, null, 1, null));
        this._componentStateFlow = b0VarA;
        this.componentStateFlow = b0VarA;
        b0<j> b0VarA2 = r0.a(af.b.f2047a);
        this._viewFlow = b0VarA2;
        this.viewFlow = b0VarA2;
        h70.g<CheckoutException> gVarA = pf.c.a();
        this.exceptionChannel = gVarA;
        this.exceptionFlow = i70.i.S(gVarA);
        this.submitFlow = e0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CashAppPayAuthorizationData B(CustomerResponseData customerResponseData) {
        CashAppPayOnFileData cashAppPayOnFileData;
        Object next;
        Object next2;
        ob.a cashTag;
        List<Grant> listG = customerResponseData.g();
        if (listG == null) {
            listG = kotlin.collections.u.n();
        }
        Iterator<T> it = listG.iterator();
        while (true) {
            cashAppPayOnFileData = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Grant) next).getType() == GrantType.ONE_TIME) {
                break;
            }
        }
        Grant grant = (Grant) next;
        CashAppPayOneTimeData cashAppPayOneTimeData = grant != null ? new CashAppPayOneTimeData(grant.getId(), grant.getCustomerId()) : null;
        Iterator<T> it2 = listG.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            if (((Grant) next2).getType() == GrantType.EXTENDED) {
                break;
            }
        }
        Grant grant2 = (Grant) next2;
        if (grant2 != null) {
            String id2 = grant2.getId();
            CustomerProfile customerProfile = customerResponseData.getCustomerProfile();
            String value = (customerProfile == null || (cashTag = customerProfile.getCashTag()) == null) ? null : cashTag.getValue();
            CustomerProfile customerProfile2 = customerResponseData.getCustomerProfile();
            cashAppPayOnFileData = new CashAppPayOnFileData(id2, value, customerProfile2 != null ? customerProfile2.getId() : null);
        }
        return new CashAppPayAuthorizationData(cashAppPayOneTimeData, cashAppPayOnFileData);
    }

    private final CashAppPayComponentState E(CashAppPayOutputData outputData) {
        String str;
        CashAppPayAuthorizationData authorizationData = outputData.getAuthorizationData();
        CashAppPayOneTimeData oneTimeData = authorizationData != null ? authorizationData.getOneTimeData() : null;
        CashAppPayAuthorizationData authorizationData2 = outputData.getAuthorizationData();
        CashAppPayOnFileData onFileData = authorizationData2 != null ? authorizationData2.getOnFileData() : null;
        String type = this.paymentMethod.getType();
        String strA = this.analyticsManager.a();
        String strA2 = d.a.a(this.sdkDataProvider, null, 1, null);
        String grantId = oneTimeData != null ? oneTimeData.getGrantId() : null;
        if (onFileData != null && (customerId = onFileData.getCustomerId()) != null) {
            str = customerId;
        } else if (oneTimeData != null) {
            String customerId = oneTimeData.getCustomerId();
            str = customerId;
        } else {
            str = null;
        }
        return new CashAppPayComponentState(new PaymentComponentData(new CashAppPayPaymentMethod(type, strA, strA2, grantId, onFileData != null ? onFileData.getGrantId() : null, str, onFileData != null ? onFileData.getCashTag() : null, null, 128, null), this.order, getComponentParams().getAmount(), Boolean.valueOf(onFileData != null), null, null, null, null, null, null, null, null, null, null, 16368, null), outputData.c(), true);
    }

    static /* synthetic */ CashAppPayComponentState H(e eVar, CashAppPayOutputData cashAppPayOutputData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cashAppPayOutputData = eVar.outputData;
        }
        return eVar.E(cashAppPayOutputData);
    }

    private final CashAppPayOutputData J() {
        return new CashAppPayOutputData(this.inputData.getIsStorePaymentSelected(), this.inputData.getAuthorizationData());
    }

    private final o0 W() {
        o0 o0Var = this._coroutineScope;
        if (o0Var != null) {
            return o0Var;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final a.OnFileAction Y(CashAppPayOutputData outputData) {
        if (!(getComponentParams().getShowStorePaymentField() && outputData.getIsStorePaymentSelected()) && (getComponentParams().getShowStorePaymentField() || !getComponentParams().getStorePaymentMethod())) {
            return null;
        }
        return new a.OnFileAction(getComponentParams().getScopeId(), null, null, 6, null);
    }

    private final a.OneTimeAction b0() {
        Amount amount = getComponentParams().getAmount();
        if ((amount != null ? Long.valueOf(amount.getValue()) : null) != null && amount.getValue() != 0) {
            if (s.e(amount.getCurrency(), "USD")) {
                return new a.OneTimeAction(CashAppPayCurrency.USD, Integer.valueOf((int) amount.getValue()), getComponentParams().getScopeId(), null, 8, null);
            }
            this.exceptionChannel.a(new ComponentException("Unsupported currency: " + amount.getCurrency(), null, 2, null));
        }
        return null;
    }

    private final i70.g<CashAppPayComponentState> e0() {
        return i70.i.P(this.submitHandler.d(), new b(null));
    }

    private final hb.a f0() {
        hb.a aVarD = getComponentParams().getCashAppPayEnvironment() == xe.e.SANDBOX ? this.cashAppPayFactory.d(getComponentParams().m()) : this.cashAppPayFactory.c(getComponentParams().m());
        aVarD.f(this);
        return aVarD;
    }

    private final void g0(o0 coroutineScope) {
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
        String type = this.paymentMethod.getType();
        if (type == null) {
            type = "";
        }
        this.analyticsManager.b(ff.j.h(jVar, type, null, null, null, 14, null));
    }

    private final void h0() {
        List listS = kotlin.collections.u.s(b0(), Y(this.outputData));
        if (listS.isEmpty()) {
            this.exceptionChannel.a(new ComponentException("Cannot launch Cash App Pay, you need to either pass an amount with supported currency or store the shopper account.", null, 2, null));
        } else {
            this._viewFlow.a(f.f2078a);
            k.d(W(), this.coroutineDispatcher, null, new c(listS, null), 2, null);
        }
    }

    private final void i0() {
        CashAppPayOutputData cashAppPayOutputDataJ = J();
        this.outputData = cashAppPayOutputDataJ;
        l0(cashAppPayOutputDataJ);
    }

    private final void k0() {
        this.analyticsManager.b(ff.j.f(ff.j.f30326a, X(), ff.i.THIRD_PARTY, null, null, 12, null));
    }

    @Override // nf.b
    /* JADX INFO: renamed from: L, reason: from getter */
    public CashAppPayComponentParams getComponentParams() {
        return this.componentParams;
    }

    public i70.g<CashAppPayComponentState> S() {
        return this.componentStateFlow;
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

    @Override // af.c
    public void a(l<? super CashAppPayInputData, j0> update) {
        s.i(update, "update");
        update.invoke(this.inputData);
        i0();
    }

    public i70.g<CashAppPayComponentState> d0() {
        return this.submitFlow;
    }

    @Override // nf.b
    public void f() {
        hb.a aVar = null;
        this._coroutineScope = null;
        j0();
        hb.a aVar2 = this.cashAppPay;
        if (aVar2 == null) {
            s.y("cashAppPay");
        } else {
            aVar = aVar2;
        }
        aVar.e();
        this.analyticsManager.c(this);
    }

    @Override // hb.e
    public void h(hb.f newState) throws CashAppPayIntegrationException {
        s.i(newState, "newState");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        hb.a aVar2 = null;
        if (companion.a().b(aVar)) {
            String name = e.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "CashAppPayState state changed: " + kotlin.jvm.internal.o0.c(newState.getClass()).u(), null);
        }
        if (newState instanceof f.h) {
            hb.a aVar3 = this.cashAppPay;
            if (aVar3 == null) {
                s.y("cashAppPay");
            } else {
                aVar2 = aVar3;
            }
            aVar2.a();
            return;
        }
        if (newState instanceof f.a) {
            sf.a aVar4 = sf.a.INFO;
            if (companion.a().b(aVar4)) {
                String name2 = e.class.getName();
                s.f(name2);
                String strC12 = r.c1(r.g1(name2, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC12.length() != 0) {
                    name2 = r.I0(strC12, "Kt");
                }
                companion.a().a(aVar4, "CO." + name2, "Cash App Pay authorization request approved", null);
            }
            a(new a(newState));
            this.submitHandler.i(this._componentStateFlow.getValue());
            return;
        }
        if (!s.e(newState, f.e.f34809a)) {
            if (newState instanceof f.c) {
                k0();
                this.exceptionChannel.a(new ComponentException("Cash App Pay has encountered an error", ((f.c) newState).getException()));
                return;
            }
            return;
        }
        sf.a aVar5 = sf.a.INFO;
        if (companion.a().b(aVar5)) {
            String name3 = e.class.getName();
            s.f(name3);
            String strC13 = r.c1(r.g1(name3, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC13.length() != 0) {
                name3 = r.I0(strC13, "Kt");
            }
            companion.a().a(aVar5, "CO." + name3, "Cash App Pay authorization request declined", null);
        }
        this.exceptionChannel.a(new ComponentException("Cash App Pay authorization request declined", null, 2, null));
    }

    public void j0() {
        this.observerRepository.b();
    }

    @Override // ol.d0
    public i70.g<j> k() {
        return this.viewFlow;
    }

    @Override // ol.g
    public void l() {
        if (o()) {
            h0();
        }
    }

    public final void l0(CashAppPayOutputData outputData) {
        s.i(outputData, "outputData");
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = e.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "updateComponentState", null);
        }
        this._componentStateFlow.a(E(outputData));
    }

    @Override // ol.g
    public boolean o() {
        return (this._viewFlow.getValue() instanceof ol.f) && getComponentParams().getShowStorePaymentField();
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        this._coroutineScope = coroutineScope;
        this.submitHandler.g(coroutineScope, S());
        this.cashAppPay = f0();
        g0(coroutineScope);
        if (o()) {
            return;
        }
        h0();
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<CashAppPayComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(S(), this.exceptionFlow, d0(), lifecycleOwner, coroutineScope, callback);
    }

    public /* synthetic */ e(w wVar, ff.b bVar, v vVar, PaymentMethod paymentMethod, OrderRequest orderRequest, CashAppPayComponentParams cashAppPayComponentParams, hb.b bVar2, k0 k0Var, mf.d dVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(wVar, bVar, vVar, paymentMethod, orderRequest, cashAppPayComponentParams, bVar2, (i11 & 128) != 0 ? sf.e.f69090a.b() : k0Var, dVar);
    }
}
