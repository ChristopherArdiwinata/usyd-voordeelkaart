package androidx.view;

import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;
import androidx.view.Lifecycle;
import ba.h;
import com.adyen.threeds2.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: androidx.lifecycle.r, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LegacySavedStateHandleController.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/lifecycle/r;", "", "<init>", "()V", "Landroidx/savedstate/SavedStateRegistry;", "registry", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "", "key", "Landroid/os/Bundle;", "defaultArgs", "Landroidx/lifecycle/u0;", "b", "(Landroidx/savedstate/SavedStateRegistry;Landroidx/lifecycle/Lifecycle;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/u0;", "Landroidx/lifecycle/d1;", "viewModel", "Ll30/j0;", "a", "(Landroidx/lifecycle/d1;Landroidx/savedstate/SavedStateRegistry;Landroidx/lifecycle/Lifecycle;)V", "c", "(Landroidx/savedstate/SavedStateRegistry;Landroidx/lifecycle/Lifecycle;)V", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1411r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1411r f7749a = new C1411r();

    /* JADX INFO: renamed from: androidx.lifecycle.r$a */
    /* JADX INFO: compiled from: LegacySavedStateHandleController.android.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/lifecycle/r$a;", "Landroidx/savedstate/SavedStateRegistry$a;", "<init>", "()V", "Lba/h;", "owner", "Ll30/j0;", "a", "(Lba/h;)V", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements SavedStateRegistry.a {
        @Override // androidx.savedstate.SavedStateRegistry.a
        public void a(h owner) {
            s.i(owner, "owner");
            if (!(owner instanceof g1)) {
                throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + owner).toString());
            }
            ViewModelStore viewModelStore = ((g1) owner).getViewModelStore();
            SavedStateRegistry savedStateRegistry = owner.getSavedStateRegistry();
            Iterator<String> it = viewModelStore.c().iterator();
            while (it.hasNext()) {
                d1 d1VarB = viewModelStore.b(it.next());
                if (d1VarB != null) {
                    C1411r.a(d1VarB, savedStateRegistry, owner.getLifecycle());
                }
            }
            if (viewModelStore.c().isEmpty()) {
                return;
            }
            savedStateRegistry.d(a.class);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.r$b */
    /* JADX INFO: compiled from: LegacySavedStateHandleController.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/lifecycle/r$b", "Landroidx/lifecycle/v;", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$a;", "event", "Ll30/j0;", "g", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$a;)V", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC1415v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lifecycle f7750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SavedStateRegistry f7751b;

        b(Lifecycle lifecycle, SavedStateRegistry savedStateRegistry) {
            this.f7750a = lifecycle;
            this.f7751b = savedStateRegistry;
        }

        @Override // androidx.view.InterfaceC1415v
        public void g(LifecycleOwner source, Lifecycle.a event) {
            s.i(source, "source");
            s.i(event, "event");
            if (event == Lifecycle.a.ON_START) {
                this.f7750a.d(this);
                this.f7751b.d(a.class);
            }
        }
    }

    private C1411r() {
    }

    public static final void a(d1 viewModel, SavedStateRegistry registry, Lifecycle lifecycle) {
        s.i(viewModel, "viewModel");
        s.i(registry, "registry");
        s.i(lifecycle, "lifecycle");
        u0 u0Var = (u0) viewModel.n("androidx.lifecycle.savedstate.vm.tag");
        if (u0Var == null || u0Var.getIsAttached()) {
            return;
        }
        u0Var.e(registry, lifecycle);
        f7749a.c(registry, lifecycle);
    }

    public static final u0 b(SavedStateRegistry registry, Lifecycle lifecycle, String key, Bundle defaultArgs) {
        s.i(registry, "registry");
        s.i(lifecycle, "lifecycle");
        s.f(key);
        u0 u0Var = new u0(key, s0.INSTANCE.a(registry.a(key), defaultArgs));
        u0Var.e(registry, lifecycle);
        f7749a.c(registry, lifecycle);
        return u0Var;
    }

    private final void c(SavedStateRegistry registry, Lifecycle lifecycle) {
        Lifecycle.State state = lifecycle.getState();
        if (state == Lifecycle.State.INITIALIZED || state.b(Lifecycle.State.STARTED)) {
            registry.d(a.class);
        } else {
            lifecycle.a(new b(lifecycle, registry));
        }
    }
}
