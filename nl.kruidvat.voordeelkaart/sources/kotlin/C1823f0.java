package kotlin;

import android.content.Context;
import android.os.Bundle;
import androidx.view.Lifecycle;
import com.adyen.threeds2.R;
import j9.g;
import j9.h;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: e9.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavBackStackEntryState.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0015\b\u0016\u0012\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\u0004\u0010\tJ\u0011\u0010\n\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0014\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\n\u0010\u0016\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010 \u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010$\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0019\u0010\u0016\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000b¨\u0006%"}, d2 = {"Le9/f0;", "", "Le9/d0;", "entry", "<init>", "(Le9/d0;)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "state", "(Landroid/os/Bundle;)V", "f", "()Landroid/os/Bundle;", "Lj9/h;", "context", "Le9/j1;", "destination", "Landroidx/lifecycle/Lifecycle$State;", "hostLifecycleState", "Le9/r0;", "viewModel", "d", "(Lj9/h;Le9/j1;Landroidx/lifecycle/Lifecycle$State;Le9/r0;)Le9/d0;", "args", "e", "(Landroid/os/Bundle;Lj9/h;)Landroid/os/Bundle;", "Lj9/g;", "a", "Lj9/g;", "impl", "", "c", "()Ljava/lang/String;", "id", "", "b", "()I", "destinationId", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1823f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g impl;

    public C1823f0(C1815d0 entry) {
        s.i(entry, "entry");
        this.impl = new g(entry, entry.getDestination().n());
    }

    public final Bundle a() {
        return this.impl.getArgs();
    }

    public final int b() {
        return this.impl.getDestinationId();
    }

    public final String c() {
        return this.impl.getId();
    }

    public final C1815d0 d(h context, C1840j1 destination, Lifecycle.State hostLifecycleState, C1871r0 viewModel) {
        s.i(context, "context");
        s.i(destination, "destination");
        s.i(hostLifecycleState, "hostLifecycleState");
        Bundle bundleA = a();
        return this.impl.d(context, destination, bundleA != null ? e(bundleA, context) : null, hostLifecycleState, viewModel);
    }

    public final Bundle e(Bundle args, h context) {
        s.i(args, "args");
        s.i(context, "context");
        Context context2 = context.getContext();
        args.setClassLoader(context2 != null ? context2.getClassLoader() : null);
        return args;
    }

    public final Bundle f() {
        return this.impl.e();
    }

    public C1823f0(Bundle state) {
        s.i(state, "state");
        state.setClassLoader(C1823f0.class.getClassLoader());
        this.impl = new g(state);
    }
}
