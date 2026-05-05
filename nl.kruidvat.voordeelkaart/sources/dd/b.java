package dd;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import androidx.view.LifecycleOwner;
import androidx.view.s0;
import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.components.core.action.Threeds2ChallengeAction;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ef.PermissionRequestData;
import ef.x;
import ef.y;
import f70.o0;
import g40.l;
import i70.b0;
import i70.g;
import i70.r0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import of.GenericComponentParams;
import ol.d0;
import ol.j;
import sf.b;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: DefaultGenericActionDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0001AB7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010\u001bJ\u0017\u0010!\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b!\u0010\u001bJ\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\"\u0010\u001bJ\u0017\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J3\u0010,\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020#2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00110)H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0011H\u0016¢\u0006\u0004\b.\u0010\u0013J\u001f\u00101\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u00112\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0011H\u0016¢\u0006\u0004\b7\u0010\u0013J\u0017\u0010:\u001a\u00020\u00112\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u001d\u0010>\u001a\u00020\u00112\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00110<H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0011H\u0016¢\u0006\u0004\b@\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010I\u001a\u0004\bJ\u0010KR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010LR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010MR\u0018\u0010P\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u001c\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010R0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010SR\"\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010R0U8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0018\u0010]\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020_0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010`R \u0010d\u001a\b\u0012\u0004\u0012\u00020_0U8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bb\u0010W\u001a\u0004\bc\u0010YR\u001a\u0010f\u001a\b\u0012\u0004\u0012\u0002080^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010`R \u0010i\u001a\b\u0012\u0004\u0012\u0002080U8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bg\u0010W\u001a\u0004\bh\u0010YR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020j0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010`R \u0010o\u001a\b\u0012\u0004\u0012\u00020j0U8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bm\u0010W\u001a\u0004\bn\u0010YR\u001e\u0010q\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010pR\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010r\u001a\u0004\bs\u0010tR\u0014\u0010$\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bu\u0010vR\u0014\u0010\u0019\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bw\u0010x¨\u0006y"}, d2 = {"Ldd/b;", "Ldd/c;", "Lef/x;", "Lef/e;", "observerRepository", "Landroidx/lifecycle/s0;", "savedStateHandle", "Ldf/i;", "checkoutConfiguration", "Lof/m;", "componentParams", "Ldd/a;", "actionDelegateProvider", "Landroid/app/Application;", "application", "<init>", "(Lef/e;Landroidx/lifecycle/s0;Ldf/i;Lof/m;Ldd/a;Landroid/app/Application;)V", "Ll30/j0;", "h0", "()V", "Lcom/adyen/checkout/components/core/action/Action;", "action", i.f21753n, "(Lcom/adyen/checkout/components/core/action/Action;)V", "Lnf/a;", "delegate", "W", "(Lnf/a;)V", "", "T", "(Lcom/adyen/checkout/components/core/action/Action;)Z", "Y", "b0", "d0", "e0", "Lf70/o0;", "coroutineScope", "q", "(Lf70/o0;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/b;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "g0", "Landroid/app/Activity;", "activity", "K", "(Lcom/adyen/checkout/components/core/action/Action;Landroid/app/Activity;)V", "Landroid/content/Intent;", "intent", "h", "(Landroid/content/Intent;)V", "f0", "Lcom/adyen/checkout/core/exception/CheckoutException;", "e", "Z", "(Lcom/adyen/checkout/core/exception/CheckoutException;)V", "Lkotlin/Function0;", "listener", "d", "(Lz30/a;)V", "f", "a", "Lef/e;", "b", "Landroidx/lifecycle/s0;", "x", "()Landroidx/lifecycle/s0;", "c", "Ldf/i;", "Lof/m;", i.f21760u, "()Lof/m;", "Ldd/a;", "Landroid/app/Application;", "g", "Lnf/a;", "_delegate", "Li70/b0;", "Lol/j;", "Li70/b0;", "_viewFlow", "Li70/g;", "i", "Li70/g;", "k", "()Li70/g;", "viewFlow", "j", "Lf70/o0;", "_coroutineScope", "Lh70/g;", "Lcom/adyen/checkout/components/core/ActionComponentData;", "Lh70/g;", "detailsChannel", "l", "z", "detailsFlow", "m", "exceptionChannel", "n", "w", "exceptionFlow", "Lef/w;", "o", "permissionChannel", "p", "A", "permissionFlow", "Lz30/a;", "onRedirectListener", "Lef/y;", "J", "()Lcom/adyen/checkout/components/core/action/Action;", m20.a.f49005b, "()Lf70/o0;", "getDelegate", "()Lnf/a;", "action-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements dd.c, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ef.e observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s0 savedStateHandle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final df.i checkoutConfiguration;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final GenericComponentParams componentParams;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final a actionDelegateProvider;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Application application;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private nf.a _delegate;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final g<j> viewFlow;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private o0 _coroutineScope;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final h70.g<ActionComponentData> detailsChannel;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final g<ActionComponentData> detailsFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final h70.g<CheckoutException> exceptionChannel;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final g<CheckoutException> exceptionFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final h70.g<PermissionRequestData> permissionChannel;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final g<PermissionRequestData> permissionFlow;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private z30.a<j0> onRedirectListener;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final y action;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f23917y = {kotlin.jvm.internal.o0.h(new f0(b.class, "action", "getAction()Lcom/adyen/checkout/components/core/action/Action;", 0))};

    /* JADX INFO: renamed from: dd.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultGenericActionDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 9, 0})
    static final class C0333b extends u implements z30.a<j0> {
        C0333b() {
            super(0);
        }

        public final void a() {
            b.this.f0();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultGenericActionDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.action.core.internal.ui.DefaultGenericActionDelegate$observeDetails$2", f = "DefaultGenericActionDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/adyen/checkout/components/core/ActionComponentData;", "it", "Ll30/j0;", "<anonymous>", "(Lcom/adyen/checkout/components/core/ActionComponentData;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<ActionComponentData, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f23938b;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ActionComponentData actionComponentData, Continuation<? super j0> continuation) {
            return ((c) create(actionComponentData, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = b.this.new c(continuation);
            cVar.f23938b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f23937a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            b.this.detailsChannel.a((ActionComponentData) this.f23938b);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultGenericActionDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.action.core.internal.ui.DefaultGenericActionDelegate$observeExceptions$2", f = "DefaultGenericActionDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/adyen/checkout/core/exception/CheckoutException;", "it", "Ll30/j0;", "<anonymous>", "(Lcom/adyen/checkout/core/exception/CheckoutException;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends m implements p<CheckoutException, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f23941b;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CheckoutException checkoutException, Continuation<? super j0> continuation) {
            return ((d) create(checkoutException, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = b.this.new d(continuation);
            dVar.f23941b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f23940a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            b.this.exceptionChannel.a((CheckoutException) this.f23941b);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultGenericActionDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.action.core.internal.ui.DefaultGenericActionDelegate$observePermissionRequests$2", f = "DefaultGenericActionDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lef/w;", "it", "Ll30/j0;", "<anonymous>", "(Lef/w;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends m implements p<PermissionRequestData, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f23944b;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(PermissionRequestData permissionRequestData, Continuation<? super j0> continuation) {
            return ((e) create(permissionRequestData, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = b.this.new e(continuation);
            eVar.f23944b = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f23943a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            b.this.permissionChannel.a((PermissionRequestData) this.f23944b);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultGenericActionDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.action.core.internal.ui.DefaultGenericActionDelegate$observeViewFlow$2", f = "DefaultGenericActionDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lol/j;", "it", "Ll30/j0;", "<anonymous>", "(Lol/j;)V"}, k = 3, mv = {1, 9, 0})
    static final class f extends m implements p<j, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f23947b;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j jVar, Continuation<? super j0> continuation) {
            return ((f) create(jVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            f fVar = b.this.new f(continuation);
            fVar.f23947b = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f23946a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            b.this._viewFlow.a((j) this.f23947b);
            return j0.f45804a;
        }
    }

    public b(ef.e observerRepository, s0 savedStateHandle, df.i checkoutConfiguration, GenericComponentParams componentParams, a actionDelegateProvider, Application application) {
        s.i(observerRepository, "observerRepository");
        s.i(savedStateHandle, "savedStateHandle");
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(componentParams, "componentParams");
        s.i(actionDelegateProvider, "actionDelegateProvider");
        s.i(application, "application");
        this.observerRepository = observerRepository;
        this.savedStateHandle = savedStateHandle;
        this.checkoutConfiguration = checkoutConfiguration;
        this.componentParams = componentParams;
        this.actionDelegateProvider = actionDelegateProvider;
        this.application = application;
        b0<j> b0VarA = r0.a(null);
        this._viewFlow = b0VarA;
        this.viewFlow = b0VarA;
        h70.g<ActionComponentData> gVarA = pf.c.a();
        this.detailsChannel = gVarA;
        this.detailsFlow = i70.i.S(gVarA);
        h70.g<CheckoutException> gVarA2 = pf.c.a();
        this.exceptionChannel = gVarA2;
        this.exceptionFlow = i70.i.S(gVarA2);
        h70.g<PermissionRequestData> gVarA3 = pf.c.a();
        this.permissionChannel = gVarA3;
        this.permissionFlow = i70.i.S(gVarA3);
        this.action = new y("ACTION_KEY");
    }

    private final void H(Action action) {
        z30.a<j0> aVar;
        nf.a aVarA = this.actionDelegateProvider.a(action, this.checkoutConfiguration, getSavedStateHandle(), this.application);
        this._delegate = aVarA;
        sf.a aVar2 = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar2)) {
            String name = b.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar2, "CO." + name, "Created delegate of type " + kotlin.jvm.internal.o0.c(aVarA.getClass()).u(), null);
        }
        if ((aVarA instanceof nf.g) && (aVar = this.onRedirectListener) != null) {
            ((nf.g) aVarA).d(aVar);
        }
        aVarA.q(S());
        W(aVarA);
    }

    private final Action J() {
        return (Action) this.action.getValue(this, f23917y[0]);
    }

    private final o0 S() {
        o0 o0Var = this._coroutineScope;
        if (o0Var != null) {
            return o0Var;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final boolean T(Action action) {
        sf.a aVar;
        sf.b bVarA;
        StringBuilder sb2;
        Boolean boolValueOf;
        try {
            boolValueOf = Boolean.valueOf((this._delegate instanceof jd.b) && (action instanceof Threeds2ChallengeAction));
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
            boolValueOf = null;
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
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    private final void W(nf.a delegate) {
        Y(delegate);
        b0(delegate);
        d0(delegate);
        e0(delegate);
    }

    private final void Y(nf.a delegate) {
        if (delegate instanceof nf.c) {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = b.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Observing details", null);
            }
            i70.i.K(i70.i.P(((nf.c) delegate).z(), new c(null)), S());
        }
    }

    private final void b0(nf.a delegate) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = b.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "Observing exceptions", null);
        }
        i70.i.K(i70.i.P(delegate.w(), new d(null)), S());
    }

    private final void d0(nf.a delegate) {
        if (delegate instanceof nf.f) {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = b.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Observing permission requests", null);
            }
            i70.i.K(i70.i.P(((nf.f) delegate).A(), new e(null)), S());
        }
    }

    private final void e0(nf.a delegate) {
        if (delegate instanceof d0) {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = b.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Observing view flow", null);
            }
            i70.i.K(i70.i.P(((d0) delegate).k(), new f(null)), S());
        }
    }

    private final void h0() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = b.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "Restoring state", null);
        }
        Action actionJ = J();
        if (this._delegate != null || actionJ == null) {
            return;
        }
        H(actionJ);
    }

    @Override // nf.f
    public g<PermissionRequestData> A() {
        return this.permissionFlow;
    }

    @Override // nf.a
    public void K(Action action, Activity activity) {
        s.i(action, "action");
        s.i(activity, "activity");
        if (T(action)) {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = b.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Continuing the handling of 3ds2 challenge with old flow.", null);
            }
        } else {
            H(action);
        }
        getDelegate().K(action, activity);
    }

    @Override // nf.b
    /* JADX INFO: renamed from: L, reason: from getter */
    public GenericComponentParams getComponentParams() {
        return this.componentParams;
    }

    @Override // nf.a
    public void Z(CheckoutException e11) {
        s.i(e11, "e");
        getDelegate().Z(e11);
    }

    @Override // dd.c
    public void d(z30.a<j0> listener) {
        s.i(listener, "listener");
        nf.a aVar = this._delegate;
        if (aVar != null && (aVar instanceof nf.g)) {
            ((nf.g) aVar).d(listener);
        }
        this.onRedirectListener = listener;
    }

    @Override // nf.b
    public void f() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = b.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onCleared", null);
        }
        g0();
        nf.a aVar2 = this._delegate;
        if (aVar2 != null) {
            aVar2.f();
        }
        this._delegate = null;
        this._coroutineScope = null;
        this.onRedirectListener = null;
    }

    public void f0() {
        nf.a aVar = this._delegate;
        if (aVar instanceof nf.h) {
            sf.a aVar2 = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar2)) {
                String name = b.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar2, "CO." + name, "Refreshing status", null);
            }
            ((nf.h) aVar).B();
        }
    }

    public void g0() {
        this.observerRepository.b();
    }

    @Override // dd.c
    public nf.a getDelegate() {
        nf.a aVar = this._delegate;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // nf.d
    public void h(Intent intent) {
        s.i(intent, "intent");
        nf.a aVar = this._delegate;
        if (aVar == null) {
            this.exceptionChannel.a(new ComponentException("handleIntent should not be called before handleAction", null, 2, null));
            return;
        }
        if (!(aVar instanceof nf.d)) {
            this.exceptionChannel.a(new ComponentException("Cannot handle intent with the current component", null, 2, null));
            return;
        }
        sf.a aVar2 = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar2)) {
            String name = b.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar2, "CO." + name, "Handling intent", null);
        }
        ((nf.d) aVar).h(intent);
    }

    @Override // ol.d0
    public g<j> k() {
        return this.viewFlow;
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = b.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "initialize", null);
        }
        this._coroutineScope = coroutineScope;
        h0();
    }

    @Override // nf.a
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, z30.l<? super ef.b, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(z(), w(), A(), lifecycleOwner, coroutineScope, callback);
        pf.m.a(lifecycleOwner, new C0333b());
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
