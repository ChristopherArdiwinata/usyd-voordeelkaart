package com.adyen.checkout.twint.action.internal.ui;

import android.app.Activity;
import androidx.view.LifecycleOwner;
import androidx.view.s0;
import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.components.core.action.SdkAction;
import com.adyen.checkout.components.core.action.SdkData;
import com.adyen.checkout.components.core.action.TwintSdkData;
import com.adyen.checkout.components.core.internal.data.model.StatusResponse;
import com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.checkout.twint.action.internal.ui.b;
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
import h70.g;
import i70.r0;
import java.util.concurrent.TimeUnit;
import kf.h;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.z;
import l30.j0;
import l30.u;
import l30.v;
import of.GenericComponentParams;
import of.TimerData;
import ol.j;
import org.json.JSONObject;
import pf.o;
import sf.b;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: DefaultTwintActionDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000 N2\u00020\u00012\u00020\u0002:\u0001JB9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u0013J\u001d\u0010 \u001a\u00020\u00112\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00112\u0006\u0010*\u001a\u00020%H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00112\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00112\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b1\u0010,J\u000f\u00102\u001a\u00020\u0011H\u0002¢\u0006\u0004\b2\u0010\u0013J\u0017\u00105\u001a\u00020\u00112\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J3\u0010<\u001a\u00020\u00112\u0006\u00108\u001a\u0002072\u0006\u00104\u001a\u0002032\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u001109H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0011H\u0016¢\u0006\u0004\b>\u0010\u0013J\u001f\u0010B\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020?2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u00112\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\bG\u00100J\u000f\u0010H\u001a\u00020\u0011H\u0016¢\u0006\u0004\bH\u0010\u0013J\u000f\u0010I\u001a\u00020\u0011H\u0016¢\u0006\u0004\bI\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010VR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010WR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020'0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR \u0010a\u001a\b\u0012\u0004\u0012\u00020'0\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020-0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010ZR \u0010f\u001a\b\u0012\u0004\u0012\u00020-0\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bd\u0010^\u001a\u0004\be\u0010`R\"\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010g0\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bh\u0010^\u001a\u0004\bh\u0010`R \u0010m\u001a\b\u0012\u0004\u0012\u00020j0\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bk\u0010^\u001a\u0004\bl\u0010`R\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020n0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010ZR \u0010s\u001a\b\u0012\u0004\u0012\u00020n0\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bq\u0010^\u001a\u0004\br\u0010`R\u0018\u0010v\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010z\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR;\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u000e\u0010{\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b5\u0010|\u001a\u0004\b}\u0010~\"\u0004\b\u007f\u0010\u0018R6\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0080\u00012\t\u0010{\u001a\u0005\u0018\u00010\u0080\u00018B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0004\b<\u0010|\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u00104\u001a\u0002038BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u0088\u0001"}, d2 = {"Lcom/adyen/checkout/twint/action/internal/ui/a;", "Lel/b;", "Lef/x;", "Lef/e;", "observerRepository", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lof/m;", "componentParams", "Lef/t;", "paymentDataRepository", "Lkf/h;", "statusRepository", "Lff/b;", "analyticsManager", "<init>", "(Lef/e;Landroidx/lifecycle/s0;Lof/m;Lef/t;Lkf/h;Lff/b;)V", "Ll30/j0;", "f0", "()V", "Lcom/adyen/checkout/components/core/action/SdkAction;", "Lcom/adyen/checkout/components/core/action/TwintSdkData;", "action", "T", "(Lcom/adyen/checkout/components/core/action/SdkAction;)V", PaymentMethodDetails.SDK_DATA, "Y", "(Lcom/adyen/checkout/components/core/action/TwintSdkData;)V", "i0", "Ll30/u;", "Lcom/adyen/checkout/components/core/internal/data/model/StatusResponse;", "result", "d0", "(Ljava/lang/Object;)V", "statusResponse", "b0", "(Lcom/adyen/checkout/components/core/internal/data/model/StatusResponse;)V", "", StatusResponse.PAYLOAD, "Lcom/adyen/checkout/components/core/ActionComponentData;", "A", "(Ljava/lang/String;)Lcom/adyen/checkout/components/core/ActionComponentData;", "message", "j0", "(Ljava/lang/String;)V", "Lcom/adyen/checkout/core/exception/CheckoutException;", "e", i.f21753n, "(Lcom/adyen/checkout/core/exception/CheckoutException;)V", "E", "y", "Lf70/o0;", "coroutineScope", "q", "(Lf70/o0;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/b;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "e0", "Lcom/adyen/checkout/components/core/action/Action;", "Landroid/app/Activity;", "activity", "K", "(Lcom/adyen/checkout/components/core/action/Action;Landroid/app/Activity;)V", "Lvb/d;", "I", "(Lvb/d;)V", "Z", "B", "f", "a", "Lef/e;", "b", "Landroidx/lifecycle/s0;", "x", "()Landroidx/lifecycle/s0;", "c", "Lof/m;", i.f21760u, "()Lof/m;", "d", "Lef/t;", "Lkf/h;", "Lff/b;", "Lh70/g;", "g", "Lh70/g;", "detailsChannel", "Li70/g;", "h", "Li70/g;", "z", "()Li70/g;", "detailsFlow", "i", "exceptionChannel", "j", "w", "exceptionFlow", "Lol/j;", "k", "viewFlow", "Lof/s;", "l", "getTimerFlow", "timerFlow", "Lcom/adyen/checkout/twint/action/internal/ui/b;", "m", "payEventChannel", "n", "s", "payEventFlow", "o", "Lf70/o0;", "_coroutineScope", "Lf70/b2;", "p", "Lf70/b2;", "statusPollingJob", "<set-?>", "Lef/y;", "J", "()Lcom/adyen/checkout/components/core/action/SdkAction;", "g0", "", "W", "()Ljava/lang/Boolean;", "h0", "(Ljava/lang/Boolean;)V", "isPolling", m20.a.f49005b, "()Lf70/o0;", "twint-action_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements el.b, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s0 savedStateHandle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final GenericComponentParams componentParams;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final t paymentDataRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final h statusRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final g<ActionComponentData> detailsChannel;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final i70.g<ActionComponentData> detailsFlow;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final g<CheckoutException> exceptionChannel;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final i70.g<CheckoutException> exceptionFlow;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final i70.g<j> viewFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final i70.g<TimerData> timerFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final g<com.adyen.checkout.twint.action.internal.ui.b> payEventChannel;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final i70.g<com.adyen.checkout.twint.action.internal.ui.b> payEventFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private o0 _coroutineScope;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private b2 statusPollingJob;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final y action;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final y isPolling;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f13814y = {kotlin.jvm.internal.o0.f(new z(a.class, "action", "getAction()Lcom/adyen/checkout/components/core/action/SdkAction;", 0)), kotlin.jvm.internal.o0.f(new z(a.class, "isPolling", "isPolling()Ljava/lang/Boolean;", 0))};
    private static final long A = TimeUnit.MINUTES.toMillis(15);

    /* JADX INFO: compiled from: DefaultTwintActionDelegate.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13833a;

        static {
            int[] iArr = new int[vb.d.values().length];
            try {
                iArr[vb.d.TW_B_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vb.d.TW_B_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[vb.d.TW_B_APP_NOT_INSTALLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13833a = iArr;
        }
    }

    /* JADX INFO: compiled from: DefaultTwintActionDelegate.kt */
    @f(c = "com.adyen.checkout.twint.action.internal.ui.DefaultTwintActionDelegate$startStatusPolling$1", f = "DefaultTwintActionDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ll30/u;", "Lcom/adyen/checkout/components/core/internal/data/model/StatusResponse;", "it", "Ll30/j0;", "<anonymous>", "(Ll30/u;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<u<? extends StatusResponse>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13835b;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = a.this.new c(continuation);
            cVar.f13835b = obj;
            return cVar;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(u<? extends StatusResponse> uVar, Continuation<? super j0> continuation) {
            return invoke(uVar.getValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f13834a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            a.this.d0(((u) this.f13835b).getValue());
            return j0.f45804a;
        }

        public final Object invoke(Object obj, Continuation<? super j0> continuation) {
            return ((c) create(u.a(obj), continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: DefaultTwintActionDelegate.kt */
    @f(c = "com.adyen.checkout.twint.action.internal.ui.DefaultTwintActionDelegate$timerFlow$1", f = "DefaultTwintActionDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Li70/h;", "Lof/s;", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends m implements p<i70.h<? super TimerData>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13837a;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(i70.h<? super TimerData> hVar, Continuation<? super j0> continuation) {
            return ((d) create(hVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f13837a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return j0.f45804a;
        }
    }

    public a(e observerRepository, s0 savedStateHandle, GenericComponentParams componentParams, t paymentDataRepository, h statusRepository, ff.b bVar) {
        s.i(observerRepository, "observerRepository");
        s.i(savedStateHandle, "savedStateHandle");
        s.i(componentParams, "componentParams");
        s.i(paymentDataRepository, "paymentDataRepository");
        s.i(statusRepository, "statusRepository");
        this.observerRepository = observerRepository;
        this.savedStateHandle = savedStateHandle;
        this.componentParams = componentParams;
        this.paymentDataRepository = paymentDataRepository;
        this.statusRepository = statusRepository;
        this.analyticsManager = bVar;
        g<ActionComponentData> gVarA = pf.c.a();
        this.detailsChannel = gVarA;
        this.detailsFlow = i70.i.S(gVarA);
        g<CheckoutException> gVarA2 = pf.c.a();
        this.exceptionChannel = gVarA2;
        this.exceptionFlow = i70.i.S(gVarA2);
        this.viewFlow = r0.a(el.a.f26623a);
        this.timerFlow = i70.i.F(new d(null));
        g<com.adyen.checkout.twint.action.internal.ui.b> gVarA3 = pf.c.a();
        this.payEventChannel = gVarA3;
        this.payEventFlow = i70.i.S(gVarA3);
        this.action = new y("ACTION_KEY");
        this.isPolling = new y("IS_POLLING_KEY");
    }

    private final ActionComponentData A(String payload) {
        return new ActionComponentData(null, new JSONObject().put(StatusResponse.PAYLOAD, payload));
    }

    private final void E(String payload) {
        this.detailsChannel.a(A(payload));
        y();
    }

    private final void H(CheckoutException e11) {
        this.exceptionChannel.a(e11);
        y();
    }

    private final SdkAction<TwintSdkData> J() {
        return (SdkAction) this.action.getValue(this, f13814y[0]);
    }

    private final o0 S() {
        o0 o0Var = this._coroutineScope;
        if (o0Var != null) {
            return o0Var;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final void T(SdkAction<TwintSdkData> action) {
        String paymentData = action.getPaymentData();
        this.paymentDataRepository.d(paymentData);
        if (paymentData != null) {
            if (s.e(W(), Boolean.TRUE)) {
                i0();
                return;
            }
            return;
        }
        sf.a aVar = sf.a.ERROR;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "Payment data is null", null);
        }
        H(new ComponentException("Payment data is null", null, 2, null));
    }

    private final Boolean W() {
        return (Boolean) this.isPolling.getValue(this, f13814y[1]);
    }

    private final void Y(TwintSdkData sdkData) {
        this.payEventChannel.a(sdkData.isStored() ? new b.Recurring(sdkData.getToken()) : new b.OneTime(sdkData.getToken()));
    }

    private final void b0(StatusResponse statusResponse) {
        String payload = statusResponse.getPayload();
        if (o.f61448a.a(statusResponse)) {
            if (payload == null || payload.length() == 0) {
                H(new ComponentException("Payload is missing from StatusResponse.", null, 2, null));
            } else {
                E(payload);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d0(Object result) {
        Throwable thE = u.e(result);
        if (thE != null) {
            sf.a aVar = sf.a.ERROR;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = a.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Error while polling status", thE);
            }
            H(new ComponentException("Error while polling status.", thE));
            return;
        }
        StatusResponse statusResponse = (StatusResponse) result;
        sf.a aVar2 = sf.a.VERBOSE;
        b.Companion companion2 = sf.b.INSTANCE;
        if (companion2.a().b(aVar2)) {
            String name2 = a.class.getName();
            s.f(name2);
            String strC12 = r.c1(r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = r.I0(strC12, "Kt");
            }
            sf.b bVarA = companion2.a();
            bVarA.a(aVar2, "CO." + name2, "Status changed - " + statusResponse.getResultCode(), null);
        }
        b0(statusResponse);
    }

    private final void f0() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "Restoring state", null);
        }
        SdkAction<TwintSdkData> sdkActionJ = J();
        if (sdkActionJ != null) {
            T(sdkActionJ);
        }
    }

    private final void g0(SdkAction<TwintSdkData> sdkAction) {
        this.action.a(this, f13814y[0], sdkAction);
    }

    private final void h0(Boolean bool) {
        this.isPolling.a(this, f13814y[1], bool);
    }

    private final void i0() {
        h0(Boolean.TRUE);
        b2 b2Var = this.statusPollingJob;
        if (b2Var != null) {
            b2.a.a(b2Var, null, 1, null);
        }
        String strB = this.paymentDataRepository.b();
        if (strB == null) {
            H(new ComponentException("PaymentData should not be null.", null, 2, null));
        } else {
            this.statusPollingJob = i70.i.K(i70.i.P(this.statusRepository.b(strB, A), new c(null)), S());
        }
    }

    private final void j0(String message) {
        ff.j jVar = ff.j.f30326a;
        SdkAction<TwintSdkData> sdkActionJ = J();
        String paymentMethodType = sdkActionJ != null ? sdkActionJ.getPaymentMethodType() : null;
        if (paymentMethodType == null) {
            paymentMethodType = "";
        }
        a.Error errorF = ff.j.f(jVar, paymentMethodType, ff.i.THIRD_PARTY, null, message, 4, null);
        ff.b bVar = this.analyticsManager;
        if (bVar != null) {
            bVar.b(errorF);
        }
    }

    private final void y() {
        g0(null);
        h0(null);
    }

    @Override // nf.h
    public void B() {
        String strB;
        if (this.statusPollingJob == null || (strB = this.paymentDataRepository.b()) == null) {
            return;
        }
        this.statusRepository.a(strB);
    }

    @Override // el.b
    public void I(vb.d result) {
        s.i(result, "result");
        int i11 = b.f13833a[result.ordinal()];
        if (i11 == 1) {
            i0();
            return;
        }
        if (i11 == 2) {
            j0("Twint result is error");
            Z(new ComponentException("Twint encountered an error.", null, 2, null));
        } else {
            if (i11 != 3) {
                return;
            }
            j0("Twint app not installed");
            Z(new ComponentException("Twint app not installed.", null, 2, null));
        }
    }

    @Override // nf.a
    public void K(Action action, Activity activity) {
        s.i(action, "action");
        s.i(activity, "activity");
        if (!(action instanceof SdkAction)) {
            H(new ComponentException("Unsupported action", null, 2, null));
            return;
        }
        SdkAction<TwintSdkData> sdkAction = (SdkAction) action;
        SdkData sdkData = sdkAction.getSdkData();
        if (sdkAction.getSdkData() == null || !(sdkData instanceof TwintSdkData)) {
            H(new ComponentException("SDK Data is null or of wrong type", null, 2, null));
            return;
        }
        g0(sdkAction);
        ff.j jVar = ff.j.f30326a;
        String paymentMethodType = action.getPaymentMethodType();
        String str = paymentMethodType == null ? "" : paymentMethodType;
        String type = action.getType();
        a.Log logB = ff.j.b(jVar, str, type == null ? "" : type, null, 4, null);
        ff.b bVar = this.analyticsManager;
        if (bVar != null) {
            bVar.b(logB);
        }
        T(sdkAction);
        Y((TwintSdkData) sdkData);
    }

    @Override // nf.b
    /* JADX INFO: renamed from: L, reason: from getter */
    public GenericComponentParams getComponentParams() {
        return this.componentParams;
    }

    @Override // nf.a
    public void Z(CheckoutException e11) {
        s.i(e11, "e");
        H(e11);
    }

    public void e0() {
        this.observerRepository.b();
    }

    @Override // nf.b
    public void f() {
        e0();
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

    @Override // el.b
    public i70.g<com.adyen.checkout.twint.action.internal.ui.b> s() {
        return this.payEventFlow;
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
