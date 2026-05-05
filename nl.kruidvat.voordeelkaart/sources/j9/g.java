package j9;

import android.os.Bundle;
import androidx.view.Lifecycle;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.C1815d0;
import kotlin.C1840j1;
import kotlin.C1871r0;
import kotlin.Metadata;
import kotlin.collections.r0;

/* JADX INFO: compiled from: NavBackStackEntryStateImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\u001aB\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0015\b\u0010\u0012\n\u0010\n\u001a\u00060\bj\u0002`\t¢\u0006\u0004\b\u0006\u0010\u000bJ\u0013\u0010\f\u001a\u00060\bj\u0002`\tH\u0000¢\u0006\u0004\b\f\u0010\rJ?\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0012\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001e\u001a\u00020\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\"\u0010\u0012\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010#\u001a\u0004\b\u001a\u0010\rR\u001e\u0010%\u001a\u00060\bj\u0002`\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010#\u001a\u0004\b$\u0010\r¨\u0006&"}, d2 = {"Lj9/g;", "", "Le9/d0;", "entry", "", "destId", "<init>", "(Le9/d0;I)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "state", "(Landroid/os/Bundle;)V", "e", "()Landroid/os/Bundle;", "Lj9/h;", "context", "Le9/j1;", "destination", "args", "Landroidx/lifecycle/Lifecycle$State;", "hostLifecycleState", "Le9/r0;", "viewModel", "d", "(Lj9/h;Le9/j1;Landroid/os/Bundle;Landroidx/lifecycle/Lifecycle$State;Le9/r0;)Le9/d0;", "", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "id", "b", "I", "()I", "destinationId", "Landroid/os/Bundle;", "getSavedState$navigation_runtime_release", "savedState", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int destinationId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Bundle args;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Bundle savedState;

    public g(C1815d0 entry, int i11) {
        l30.s[] sVarArr;
        kotlin.jvm.internal.s.i(entry, "entry");
        this.id = entry.getId();
        this.destinationId = i11;
        this.args = entry.b();
        Map mapI = r0.i();
        if (mapI.isEmpty()) {
            sVarArr = new l30.s[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Map.Entry entry2 : mapI.entrySet()) {
                arrayList.add(l30.z.a((String) entry2.getKey(), entry2.getValue()));
            }
            sVarArr = (l30.s[]) arrayList.toArray(new l30.s[0]);
        }
        Bundle bundleB = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
        ba.i.a(bundleB);
        this.savedState = bundleB;
        entry.l(bundleB);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Bundle getArgs() {
        return this.args;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDestinationId() {
        return this.destinationId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final C1815d0 d(h context, C1840j1 destination, Bundle args, Lifecycle.State hostLifecycleState, C1871r0 viewModel) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(destination, "destination");
        kotlin.jvm.internal.s.i(hostLifecycleState, "hostLifecycleState");
        return C1815d0.INSTANCE.a(context, destination, args, hostLifecycleState, viewModel, this.id, this.savedState);
    }

    public final Bundle e() {
        l30.s[] sVarArr;
        l30.s[] sVarArr2;
        Map mapI = r0.i();
        if (mapI.isEmpty()) {
            sVarArr = new l30.s[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Map.Entry entry : mapI.entrySet()) {
                arrayList.add(l30.z.a((String) entry.getKey(), entry.getValue()));
            }
            sVarArr = (l30.s[]) arrayList.toArray(new l30.s[0]);
        }
        Bundle bundleB = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
        Bundle bundleA = ba.i.a(bundleB);
        ba.i.r(bundleA, "nav-entry-state:id", this.id);
        ba.i.i(bundleA, "nav-entry-state:destination-id", this.destinationId);
        Bundle bundleB2 = this.args;
        if (bundleB2 == null) {
            Map mapI2 = r0.i();
            if (mapI2.isEmpty()) {
                sVarArr2 = new l30.s[0];
            } else {
                ArrayList arrayList2 = new ArrayList(mapI2.size());
                for (Map.Entry entry2 : mapI2.entrySet()) {
                    arrayList2.add(l30.z.a((String) entry2.getKey(), entry2.getValue()));
                }
                sVarArr2 = (l30.s[]) arrayList2.toArray(new l30.s[0]);
            }
            bundleB2 = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr2, sVarArr2.length));
            ba.i.a(bundleB2);
        }
        ba.i.p(bundleA, "nav-entry-state:args", bundleB2);
        ba.i.p(bundleA, "nav-entry-state:saved-state", this.savedState);
        return bundleB;
    }

    public g(Bundle state) {
        kotlin.jvm.internal.s.i(state, "state");
        this.id = ba.b.t(ba.b.a(state), "nav-entry-state:id");
        this.destinationId = ba.b.l(ba.b.a(state), "nav-entry-state:destination-id");
        this.args = ba.b.q(ba.b.a(state), "nav-entry-state:args");
        this.savedState = ba.b.q(ba.b.a(state), "nav-entry-state:saved-state");
    }
}
