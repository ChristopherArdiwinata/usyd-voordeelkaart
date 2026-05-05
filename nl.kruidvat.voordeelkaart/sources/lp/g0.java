package lp;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: PermissionState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010¨\u0006\u0011"}, d2 = {"Llp/g0;", "Llp/t;", "", "permission", "Llp/x;", "status", "<init>", "(Ljava/lang/String;Llp/x;)V", "Ll30/j0;", "b", "()V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Llp/x;", "()Llp/x;", "permissions_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g0 implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String permission;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final x status;

    public g0(String permission, x status) {
        kotlin.jvm.internal.s.i(permission, "permission");
        kotlin.jvm.internal.s.i(status, "status");
        this.permission = permission;
        this.status = status;
    }

    @Override // lp.t
    /* JADX INFO: renamed from: a, reason: from getter */
    public x getStatus() {
        return this.status;
    }

    @Override // lp.t
    /* JADX INFO: renamed from: c, reason: from getter */
    public String getPermission() {
        return this.permission;
    }

    @Override // lp.t
    public void b() {
    }
}
