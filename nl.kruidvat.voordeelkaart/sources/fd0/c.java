package fd0;

import android.content.Context;
import androidx.view.result.ActivityResultLauncher;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.sessions.core.SessionModel;
import com.adyen.threeds2.R;
import eg.e;
import kg.SessionDropInResultContractParams;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ne.e;
import nl.kruidvat.customer.app.core.KVApp;
import tk.CheckoutSession;

/* JADX INFO: compiled from: AdyenManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001f\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001f\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0$8\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b0\u00101R\u001b\u00104\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b3\u0010\u000b¨\u00065"}, d2 = {"Lfd0/c;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ll30/j0;", "o", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Leg/e;", "l", "()Leg/e;", "c", "()V", "", "a", "Ll30/m;", "h", "()Ljava/lang/String;", "clientKey", "Lcom/adyen/checkout/sessions/core/SessionModel;", "b", "Lcom/adyen/checkout/sessions/core/SessionModel;", "k", "()Lcom/adyen/checkout/sessions/core/SessionModel;", "n", "(Lcom/adyen/checkout/sessions/core/SessionModel;)V", "sessionModel", "Landroidx/activity/result/ActivityResultLauncher;", "Lkg/p;", "Landroidx/activity/result/ActivityResultLauncher;", "g", "()Landroidx/activity/result/ActivityResultLauncher;", "m", "(Landroidx/activity/result/ActivityResultLauncher;)V", "caller", "Li70/b0;", "Ltk/a;", "d", "Li70/b0;", "_adyenManagerState", "Li70/p0;", "e", "Li70/p0;", "f", "()Li70/p0;", "adyenManagerState", "Leg/n;", "j", "()Li70/b0;", "dropInResultStateFlow", "i", "dropInConfiguration", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l30.m clientKey;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private SessionModel sessionModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public ActivityResultLauncher<SessionDropInResultContractParams> caller;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<CheckoutSession> _adyenManagerState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<CheckoutSession> adyenManagerState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<eg.n> dropInResultStateFlow;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final l30.m dropInConfiguration;

    /* JADX INFO: compiled from: AdyenManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.AdyenManager", f = "AdyenManager.kt", l = {64}, m = "startSession", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f29844a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f29846c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f29844a = obj;
            this.f29846c |= Integer.MIN_VALUE;
            return c.this.o(this);
        }
    }

    public c(final Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        this.clientKey = l30.n.b(new z30.a() { // from class: fd0.a
            @Override // z30.a
            public final Object invoke() {
                return c.d();
            }
        });
        this.sessionModel = new SessionModel("", "");
        i70.b0<CheckoutSession> b0VarA = i70.r0.a(null);
        this._adyenManagerState = b0VarA;
        this.adyenManagerState = i70.i.b(b0VarA);
        this.dropInResultStateFlow = i70.r0.a(null);
        this.dropInConfiguration = l30.n.b(new z30.a() { // from class: fd0.b
            @Override // z30.a
            public final Object invoke() {
                return c.e(context, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d() {
        String str = (String) KVApp.INSTANCE.get().E(aa0.a.AdyenClientKey);
        return str == null ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final eg.e e(Context context, c cVar) {
        Environment environment = Environment.f13462e;
        return (eg.e) new e.a(context, environment, cVar.h()).m(true).l(true).n(true).j((ne.e) new e.a(context, environment, cVar.h()).l(true).k(false).m(false).a()).a();
    }

    private final String h() {
        return (String) this.clientKey.getValue();
    }

    private final eg.e i() {
        return (eg.e) this.dropInConfiguration.getValue();
    }

    public final void c() {
        this.sessionModel = new SessionModel("", "");
        i70.b0<CheckoutSession> b0Var = this._adyenManagerState;
        while (!b0Var.d(b0Var.getValue(), null)) {
        }
        i70.b0<eg.n> b0Var2 = this.dropInResultStateFlow;
        while (!b0Var2.d(b0Var2.getValue(), null)) {
        }
    }

    public final i70.p0<CheckoutSession> f() {
        return this.adyenManagerState;
    }

    public final ActivityResultLauncher<SessionDropInResultContractParams> g() {
        ActivityResultLauncher<SessionDropInResultContractParams> activityResultLauncher = this.caller;
        if (activityResultLauncher != null) {
            return activityResultLauncher;
        }
        kotlin.jvm.internal.s.y("caller");
        return null;
    }

    public final i70.b0<eg.n> j() {
        return this.dropInResultStateFlow;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final SessionModel getSessionModel() {
        return this.sessionModel;
    }

    public final eg.e l() {
        return i();
    }

    public final void m(ActivityResultLauncher<SessionDropInResultContractParams> activityResultLauncher) {
        kotlin.jvm.internal.s.i(activityResultLauncher, "<set-?>");
        this.caller = activityResultLauncher;
    }

    public final void n(SessionModel sessionModel) {
        kotlin.jvm.internal.s.i(sessionModel, "<set-?>");
        this.sessionModel = sessionModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(kotlin.coroutines.Continuation<? super l30.j0> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof fd0.c.a
            if (r0 == 0) goto L14
            r0 = r9
            fd0.c$a r0 = (fd0.c.a) r0
            int r1 = r0.f29846c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f29846c = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            fd0.c$a r0 = new fd0.c$a
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r9 = r5.f29844a
            java.lang.Object r0 = q30.b.f()
            int r1 = r5.f29846c
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            l30.v.b(r9)
            goto L4b
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L33:
            l30.v.b(r9)
            tk.b r1 = tk.b.f73862a
            r9 = r2
            com.adyen.checkout.sessions.core.SessionModel r2 = r8.sessionModel
            eg.e r3 = r8.i()
            r5.f29846c = r9
            r4 = 0
            r6 = 4
            r7 = 0
            java.lang.Object r9 = tk.b.c(r1, r2, r3, r4, r5, r6, r7)
            if (r9 != r0) goto L4b
            return r0
        L4b:
            tk.c r9 = (tk.c) r9
            boolean r0 = r9 instanceof tk.c.b
            if (r0 == 0) goto L68
            i70.b0<tk.a> r0 = r8._adyenManagerState
        L53:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            tk.a r2 = (tk.CheckoutSession) r2
            r2 = r9
            tk.c$b r2 = (tk.c.b) r2
            tk.a r2 = r2.getCheckoutSession()
            boolean r1 = r0.d(r1, r2)
            if (r1 == 0) goto L53
            goto L78
        L68:
            i70.b0<tk.a> r9 = r8._adyenManagerState
        L6a:
            java.lang.Object r0 = r9.getValue()
            r1 = r0
            tk.a r1 = (tk.CheckoutSession) r1
            r1 = 0
            boolean r0 = r9.d(r0, r1)
            if (r0 == 0) goto L6a
        L78:
            l30.j0 r9 = l30.j0.f45804a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: fd0.c.o(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
