package j9;

import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;
import androidx.view.C1419z;
import androidx.view.Lifecycle;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.d1;
import androidx.view.s0;
import androidx.view.v0;
import androidx.view.viewmodel.CreationExtras;
import androidx.view.z0;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.C1815d0;
import kotlin.C1840j1;
import kotlin.InterfaceC1813c2;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.o0;

/* JADX INFO: compiled from: NavBackStackEntryImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010+\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u00109\u001a\u0004\u0018\u0001048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001a\u0010=\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010\u0014R\"\u0010@\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010(\u001a\u0004\b?\u0010*R\u001a\u0010F\u001a\u00020A8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\"\u0010N\u001a\u00020G8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001b\u0010S\u001a\u00020O8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\b5\u0010RR\u001a\u0010X\u001a\u00020T8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bB\u0010WR*\u0010\\\u001a\u00020,2\u0006\u0010Y\u001a\u00020,8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\bZ\u0010.\u001a\u0004\bH\u00100\"\u0004\b[\u00102R\u001a\u0010a\u001a\u00020]8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b>\u0010`R\u001b\u0010b\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010Q\u001a\u0004\bP\u0010`R\u001c\u0010c\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010*R\u0014\u0010f\u001a\u00020d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bU\u0010eR\u0014\u0010i\u001a\u00020g8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b^\u0010hR\u0014\u0010l\u001a\u00020j8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010kR\u0014\u0010o\u001a\u00020m8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010n¨\u0006p"}, d2 = {"Lj9/f;", "", "Le9/d0;", "entry", "<init>", "(Le9/d0;)V", "Landroidx/lifecycle/Lifecycle$a;", "event", "Ll30/j0;", "o", "(Landroidx/lifecycle/Lifecycle$a;)V", "u", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "outBundle", "r", "(Landroid/os/Bundle;)V", "", "toString", "()Ljava/lang/String;", "a", "Le9/d0;", "getEntry", "()Le9/d0;", "Lj9/h;", "b", "Lj9/h;", "getContext$navigation_common_release", "()Lj9/h;", "context", "Le9/j1;", "c", "Le9/j1;", "getDestination$navigation_common_release", "()Le9/j1;", "setDestination$navigation_common_release", "(Le9/j1;)V", "destination", "d", "Landroid/os/Bundle;", "getImmutableArgs$navigation_common_release", "()Landroid/os/Bundle;", "immutableArgs", "Landroidx/lifecycle/Lifecycle$State;", "e", "Landroidx/lifecycle/Lifecycle$State;", "getHostLifecycleState$navigation_common_release", "()Landroidx/lifecycle/Lifecycle$State;", "s", "(Landroidx/lifecycle/Lifecycle$State;)V", "hostLifecycleState", "Le9/c2;", "f", "Le9/c2;", "getViewModelStoreProvider$navigation_common_release", "()Le9/c2;", "viewModelStoreProvider", "g", "Ljava/lang/String;", "getId$navigation_common_release", "id", "h", "getSavedState$navigation_common_release", "savedState", "Lba/g;", "i", "Lba/g;", "getSavedStateRegistryController$navigation_common_release", "()Lba/g;", "savedStateRegistryController", "", "j", "Z", "getSavedStateRegistryAttached$navigation_common_release", "()Z", "setSavedStateRegistryAttached$navigation_common_release", "(Z)V", "savedStateRegistryAttached", "Landroidx/lifecycle/z0;", "k", "Ll30/m;", "()Landroidx/lifecycle/z0;", "defaultFactory", "Landroidx/lifecycle/z;", "l", "Landroidx/lifecycle/z;", "()Landroidx/lifecycle/z;", "lifecycle", "maxState", "m", "t", "maxLifecycle", "Landroidx/lifecycle/ViewModelProvider$Factory;", "n", "Landroidx/lifecycle/ViewModelProvider$Factory;", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "defaultViewModelProviderFactory", "navResultSavedStateFactory", "arguments", "Landroidx/lifecycle/s0;", "()Landroidx/lifecycle/s0;", "savedStateHandle", "Landroidx/lifecycle/ViewModelStore;", "()Landroidx/lifecycle/ViewModelStore;", "viewModelStore", "Landroidx/lifecycle/viewmodel/a;", "()Landroidx/lifecycle/viewmodel/a;", "defaultViewModelCreationExtras", "Landroidx/savedstate/SavedStateRegistry;", "()Landroidx/savedstate/SavedStateRegistry;", "savedStateRegistry", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C1815d0 entry;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h context;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private C1840j1 destination;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Bundle immutableArgs;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Lifecycle.State hostLifecycleState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC1813c2 viewModelStoreProvider;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Bundle savedState;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final ba.g savedStateRegistryController;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean savedStateRegistryAttached;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final l30.m defaultFactory;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final C1419z lifecycle;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private Lifecycle.State maxLifecycle;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final ViewModelProvider.Factory defaultViewModelProviderFactory;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final l30.m navResultSavedStateFactory;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: NavBackStackEntryImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lj9/f$a;", "Landroidx/lifecycle/d1;", "Landroidx/lifecycle/s0;", "handle", "<init>", "(Landroidx/lifecycle/s0;)V", "b", "Landroidx/lifecycle/s0;", "t", "()Landroidx/lifecycle/s0;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends d1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final s0 handle;

        public a(s0 handle) {
            kotlin.jvm.internal.s.i(handle, "handle");
            this.handle = handle;
        }

        /* JADX INFO: renamed from: t, reason: from getter */
        public final s0 getHandle() {
            return this.handle;
        }
    }

    public f(C1815d0 entry) {
        kotlin.jvm.internal.s.i(entry, "entry");
        this.entry = entry;
        this.context = entry.getContext();
        this.destination = entry.getDestination();
        this.immutableArgs = entry.getImmutableArgs();
        this.hostLifecycleState = entry.getHostLifecycleState();
        this.viewModelStoreProvider = entry.getViewModelStoreProvider();
        this.id = entry.getId();
        this.savedState = entry.getSavedState();
        this.savedStateRegistryController = ba.g.INSTANCE.b(entry);
        this.defaultFactory = l30.n.b(new z30.a() { // from class: j9.c
            @Override // z30.a
            public final Object invoke() {
                return f.d();
            }
        });
        this.lifecycle = new C1419z(entry);
        this.maxLifecycle = Lifecycle.State.INITIALIZED;
        this.defaultViewModelProviderFactory = f();
        this.navResultSavedStateFactory = l30.n.b(new z30.a() { // from class: j9.d
            @Override // z30.a
            public final Object invoke() {
                return f.p();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z0 d() {
        return new z0();
    }

    private final ViewModelProvider.Factory k() {
        return (ViewModelProvider.Factory) this.navResultSavedStateFactory.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewModelProvider.Factory p() {
        y8.b bVar = new y8.b();
        bVar.a(o0.c(a.class), new z30.l() { // from class: j9.e
            @Override // z30.l
            public final Object invoke(Object obj) {
                return f.q((CreationExtras) obj);
            }
        });
        return bVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a q(CreationExtras initializer) {
        kotlin.jvm.internal.s.i(initializer, "$this$initializer");
        return new a(v0.a(initializer));
    }

    public final Bundle e() {
        l30.s[] sVarArr;
        if (this.immutableArgs == null) {
            return null;
        }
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
        ba.i.b(ba.i.a(bundleB), this.immutableArgs);
        return bundleB;
    }

    public final z0 f() {
        return (z0) this.defaultFactory.getValue();
    }

    public final androidx.view.viewmodel.a g() {
        androidx.view.viewmodel.a aVar = new androidx.view.viewmodel.a(null, 1, null);
        aVar.c(v0.f7768a, this.entry);
        aVar.c(v0.f7769b, this.entry);
        Bundle bundleE = e();
        if (bundleE != null) {
            aVar.c(v0.f7770c, bundleE);
        }
        return aVar;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return this.defaultViewModelProviderFactory;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final C1419z getLifecycle() {
        return this.lifecycle;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Lifecycle.State getMaxLifecycle() {
        return this.maxLifecycle;
    }

    public final s0 l() {
        if (!this.savedStateRegistryAttached) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (this.lifecycle.getState() != Lifecycle.State.DESTROYED) {
            return ((a) ViewModelProvider.Companion.d(ViewModelProvider.INSTANCE, this.entry, k(), null, 4, null).a(o0.c(a.class))).getHandle();
        }
        throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
    }

    public final SavedStateRegistry m() {
        return this.savedStateRegistryController.getSavedStateRegistry();
    }

    public final ViewModelStore n() {
        if (!this.savedStateRegistryAttached) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (this.lifecycle.getState() == Lifecycle.State.DESTROYED) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
        }
        InterfaceC1813c2 interfaceC1813c2 = this.viewModelStoreProvider;
        if (interfaceC1813c2 != null) {
            return interfaceC1813c2.f(this.id);
        }
        throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
    }

    public final void o(Lifecycle.a event) {
        kotlin.jvm.internal.s.i(event, "event");
        this.entry.o(event.c());
        this.hostLifecycleState = event.c();
        u();
    }

    public final void r(Bundle outBundle) {
        kotlin.jvm.internal.s.i(outBundle, "outBundle");
        this.savedStateRegistryController.e(outBundle);
    }

    public final void s(Lifecycle.State state) {
        kotlin.jvm.internal.s.i(state, "<set-?>");
        this.hostLifecycleState = state;
    }

    public final void t(Lifecycle.State maxState) {
        kotlin.jvm.internal.s.i(maxState, "maxState");
        this.maxLifecycle = maxState;
        u();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(o0.c(this.entry.getClass()).u());
        sb2.append('(' + this.id + ')');
        sb2.append(" destination=");
        sb2.append(this.destination);
        String string = sb2.toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        return string;
    }

    public final void u() {
        if (!this.savedStateRegistryAttached) {
            this.savedStateRegistryController.c();
            this.savedStateRegistryAttached = true;
            if (this.viewModelStoreProvider != null) {
                v0.c(this.entry);
            }
            this.savedStateRegistryController.d(this.savedState);
        }
        if (this.hostLifecycleState.ordinal() < this.maxLifecycle.ordinal()) {
            this.lifecycle.n(this.hostLifecycleState);
        } else {
            this.lifecycle.n(this.maxLifecycle);
        }
    }
}
