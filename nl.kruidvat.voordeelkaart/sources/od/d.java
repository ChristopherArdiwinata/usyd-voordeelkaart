package od;

import android.app.Activity;
import androidx.view.LifecycleOwner;
import androidx.view.s0;
import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.components.core.action.AwaitAction;
import com.adyen.checkout.components.core.internal.data.model.StatusResponse;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ef.e;
import ef.t;
import ef.x;
import ef.y;
import f70.b2;
import f70.o0;
import ff.a;
import g40.l;
import i70.b0;
import i70.g;
import i70.r0;
import java.util.concurrent.TimeUnit;
import kf.h;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.z;
import l30.j0;
import l30.v;
import od.b;
import of.GenericComponentParams;
import of.TimerData;
import ol.j;
import org.json.JSONException;
import org.json.JSONObject;
import pd.AwaitOutputData;
import pf.o;
import sf.b;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: DefaultAwaitDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 [2\u00020\u00012\u00020\u0002:\u0001WBA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u0017\u0010 \u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J%\u0010*\u001a\u00020\u00132\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u0017\u001a\u00020$H\u0002¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020\u00132\b\u0010,\u001a\u0004\u0018\u00010(2\u0006\u0010\u0017\u001a\u00020$H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00132\u0006\u0010,\u001a\u00020(H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00107\u001a\u0002062\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0002042\u0006\u00109\u001a\u00020\"H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020\u00132\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00132\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0013H\u0002¢\u0006\u0004\bB\u0010\u0015J\u0017\u0010E\u001a\u00020\u00132\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ3\u0010L\u001a\u00020\u00132\u0006\u0010H\u001a\u00020G2\u0006\u0010D\u001a\u00020C2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\u00130IH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0013H\u0016¢\u0006\u0004\bN\u0010\u0015J\u001f\u0010O\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\bO\u0010PJ\u001d\u0010S\u001a\u00020\u00132\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00130QH\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0013H\u0016¢\u0006\u0004\bU\u0010\u0015J\u000f\u0010V\u001a\u00020\u0013H\u0016¢\u0006\u0004\bV\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010aR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010bR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010cR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020/0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR \u0010n\u001a\b\u0012\u0004\u0012\u00020/0j8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\b]\u0010mR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u0002060o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR \u0010u\u001a\b\u0012\u0004\u0012\u0002060j8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bs\u0010l\u001a\u0004\bt\u0010mR\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00020<0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010qR \u0010z\u001a\b\u0012\u0004\u0012\u00020<0j8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bx\u0010l\u001a\u0004\by\u0010mR\"\u0010}\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010{0j8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b|\u0010l\u001a\u0004\bs\u0010mR\"\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020~0j8\u0016X\u0096\u0004¢\u0006\r\n\u0004\b\u007f\u0010l\u001a\u0005\b\u0080\u0001\u0010mR\u001b\u0010\u0084\u0001\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001b\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bE\u0010\u0086\u0001R4\u0010\u0017\u001a\u0004\u0018\u00010\u00162\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00168B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0005\bL\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0005\b\u008c\u0001\u0010!R\u0016\u0010D\u001a\u00020C8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u008f\u0001"}, d2 = {"Lod/d;", "Lod/b;", "Lef/x;", "Lef/e;", "observerRepository", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lof/m;", "componentParams", "Lml/b;", "redirectHandler", "Lkf/h;", "statusRepository", "Lef/t;", "paymentDataRepository", "Lff/b;", "analyticsManager", "<init>", "(Lef/e;Landroidx/lifecycle/s0;Lof/m;Lml/b;Lkf/h;Lef/t;Lff/b;)V", "Ll30/j0;", "i0", "()V", "Lcom/adyen/checkout/components/core/action/AwaitAction;", "action", "Landroid/app/Activity;", "activity", "d0", "(Lcom/adyen/checkout/components/core/action/AwaitAction;Landroid/app/Activity;)V", "", "k0", "(Lcom/adyen/checkout/components/core/action/AwaitAction;)Z", "e0", "b0", "(Lcom/adyen/checkout/components/core/action/AwaitAction;)V", "", "paymentData", "Lcom/adyen/checkout/components/core/action/Action;", "l0", "(Ljava/lang/String;Lcom/adyen/checkout/components/core/action/Action;)V", "Ll30/u;", "Lcom/adyen/checkout/components/core/internal/data/model/StatusResponse;", "result", "g0", "(Ljava/lang/Object;Lcom/adyen/checkout/components/core/action/Action;)V", "statusResponse", "J", "(Lcom/adyen/checkout/components/core/internal/data/model/StatusResponse;Lcom/adyen/checkout/components/core/action/Action;)V", "Lpd/a;", i.f21753n, "()Lpd/a;", "f0", "(Lcom/adyen/checkout/components/core/internal/data/model/StatusResponse;)V", "Lorg/json/JSONObject;", "details", "Lcom/adyen/checkout/components/core/ActionComponentData;", "A", "(Lorg/json/JSONObject;)Lcom/adyen/checkout/components/core/ActionComponentData;", StatusResponse.PAYLOAD, "E", "(Ljava/lang/String;)Lorg/json/JSONObject;", "Lcom/adyen/checkout/core/exception/CheckoutException;", "e", m20.a.f49005b, "(Lcom/adyen/checkout/core/exception/CheckoutException;)V", i.f21760u, "(Lorg/json/JSONObject;)V", "y", "Lf70/o0;", "coroutineScope", "q", "(Lf70/o0;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/b;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "h0", "K", "(Lcom/adyen/checkout/components/core/action/Action;Landroid/app/Activity;)V", "Lkotlin/Function0;", "listener", "d", "(Lz30/a;)V", "B", "f", "a", "Lef/e;", "b", "Landroidx/lifecycle/s0;", "x", "()Landroidx/lifecycle/s0;", "c", "Lof/m;", "W", "()Lof/m;", "Lml/b;", "Lkf/h;", "Lef/t;", "g", "Lff/b;", "Li70/b0;", "h", "Li70/b0;", "_outputDataFlow", "Li70/g;", "i", "Li70/g;", "()Li70/g;", "outputDataFlow", "Lh70/g;", "j", "Lh70/g;", "detailsChannel", "k", "z", "detailsFlow", "l", "exceptionChannel", "m", "w", "exceptionFlow", "Lol/j;", "n", "viewFlow", "Lof/s;", "o", "getTimerFlow", "timerFlow", "p", "Lf70/o0;", "_coroutineScope", "Lf70/b2;", "Lf70/b2;", "statusPollingJob", "<set-?>", "Lef/y;", "T", "()Lcom/adyen/checkout/components/core/action/AwaitAction;", "j0", "Y", "()Lf70/o0;", "await_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements od.b, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s0 savedStateHandle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final GenericComponentParams componentParams;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ml.b redirectHandler;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final h statusRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final t paymentDataRepository;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final b0<AwaitOutputData> _outputDataFlow;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final g<AwaitOutputData> outputDataFlow;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final h70.g<ActionComponentData> detailsChannel;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final g<ActionComponentData> detailsFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final h70.g<CheckoutException> exceptionChannel;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final g<CheckoutException> exceptionFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final g<j> viewFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final g<TimerData> timerFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private o0 _coroutineScope;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private b2 statusPollingJob;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final y action;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f57173y = {kotlin.jvm.internal.o0.f(new z(d.class, "action", "getAction()Lcom/adyen/checkout/components/core/action/AwaitAction;", 0))};
    private static final long A = TimeUnit.MINUTES.toMillis(15);

    /* JADX INFO: compiled from: DefaultAwaitDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements z30.a<j0> {
        b() {
            super(0);
        }

        public final void a() {
            d.this.B();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultAwaitDelegate.kt */
    @f(c = "com.adyen.checkout.await.internal.ui.DefaultAwaitDelegate$startStatusPolling$1", f = "DefaultAwaitDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ll30/u;", "Lcom/adyen/checkout/components/core/internal/data/model/StatusResponse;", "it", "Ll30/j0;", "<anonymous>", "(Ll30/u;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<l30.u<? extends StatusResponse>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f57194b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Action f57196d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Action action, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f57196d = action;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = d.this.new c(this.f57196d, continuation);
            cVar.f57194b = obj;
            return cVar;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(l30.u<? extends StatusResponse> uVar, Continuation<? super j0> continuation) {
            return invoke(uVar.getValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f57193a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            d.this.g0(((l30.u) this.f57194b).getValue(), this.f57196d);
            return j0.f45804a;
        }

        public final Object invoke(Object obj, Continuation<? super j0> continuation) {
            return ((c) create(l30.u.a(obj), continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public d(e observerRepository, s0 savedStateHandle, GenericComponentParams componentParams, ml.b redirectHandler, h statusRepository, t paymentDataRepository, ff.b bVar) {
        s.i(observerRepository, "observerRepository");
        s.i(savedStateHandle, "savedStateHandle");
        s.i(componentParams, "componentParams");
        s.i(redirectHandler, "redirectHandler");
        s.i(statusRepository, "statusRepository");
        s.i(paymentDataRepository, "paymentDataRepository");
        this.observerRepository = observerRepository;
        this.savedStateHandle = savedStateHandle;
        this.componentParams = componentParams;
        this.redirectHandler = redirectHandler;
        this.statusRepository = statusRepository;
        this.paymentDataRepository = paymentDataRepository;
        this.analyticsManager = bVar;
        b0<AwaitOutputData> b0VarA = r0.a(H());
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        h70.g<ActionComponentData> gVarA = pf.c.a();
        this.detailsChannel = gVarA;
        this.detailsFlow = i70.i.S(gVarA);
        h70.g<CheckoutException> gVarA2 = pf.c.a();
        this.exceptionChannel = gVarA2;
        this.exceptionFlow = i70.i.S(gVarA2);
        this.viewFlow = r0.a(a.f57169a);
        this.timerFlow = i70.i.I(new TimerData[0]);
        this.action = new y("ACTION_KEY");
    }

    private final ActionComponentData A(JSONObject details) {
        return new ActionComponentData(this.paymentDataRepository.b(), details);
    }

    private final JSONObject E(String payload) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(StatusResponse.PAYLOAD, payload);
            return jSONObject;
        } catch (JSONException e11) {
            S(new ComponentException("Failed to create details.", e11));
            return jSONObject;
        }
    }

    private final AwaitOutputData H() {
        return new AwaitOutputData(false, null);
    }

    private final void J(StatusResponse statusResponse, Action action) {
        this._outputDataFlow.a(new AwaitOutputData(statusResponse != null && o.f61448a.a(statusResponse), action.getPaymentMethodType()));
    }

    private final void L(JSONObject details) {
        this.detailsChannel.a(A(details));
        y();
    }

    private final void S(CheckoutException e11) {
        this.exceptionChannel.a(e11);
        y();
    }

    private final AwaitAction T() {
        return (AwaitAction) this.action.getValue(this, f57173y[0]);
    }

    private final o0 Y() {
        o0 o0Var = this._coroutineScope;
        if (o0Var != null) {
            return o0Var;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final void b0(AwaitAction action) {
        String paymentData = action.getPaymentData();
        if (paymentData != null) {
            J(null, action);
            if (k0(action)) {
                return;
            }
            l0(paymentData, action);
            return;
        }
        sf.a aVar = sf.a.ERROR;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = d.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "Payment data is null", null);
        }
        S(new ComponentException("Payment data is null", null, 2, null));
    }

    private final void d0(AwaitAction action, Activity activity) {
        if (k0(action)) {
            e0(action, activity);
        }
    }

    private final void e0(AwaitAction action, Activity activity) {
        String url = action.getUrl();
        try {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = d.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar, "CO." + name, "makeRedirect - " + url, null);
            }
            this.redirectHandler.a(activity, url);
            String strB = this.paymentDataRepository.b();
            if (strB == null) {
                throw new CheckoutException("Payment data should not be null", null, 2, null);
            }
            l0(strB, action);
        } catch (CheckoutException e11) {
            S(e11);
        }
    }

    private final void f0(StatusResponse statusResponse) {
        String payload = statusResponse.getPayload();
        if (o.f61448a.a(statusResponse) && payload != null && payload.length() != 0) {
            L(E(payload));
            return;
        }
        S(new ComponentException("Payment was not completed. - " + statusResponse.getResultCode(), null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g0(Object result, Action action) {
        Throwable thE = l30.u.e(result);
        if (thE != null) {
            sf.a aVar = sf.a.ERROR;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = d.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Error while polling status", thE);
            }
            S(new ComponentException("Error while polling status", thE));
            return;
        }
        StatusResponse statusResponse = (StatusResponse) result;
        sf.a aVar2 = sf.a.VERBOSE;
        b.Companion companion2 = sf.b.INSTANCE;
        if (companion2.a().b(aVar2)) {
            String name2 = d.class.getName();
            s.f(name2);
            String strC12 = r.c1(r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = r.I0(strC12, "Kt");
            }
            sf.b bVarA = companion2.a();
            bVarA.a(aVar2, "CO." + name2, "Status changed - " + statusResponse.getResultCode(), null);
        }
        J(statusResponse, action);
        if (o.f61448a.a(statusResponse)) {
            f0(statusResponse);
        }
    }

    private final void i0() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = d.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "Restoring state", null);
        }
        AwaitAction awaitActionT = T();
        if (awaitActionT != null) {
            b0(awaitActionT);
        }
    }

    private final void j0(AwaitAction awaitAction) {
        this.action.a(this, f57173y[0], awaitAction);
    }

    private final boolean k0(AwaitAction action) {
        String url = action.getUrl();
        return !(url == null || url.length() == 0);
    }

    private final void l0(String paymentData, Action action) {
        b2 b2Var = this.statusPollingJob;
        if (b2Var != null) {
            b2.a.a(b2Var, null, 1, null);
        }
        this.statusPollingJob = i70.i.K(i70.i.P(this.statusRepository.b(paymentData, A), new c(action, null)), Y());
    }

    private final void y() {
        j0(null);
    }

    @Override // nf.h
    public void B() {
        String strB = this.paymentDataRepository.b();
        if (strB == null) {
            return;
        }
        this.statusRepository.a(strB);
    }

    @Override // nf.a
    public void K(Action action, Activity activity) {
        s.i(action, "action");
        s.i(activity, "activity");
        if (!(action instanceof AwaitAction)) {
            S(new ComponentException("Unsupported action", null, 2, null));
            return;
        }
        AwaitAction awaitAction = (AwaitAction) action;
        j0(awaitAction);
        this.paymentDataRepository.d(action.getPaymentData());
        ff.j jVar = ff.j.f30326a;
        String paymentMethodType = action.getPaymentMethodType();
        String str = paymentMethodType == null ? "" : paymentMethodType;
        String type = action.getType();
        a.Log logB = ff.j.b(jVar, str, type == null ? "" : type, null, 4, null);
        ff.b bVar = this.analyticsManager;
        if (bVar != null) {
            bVar.b(logB);
        }
        d0(awaitAction, activity);
        b0(awaitAction);
    }

    @Override // nf.b
    /* JADX INFO: renamed from: W, reason: from getter */
    public GenericComponentParams getComponentParams() {
        return this.componentParams;
    }

    @Override // nf.a
    public void Z(CheckoutException checkoutException) {
        b.a.a(this, checkoutException);
    }

    @Override // nf.i
    public g<AwaitOutputData> c() {
        return this.outputDataFlow;
    }

    @Override // nf.g
    public void d(z30.a<j0> listener) {
        s.i(listener, "listener");
        this.redirectHandler.d(listener);
    }

    @Override // nf.b
    public void f() {
        h0();
        b2 b2Var = this.statusPollingJob;
        if (b2Var != null) {
            b2.a.a(b2Var, null, 1, null);
        }
        this.statusPollingJob = null;
        this._coroutineScope = null;
    }

    public void h0() {
        this.observerRepository.b();
    }

    @Override // ol.d0
    public g<j> k() {
        return this.viewFlow;
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        this._coroutineScope = coroutineScope;
        i0();
    }

    @Override // nf.a
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, z30.l<? super ef.b, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(z(), w(), null, lifecycleOwner, coroutineScope, callback);
        pf.m.a(lifecycleOwner, new b());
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

    @Override // nf.c
    public g<ActionComponentData> z() {
        return this.detailsFlow;
    }
}
