package jh;

import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.checkout.googlepay.GooglePayCancellationException;
import com.adyen.checkout.googlepay.GooglePayUnavailableException;
import com.adyen.checkout.googlepay.internal.data.model.GooglePayPaymentMethodModel;
import com.adyen.threeds2.R;
import com.adyen.threeds2.ThreeDS2Service;
import df.k;
import ef.v;
import f70.o0;
import gh.GooglePayButtonParameters;
import gh.GooglePayComponentState;
import i70.b0;
import i70.r0;
import kh.GooglePayComponentParams;
import kh.GooglePayOutputData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import ol.w;
import org.json.JSONArray;
import sf.b;
import sr.j;
import tr.m;
import x60.r;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: DefaultGooglePayDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001BW\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010#\u001a\u00020\u00192\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u001e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J/\u0010&\u001a\u00020%2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u001e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u00192\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00192\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b1\u0010\u001bJ9\u00107\u001a\u00020\u00192\u0006\u00103\u001a\u0002022\u0006\u0010\u0018\u001a\u00020\u00172\u0018\u00106\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000305\u0012\u0004\u0012\u00020\u001904H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0019H\u0016¢\u0006\u0004\b9\u0010\u001dJ\u0017\u0010:\u001a\u00020\u00192\u0006\u0010(\u001a\u00020%H\u0001¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0019H\u0016¢\u0006\u0004\b<\u0010\u001dJ\u001d\u0010?\u001a\u00020\u00192\f\u0010>\u001a\b\u0012\u0004\u0012\u00020!0=H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u001eH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u001eH\u0016¢\u0006\u0004\bF\u0010EJ\u000f\u0010G\u001a\u00020-H\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0019H\u0016¢\u0006\u0004\bI\u0010\u001dR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bR\u0010TR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010UR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020%0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R \u0010d\u001a\b\u0012\u0004\u0012\u00020%0`8\u0016X\u0096\u0004¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bN\u0010cR\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020e0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010^R\"\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010e0`8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bg\u0010b\u001a\u0004\ba\u0010cR\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00030\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010^R \u0010l\u001a\b\u0012\u0004\u0012\u00020\u00030`8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u0010b\u001a\u0004\bk\u0010cR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020n0m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR \u0010s\u001a\b\u0012\u0004\u0012\u00020n0`8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010b\u001a\u0004\br\u0010cR \u0010u\u001a\b\u0012\u0004\u0012\u00020\u00030`8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u0010b\u001a\u0004\bt\u0010cR\u0018\u0010x\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR \u0010z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0y0m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010pR&\u0010|\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0y0`8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010b\u001a\u0004\b{\u0010cR\u0016\u0010\u007f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0016\u0010(\u001a\u00020%8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0016\u0010\u0018\u001a\u00020\u00178BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006\u0084\u0001"}, d2 = {"Ljh/b;", "Ljh/f;", "Lol/w;", "Lgh/h;", "submitHandler", "Lef/v;", "observerRepository", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "Lkh/a;", "componentParams", "Lff/b;", "analyticsManager", "Ltr/m;", "paymentsClient", "Llh/e;", "googlePayAvailabilityCheck", "Lmf/d;", "sdkDataProvider", "<init>", "(Lol/w;Lef/v;Lcom/adyen/checkout/components/core/PaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lkh/a;Lff/b;Ltr/m;Llh/e;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "Y", "(Lf70/o0;)V", "y", "()V", "", "isButtonVisible", "isLoading", "Ltr/i;", "paymentData", "g0", "(ZZLtr/i;)V", "Lkh/c;", "E", "(ZZLtr/i;)Lkh/c;", "outputData", "A", "(Lkh/c;)Lgh/h;", "b0", "(Ltr/i;)V", "", "message", "e0", "(Ljava/lang/String;)V", "q", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "d0", "f0", "(Lkh/c;)V", "l", "Lvr/a;", "paymentDataTaskResult", m20.a.f49006c, "(Lvr/a;)V", "Lgh/c;", "O", "()Lgh/c;", "o", "()Z", "T", "X", "()Ljava/lang/String;", "f", "a", "Lol/w;", "b", "Lef/v;", "c", "Lcom/adyen/checkout/components/core/PaymentMethod;", "d", "Lcom/adyen/checkout/components/core/OrderRequest;", "e", "Lkh/a;", "()Lkh/a;", "Lff/b;", "g", "Ltr/m;", "h", "Llh/e;", "i", "Lmf/d;", "Li70/b0;", "j", "Li70/b0;", "_outputDataFlow", "Li70/g;", "k", "Li70/g;", "()Li70/g;", "outputDataFlow", "Lol/j;", "_viewFlow", "m", "viewFlow", "n", "_componentStateFlow", "J", "componentStateFlow", "Lh70/g;", "Lcom/adyen/checkout/core/exception/CheckoutException;", "p", "Lh70/g;", "exceptionChannel", "w", "exceptionFlow", "W", "submitFlow", "x", "Lf70/o0;", "_coroutineScope", "Lsr/j;", "payEventChannel", "s", "payEventFlow", "B", "Z", "isAvailable", m20.a.f49005b, "()Lkh/c;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "()Lf70/o0;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements f {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final i70.g<j<tr.i>> payEventFlow;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean isAvailable;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final w<GooglePayComponentState> submitHandler;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final v observerRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final PaymentMethod paymentMethod;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final GooglePayComponentParams componentParams;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final m paymentsClient;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final lh.e googlePayAvailabilityCheck;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final b0<GooglePayOutputData> _outputDataFlow;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final i70.g<GooglePayOutputData> outputDataFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final b0<ol.j> _viewFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final i70.g<ol.j> viewFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final b0<GooglePayComponentState> _componentStateFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final i70.g<GooglePayComponentState> componentStateFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final h70.g<CheckoutException> exceptionChannel;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final i70.g<CheckoutException> exceptionFlow;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final i70.g<GooglePayComponentState> submitFlow;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private o0 _coroutineScope;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final h70.g<j<tr.i>> payEventChannel;

    /* JADX INFO: compiled from: DefaultGooglePayDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.googlepay.internal.ui.DefaultGooglePayDelegate$onSubmit$2", f = "DefaultGooglePayDelegate.kt", l = {223, 223}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f42180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f42181b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j<tr.i> f42183d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(j<tr.i> jVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f42183d = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new a(this.f42183d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            if (r1.j(r6, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r5.f42181b
                r2 = 2
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L23
                if (r1 == r4) goto L1b
                if (r1 != r2) goto L13
                l30.v.b(r6)
                goto L44
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1b:
                java.lang.Object r1 = r5.f42180a
                h70.g r1 = (h70.g) r1
                l30.v.b(r6)
                goto L39
            L23:
                l30.v.b(r6)
                jh.b r6 = jh.b.this
                h70.g r1 = jh.b.x(r6)
                sr.j<tr.i> r6 = r5.f42183d
                r5.f42180a = r1
                r5.f42181b = r4
                java.lang.Object r6 = lh.g.b(r6, r3, r5, r4, r3)
                if (r6 != r0) goto L39
                goto L43
            L39:
                r5.f42180a = r3
                r5.f42181b = r2
                java.lang.Object r6 = r1.j(r6, r5)
                if (r6 != r0) goto L44
            L43:
                return r0
            L44:
                l30.j0 r6 = l30.j0.f45804a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: jh.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public b(w<GooglePayComponentState> submitHandler, v observerRepository, PaymentMethod paymentMethod, OrderRequest orderRequest, GooglePayComponentParams componentParams, ff.b analyticsManager, m paymentsClient, lh.e googlePayAvailabilityCheck, mf.d sdkDataProvider) {
        s.i(submitHandler, "submitHandler");
        s.i(observerRepository, "observerRepository");
        s.i(paymentMethod, "paymentMethod");
        s.i(componentParams, "componentParams");
        s.i(analyticsManager, "analyticsManager");
        s.i(paymentsClient, "paymentsClient");
        s.i(googlePayAvailabilityCheck, "googlePayAvailabilityCheck");
        s.i(sdkDataProvider, "sdkDataProvider");
        this.submitHandler = submitHandler;
        this.observerRepository = observerRepository;
        this.paymentMethod = paymentMethod;
        this.order = orderRequest;
        this.componentParams = componentParams;
        this.analyticsManager = analyticsManager;
        this.paymentsClient = paymentsClient;
        this.googlePayAvailabilityCheck = googlePayAvailabilityCheck;
        this.sdkDataProvider = sdkDataProvider;
        b0<GooglePayOutputData> b0VarA = r0.a(H(this, false, false, null, 7, null));
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        b0<ol.j> b0VarA2 = r0.a(e.f42191a);
        this._viewFlow = b0VarA2;
        this.viewFlow = b0VarA2;
        b0<GooglePayComponentState> b0VarA3 = r0.a(B(this, null, 1, null));
        this._componentStateFlow = b0VarA3;
        this.componentStateFlow = b0VarA3;
        h70.g<CheckoutException> gVarA = pf.c.a();
        this.exceptionChannel = gVarA;
        this.exceptionFlow = i70.i.S(gVarA);
        this.submitFlow = submitHandler.d();
        h70.g<j<tr.i>> gVarA2 = pf.c.a();
        this.payEventChannel = gVarA2;
        this.payEventFlow = i70.i.S(gVarA2);
    }

    private final GooglePayComponentState A(GooglePayOutputData outputData) {
        sf.a aVar;
        sf.b bVarA;
        StringBuilder sb2;
        String sDKVersion;
        tr.i paymentData = outputData.getPaymentData();
        boolean z11 = false;
        if (paymentData != null && lh.f.f48394a.m(paymentData).length() > 0) {
            z11 = true;
        }
        boolean z12 = z11;
        lh.f fVar = lh.f.f48394a;
        String type = this.paymentMethod.getType();
        String strA = this.analyticsManager.a();
        mf.d dVar = this.sdkDataProvider;
        try {
            sDKVersion = ThreeDS2Service.INSTANCE.getSDKVersion();
        } catch (ClassNotFoundException e11) {
            e = e11;
            aVar = sf.a.WARN;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                bVarA = companion.a();
                sb2 = new StringBuilder();
                sb2.append("CO.");
                sb2.append("runCompileOnly");
                bVarA.a(aVar, sb2.toString(), "Class not found. Are you missing a dependency?", e);
            }
            sDKVersion = null;
        } catch (NoClassDefFoundError e12) {
            e = e12;
            aVar = sf.a.WARN;
            b.Companion companion2 = sf.b.INSTANCE;
            if (companion2.a().b(aVar)) {
                bVarA = companion2.a();
                sb2 = new StringBuilder();
                sb2.append("CO.");
                sb2.append("runCompileOnly");
                bVarA.a(aVar, sb2.toString(), "Class not found. Are you missing a dependency?", e);
            }
            sDKVersion = null;
        }
        return new GooglePayComponentState(new PaymentComponentData(fVar.e(paymentData, type, strA, dVar.a(sDKVersion)), this.order, getComponentParams().getAmount(), null, null, null, null, null, null, null, null, null, null, null, 16376, null), z12, this.isAvailable, paymentData);
    }

    static /* synthetic */ GooglePayComponentState B(b bVar, GooglePayOutputData googlePayOutputData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            googlePayOutputData = bVar.S();
        }
        return bVar.A(googlePayOutputData);
    }

    private final GooglePayOutputData E(boolean isButtonVisible, boolean isLoading, tr.i paymentData) {
        return new GooglePayOutputData(isButtonVisible, isLoading, paymentData);
    }

    static /* synthetic */ GooglePayOutputData H(b bVar, boolean z11, boolean z12, tr.i iVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = bVar.getComponentParams().getIsSubmitButtonVisible();
        }
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        if ((i11 & 4) != 0) {
            iVar = null;
        }
        return bVar.E(z11, z12, iVar);
    }

    private final o0 L() {
        o0 o0Var = this._coroutineScope;
        if (o0Var != null) {
            return o0Var;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final GooglePayOutputData S() {
        return this._outputDataFlow.getValue();
    }

    private final void Y(o0 coroutineScope) {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = b.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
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

    private final void b0(tr.i paymentData) {
        if (paymentData == null) {
            sf.a aVar = sf.a.ERROR;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = b.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Payment data is null", null);
            }
            e0("Result is success, but data is missing");
            this.exceptionChannel.a(new ComponentException("GooglePay encountered an unexpected error", null, 2, null));
            return;
        }
        sf.a aVar2 = sf.a.INFO;
        b.Companion companion2 = sf.b.INSTANCE;
        if (companion2.a().b(aVar2)) {
            String name2 = b.class.getName();
            s.f(name2);
            String strC12 = r.c1(r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = r.I0(strC12, "Kt");
            }
            companion2.a().a(aVar2, "CO." + name2, "GooglePay payment result successful", null);
        }
        ff.j jVar = ff.j.f30326a;
        String type = this.paymentMethod.getType();
        if (type == null) {
            type = "";
        }
        this.analyticsManager.b(jVar.k(type));
        h0(this, false, false, paymentData, 3, null);
        this.submitHandler.i(this._componentStateFlow.getValue());
    }

    private final void e0(String message) {
        this.analyticsManager.b(ff.j.f(ff.j.f30326a, X(), ff.i.THIRD_PARTY, null, message, 4, null));
    }

    private final void g0(boolean isButtonVisible, boolean isLoading, tr.i paymentData) {
        GooglePayOutputData googlePayOutputDataE = E(isButtonVisible, isLoading, paymentData);
        this._outputDataFlow.a(googlePayOutputDataE);
        f0(googlePayOutputDataE);
    }

    static /* synthetic */ void h0(b bVar, boolean z11, boolean z12, tr.i iVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = bVar.S().getIsButtonVisible();
        }
        if ((i11 & 2) != 0) {
            z12 = bVar.S().getIsLoading();
        }
        if ((i11 & 4) != 0) {
            iVar = bVar.S().getPaymentData();
        }
        bVar.g0(z11, z12, iVar);
    }

    private final void y() {
        this.googlePayAvailabilityCheck.d(this.paymentMethod, getComponentParams(), new k() { // from class: jh.a
            @Override // df.k
            public final void g(boolean z11, PaymentMethod paymentMethod) {
                b.z(this.f42159a, z11, paymentMethod);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(b this$0, boolean z11, PaymentMethod paymentMethod) {
        s.i(this$0, "this$0");
        s.i(paymentMethod, "<anonymous parameter 1>");
        this$0.isAvailable = z11;
        h0(this$0, z11, false, null, 6, null);
        if (z11) {
            return;
        }
        this$0.exceptionChannel.a(new GooglePayUnavailableException(null, 1, null));
    }

    @Override // jh.f
    public void D(vr.a<tr.i> paymentDataTaskResult) {
        String str;
        s.i(paymentDataTaskResult, "paymentDataTaskResult");
        int i11 = paymentDataTaskResult.b().i();
        if (i11 == 0) {
            sf.a aVar = sf.a.INFO;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = b.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "GooglePay payment result successful", null);
            }
            b0(paymentDataTaskResult.a());
            return;
        }
        if (i11 == 1) {
            String strW = paymentDataTaskResult.b().w();
            if (strW != null) {
                str = ": " + strW;
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            sf.a aVar2 = sf.a.ERROR;
            b.Companion companion2 = sf.b.INSTANCE;
            if (companion2.a().b(aVar2)) {
                String name2 = b.class.getName();
                s.f(name2);
                String strC12 = r.c1(r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC12.length() != 0) {
                    name2 = r.I0(strC12, "Kt");
                }
                sf.b bVarA = companion2.a();
                bVarA.a(aVar2, "CO." + name2, "GooglePay encountered an error" + str, null);
            }
            e0("Result is error");
            this.exceptionChannel.a(new ComponentException("GooglePay encountered an error" + str, null, 2, null));
            return;
        }
        if (i11 == 8) {
            sf.a aVar3 = sf.a.ERROR;
            b.Companion companion3 = sf.b.INSTANCE;
            if (companion3.a().b(aVar3)) {
                String name3 = b.class.getName();
                s.f(name3);
                String strC13 = r.c1(r.g1(name3, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC13.length() != 0) {
                    name3 = r.I0(strC13, "Kt");
                }
                companion3.a().a(aVar3, "CO." + name3, "GooglePay encountered an internal error", null);
            }
            e0("Result is internal error");
            this.exceptionChannel.a(new ComponentException("GooglePay encountered an internal error", null, 2, null));
            return;
        }
        if (i11 == 16) {
            sf.a aVar4 = sf.a.INFO;
            b.Companion companion4 = sf.b.INSTANCE;
            if (companion4.a().b(aVar4)) {
                String name4 = b.class.getName();
                s.f(name4);
                String strC14 = r.c1(r.g1(name4, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC14.length() != 0) {
                    name4 = r.I0(strC14, "Kt");
                }
                companion4.a().a(aVar4, "CO." + name4, "GooglePay payment canceled", null);
            }
            this.exceptionChannel.a(new GooglePayCancellationException("GooglePay payment canceled"));
            return;
        }
        sf.a aVar5 = sf.a.ERROR;
        b.Companion companion5 = sf.b.INSTANCE;
        if (companion5.a().b(aVar5)) {
            String name5 = b.class.getName();
            s.f(name5);
            String strC15 = r.c1(r.g1(name5, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC15.length() != 0) {
                name5 = r.I0(strC15, "Kt");
            }
            sf.b bVarA2 = companion5.a();
            bVarA2.a(aVar5, "CO." + name5, "GooglePay encountered an unexpected error, statusCode: " + i11, null);
        }
        e0("Unexpected error");
        this.exceptionChannel.a(new ComponentException("GooglePay encountered an unexpected error", null, 2, null));
    }

    public i70.g<GooglePayComponentState> J() {
        return this.componentStateFlow;
    }

    @Override // jh.f
    public GooglePayButtonParameters O() {
        JSONArray jSONArrayD = com.adyen.checkout.core.internal.data.model.c.d(lh.f.f48394a.n(getComponentParams()), GooglePayPaymentMethodModel.SERIALIZER);
        String string = jSONArrayD != null ? jSONArrayD.toString() : null;
        if (string == null) {
            string = "";
        }
        return new GooglePayButtonParameters(string);
    }

    @Override // ol.g
    public boolean T() {
        return o() && getComponentParams().getIsSubmitButtonVisible();
    }

    public i70.g<GooglePayComponentState> W() {
        return this.submitFlow;
    }

    @Override // nf.e
    public String X() {
        String type = this.paymentMethod.getType();
        return type == null ? "unknown" : type;
    }

    @Override // jh.f
    public i70.g<GooglePayOutputData> c() {
        return this.outputDataFlow;
    }

    public void d0() {
        this.observerRepository.b();
    }

    @Override // nf.b
    public void f() {
        d0();
        this.analyticsManager.c(this);
    }

    public final void f0(GooglePayOutputData outputData) {
        s.i(outputData, "outputData");
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = b.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "updateComponentState", null);
        }
        this._componentStateFlow.a(A(outputData));
    }

    @Override // ol.d0
    public i70.g<ol.j> k() {
        return this.viewFlow;
    }

    @Override // ol.g
    public void l() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = b.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onSubmit", null);
        }
        h0(this, false, true, null, 4, null);
        j<tr.i> jVarY = this.paymentsClient.y(lh.f.f48394a.h(getComponentParams()));
        s.h(jVarY, "loadPaymentData(...)");
        f70.k.d(L(), null, null, new a(jVarY, null), 3, null);
    }

    @Override // ol.g
    public boolean o() {
        return this._viewFlow.getValue() instanceof ol.f;
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        this._coroutineScope = coroutineScope;
        this.submitHandler.g(coroutineScope, J());
        Y(coroutineScope);
        y();
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<GooglePayComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(J(), w(), W(), lifecycleOwner, coroutineScope, callback);
    }

    @Override // jh.f
    public i70.g<j<tr.i>> s() {
        return this.payEventFlow;
    }

    public i70.g<CheckoutException> w() {
        return this.exceptionFlow;
    }

    @Override // nf.b
    /* JADX INFO: renamed from: e, reason: from getter */
    public GooglePayComponentParams getComponentParams() {
        return this.componentParams;
    }
}
