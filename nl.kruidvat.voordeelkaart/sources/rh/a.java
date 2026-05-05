package rh;

import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.action.SdkAction;
import com.adyen.checkout.components.core.paymentmethod.GenericPaymentMethod;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import ef.v;
import f70.o0;
import h70.g;
import i70.b0;
import i70.i;
import i70.p0;
import i70.r0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import l30.j0;
import mf.d;
import ol.j;
import ph.InstantComponentState;
import sf.b;
import sh.InstantComponentParams;
import x60.r;
import z30.l;

/* JADX INFO: compiled from: DefaultInstantPaymentDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 J2\u00020\u0001:\u0001'B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ9\u0010\"\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\u0018\u0010!\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110 \u0012\u0004\u0012\u00020\u00190\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0019H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0019H\u0016¢\u0006\u0004\b&\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00103R \u00109\u001a\b\u0012\u0004\u0012\u00020\u0011048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00110:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010;R \u0010B\u001a\b\u0012\u0004\u0012\u00020\u00110=8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\"\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010D0=8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010?\u001a\u0004\bH\u0010A¨\u0006K"}, d2 = {"Lrh/a;", "Lrh/b;", "Lef/v;", "observerRepository", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "Lsh/a;", "componentParams", "Lff/b;", "analyticsManager", "Lmf/d;", "sdkDataProvider", "<init>", "(Lef/v;Lcom/adyen/checkout/components/core/PaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lsh/a;Lff/b;Lmf/d;)V", "Lph/a;", "h", "()Lph/a;", "", "z", "(Lcom/adyen/checkout/components/core/PaymentMethod;)Ljava/lang/String;", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "A", "(Lf70/o0;)V", "q", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "B", "()V", "f", "a", "Lef/v;", "b", "Lcom/adyen/checkout/components/core/PaymentMethod;", "c", "Lcom/adyen/checkout/components/core/OrderRequest;", "d", "Lsh/a;", "o", "()Lsh/a;", "e", "Lff/b;", "Lmf/d;", "Li70/p0;", "g", "Li70/p0;", "x", "()Li70/p0;", "componentStateFlow", "Lh70/g;", "Lh70/g;", "submitChannel", "Li70/g;", "i", "Li70/g;", "y", "()Li70/g;", "submitFlow", "Li70/b0;", "Lol/j;", "j", "Li70/b0;", "_viewFlow", "k", "viewFlow", "l", "instant_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements rh.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final PaymentMethod paymentMethod;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InstantComponentParams componentParams;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final p0<InstantComponentState> componentStateFlow;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final g<InstantComponentState> submitChannel;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final i70.g<InstantComponentState> submitFlow;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final i70.g<j> viewFlow;

    /* JADX INFO: compiled from: DefaultInstantPaymentDelegate.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f65838a;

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
            f65838a = iArr;
        }
    }

    public a(v observerRepository, PaymentMethod paymentMethod, OrderRequest orderRequest, InstantComponentParams componentParams, ff.b analyticsManager, mf.d sdkDataProvider) {
        s.i(observerRepository, "observerRepository");
        s.i(paymentMethod, "paymentMethod");
        s.i(componentParams, "componentParams");
        s.i(analyticsManager, "analyticsManager");
        s.i(sdkDataProvider, "sdkDataProvider");
        this.observerRepository = observerRepository;
        this.paymentMethod = paymentMethod;
        this.order = orderRequest;
        this.componentParams = componentParams;
        this.analyticsManager = analyticsManager;
        this.sdkDataProvider = sdkDataProvider;
        this.componentStateFlow = r0.a(h());
        g<InstantComponentState> gVarA = pf.c.a();
        this.submitChannel = gVarA;
        this.submitFlow = i.S(gVarA);
        b0<j> b0VarA = r0.a(d.f65839a);
        this._viewFlow = b0VarA;
        this.viewFlow = b0VarA;
        gVarA.a(x().getValue());
    }

    private final void A(o0 coroutineScope) {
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
        this.analyticsManager.b(ff.j.h(jVar, type == null ? "" : type, null, null, null, 14, null));
        String type2 = this.paymentMethod.getType();
        this.analyticsManager.b(jVar.k(type2 != null ? type2 : ""));
    }

    private final InstantComponentState h() {
        return new InstantComponentState(new PaymentComponentData(new GenericPaymentMethod(this.paymentMethod.getType(), this.analyticsManager.a(), d.a.a(this.sdkDataProvider, null, 1, null), z(this.paymentMethod)), this.order, getComponentParams().getAmount(), null, null, null, null, null, null, null, null, null, null, null, 16376, null), true, true);
    }

    private final String z(PaymentMethod paymentMethod) {
        int i11 = b.f65838a[getComponentParams().getActionHandlingMethod().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (s.e(paymentMethod.getType(), "twint")) {
            return SdkAction.ACTION_TYPE;
        }
        return null;
    }

    public void B() {
        this.observerRepository.b();
    }

    @Override // nf.b
    public void f() {
        B();
        this.analyticsManager.c(this);
    }

    @Override // ol.d0
    public i70.g<j> k() {
        return this.viewFlow;
    }

    @Override // nf.b
    /* JADX INFO: renamed from: o, reason: from getter */
    public InstantComponentParams getComponentParams() {
        return this.componentParams;
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        A(coroutineScope);
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<InstantComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(x(), null, y(), lifecycleOwner, coroutineScope, callback);
    }

    public p0<InstantComponentState> x() {
        return this.componentStateFlow;
    }

    public i70.g<InstantComponentState> y() {
        return this.submitFlow;
    }
}
