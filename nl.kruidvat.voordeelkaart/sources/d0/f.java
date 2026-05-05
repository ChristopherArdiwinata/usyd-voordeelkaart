package d0;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import kotlin.AbstractC3870l3;
import kotlin.C3881n0;
import kotlin.InterfaceC3860k0;
import kotlin.Metadata;
import kotlin.jvm.internal.u;

/* JADX INFO: compiled from: LocalActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0006"}, d2 = {"Lz3/l3;", "Landroid/app/Activity;", "a", "Lz3/l3;", "()Lz3/l3;", "LocalActivity", "activity-compose_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<Activity> f22950a = C3881n0.i(a.f22951b);

    /* JADX INFO: compiled from: LocalActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lz3/k0;", "Landroid/app/Activity;", "a", "(Lz3/k0;)Landroid/app/Activity;"}, k = 3, mv = {1, 8, 0})
    static final class a extends u implements z30.l<InterfaceC3860k0, Activity> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f22951b = new a();

        a() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Activity invoke(InterfaceC3860k0 interfaceC3860k0) {
            Context baseContext = (Context) interfaceC3860k0.a(AndroidCompositionLocals_androidKt.d());
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof Activity) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            return (Activity) baseContext;
        }
    }

    public static final AbstractC3870l3<Activity> a() {
        return f22950a;
    }
}
