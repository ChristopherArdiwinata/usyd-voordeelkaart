package yj;

import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.ShopperName;
import com.adyen.checkout.components.core.paymentmethod.PayToPaymentMethod;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ef.v;
import f70.o0;
import i70.r0;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import mf.d;
import of.ButtonComponentParams;
import ol.b0;
import ol.g;
import ol.j;
import ol.w;
import sf.b;
import vj.PayToComponentState;
import x60.r;
import z30.l;
import z30.p;
import zj.PayToInputData;
import zj.PayToOutputData;

/* JADX INFO: compiled from: DefaultPayToDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 52\u00020\u00012\u00020\u00022\u00020\u0003:\u0001@BG\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\u000f2\b\b\u0002\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b'\u0010&J\u0017\u0010(\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b(\u0010&J\u0017\u0010*\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u000fH\u0002¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000f0,H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b/\u0010\u0019J9\u00105\u001a\u00020\u00172\u0006\u00101\u001a\u0002002\u0006\u0010\u0016\u001a\u00020\u00152\u0018\u00104\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f03\u0012\u0004\u0012\u00020\u001702H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0017H\u0016¢\u0006\u0004\b7\u0010\u001bJ\u000f\u00108\u001a\u00020$H\u0016¢\u0006\u0004\b8\u00109J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:H\u0016¢\u0006\u0004\b<\u0010=J#\u0010@\u001a\u00020\u00172\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\u001702H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001cH\u0001¢\u0006\u0004\bB\u0010!J\u000f\u0010C\u001a\u00020\u0017H\u0016¢\u0006\u0004\bC\u0010\u001bJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020DH\u0016¢\u0006\u0004\bG\u0010FJ\u000f\u0010H\u001a\u00020\u0017H\u0016¢\u0006\u0004\bH\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010IR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010RR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010SR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u001c0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R \u0010`\u001a\b\u0012\u0004\u0012\u00020\u001c0,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010.R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\u000f0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010[R \u0010d\u001a\b\u0012\u0004\u0012\u00020\u000f0,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010^\u001a\u0004\bc\u0010.R\u001c\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010e0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010[R\"\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010e0,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bh\u0010^\u001a\u0004\ba\u0010.R \u0010k\u001a\b\u0012\u0004\u0012\u00020\u000f0,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010^\u001a\u0004\bj\u0010.R \u0010o\u001a\b\u0012\u0004\u0012\u00020l0,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bm\u0010^\u001a\u0004\bn\u0010.R \u0010r\u001a\b\u0012\u0004\u0012\u00020p0,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010^\u001a\u0004\bq\u0010.R\u0014\u0010\u001f\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010\u001e¨\u0006s"}, d2 = {"Lyj/a;", "Lyj/c;", "Lol/g;", "Lol/b0;", "Lef/v;", "observerRepository", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "Lof/e;", "componentParams", "Lff/b;", "analyticsManager", "Lol/w;", "Lvj/b;", "submitHandler", "Lmf/d;", "sdkDataProvider", "<init>", "(Lef/v;Lcom/adyen/checkout/components/core/PaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lof/e;Lff/b;Lol/w;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "d0", "(Lf70/o0;)V", "e0", "()V", "Lzj/e;", i.f21753n, "()Lzj/e;", "outputData", "f0", "(Lzj/e;)V", "B", "(Lzj/e;)Lvj/b;", "", i.f21760u, "(Lzj/e;)Ljava/lang/String;", "W", m20.a.f49005b, "componentState", "A", "(Lvj/b;)V", "Li70/g;", "b0", "()Li70/g;", "q", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "g0", "X", "()Ljava/lang/String;", "", "Lzj/b;", "Q", "()Ljava/util/List;", "Lzj/c;", "update", "a", "(Lz30/l;)V", "h0", "l", "", "o", "()Z", "T", "f", "Lef/v;", "b", "Lcom/adyen/checkout/components/core/PaymentMethod;", "c", "Lcom/adyen/checkout/components/core/OrderRequest;", "d", "Lof/e;", "e", "()Lof/e;", "Lff/b;", "Lol/w;", "g", "Lmf/d;", "h", "Lzj/c;", "inputData", "Li70/b0;", "i", "Li70/b0;", "_outputDataFlow", "j", "Li70/g;", "getOutputDataFlow", "outputDataFlow", "k", "_componentStateFlow", "J", "componentStateFlow", "Lol/j;", "m", "_viewFlow", "n", "viewFlow", "Y", "submitFlow", "Lol/v;", "p", "z", "uiStateFlow", "Lol/u;", "x", "uiEventFlow", "payto_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements yj.c, g, b0 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final List<zj.b> f90795x = u.q(new zj.b(zj.a.PHONE, vj.g.f81160l), new zj.b(zj.a.EMAIL, vj.g.f81158j), new zj.b(zj.a.ABN, vj.g.f81157i), new zj.b(zj.a.ORGANIZATION_ID, vj.g.f81159k));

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
    private final w<PayToComponentState> submitHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final PayToInputData inputData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<PayToOutputData> _outputDataFlow;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final i70.g<PayToOutputData> outputDataFlow;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<PayToComponentState> _componentStateFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final i70.g<PayToComponentState> componentStateFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<j> _viewFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final i70.g<j> viewFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final i70.g<PayToComponentState> submitFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final i70.g<ol.v> uiStateFlow;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final i70.g<ol.u> uiEventFlow;

    /* JADX INFO: compiled from: DefaultPayToDelegate.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f90813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f90814b;

        static {
            int[] iArr = new int[zj.d.values().length];
            try {
                iArr[zj.d.PAY_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[zj.d.BSB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f90813a = iArr;
            int[] iArr2 = new int[zj.a.values().length];
            try {
                iArr2[zj.a.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[zj.a.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[zj.a.ABN.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[zj.a.ORGANIZATION_ID.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f90814b = iArr2;
        }
    }

    /* JADX INFO: compiled from: DefaultPayToDelegate.kt */
    @f(c = "com.adyen.checkout.payto.internal.ui.DefaultPayToDelegate$getTrackedSubmitFlow$1", f = "DefaultPayToDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lvj/b;", "it", "Ll30/j0;", "<anonymous>", "(Lvj/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<PayToComponentState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90815a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(PayToComponentState payToComponentState, Continuation<? super j0> continuation) {
            return ((c) create(payToComponentState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f90815a != 0) {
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

    public a(v observerRepository, PaymentMethod paymentMethod, OrderRequest orderRequest, ButtonComponentParams componentParams, ff.b analyticsManager, w<PayToComponentState> submitHandler, mf.d sdkDataProvider) {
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
        this.inputData = new PayToInputData(null, null, null, null, null, null, null, null, null, null, 1023, null);
        i70.b0<PayToOutputData> b0VarA = r0.a(H());
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        i70.b0<PayToComponentState> b0VarA2 = r0.a(E(this, null, 1, null));
        this._componentStateFlow = b0VarA2;
        this.componentStateFlow = b0VarA2;
        i70.b0<j> b0VarA3 = r0.a(yj.b.f90817a);
        this._viewFlow = b0VarA3;
        this.viewFlow = b0VarA3;
        this.submitFlow = b0();
        this.uiStateFlow = submitHandler.f();
        this.uiEventFlow = submitHandler.e();
    }

    private final void A(PayToComponentState componentState) {
        this._componentStateFlow.a(componentState);
    }

    private final PayToComponentState B(PayToOutputData outputData) {
        return new PayToComponentState(new PaymentComponentData(new PayToPaymentMethod(X(), this.analyticsManager.a(), d.a.a(this.sdkDataProvider, null, 1, null), L(outputData), null, 16, null), this.order, getComponentParams().getAmount(), null, null, null, null, new ShopperName(outputData.j().b(), null, outputData.l().b(), null, 10, null), null, null, null, null, null, null, 16248, null), outputData.u(), true);
    }

    static /* synthetic */ PayToComponentState E(a aVar, PayToOutputData payToOutputData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            payToOutputData = aVar.b();
        }
        return aVar.B(payToOutputData);
    }

    private final PayToOutputData H() {
        return new PayToOutputData(this.inputData.getMode(), this.inputData.getPayIdTypeModel(), this.inputData.getPhoneNumber(), this.inputData.getEmailAddress(), this.inputData.getAbnNumber(), this.inputData.getOrganizationId(), this.inputData.getBsbStateBranch(), this.inputData.getBsbAccountNumber(), this.inputData.getFirstName(), this.inputData.getLastName());
    }

    private final String L(PayToOutputData outputData) {
        int i11 = b.f90813a[outputData.getMode().ordinal()];
        if (i11 == 1) {
            return W(outputData);
        }
        if (i11 == 2) {
            return S(outputData);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String S(PayToOutputData outputData) {
        return outputData.getBsbStateBranch() + "-" + outputData.getBsbAccountNumber();
    }

    private final String W(PayToOutputData outputData) {
        zj.b payIdTypeModel = outputData.getPayIdTypeModel();
        zj.a type = payIdTypeModel != null ? payIdTypeModel.getType() : null;
        int i11 = type == null ? -1 : b.f90814b[type.ordinal()];
        if (i11 == -1) {
            return "";
        }
        if (i11 == 1) {
            return "+61-" + ((Object) outputData.r().b());
        }
        if (i11 == 2) {
            return outputData.h().b();
        }
        if (i11 == 3) {
            return outputData.b().b();
        }
        if (i11 == 4) {
            return outputData.p().b();
        }
        throw new NoWhenBranchMatchedException();
    }

    private final i70.g<PayToComponentState> b0() {
        return i70.i.P(this.submitHandler.d(), new c(null));
    }

    private final void d0(o0 coroutineScope) {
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

    private final void e0() {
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
        PayToOutputData payToOutputDataH = H();
        f0(payToOutputDataH);
        h0(payToOutputDataH);
    }

    private final void f0(PayToOutputData outputData) {
        this._outputDataFlow.a(outputData);
    }

    public i70.g<PayToComponentState> J() {
        return this.componentStateFlow;
    }

    @Override // yj.c
    public List<zj.b> Q() {
        return f90795x;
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

    public i70.g<PayToComponentState> Y() {
        return this.submitFlow;
    }

    @Override // yj.c
    public void a(l<? super PayToInputData, j0> update) {
        s.i(update, "update");
        update.invoke(this.inputData);
        e0();
    }

    @Override // yj.c
    public PayToOutputData b() {
        return this._outputDataFlow.getValue();
    }

    @Override // nf.b
    public void f() {
        g0();
        this.analyticsManager.c(this);
    }

    public void g0() {
        this.observerRepository.b();
    }

    public final void h0(PayToOutputData outputData) {
        s.i(outputData, "outputData");
        A(B(outputData));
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
        this.submitHandler.g(coroutineScope, J());
        d0(coroutineScope);
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<PayToComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(J(), null, Y(), lifecycleOwner, coroutineScope, callback);
    }

    @Override // ol.b0
    public i70.g<ol.u> x() {
        return this.uiEventFlow;
    }

    @Override // ol.b0
    public i70.g<ol.v> z() {
        return this.uiStateFlow;
    }

    @Override // nf.b
    /* JADX INFO: renamed from: e, reason: from getter */
    public ButtonComponentParams getComponentParams() {
        return this.componentParams;
    }
}
