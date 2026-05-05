package lp;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import lp.x;

/* JADX INFO: compiled from: MultiplePermissionsState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00148\u0016X\u0096D¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000e\u0010\u0017R\u001a\u0010\u001a\u001a\u00020\u00148\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u001b"}, d2 = {"Llp/f0;", "Llp/a;", "", "", "permissions", "", "Llp/x;", "permissionStatuses", "<init>", "(Ljava/util/List;Ljava/util/Map;)V", "Ll30/j0;", "b", "()V", "Llp/t;", "a", "Ljava/util/List;", "getPermissions", "()Ljava/util/List;", "getRevokedPermissions", "revokedPermissions", "", "c", "Z", "()Z", "allPermissionsGranted", "d", "shouldShowRationale", "permissions_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class f0 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<t> permissions;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<t> revokedPermissions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean allPermissionsGranted;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldShowRationale;

    public f0(List<String> permissions, Map<String, ? extends x> permissionStatuses) {
        kotlin.jvm.internal.s.i(permissions, "permissions");
        kotlin.jvm.internal.s.i(permissionStatuses, "permissionStatuses");
        ArrayList arrayList = new ArrayList(permissions.size());
        int size = permissions.size();
        for (int i11 = 0; i11 < size; i11++) {
            String str = permissions.get(i11);
            x xVar = permissionStatuses.get(str);
            if (xVar == null) {
                xVar = x.b.f48797a;
            }
            arrayList.add(new g0(str, xVar));
        }
        this.permissions = arrayList;
        this.revokedPermissions = kotlin.collections.u.n();
    }

    @Override // lp.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public boolean getAllPermissionsGranted() {
        return this.allPermissionsGranted;
    }

    @Override // lp.a
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getShouldShowRationale() {
        return this.shouldShowRationale;
    }

    @Override // lp.a
    public void b() {
    }
}
