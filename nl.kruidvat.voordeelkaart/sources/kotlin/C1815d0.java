package kotlin;

import android.app.Application;
import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;
import androidx.view.InterfaceC1410q;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.g1;
import androidx.view.s0;
import androidx.view.viewmodel.CreationExtras;
import androidx.view.viewmodel.a;
import ba.h;
import com.adyen.threeds2.R;
import j9.f;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.m;
import l30.n;

/* JADX INFO: renamed from: e9.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavBackStackEntry.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 @2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001,B_\b\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n¢\u0006\u0004\b\u0013\u0010\u0014B#\b\u0017\u0012\u0006\u0010\u0015\u001a\u00020\u0000\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n¢\u0006\u0004\b\u0013\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010 \u001a\u00020\u001a2\n\u0010\u001f\u001a\u00060\tj\u0002`\nH\u0007¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0010H\u0016¢\u0006\u0004\b*\u0010+R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R*\u0010\b\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u00078\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u00107\u001a\u0004\b8\u00109R\"\u0010\r\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bB\u0010+R\"\u0010\u0012\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u00107\u001a\u0004\bD\u00109R\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020I8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bD\u0010J\u001a\u0004\bK\u0010LR#\u0010\u0016\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n8FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b1\u00109*\u0004\bN\u0010OR\u001b\u0010T\u001a\u00020P8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\bQ\u0010R*\u0004\bS\u0010OR$\u0010V\u001a\u00020\f2\u0006\u00100\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bF\u0010<\"\u0004\bU\u0010>R\u001b\u0010[\u001a\u00020W8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\bX\u0010Y*\u0004\bZ\u0010OR\u001b\u0010`\u001a\u00020\\8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\b]\u0010^*\u0004\b_\u0010OR\u0014\u0010d\u001a\u00020a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR\u001b\u0010i\u001a\u00020e8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\bf\u0010g*\u0004\bh\u0010O¨\u0006j"}, d2 = {"Le9/d0;", "Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/g1;", "Landroidx/lifecycle/q;", "Lba/h;", "Lj9/h;", "context", "Le9/j1;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "immutableArgs", "Landroidx/lifecycle/Lifecycle$State;", "hostLifecycleState", "Le9/c2;", "viewModelStoreProvider", "", "id", "savedState", "<init>", "(Lj9/h;Le9/j1;Landroid/os/Bundle;Landroidx/lifecycle/Lifecycle$State;Le9/c2;Ljava/lang/String;Landroid/os/Bundle;)V", "entry", "arguments", "(Le9/d0;Landroid/os/Bundle;)V", "Landroidx/lifecycle/Lifecycle$a;", "event", "Ll30/j0;", "k", "(Landroidx/lifecycle/Lifecycle$a;)V", "q", "()V", "outBundle", "l", "(Landroid/os/Bundle;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Lj9/h;", "c", "()Lj9/h;", "value", "b", "Le9/j1;", "d", "()Le9/j1;", "n", "(Le9/j1;)V", "Landroid/os/Bundle;", "g", "()Landroid/os/Bundle;", "Landroidx/lifecycle/Lifecycle$State;", "e", "()Landroidx/lifecycle/Lifecycle$State;", "o", "(Landroidx/lifecycle/Lifecycle$State;)V", "Le9/c2;", "j", "()Le9/c2;", "f", "Ljava/lang/String;", "i", "Lj9/f;", "h", "Lj9/f;", "impl", "Landroidx/lifecycle/s0;", "Ll30/m;", "getSavedStateHandle", "()Landroidx/lifecycle/s0;", "savedStateHandle", "getArguments$delegate", "(Le9/d0;)Ljava/lang/Object;", "Landroidx/lifecycle/Lifecycle;", "getLifecycle", "()Landroidx/lifecycle/Lifecycle;", "getLifecycle$delegate", "lifecycle", "p", "maxLifecycle", "Landroidx/lifecycle/ViewModelStore;", "getViewModelStore", "()Landroidx/lifecycle/ViewModelStore;", "getViewModelStore$delegate", "viewModelStore", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "getDefaultViewModelProviderFactory$delegate", "defaultViewModelProviderFactory", "Landroidx/lifecycle/viewmodel/CreationExtras;", "getDefaultViewModelCreationExtras", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "defaultViewModelCreationExtras", "Landroidx/savedstate/SavedStateRegistry;", "getSavedStateRegistry", "()Landroidx/savedstate/SavedStateRegistry;", "getSavedStateRegistry$delegate", "savedStateRegistry", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1815d0 implements LifecycleOwner, g1, InterfaceC1410q, h {

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final j9.h context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private C1840j1 destination;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Bundle immutableArgs;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Lifecycle.State hostLifecycleState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC1813c2 viewModelStoreProvider;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Bundle savedState;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final f impl;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final m savedStateHandle;

    /* JADX INFO: renamed from: e9.d0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavBackStackEntry.android.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Je\u0010\u0013\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Le9/d0$a;", "", "<init>", "()V", "Lj9/h;", "context", "Le9/j1;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", "Landroidx/lifecycle/Lifecycle$State;", "hostLifecycleState", "Le9/c2;", "viewModelStoreProvider", "", "id", "savedState", "Le9/d0;", "a", "(Lj9/h;Le9/j1;Landroid/os/Bundle;Landroidx/lifecycle/Lifecycle$State;Le9/c2;Ljava/lang/String;Landroid/os/Bundle;)Le9/d0;", "c", "()Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ C1815d0 b(Companion companion, j9.h hVar, C1840j1 c1840j1, Bundle bundle, Lifecycle.State state, InterfaceC1813c2 interfaceC1813c2, String str, Bundle bundle2, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                bundle = null;
            }
            if ((i11 & 8) != 0) {
                state = Lifecycle.State.CREATED;
            }
            if ((i11 & 16) != 0) {
                interfaceC1813c2 = null;
            }
            if ((i11 & 32) != 0) {
                str = companion.c();
            }
            if ((i11 & 64) != 0) {
                bundle2 = null;
            }
            return companion.a(hVar, c1840j1, bundle, state, interfaceC1813c2, str, bundle2);
        }

        public final C1815d0 a(j9.h context, C1840j1 destination, Bundle arguments, Lifecycle.State hostLifecycleState, InterfaceC1813c2 viewModelStoreProvider, String id2, Bundle savedState) {
            s.i(destination, "destination");
            s.i(hostLifecycleState, "hostLifecycleState");
            s.i(id2, "id");
            return new C1815d0(context, destination, arguments, hostLifecycleState, viewModelStoreProvider, id2, savedState, null);
        }

        public final String c() {
            String string = UUID.randomUUID().toString();
            s.h(string, "toString(...)");
            return string;
        }

        private Companion() {
        }
    }

    public /* synthetic */ C1815d0(j9.h hVar, C1840j1 c1840j1, Bundle bundle, Lifecycle.State state, InterfaceC1813c2 interfaceC1813c2, String str, Bundle bundle2, DefaultConstructorMarker defaultConstructorMarker) {
        this(hVar, c1840j1, bundle, state, interfaceC1813c2, str, bundle2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s0 m(C1815d0 c1815d0) {
        return c1815d0.impl.l();
    }

    public final Bundle b() {
        return this.impl.e();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final j9.h getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final C1840j1 getDestination() {
        return this.destination;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Lifecycle.State getHostLifecycleState() {
        return this.hostLifecycleState;
    }

    public boolean equals(Object other) {
        Set<String> setKeySet;
        if (other != null && (other instanceof C1815d0)) {
            C1815d0 c1815d0 = (C1815d0) other;
            if (s.e(this.id, c1815d0.id) && s.e(this.destination, c1815d0.destination) && s.e(getLifecycle(), c1815d0.getLifecycle()) && s.e(getSavedStateRegistry(), c1815d0.getSavedStateRegistry())) {
                if (s.e(this.immutableArgs, c1815d0.immutableArgs)) {
                    return true;
                }
                Bundle bundle = this.immutableArgs;
                if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                    Set<String> set = setKeySet;
                    if ((set instanceof Collection) && set.isEmpty()) {
                        return true;
                    }
                    for (String str : set) {
                        Object obj = this.immutableArgs.get(str);
                        Bundle bundle2 = c1815d0.immutableArgs;
                        if (!s.e(obj, bundle2 != null ? bundle2.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Bundle getImmutableArgs() {
        return this.immutableArgs;
    }

    @Override // androidx.view.InterfaceC1410q
    public CreationExtras getDefaultViewModelCreationExtras() {
        a aVarG = this.impl.g();
        j9.h hVar = this.context;
        Object objA = hVar != null ? hVar.a() : null;
        Application application = objA instanceof Application ? (Application) objA : null;
        if (application != null) {
            aVarG.c(ViewModelProvider.a.f7592h, application);
        }
        return aVarG;
    }

    @Override // androidx.view.InterfaceC1410q
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return this.impl.getDefaultViewModelProviderFactory();
    }

    @Override // androidx.view.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.impl.getLifecycle();
    }

    @Override // ba.h
    public SavedStateRegistry getSavedStateRegistry() {
        return this.impl.m();
    }

    @Override // androidx.view.g1
    public ViewModelStore getViewModelStore() {
        return this.impl.n();
    }

    public final Lifecycle.State h() {
        return this.impl.getMaxLifecycle();
    }

    public int hashCode() {
        Set<String> setKeySet;
        int iHashCode = (this.id.hashCode() * 31) + this.destination.hashCode();
        Bundle bundle = this.immutableArgs;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i11 = iHashCode * 31;
                Object obj = this.immutableArgs.get((String) it.next());
                iHashCode = i11 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return (((iHashCode * 31) + getLifecycle().hashCode()) * 31) + getSavedStateRegistry().hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Bundle getSavedState() {
        return this.savedState;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final InterfaceC1813c2 getViewModelStoreProvider() {
        return this.viewModelStoreProvider;
    }

    public final void k(Lifecycle.a event) {
        s.i(event, "event");
        this.impl.o(event);
    }

    public final void l(Bundle outBundle) {
        s.i(outBundle, "outBundle");
        this.impl.r(outBundle);
    }

    public final void n(C1840j1 c1840j1) {
        s.i(c1840j1, "<set-?>");
        this.destination = c1840j1;
    }

    public final void o(Lifecycle.State state) {
        s.i(state, "<set-?>");
        this.hostLifecycleState = state;
    }

    public final void p(Lifecycle.State value) {
        s.i(value, "value");
        this.impl.t(value);
    }

    public final void q() {
        this.impl.u();
    }

    public String toString() {
        return this.impl.toString();
    }

    private C1815d0(j9.h hVar, C1840j1 c1840j1, Bundle bundle, Lifecycle.State state, InterfaceC1813c2 interfaceC1813c2, String str, Bundle bundle2) {
        this.context = hVar;
        this.destination = c1840j1;
        this.immutableArgs = bundle;
        this.hostLifecycleState = state;
        this.viewModelStoreProvider = interfaceC1813c2;
        this.id = str;
        this.savedState = bundle2;
        this.impl = new f(this);
        this.savedStateHandle = n.b(new z30.a() { // from class: e9.c0
            @Override // z30.a
            public final Object invoke() {
                return C1815d0.m(this.f25068a);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1815d0(C1815d0 entry, Bundle bundle) {
        this(entry.context, entry.destination, bundle, entry.hostLifecycleState, entry.viewModelStoreProvider, entry.id, entry.savedState);
        s.i(entry, "entry");
        this.impl.s(entry.hostLifecycleState);
        this.impl.t(entry.h());
    }
}
