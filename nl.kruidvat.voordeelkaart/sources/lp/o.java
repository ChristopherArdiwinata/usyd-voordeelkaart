package lp;

import android.app.Activity;
import android.content.Context;
import androidx.view.result.ActivityResultLauncher;
import com.adyen.threeds2.R;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import lp.x;

/* JADX INFO: compiled from: MutablePermissionState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R+\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0019\u0010\u001aR*\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Llp/o;", "Llp/t;", "", "permission", "Landroid/content/Context;", "context", "Landroid/app/Activity;", "activity", "<init>", "(Ljava/lang/String;Landroid/content/Context;Landroid/app/Activity;)V", "Llp/x;", "d", "()Llp/x;", "Ll30/j0;", "b", "()V", "e", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Landroid/content/Context;", "Landroid/app/Activity;", "<set-?>", "Lz3/i2;", "g", "(Llp/x;)V", "status", "Landroidx/activity/result/ActivityResultLauncher;", "Landroidx/activity/result/ActivityResultLauncher;", "getLauncher$permissions_release", "()Landroidx/activity/result/ActivityResultLauncher;", "f", "(Landroidx/activity/result/ActivityResultLauncher;)V", "launcher", "permissions_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String permission;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Activity activity;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 status;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ActivityResultLauncher<String> launcher;

    public o(String permission, Context context, Activity activity) {
        kotlin.jvm.internal.s.i(permission, "permission");
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(activity, "activity");
        this.permission = permission;
        this.context = context;
        this.activity = activity;
        this.status = C3886n5.e(d(), null, 2, null);
    }

    private final x d() {
        return e0.o(this.context, getPermission()) ? x.b.f48797a : new x.Denied(e0.s(this.activity, getPermission()));
    }

    @Override // lp.t
    /* JADX INFO: renamed from: a */
    public x getStatus() {
        return (x) this.status.getValue();
    }

    @Override // lp.t
    public void b() {
        ActivityResultLauncher<String> activityResultLauncher = this.launcher;
        if (activityResultLauncher == null) {
            throw new IllegalStateException("ActivityResultLauncher cannot be null");
        }
        activityResultLauncher.a(getPermission());
    }

    @Override // lp.t
    /* JADX INFO: renamed from: c, reason: from getter */
    public String getPermission() {
        return this.permission;
    }

    public final void e() {
        g(d());
    }

    public final void f(ActivityResultLauncher<String> activityResultLauncher) {
        this.launcher = activityResultLauncher;
    }

    public void g(x xVar) {
        kotlin.jvm.internal.s.i(xVar, "<set-?>");
        this.status.setValue(xVar);
    }
}
