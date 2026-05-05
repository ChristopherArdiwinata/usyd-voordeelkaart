package mk;

import android.app.Activity;
import android.content.Intent;
import androidx.view.LifecycleOwner;
import androidx.view.s0;
import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.components.core.action.RedirectAction;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.checkout.core.exception.HttpException;
import com.adyen.checkout.core.exception.ModelSerializationException;
import com.adyen.checkout.redirect.internal.data.model.NativeRedirectRequest;
import com.adyen.checkout.redirect.internal.data.model.NativeRedirectResponse;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ef.e;
import ef.t;
import ef.x;
import ef.y;
import f70.k;
import f70.o0;
import ff.a;
import g40.l;
import h70.g;
import i70.r0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.z;
import l30.j0;
import l30.v;
import of.GenericComponentParams;
import ol.j;
import org.json.JSONObject;
import sf.b;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: DefaultRedirectDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 v2\u00020\u00012\u00020\u0002:\u0001KBA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00132\b\u0010%\u001a\u0004\u0018\u00010\u001c2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u001cH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00132\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0013H\u0002¢\u0006\u0004\b1\u0010\u0015J\u0017\u00104\u001a\u00020\u00132\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J3\u0010;\u001a\u00020\u00132\u0006\u00107\u001a\u0002062\u0006\u00103\u001a\u0002022\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001308H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0013H\u0016¢\u0006\u0004\b=\u0010\u0015J\u001f\u0010?\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020>2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00132\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u00132\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\bE\u0010.J\u001d\u0010H\u001a\u00020\u00132\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00130FH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0013H\u0016¢\u0006\u0004\bJ\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010UR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010VR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010WR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\"0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010[R \u0010b\u001a\b\u0012\u0004\u0012\u00020\"0]8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020+0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010[R \u0010g\u001a\b\u0012\u0004\u0012\u00020+0]8\u0016X\u0096\u0004¢\u0006\f\n\u0004\be\u0010_\u001a\u0004\bf\u0010aR\"\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010h0]8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u0010_\u001a\u0004\be\u0010aR\u0018\u0010m\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR/\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010n\u001a\u0004\u0018\u00010\u00168B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010\u0019R\u0014\u00103\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bt\u0010u¨\u0006w"}, d2 = {"Lmk/a;", "Lmk/c;", "Lef/x;", "Lef/e;", "observerRepository", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lof/m;", "componentParams", "Lml/b;", "redirectHandler", "Lef/t;", "paymentDataRepository", "Lkk/a;", "nativeRedirectService", "Lff/b;", "analyticsManager", "<init>", "(Lef/e;Landroidx/lifecycle/s0;Lof/m;Lml/b;Lef/t;Lkk/a;Lff/b;)V", "Ll30/j0;", "f0", "()V", "Lcom/adyen/checkout/components/core/action/RedirectAction;", "action", "b0", "(Lcom/adyen/checkout/components/core/action/RedirectAction;)V", "Landroid/app/Activity;", "activity", "", "url", "d0", "(Landroid/app/Activity;Ljava/lang/String;)V", "Lorg/json/JSONObject;", "details", "Lcom/adyen/checkout/components/core/ActionComponentData;", i.f21753n, "(Lorg/json/JSONObject;)Lcom/adyen/checkout/components/core/ActionComponentData;", "nativeRedirectData", "Y", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "message", "h0", "(Ljava/lang/String;)V", "Lcom/adyen/checkout/core/exception/CheckoutException;", "e", i.f21760u, "(Lcom/adyen/checkout/core/exception/CheckoutException;)V", "J", "(Lorg/json/JSONObject;)V", "E", "Lf70/o0;", "coroutineScope", "q", "(Lf70/o0;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/b;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "e0", "Lcom/adyen/checkout/components/core/action/Action;", "K", "(Lcom/adyen/checkout/components/core/action/Action;Landroid/app/Activity;)V", "Landroid/content/Intent;", "intent", "h", "(Landroid/content/Intent;)V", "Z", "Lkotlin/Function0;", "listener", "d", "(Lz30/a;)V", "f", "a", "Lef/e;", "b", "Landroidx/lifecycle/s0;", "x", "()Landroidx/lifecycle/s0;", "c", "Lof/m;", "T", "()Lof/m;", "Lml/b;", "Lef/t;", "Lkk/a;", "g", "Lff/b;", "Lh70/g;", "Lh70/g;", "detailsChannel", "Li70/g;", "i", "Li70/g;", "z", "()Li70/g;", "detailsFlow", "j", "exceptionChannel", "k", "w", "exceptionFlow", "Lol/j;", "l", "viewFlow", "m", "Lf70/o0;", "_coroutineScope", "<set-?>", "n", "Lef/y;", m20.a.f49005b, "()Lcom/adyen/checkout/components/core/action/RedirectAction;", "g0", "W", "()Lf70/o0;", "o", "redirect_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements c, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s0 savedStateHandle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final GenericComponentParams componentParams;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ml.b redirectHandler;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final t paymentDataRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final kk.a nativeRedirectService;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final g<ActionComponentData> detailsChannel;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final i70.g<ActionComponentData> detailsFlow;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final g<CheckoutException> exceptionChannel;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final i70.g<CheckoutException> exceptionFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final i70.g<j> viewFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private o0 _coroutineScope;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final y action;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f49919p = {kotlin.jvm.internal.o0.f(new z(a.class, "action", "getAction()Lcom/adyen/checkout/components/core/action/RedirectAction;", 0))};

    /* JADX INFO: compiled from: DefaultRedirectDelegate.kt */
    @f(c = "com.adyen.checkout.redirect.internal.ui.DefaultRedirectDelegate$handleNativeRedirect$1", f = "DefaultRedirectDelegate.kt", l = {191}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f49934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f49935b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ JSONObject f49936c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f49937d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, JSONObject jSONObject, a aVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f49935b = str;
            this.f49936c = jSONObject;
            this.f49937d = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f49935b, this.f49936c, this.f49937d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f49934a;
            try {
                if (i11 == 0) {
                    v.b(obj);
                    String str = this.f49935b;
                    String strE = com.adyen.checkout.core.internal.data.model.a.e(this.f49936c, "returnUrlQueryString");
                    if (strE == null) {
                        strE = "";
                    }
                    NativeRedirectRequest nativeRedirectRequest = new NativeRedirectRequest(str, strE);
                    kk.a aVar = this.f49937d.nativeRedirectService;
                    String clientKey = this.f49937d.getComponentParams().getClientKey();
                    this.f49934a = 1;
                    obj = aVar.b(nativeRedirectRequest, clientKey, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                this.f49937d.J(NativeRedirectResponse.SERIALIZER.a((NativeRedirectResponse) obj));
            } catch (HttpException e11) {
                this.f49937d.h0("Network error");
                this.f49937d.L(e11);
            } catch (ModelSerializationException e12) {
                this.f49937d.h0("Serialization error");
                this.f49937d.L(e12);
            }
            return j0.f45804a;
        }
    }

    public a(e observerRepository, s0 savedStateHandle, GenericComponentParams componentParams, ml.b redirectHandler, t paymentDataRepository, kk.a nativeRedirectService, ff.b bVar) {
        s.i(observerRepository, "observerRepository");
        s.i(savedStateHandle, "savedStateHandle");
        s.i(componentParams, "componentParams");
        s.i(redirectHandler, "redirectHandler");
        s.i(paymentDataRepository, "paymentDataRepository");
        s.i(nativeRedirectService, "nativeRedirectService");
        this.observerRepository = observerRepository;
        this.savedStateHandle = savedStateHandle;
        this.componentParams = componentParams;
        this.redirectHandler = redirectHandler;
        this.paymentDataRepository = paymentDataRepository;
        this.nativeRedirectService = nativeRedirectService;
        this.analyticsManager = bVar;
        g<ActionComponentData> gVarA = pf.c.a();
        this.detailsChannel = gVarA;
        this.detailsFlow = i70.i.S(gVarA);
        g<CheckoutException> gVarA2 = pf.c.a();
        this.exceptionChannel = gVarA2;
        this.exceptionFlow = i70.i.S(gVarA2);
        this.viewFlow = r0.a(mk.b.f49938a);
        this.action = new y("ACTION_KEY");
    }

    private final void E() {
        g0(null);
    }

    private final ActionComponentData H(JSONObject details) {
        return new ActionComponentData(this.paymentDataRepository.b(), details);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(JSONObject details) {
        this.detailsChannel.a(H(details));
        E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L(CheckoutException e11) {
        this.exceptionChannel.a(e11);
        E();
    }

    private final RedirectAction S() {
        return (RedirectAction) this.action.getValue(this, f49919p[0]);
    }

    private final o0 W() {
        o0 o0Var = this._coroutineScope;
        if (o0Var != null) {
            return o0Var;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final void Y(String nativeRedirectData, JSONObject details) {
        k.d(W(), null, null, new b(nativeRedirectData, details, this, null), 3, null);
    }

    private final void b0(RedirectAction action) {
        if (s.e(action.getType(), "nativeRedirect")) {
            this.paymentDataRepository.c(action.getNativeRedirectData());
        } else {
            this.paymentDataRepository.d(action.getPaymentData());
        }
    }

    private final void d0(Activity activity, String url) {
        try {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = a.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar, "CO." + name, "makeRedirect - " + url, null);
            }
            this.redirectHandler.a(activity, url);
        } catch (CheckoutException e11) {
            ff.j jVar = ff.j.f30326a;
            RedirectAction redirectActionS = S();
            String paymentMethodType = redirectActionS != null ? redirectActionS.getPaymentMethodType() : null;
            if (paymentMethodType == null) {
                paymentMethodType = "";
            }
            a.Error errorF = ff.j.f(jVar, paymentMethodType, ff.i.REDIRECT_FAILED, null, null, 12, null);
            ff.b bVar = this.analyticsManager;
            if (bVar != null) {
                bVar.b(errorF);
            }
            L(e11);
        }
    }

    private final void f0() {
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
        RedirectAction redirectActionS = S();
        if (redirectActionS != null) {
            b0(redirectActionS);
        }
    }

    private final void g0(RedirectAction redirectAction) {
        this.action.a(this, f49919p[0], redirectAction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h0(String message) {
        ff.j jVar = ff.j.f30326a;
        RedirectAction redirectActionS = S();
        String paymentMethodType = redirectActionS != null ? redirectActionS.getPaymentMethodType() : null;
        if (paymentMethodType == null) {
            paymentMethodType = "";
        }
        a.Error errorF = ff.j.f(jVar, paymentMethodType, ff.i.API_NATIVE_REDIRECT, null, message, 4, null);
        ff.b bVar = this.analyticsManager;
        if (bVar != null) {
            bVar.b(errorF);
        }
    }

    @Override // nf.a
    public void K(Action action, Activity activity) {
        s.i(action, "action");
        s.i(activity, "activity");
        if (!(action instanceof RedirectAction)) {
            L(new ComponentException("Unsupported action", null, 2, null));
            return;
        }
        RedirectAction redirectAction = (RedirectAction) action;
        g0(redirectAction);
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
        b0(redirectAction);
        d0(activity, redirectAction.getUrl());
    }

    @Override // nf.b
    /* JADX INFO: renamed from: T, reason: from getter */
    public GenericComponentParams getComponentParams() {
        return this.componentParams;
    }

    @Override // nf.a
    public void Z(CheckoutException e11) {
        s.i(e11, "e");
        L(e11);
    }

    @Override // nf.g
    public void d(z30.a<j0> listener) {
        s.i(listener, "listener");
        this.redirectHandler.d(listener);
    }

    public void e0() {
        this.observerRepository.b();
    }

    @Override // nf.b
    public void f() {
        e0();
        this.redirectHandler.b();
        this._coroutineScope = null;
    }

    @Override // nf.d
    public void h(Intent intent) {
        s.i(intent, "intent");
        try {
            JSONObject jSONObjectC = this.redirectHandler.c(intent.getData());
            String strA = this.paymentDataRepository.a();
            RedirectAction redirectActionS = S();
            if (s.e(redirectActionS != null ? redirectActionS.getType() : null, "nativeRedirect")) {
                Y(strA, jSONObjectC);
            } else {
                J(jSONObjectC);
            }
        } catch (CheckoutException e11) {
            ff.j jVar = ff.j.f30326a;
            RedirectAction redirectActionS2 = S();
            String paymentMethodType = redirectActionS2 != null ? redirectActionS2.getPaymentMethodType() : null;
            if (paymentMethodType == null) {
                paymentMethodType = "";
            }
            a.Error errorF = ff.j.f(jVar, paymentMethodType, ff.i.REDIRECT_PARSE_FAILED, null, null, 12, null);
            ff.b bVar = this.analyticsManager;
            if (bVar != null) {
                bVar.b(errorF);
            }
            L(e11);
        }
    }

    @Override // ol.d0
    public i70.g<j> k() {
        return this.viewFlow;
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        this._coroutineScope = coroutineScope;
        f0();
    }

    @Override // nf.a
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, z30.l<? super ef.b, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(z(), w(), null, lifecycleOwner, coroutineScope, callback);
    }

    @Override // nf.a
    public i70.g<CheckoutException> w() {
        return this.exceptionFlow;
    }

    @Override // ef.x
    /* JADX INFO: renamed from: x, reason: from getter */
    public s0 getSavedStateHandle() {
        return this.savedStateHandle;
    }

    @Override // nf.c
    public i70.g<ActionComponentData> z() {
        return this.detailsFlow;
    }
}
