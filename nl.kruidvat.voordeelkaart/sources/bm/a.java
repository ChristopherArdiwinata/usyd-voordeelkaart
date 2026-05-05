package bm;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.view.LifecycleOwner;
import androidx.view.s0;
import bm.c;
import cm.VoucherOutputData;
import cm.e;
import cm.f;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.components.core.action.VoucherAction;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.checkout.ui.core.internal.exception.PermissionRequestException;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ef.PermissionRequestData;
import ef.e;
import ef.x;
import ef.y;
import f70.k;
import f70.o0;
import ff.a;
import g40.l;
import i70.b0;
import i70.g;
import i70.r0;
import java.util.Arrays;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t0;
import kotlin.jvm.internal.z;
import l30.j0;
import l30.u;
import l30.v;
import of.GenericComponentParams;
import ol.j;
import rl.f;
import sf.b;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: DefaultVoucherDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000 G2\u00020\u00012\u00020\u0002:\u0001CB9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0011H\u0002¢\u0006\u0004\b#\u0010\u0013J\u0017\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J3\u0010-\u001a\u00020\u00112\u0006\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u00110*H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0011H\u0016¢\u0006\u0004\b/\u0010\u0013J\u001f\u00103\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u0002002\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00112\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020\u00112\u0006\u00106\u001a\u0002052\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J'\u0010@\u001a\u00020\u00112\u0006\u00106\u001a\u0002052\u0006\u0010>\u001a\u00020=2\u0006\u0010,\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0011H\u0016¢\u0006\u0004\bB\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010OR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010PR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001c0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR \u0010Y\u001a\b\u0012\u0004\u0012\u00020\u001c0U8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bI\u0010XR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u001f0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R \u0010`\u001a\b\u0012\u0004\u0012\u00020\u001f0U8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b^\u0010W\u001a\u0004\b_\u0010XR\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020a0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010\\R \u0010f\u001a\b\u0012\u0004\u0012\u00020a0U8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bd\u0010W\u001a\u0004\be\u0010XR\u001c\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010g0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010SR\"\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010g0U8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bj\u0010W\u001a\u0004\bb\u0010XR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020l0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010\\R \u0010p\u001a\b\u0012\u0004\u0012\u00020l0U8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bo\u0010W\u001a\u0004\bh\u0010XR\u0018\u0010r\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010qR/\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010s\u001a\u0004\u0018\u00010\u00148B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010\u0017R\u0014\u0010%\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bx\u0010yR\u0014\u0010{\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bz\u0010\u001e¨\u0006|"}, d2 = {"Lbm/a;", "Lbm/c;", "Lef/x;", "Lef/e;", "observerRepository", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lof/m;", "componentParams", "Lrl/i;", "pdfOpener", "Lrl/f;", "imageSaver", "Lff/b;", "analyticsManager", "<init>", "(Lef/e;Landroidx/lifecycle/s0;Lof/m;Lrl/i;Lrl/f;Lff/b;)V", "Ll30/j0;", "b0", "()V", "Lcom/adyen/checkout/components/core/action/VoucherAction;", "action", "W", "(Lcom/adyen/checkout/components/core/action/VoucherAction;)V", "Lcm/c;", "config", "E", "(Lcom/adyen/checkout/components/core/action/VoucherAction;Lcm/c;)V", "Lcm/b;", "B", "()Lcm/b;", "Lcom/adyen/checkout/core/exception/CheckoutException;", "e", i.f21753n, "(Lcom/adyen/checkout/core/exception/CheckoutException;)V", "z", "Lf70/o0;", "coroutineScope", "q", "(Lf70/o0;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/b;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "Y", "Lcom/adyen/checkout/components/core/action/Action;", "Landroid/app/Activity;", "activity", "K", "(Lcom/adyen/checkout/components/core/action/Action;Landroid/app/Activity;)V", "Landroid/content/Context;", "context", "N", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "R", "(Landroid/content/Context;Landroid/view/View;)V", "", "requiredPermission", "Lsf/f;", "y", "(Landroid/content/Context;Ljava/lang/String;Lsf/f;)V", "f", "a", "Lef/e;", "b", "Landroidx/lifecycle/s0;", "x", "()Landroidx/lifecycle/s0;", "c", "Lof/m;", i.f21760u, "()Lof/m;", "d", "Lrl/i;", "Lrl/f;", "Lff/b;", "Li70/b0;", "g", "Li70/b0;", "_outputDataFlow", "Li70/g;", "h", "Li70/g;", "()Li70/g;", "outputDataFlow", "Lh70/g;", "i", "Lh70/g;", "exceptionChannel", "j", "w", "exceptionFlow", "Lef/w;", "k", "permissionChannel", "l", "A", "permissionFlow", "Lol/j;", "m", "_viewFlow", "n", "viewFlow", "Lcm/f;", "o", "eventChannel", "p", "eventFlow", "Lf70/o0;", "_coroutineScope", "<set-?>", "Lef/y;", "J", "()Lcom/adyen/checkout/components/core/action/VoucherAction;", "d0", m20.a.f49005b, "()Lf70/o0;", "T", "outputData", "voucher_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements c, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s0 savedStateHandle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final GenericComponentParams componentParams;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final rl.i pdfOpener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f imageSaver;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final b0<VoucherOutputData> _outputDataFlow;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final g<VoucherOutputData> outputDataFlow;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final h70.g<CheckoutException> exceptionChannel;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final g<CheckoutException> exceptionFlow;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final h70.g<PermissionRequestData> permissionChannel;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final g<PermissionRequestData> permissionFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final g<j> viewFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final h70.g<cm.f> eventChannel;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final g<cm.f> eventFlow;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private o0 _coroutineScope;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final y action;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f10575y = {kotlin.jvm.internal.o0.f(new z(a.class, "action", "getAction()Lcom/adyen/checkout/components/core/action/VoucherAction;", 0))};

    /* JADX INFO: compiled from: DefaultVoucherDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.voucher.internal.ui.DefaultVoucherDelegate$saveVoucherAsImage$1", f = "DefaultVoucherDelegate.kt", l = {194}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10594a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f10596c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ View f10597d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f10598e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, View view, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f10596c = context;
            this.f10597d = view;
            this.f10598e = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(this.f10596c, this.f10597d, this.f10598e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b bVar;
            Object objM;
            Object objF = q30.b.f();
            int i11 = this.f10594a;
            if (i11 == 0) {
                v.b(obj);
                f fVar = a.this.imageSaver;
                Context context = this.f10596c;
                a aVar = a.this;
                View view = this.f10597d;
                String str = this.f10598e;
                this.f10594a = 1;
                bVar = this;
                objM = f.m(fVar, context, aVar, view, null, str, null, bVar, 40, null);
                if (objM == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                objM = ((u) obj).getValue();
                bVar = this;
            }
            a aVar2 = a.this;
            Throwable thE = u.e(objM);
            if (thE == null) {
                aVar2.eventChannel.a(f.c.f13125a);
            } else if (thE instanceof PermissionRequestException) {
                aVar2.eventChannel.a(f.b.f13124a);
            } else {
                aVar2.eventChannel.a(new f.Failure(thE));
            }
            return j0.f45804a;
        }
    }

    public a(e observerRepository, s0 savedStateHandle, GenericComponentParams componentParams, rl.i pdfOpener, rl.f imageSaver, ff.b bVar) {
        s.i(observerRepository, "observerRepository");
        s.i(savedStateHandle, "savedStateHandle");
        s.i(componentParams, "componentParams");
        s.i(pdfOpener, "pdfOpener");
        s.i(imageSaver, "imageSaver");
        this.observerRepository = observerRepository;
        this.savedStateHandle = savedStateHandle;
        this.componentParams = componentParams;
        this.pdfOpener = pdfOpener;
        this.imageSaver = imageSaver;
        this.analyticsManager = bVar;
        b0<VoucherOutputData> b0VarA = r0.a(B());
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        h70.g<CheckoutException> gVarA = pf.c.a();
        this.exceptionChannel = gVarA;
        this.exceptionFlow = i70.i.S(gVarA);
        h70.g<PermissionRequestData> gVarA2 = pf.c.a();
        this.permissionChannel = gVarA2;
        this.permissionFlow = i70.i.S(gVarA2);
        b0<j> b0VarA2 = r0.a(null);
        this._viewFlow = b0VarA2;
        this.viewFlow = b0VarA2;
        h70.g<cm.f> gVarA3 = pf.c.a();
        this.eventChannel = gVarA3;
        this.eventFlow = i70.i.S(gVarA3);
        this.action = new y("ACTION_KEY");
    }

    private final VoucherOutputData B() {
        return new VoucherOutputData(false, null, null, null, null, null, null, null);
    }

    private final void E(VoucherAction action, cm.c config) {
        String downloadUrl = action.getDownloadUrl();
        if (downloadUrl == null) {
            downloadUrl = action.getUrl();
        }
        this._outputDataFlow.a(new VoucherOutputData(true, action.getPaymentMethodType(), config.getIntroductionTextResource(), action.getReference(), action.getTotalAmount(), downloadUrl != null ? new e.DownloadPdf(downloadUrl) : e.b.f13122a, action.getInstructionsUrl(), cm.d.f(config, action, getComponentParams().getShopperLocale())));
    }

    private final void H(CheckoutException e11) {
        this.exceptionChannel.a(e11);
        z();
    }

    private final VoucherAction J() {
        return (VoucherAction) this.action.getValue(this, f10575y[0]);
    }

    private final o0 S() {
        o0 o0Var = this._coroutineScope;
        if (o0Var != null) {
            return o0Var;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final void W(VoucherAction action) {
        cm.c cVarA = cm.c.INSTANCE.a(action.getPaymentMethodType());
        if (cVarA != null) {
            this._viewFlow.a(cVarA.getViewType());
            E(action, cVarA);
            return;
        }
        H(new ComponentException("Payment method " + action.getPaymentMethodType() + " not supported for this action", null, 2, null));
    }

    private final void b0() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "Restoring state", null);
        }
        VoucherAction voucherActionJ = J();
        if (voucherActionJ != null) {
            W(voucherActionJ);
        }
    }

    private final void d0(VoucherAction voucherAction) {
        this.action.a(this, f10575y[0], voucherAction);
    }

    private final void z() {
        d0(null);
    }

    @Override // nf.f
    public g<PermissionRequestData> A() {
        return this.permissionFlow;
    }

    @Override // nf.a
    public void K(Action action, Activity activity) {
        s.i(action, "action");
        s.i(activity, "activity");
        if (!(action instanceof VoucherAction)) {
            H(new ComponentException("Unsupported action", null, 2, null));
            return;
        }
        VoucherAction voucherAction = (VoucherAction) action;
        d0(voucherAction);
        ff.j jVar = ff.j.f30326a;
        String paymentMethodType = action.getPaymentMethodType();
        if (paymentMethodType == null) {
            paymentMethodType = "";
        }
        String type = action.getType();
        a.Log logB = ff.j.b(jVar, paymentMethodType, type != null ? type : "", null, 4, null);
        ff.b bVar = this.analyticsManager;
        if (bVar != null) {
            bVar.b(logB);
        }
        W(voucherAction);
    }

    @Override // nf.b
    /* JADX INFO: renamed from: L, reason: from getter */
    public GenericComponentParams getComponentParams() {
        return this.componentParams;
    }

    @Override // bm.c
    public void N(Context context) {
        String downloadUrl;
        s.i(context, "context");
        cm.e storeAction = b().getStoreAction();
        e.DownloadPdf downloadPdf = storeAction instanceof e.DownloadPdf ? (e.DownloadPdf) storeAction : null;
        if (downloadPdf == null || (downloadUrl = downloadPdf.getDownloadUrl()) == null) {
            downloadUrl = "";
        }
        try {
            this.pdfOpener.a(context, downloadUrl);
        } catch (IllegalStateException e11) {
            String message = e11.getMessage();
            H(new ComponentException(message != null ? message : "", e11.getCause()));
        }
    }

    @Override // bm.c
    public void R(Context context, View view) {
        s.i(context, "context");
        s.i(view, "view");
        String paymentMethodType = b().getPaymentMethodType();
        if (paymentMethodType == null) {
            paymentMethodType = "";
        }
        pf.j jVar = pf.j.f61443a;
        Calendar calendar = Calendar.getInstance();
        s.h(calendar, "getInstance(...)");
        String strB = pf.j.b(jVar, calendar, null, 2, null);
        t0 t0Var = t0.f45130a;
        String str = String.format("%s-%s.png", Arrays.copyOf(new Object[]{paymentMethodType, strB}, 2));
        s.h(str, "format(...)");
        k.d(S(), null, null, new b(context, view, str, null), 3, null);
    }

    @Override // nf.i
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public VoucherOutputData b() {
        return this._outputDataFlow.getValue();
    }

    public void Y() {
        this.observerRepository.b();
    }

    @Override // nf.a
    public void Z(CheckoutException checkoutException) {
        c.a.a(this, checkoutException);
    }

    @Override // nf.i
    public g<VoucherOutputData> c() {
        return this.outputDataFlow;
    }

    @Override // nf.b
    public void f() {
        Y();
        this._coroutineScope = null;
    }

    @Override // ol.d0
    public g<j> k() {
        return this.viewFlow;
    }

    @Override // bm.c
    public g<cm.f> m() {
        return this.eventFlow;
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        this._coroutineScope = coroutineScope;
        b0();
    }

    @Override // nf.a
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, z30.l<? super ef.b, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(null, w(), A(), lifecycleOwner, coroutineScope, callback);
    }

    @Override // nf.a
    public g<CheckoutException> w() {
        return this.exceptionFlow;
    }

    @Override // ef.x
    /* JADX INFO: renamed from: x, reason: from getter */
    public s0 getSavedStateHandle() {
        return this.savedStateHandle;
    }

    @Override // vf.d
    public void y(Context context, String requiredPermission, sf.f callback) {
        s.i(context, "context");
        s.i(requiredPermission, "requiredPermission");
        s.i(callback, "callback");
        this.permissionChannel.a(new PermissionRequestData(requiredPermission, callback));
    }
}
