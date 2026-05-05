package ud;

import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.BacsDirectDebitPaymentMethod;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ef.v;
import f70.o0;
import i70.b0;
import i70.g;
import i70.r0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import rd.BacsDirectDebitComponentState;
import sf.b;
import vd.BacsDirectDebitInputData;
import vd.BacsDirectDebitOutputData;
import x60.r;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: DefaultBacsDirectDebitDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\u000e2\b\b\u0002\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b(\u0010\u0018J9\u0010.\u001a\u00020\u00162\u0006\u0010*\u001a\u00020)2\u0006\u0010\u0015\u001a\u00020\u00142\u0018\u0010-\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0,\u0012\u0004\u0012\u00020\u00160+H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0016H\u0016¢\u0006\u0004\b0\u0010\u001dJ\u0017\u00102\u001a\u0002012\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b2\u00103J#\u00106\u001a\u00020\u00162\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u00160+H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0016H\u0016¢\u0006\u0004\b8\u0010\u001dJ\u000f\u00109\u001a\u000201H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\"H\u0001¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u000201H\u0016¢\u0006\u0004\b=\u0010:J\u000f\u0010>\u001a\u000201H\u0016¢\u0006\u0004\b>\u0010:J\u000f\u0010?\u001a\u00020\u0016H\u0016¢\u0006\u0004\b?\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010@R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001c\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010IR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010JR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010O\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020\"0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR \u0010V\u001a\b\u0012\u0004\u0012\u00020\"0\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bE\u0010\u001bR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020\u000e0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010RR \u0010Z\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u0010U\u001a\u0004\bY\u0010\u001bR \u0010]\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010U\u001a\u0004\b\\\u0010\u001bR \u0010a\u001a\b\u0012\u0004\u0012\u00020^0\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010U\u001a\u0004\b`\u0010\u001bR \u0010d\u001a\b\u0012\u0004\u0012\u00020b0\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010U\u001a\u0004\bc\u0010\u001bR\u001c\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010e0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010RR\"\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010e0\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010U\u001a\u0004\bW\u0010\u001bR\u0014\u0010%\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010$¨\u0006i"}, d2 = {"Lud/e;", "Lud/b;", "Lef/v;", "observerRepository", "Lof/e;", "componentParams", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "Lff/b;", "analyticsManager", "Lol/w;", "Lrd/b;", "submitHandler", "Lmf/d;", "sdkDataProvider", "<init>", "(Lef/v;Lof/e;Lcom/adyen/checkout/components/core/PaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lff/b;Lol/w;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", m20.a.f49005b, "(Lf70/o0;)V", "Li70/g;", i.f21760u, "()Li70/g;", "W", "()V", "Lrd/e;", "mode", "e0", "(Lrd/e;)V", "Lvd/b;", "E", "()Lvd/b;", "outputData", "A", "(Lvd/b;)Lrd/b;", "q", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "Y", "", "b0", "(Lrd/e;)Z", "Lvd/a;", "update", "a", "(Lz30/l;)V", "l", "t", "()Z", "d0", "(Lvd/b;)V", "o", "T", "f", "Lef/v;", "b", "Lof/e;", "e", "()Lof/e;", "c", "Lcom/adyen/checkout/components/core/PaymentMethod;", "d", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lff/b;", "Lol/w;", "g", "Lmf/d;", "h", "Lvd/a;", "inputData", "Li70/b0;", "i", "Li70/b0;", "_outputDataFlow", "j", "Li70/g;", "outputDataFlow", "k", "_componentStateFlow", i.f21753n, "componentStateFlow", "m", "J", "submitFlow", "Lol/v;", "n", "z", "uiStateFlow", "Lol/u;", "x", "uiEventFlow", "Lol/j;", "p", "_viewFlow", "viewFlow", "bacs_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements ud.b {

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
    private final w<BacsDirectDebitComponentState> submitHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final BacsDirectDebitInputData inputData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final b0<BacsDirectDebitOutputData> _outputDataFlow;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final g<BacsDirectDebitOutputData> outputDataFlow;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final b0<BacsDirectDebitComponentState> _componentStateFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final g<BacsDirectDebitComponentState> componentStateFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final g<BacsDirectDebitComponentState> submitFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final g<ol.v> uiStateFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final g<u> uiEventFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final g<j> viewFlow;

    /* JADX INFO: compiled from: DefaultBacsDirectDebitDelegate.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f75921a;

        static {
            int[] iArr = new int[rd.e.values().length];
            try {
                iArr[rd.e.INPUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[rd.e.CONFIRMATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f75921a = iArr;
        }
    }

    /* JADX INFO: compiled from: DefaultBacsDirectDebitDelegate.kt */
    @f(c = "com.adyen.checkout.bacs.internal.ui.DefaultBacsDirectDebitDelegate$getTrackedSubmitFlow$1", f = "DefaultBacsDirectDebitDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lrd/b;", "it", "Ll30/j0;", "<anonymous>", "(Lrd/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends m implements p<BacsDirectDebitComponentState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75922a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(BacsDirectDebitComponentState bacsDirectDebitComponentState, Continuation<? super j0> continuation) {
            return ((b) create(bacsDirectDebitComponentState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return e.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f75922a != 0) {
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

    /* JADX INFO: compiled from: DefaultBacsDirectDebitDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lvd/a;", "Ll30/j0;", "a", "(Lvd/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends kotlin.jvm.internal.u implements l<BacsDirectDebitInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ rd.e f75924b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(rd.e eVar) {
            super(1);
            this.f75924b = eVar;
        }

        public final void a(BacsDirectDebitInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.l(this.f75924b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(BacsDirectDebitInputData bacsDirectDebitInputData) {
            a(bacsDirectDebitInputData);
            return j0.f45804a;
        }
    }

    public e(v observerRepository, ButtonComponentParams componentParams, PaymentMethod paymentMethod, OrderRequest orderRequest, ff.b analyticsManager, w<BacsDirectDebitComponentState> submitHandler, mf.d sdkDataProvider) {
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
        this.inputData = new BacsDirectDebitInputData(null, null, null, null, false, false, null, 127, null);
        b0<BacsDirectDebitOutputData> b0VarA = r0.a(E());
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        b0<BacsDirectDebitComponentState> b0VarA2 = r0.a(B(this, null, 1, null));
        this._componentStateFlow = b0VarA2;
        this.componentStateFlow = b0VarA2;
        this.submitFlow = L();
        this.uiStateFlow = submitHandler.f();
        this.uiEventFlow = submitHandler.e();
        b0<j> b0VarA3 = r0.a(ud.a.INPUT);
        this._viewFlow = b0VarA3;
        this.viewFlow = b0VarA3;
    }

    private final BacsDirectDebitComponentState A(BacsDirectDebitOutputData outputData) {
        return new BacsDirectDebitComponentState(new PaymentComponentData(new BacsDirectDebitPaymentMethod(BacsDirectDebitPaymentMethod.PAYMENT_METHOD_TYPE, this.analyticsManager.a(), d.a.a(this.sdkDataProvider, null, 1, null), outputData.b().b(), outputData.a().b(), outputData.e().b()), this.order, getComponentParams().getAmount(), null, null, null, null, null, null, outputData.d().b(), null, null, null, null, 15864, null), outputData.h(), true, outputData.getMode());
    }

    static /* synthetic */ BacsDirectDebitComponentState B(e eVar, BacsDirectDebitOutputData bacsDirectDebitOutputData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bacsDirectDebitOutputData = eVar.b();
        }
        return eVar.A(bacsDirectDebitOutputData);
    }

    private final BacsDirectDebitOutputData E() {
        ud.c cVar = ud.c.f75902a;
        return new BacsDirectDebitOutputData(cVar.b(this.inputData.getHolderName()), cVar.a(this.inputData.getBankAccountNumber()), cVar.d(this.inputData.getSortCode()), cVar.c(this.inputData.getShopperEmail()), this.inputData.getIsAmountConsentChecked(), this.inputData.getIsAccountConsentChecked(), this.inputData.getMode());
    }

    private final g<BacsDirectDebitComponentState> L() {
        return i70.i.P(this.submitHandler.d(), new b(null));
    }

    private final void S(o0 coroutineScope) {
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

    private final void W() {
        e0(this.inputData.getMode());
        BacsDirectDebitOutputData bacsDirectDebitOutputDataE = E();
        this._outputDataFlow.a(bacsDirectDebitOutputDataE);
        d0(bacsDirectDebitOutputDataE);
    }

    private final void e0(rd.e mode) {
        ud.a aVar;
        int i11 = a.f75921a[mode.ordinal()];
        if (i11 == 1) {
            aVar = ud.a.INPUT;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            aVar = ud.a.CONFIRMATION;
        }
        if (this._viewFlow.getValue() != aVar) {
            sf.a aVar2 = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar2)) {
                String name = e.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar2, "CO." + name, "Updating view flow to " + aVar, null);
            }
            this._viewFlow.a(aVar);
        }
    }

    public g<BacsDirectDebitComponentState> H() {
        return this.componentStateFlow;
    }

    public g<BacsDirectDebitComponentState> J() {
        return this.submitFlow;
    }

    @Override // ol.g
    public boolean T() {
        return o() && getComponentParams().getIsSubmitButtonVisible();
    }

    public void Y() {
        this.observerRepository.b();
    }

    @Override // ud.b
    public void a(l<? super BacsDirectDebitInputData, j0> update) {
        s.i(update, "update");
        update.invoke(this.inputData);
        W();
    }

    @Override // ud.b
    public BacsDirectDebitOutputData b() {
        return this._outputDataFlow.getValue();
    }

    public boolean b0(rd.e mode) {
        s.i(mode, "mode");
        if (mode == this.inputData.getMode()) {
            sf.a aVar = sf.a.ERROR;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = e.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar, "CO." + name, "Current mode is already " + mode, null);
            }
            return false;
        }
        if (mode == rd.e.CONFIRMATION && !b().h()) {
            sf.a aVar2 = sf.a.ERROR;
            b.Companion companion2 = sf.b.INSTANCE;
            if (companion2.a().b(aVar2)) {
                String name2 = e.class.getName();
                s.f(name2);
                String strC12 = r.c1(r.g1(name2, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC12.length() != 0) {
                    name2 = r.I0(strC12, "Kt");
                }
                companion2.a().a(aVar2, "CO." + name2, "Cannot set confirmation view when input is not valid", null);
            }
            return false;
        }
        sf.a aVar3 = sf.a.DEBUG;
        b.Companion companion3 = sf.b.INSTANCE;
        if (companion3.a().b(aVar3)) {
            String name3 = e.class.getName();
            s.f(name3);
            String strC13 = r.c1(r.g1(name3, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC13.length() != 0) {
                name3 = r.I0(strC13, "Kt");
            }
            sf.b bVarA2 = companion3.a();
            bVarA2.a(aVar3, "CO." + name3, "Setting mode to " + mode, null);
        }
        a(new c(mode));
        return true;
    }

    @Override // ud.b
    public g<BacsDirectDebitOutputData> c() {
        return this.outputDataFlow;
    }

    public final void d0(BacsDirectDebitOutputData outputData) {
        s.i(outputData, "outputData");
        this._componentStateFlow.a(A(outputData));
    }

    @Override // nf.b
    public void f() {
        Y();
        this.analyticsManager.c(this);
    }

    @Override // ol.d0
    public g<j> k() {
        return this.viewFlow;
    }

    @Override // ol.g
    public void l() {
        BacsDirectDebitComponentState value = this._componentStateFlow.getValue();
        int i11 = a.f75921a[this.inputData.getMode().ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                return;
            }
            this.submitHandler.i(value);
        } else if (b().h()) {
            b0(rd.e.CONFIRMATION);
        } else {
            this.submitHandler.i(value);
        }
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
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<BacsDirectDebitComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(H(), null, J(), lifecycleOwner, coroutineScope, callback);
    }

    @Override // ud.b
    public boolean t() {
        if (this._componentStateFlow.getValue().getMode() != rd.e.CONFIRMATION) {
            return false;
        }
        b0(rd.e.INPUT);
        return true;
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
