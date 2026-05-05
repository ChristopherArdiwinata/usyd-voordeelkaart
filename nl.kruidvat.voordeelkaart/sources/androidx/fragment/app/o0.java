package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.adyen.checkout.components.core.Address;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: FragmentStore.java */
/* JADX INFO: loaded from: classes3.dex */
class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Fragment> f7154a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, n0> f7155b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, Bundle> f7156c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k0 f7157d;

    o0() {
    }

    void A(@NonNull k0 k0Var) {
        this.f7157d = k0Var;
    }

    Bundle B(@NonNull String str, Bundle bundle) {
        return bundle != null ? this.f7156c.put(str, bundle) : this.f7156c.remove(str);
    }

    void a(@NonNull Fragment fragment) {
        if (this.f7154a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f7154a) {
            this.f7154a.add(fragment);
        }
        fragment.mAdded = true;
    }

    void b() {
        this.f7155b.values().removeAll(Collections.singleton(null));
    }

    boolean c(@NonNull String str) {
        return this.f7155b.get(str) != null;
    }

    void d(int i11) {
        for (n0 n0Var : this.f7155b.values()) {
            if (n0Var != null) {
                n0Var.s(i11);
            }
        }
    }

    void e(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f7155b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (n0 n0Var : this.f7155b.values()) {
                printWriter.print(str);
                if (n0Var != null) {
                    Fragment fragmentK = n0Var.k();
                    printWriter.println(fragmentK);
                    fragmentK.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println(Address.ADDRESS_NULL_PLACEHOLDER);
                }
            }
        }
        int size = this.f7154a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i11 = 0; i11 < size; i11++) {
                Fragment fragment = this.f7154a.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    Fragment f(@NonNull String str) {
        n0 n0Var = this.f7155b.get(str);
        if (n0Var != null) {
            return n0Var.k();
        }
        return null;
    }

    Fragment g(int i11) {
        for (int size = this.f7154a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f7154a.get(size);
            if (fragment != null && fragment.mFragmentId == i11) {
                return fragment;
            }
        }
        for (n0 n0Var : this.f7155b.values()) {
            if (n0Var != null) {
                Fragment fragmentK = n0Var.k();
                if (fragmentK.mFragmentId == i11) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment h(String str) {
        if (str != null) {
            for (int size = this.f7154a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f7154a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (n0 n0Var : this.f7155b.values()) {
            if (n0Var != null) {
                Fragment fragmentK = n0Var.k();
                if (str.equals(fragmentK.mTag)) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment i(@NonNull String str) {
        Fragment fragmentFindFragmentByWho;
        for (n0 n0Var : this.f7155b.values()) {
            if (n0Var != null && (fragmentFindFragmentByWho = n0Var.k().findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    int j(@NonNull Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f7154a.indexOf(fragment);
        for (int i11 = iIndexOf - 1; i11 >= 0; i11--) {
            Fragment fragment2 = this.f7154a.get(i11);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f7154a.size()) {
                return -1;
            }
            Fragment fragment3 = this.f7154a.get(iIndexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    @NonNull
    List<n0> k() {
        ArrayList arrayList = new ArrayList();
        for (n0 n0Var : this.f7155b.values()) {
            if (n0Var != null) {
                arrayList.add(n0Var);
            }
        }
        return arrayList;
    }

    @NonNull
    List<Fragment> l() {
        ArrayList arrayList = new ArrayList();
        for (n0 n0Var : this.f7155b.values()) {
            if (n0Var != null) {
                arrayList.add(n0Var.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    @NonNull
    HashMap<String, Bundle> m() {
        return this.f7156c;
    }

    n0 n(@NonNull String str) {
        return this.f7155b.get(str);
    }

    @NonNull
    List<Fragment> o() {
        ArrayList arrayList;
        if (this.f7154a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f7154a) {
            arrayList = new ArrayList(this.f7154a);
        }
        return arrayList;
    }

    k0 p() {
        return this.f7157d;
    }

    Bundle q(@NonNull String str) {
        return this.f7156c.get(str);
    }

    void r(@NonNull n0 n0Var) {
        Fragment fragmentK = n0Var.k();
        if (c(fragmentK.mWho)) {
            return;
        }
        this.f7155b.put(fragmentK.mWho, n0Var);
        if (fragmentK.mRetainInstanceChangedWhileDetached) {
            if (fragmentK.mRetainInstance) {
                this.f7157d.t(fragmentK);
            } else {
                this.f7157d.E(fragmentK);
            }
            fragmentK.mRetainInstanceChangedWhileDetached = false;
        }
        if (FragmentManager.M0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragmentK);
        }
    }

    void s(@NonNull n0 n0Var) {
        Fragment fragmentK = n0Var.k();
        if (fragmentK.mRetainInstance) {
            this.f7157d.E(fragmentK);
        }
        if (this.f7155b.get(fragmentK.mWho) == n0Var && this.f7155b.put(fragmentK.mWho, null) != null && FragmentManager.M0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragmentK);
        }
    }

    void t() {
        Iterator<Fragment> it = this.f7154a.iterator();
        while (it.hasNext()) {
            n0 n0Var = this.f7155b.get(it.next().mWho);
            if (n0Var != null) {
                n0Var.m();
            }
        }
        for (n0 n0Var2 : this.f7155b.values()) {
            if (n0Var2 != null) {
                n0Var2.m();
                Fragment fragmentK = n0Var2.k();
                if (fragmentK.mRemoving && !fragmentK.isInBackStack()) {
                    if (fragmentK.mBeingSaved && !this.f7156c.containsKey(fragmentK.mWho)) {
                        B(fragmentK.mWho, n0Var2.q());
                    }
                    s(n0Var2);
                }
            }
        }
    }

    void u(@NonNull Fragment fragment) {
        synchronized (this.f7154a) {
            this.f7154a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    void v() {
        this.f7155b.clear();
    }

    void w(List<String> list) {
        this.f7154a.clear();
        if (list != null) {
            for (String str : list) {
                Fragment fragmentF = f(str);
                if (fragmentF == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (FragmentManager.M0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentF);
                }
                a(fragmentF);
            }
        }
    }

    void x(@NonNull HashMap<String, Bundle> map) {
        this.f7156c.clear();
        this.f7156c.putAll(map);
    }

    @NonNull
    ArrayList<String> y() {
        ArrayList<String> arrayList = new ArrayList<>(this.f7155b.size());
        for (n0 n0Var : this.f7155b.values()) {
            if (n0Var != null) {
                Fragment fragmentK = n0Var.k();
                B(fragmentK.mWho, n0Var.q());
                arrayList.add(fragmentK.mWho);
                if (FragmentManager.M0(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragmentK + ": " + fragmentK.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }

    ArrayList<String> z() {
        synchronized (this.f7154a) {
            try {
                if (this.f7154a.isEmpty()) {
                    return null;
                }
                ArrayList<String> arrayList = new ArrayList<>(this.f7154a.size());
                for (Fragment fragment : this.f7154a) {
                    arrayList.add(fragment.mWho);
                    if (FragmentManager.M0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment.mWho + "): " + fragment);
                    }
                }
                return arrayList;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
