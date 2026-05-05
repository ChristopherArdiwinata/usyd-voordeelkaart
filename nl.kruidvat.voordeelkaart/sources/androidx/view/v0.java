package androidx.view;

import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;
import androidx.view.Lifecycle;
import androidx.view.ViewModelProvider;
import androidx.view.viewmodel.CreationExtras;
import ba.h;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001*\u00028\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\r*\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\"\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00000\u00138\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014\"\u001e\u0010\u0017\u001a\f\u0012\b\u0012\u00060\nj\u0002`\u000b0\u00138\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014\"\u0018\u0010\u001b\u001a\u00020\u0018*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\"\u0018\u0010\u001f\u001a\u00020\u001c*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lba/h;", "Landroidx/lifecycle/g1;", "T", "Ll30/j0;", "c", "(Lba/h;)V", "savedStateRegistryOwner", "viewModelStoreOwner", "", "key", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "defaultArgs", "Landroidx/lifecycle/s0;", "b", "(Lba/h;Landroidx/lifecycle/g1;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/s0;", "Landroidx/lifecycle/viewmodel/CreationExtras;", "a", "(Landroidx/lifecycle/viewmodel/CreationExtras;)Landroidx/lifecycle/s0;", "Landroidx/lifecycle/viewmodel/CreationExtras$c;", "Landroidx/lifecycle/viewmodel/CreationExtras$c;", "SAVED_STATE_REGISTRY_OWNER_KEY", "VIEW_MODEL_STORE_OWNER_KEY", "DEFAULT_ARGS_KEY", "Landroidx/lifecycle/y0;", "e", "(Landroidx/lifecycle/g1;)Landroidx/lifecycle/y0;", "savedStateHandlesVM", "Landroidx/lifecycle/x0;", "d", "(Lba/h;)Landroidx/lifecycle/x0;", "savedStateHandlesProvider", "lifecycle-viewmodel-savedstate"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CreationExtras.c<h> f7768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CreationExtras.c<g1> f7769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CreationExtras.c<Bundle> f7770c;

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"androidx/lifecycle/v0$a", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Landroidx/lifecycle/d1;", "T", "Lg40/d;", "modelClass", "Landroidx/lifecycle/viewmodel/CreationExtras;", "extras", "a", "(Lg40/d;Landroidx/lifecycle/viewmodel/CreationExtras;)Landroidx/lifecycle/d1;", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements ViewModelProvider.Factory {
        a() {
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends d1> T a(g40.d<T> modelClass, CreationExtras extras) {
            s.i(modelClass, "modelClass");
            s.i(extras, "extras");
            return new y0();
        }
    }

    /* JADX INFO: compiled from: CreationExtras.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/lifecycle/v0$b", "Landroidx/lifecycle/viewmodel/CreationExtras$c;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements CreationExtras.c<h> {
    }

    /* JADX INFO: compiled from: CreationExtras.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/lifecycle/v0$c", "Landroidx/lifecycle/viewmodel/CreationExtras$c;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements CreationExtras.c<g1> {
    }

    /* JADX INFO: compiled from: CreationExtras.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/lifecycle/v0$d", "Landroidx/lifecycle/viewmodel/CreationExtras$c;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements CreationExtras.c<Bundle> {
    }

    static {
        CreationExtras.Companion companion = CreationExtras.INSTANCE;
        f7768a = new b();
        f7769b = new c();
        f7770c = new d();
    }

    public static final s0 a(CreationExtras creationExtras) {
        s.i(creationExtras, "<this>");
        h hVar = (h) creationExtras.a(f7768a);
        if (hVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        g1 g1Var = (g1) creationExtras.a(f7769b);
        if (g1Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) creationExtras.a(f7770c);
        String str = (String) creationExtras.a(ViewModelProvider.f7586c);
        if (str != null) {
            return b(hVar, g1Var, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    private static final s0 b(h hVar, g1 g1Var, String str, Bundle bundle) {
        x0 x0VarD = d(hVar);
        y0 y0VarE = e(g1Var);
        s0 s0Var = y0VarE.t().get(str);
        if (s0Var != null) {
            return s0Var;
        }
        s0 s0VarA = s0.INSTANCE.a(x0VarD.c(str), bundle);
        y0VarE.t().put(str, s0VarA);
        return s0VarA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends h & g1> void c(T t11) {
        s.i(t11, "<this>");
        Lifecycle.State state = t11.getLifecycle().getState();
        if (state != Lifecycle.State.INITIALIZED && state != Lifecycle.State.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (t11.getSavedStateRegistry().b("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            x0 x0Var = new x0(t11.getSavedStateRegistry(), t11);
            t11.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", x0Var);
            t11.getLifecycle().a(new t0(x0Var));
        }
    }

    public static final x0 d(h hVar) {
        s.i(hVar, "<this>");
        SavedStateRegistry.b bVarB = hVar.getSavedStateRegistry().b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        x0 x0Var = bVarB instanceof x0 ? (x0) bVarB : null;
        if (x0Var != null) {
            return x0Var;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final y0 e(g1 g1Var) {
        s.i(g1Var, "<this>");
        return (y0) ViewModelProvider.Companion.d(ViewModelProvider.INSTANCE, g1Var, new a(), null, 4, null).c("androidx.lifecycle.internal.SavedStateHandlesVM", o0.c(y0.class));
    }
}
