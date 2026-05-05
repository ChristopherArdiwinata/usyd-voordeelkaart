package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.d1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: FragmentManagerViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
final class k0 extends d1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ViewModelProvider.Factory f7113i = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f7117e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, Fragment> f7114b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, k0> f7115c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap<String, ViewModelStore> f7116d = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7118f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f7119g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f7120h = false;

    /* JADX INFO: compiled from: FragmentManagerViewModel.java */
    class a implements ViewModelProvider.Factory {
        a() {
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        public <T extends d1> T c(@NonNull Class<T> cls) {
            return new k0(true);
        }
    }

    k0(boolean z11) {
        this.f7117e = z11;
    }

    @NonNull
    static k0 A(ViewModelStore viewModelStore) {
        return (k0) new ViewModelProvider(viewModelStore, f7113i).b(k0.class);
    }

    private void w(@NonNull String str, boolean z11) {
        k0 k0Var = this.f7115c.get(str);
        if (k0Var != null) {
            if (z11) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(k0Var.f7115c.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    k0Var.v((String) it.next(), true);
                }
            }
            k0Var.s();
            this.f7115c.remove(str);
        }
        ViewModelStore viewModelStore = this.f7116d.get(str);
        if (viewModelStore != null) {
            viewModelStore.a();
            this.f7116d.remove(str);
        }
    }

    @NonNull
    Collection<Fragment> B() {
        return new ArrayList(this.f7114b.values());
    }

    @NonNull
    ViewModelStore C(@NonNull Fragment fragment) {
        ViewModelStore viewModelStore = this.f7116d.get(fragment.mWho);
        if (viewModelStore != null) {
            return viewModelStore;
        }
        ViewModelStore viewModelStore2 = new ViewModelStore();
        this.f7116d.put(fragment.mWho, viewModelStore2);
        return viewModelStore2;
    }

    boolean D() {
        return this.f7118f;
    }

    void E(@NonNull Fragment fragment) {
        if (this.f7120h) {
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f7114b.remove(fragment.mWho) == null || !FragmentManager.M0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    void F(boolean z11) {
        this.f7120h = z11;
    }

    boolean G(@NonNull Fragment fragment) {
        if (this.f7114b.containsKey(fragment.mWho)) {
            return this.f7117e ? this.f7118f : !this.f7119g;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k0.class == obj.getClass()) {
            k0 k0Var = (k0) obj;
            if (this.f7114b.equals(k0Var.f7114b) && this.f7115c.equals(k0Var.f7115c) && this.f7116d.equals(k0Var.f7116d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f7114b.hashCode() * 31) + this.f7115c.hashCode()) * 31) + this.f7116d.hashCode();
    }

    @Override // androidx.view.d1
    protected void s() {
        if (FragmentManager.M0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f7118f = true;
    }

    void t(@NonNull Fragment fragment) {
        if (this.f7120h) {
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f7114b.containsKey(fragment.mWho)) {
                return;
            }
            this.f7114b.put(fragment.mWho, fragment);
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator<Fragment> it = this.f7114b.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator<String> it2 = this.f7115c.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator<String> it3 = this.f7116d.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append(it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    void u(@NonNull Fragment fragment, boolean z11) {
        if (FragmentManager.M0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        w(fragment.mWho, z11);
    }

    void v(@NonNull String str, boolean z11) {
        if (FragmentManager.M0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        w(str, z11);
    }

    Fragment y(String str) {
        return this.f7114b.get(str);
    }

    @NonNull
    k0 z(@NonNull Fragment fragment) {
        k0 k0Var = this.f7115c.get(fragment.mWho);
        if (k0Var != null) {
            return k0Var;
        }
        k0 k0Var2 = new k0(this.f7117e);
        this.f7115c.put(fragment.mWho, k0Var2);
        return k0Var2;
    }
}
