package kotlin;

import android.os.Bundle;
import ba.i;
import com.adyen.threeds2.R;
import j7.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import l30.s;
import l30.z;

/* JADX INFO: renamed from: e9.a, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ActionOnlyNavDirections.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\fR\u001e\u0010\u0019\u001a\u00060\u0013j\u0002`\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Le9/a;", "Le9/l1;", "", "actionId", "<init>", "(I)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "d", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "b", "Landroid/os/Bundle;", "c", "()Landroid/os/Bundle;", "arguments", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ActionOnlyNavDirections implements InterfaceC1848l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int actionId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Bundle arguments;

    public ActionOnlyNavDirections(int i11) {
        s[] sVarArr;
        this.actionId = i11;
        Map mapI = r0.i();
        if (mapI.isEmpty()) {
            sVarArr = new s[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Map.Entry entry : mapI.entrySet()) {
                arrayList.add(z.a((String) entry.getKey(), entry.getValue()));
            }
            sVarArr = (s[]) arrayList.toArray(new s[0]);
        }
        Bundle bundleB = c.b((s[]) Arrays.copyOf(sVarArr, sVarArr.length));
        i.a(bundleB);
        this.arguments = bundleB;
    }

    @Override // kotlin.InterfaceC1848l1
    /* JADX INFO: renamed from: c, reason: from getter */
    public Bundle getArguments() {
        return this.arguments;
    }

    @Override // kotlin.InterfaceC1848l1
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getActionId() {
        return this.actionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return other != null && kotlin.jvm.internal.s.e(ActionOnlyNavDirections.class, other.getClass()) && getActionId() == ((ActionOnlyNavDirections) other).getActionId();
    }

    public int hashCode() {
        return 31 + getActionId();
    }

    public String toString() {
        return "ActionOnlyNavDirections(actionId=" + getActionId() + ')';
    }
}
