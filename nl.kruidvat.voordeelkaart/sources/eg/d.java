package eg;

import android.content.Context;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import com.adyen.checkout.dropin.SessionDropInService;
import com.adyen.threeds2.R;
import java.util.Locale;
import kg.SessionDropInResultContractParams;
import kotlin.Metadata;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import sf.b;
import tk.CheckoutSession;
import x60.r;

/* JADX INFO: compiled from: DropIn.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJG\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0018JI\u0010\u001b\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010!\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00028\u0000H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Leg/d;", "", "<init>", "()V", "Lf0/b;", "caller", "Leg/m;", "callback", "Landroidx/activity/result/ActivityResultLauncher;", "Lkg/p;", "a", "(Lf0/b;Leg/m;)Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Context;", "context", "dropInLauncher", "Ltk/a;", "checkoutSession", "Leg/e;", "dropInConfiguration", "Ljava/lang/Class;", "Lcom/adyen/checkout/dropin/SessionDropInService;", "serviceClass", "Ll30/j0;", "d", "(Landroid/content/Context;Landroidx/activity/result/ActivityResultLauncher;Ltk/a;Leg/e;Ljava/lang/Class;)V", "Ldf/i;", "checkoutConfiguration", "c", "(Landroid/content/Context;Landroidx/activity/result/ActivityResultLauncher;Ltk/a;Ldf/i;Ljava/lang/Class;)V", "T", "Ljava/util/Locale;", "shopperLocale", "params", "b", "(Landroid/content/Context;Landroidx/activity/result/ActivityResultLauncher;Ljava/util/Locale;Ljava/lang/Object;)V", "f", "(Landroid/content/Context;)V", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f26382a = new d();

    /* JADX INFO: compiled from: DropIn.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class a implements ActivityResultCallback, kotlin.jvm.internal.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f26383a;

        a(m mVar) {
            this.f26383a = mVar;
        }

        @Override // androidx.view.result.ActivityResultCallback
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void a(n nVar) {
            this.f26383a.a(nVar);
        }

        @Override // kotlin.jvm.internal.m
        public final l30.i<?> c() {
            return new p(1, this.f26383a, m.class, "onDropInResult", "onDropInResult(Lcom/adyen/checkout/dropin/SessionDropInResult;)V", 0);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof ActivityResultCallback) && (obj instanceof kotlin.jvm.internal.m)) {
                return s.e(c(), ((kotlin.jvm.internal.m) obj).c());
            }
            return false;
        }

        public final int hashCode() {
            return c().hashCode();
        }
    }

    private d() {
    }

    public static final ActivityResultLauncher<SessionDropInResultContractParams> a(f0.b caller, m callback) {
        s.i(caller, "caller");
        s.i(callback, "callback");
        return caller.registerForActivityResult(new o(), new a(callback));
    }

    private final <T> void b(Context context, ActivityResultLauncher<T> dropInLauncher, Locale shopperLocale, T params) {
        f(context);
        lg.a.f48336a.b(context, shopperLocale);
        dropInLauncher.a(params);
    }

    public static final void c(Context context, ActivityResultLauncher<SessionDropInResultContractParams> dropInLauncher, CheckoutSession checkoutSession, df.i checkoutConfiguration, Class<? extends SessionDropInService> serviceClass) {
        s.i(context, "context");
        s.i(dropInLauncher, "dropInLauncher");
        s.i(checkoutSession, "checkoutSession");
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(serviceClass, "serviceClass");
        d dVar = f26382a;
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = dVar.getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "startPayment with sessions", null);
        }
        dVar.b(context, dropInLauncher, new kg.e().b(checkoutConfiguration, xk.a.f87631a.a(checkoutSession)), new SessionDropInResultContractParams(checkoutConfiguration, checkoutSession, serviceClass));
    }

    public static final void d(Context context, ActivityResultLauncher<SessionDropInResultContractParams> dropInLauncher, CheckoutSession checkoutSession, e dropInConfiguration, Class<? extends SessionDropInService> serviceClass) {
        s.i(context, "context");
        s.i(dropInLauncher, "dropInLauncher");
        s.i(checkoutSession, "checkoutSession");
        s.i(dropInConfiguration, "dropInConfiguration");
        s.i(serviceClass, "serviceClass");
        c(context, dropInLauncher, checkoutSession, dropInConfiguration.z(), serviceClass);
    }

    public static /* synthetic */ void e(Context context, ActivityResultLauncher activityResultLauncher, CheckoutSession checkoutSession, e eVar, Class cls, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            cls = SessionDropInService.class;
        }
        d(context, activityResultLauncher, checkoutSession, eVar, cls);
    }

    private final void f(Context context) {
        sf.b.INSTANCE.b(xf.a.f87346a.a(context) ? sf.a.DEBUG : sf.a.NONE);
    }
}
