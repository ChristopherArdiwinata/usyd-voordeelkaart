package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.view.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: FragmentTransaction.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f7159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassLoader f7160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList<a> f7161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f7162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f7163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f7164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f7165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f7166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f7167i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f7168j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f7169k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f7170l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    CharSequence f7171m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f7172n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    CharSequence f7173o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList<String> f7174p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList<String> f7175q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f7176r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ArrayList<Runnable> f7177s;

    /* JADX INFO: compiled from: FragmentTransaction.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Fragment f7179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f7180c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f7181d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f7182e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f7183f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f7184g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Lifecycle.State f7185h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Lifecycle.State f7186i;

        a() {
        }

        a(int i11, Fragment fragment) {
            this.f7178a = i11;
            this.f7179b = fragment;
            this.f7180c = false;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f7185h = state;
            this.f7186i = state;
        }

        a(int i11, Fragment fragment, boolean z11) {
            this.f7178a = i11;
            this.f7179b = fragment;
            this.f7180c = z11;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f7185h = state;
            this.f7186i = state;
        }

        a(a aVar) {
            this.f7178a = aVar.f7178a;
            this.f7179b = aVar.f7179b;
            this.f7180c = aVar.f7180c;
            this.f7181d = aVar.f7181d;
            this.f7182e = aVar.f7182e;
            this.f7183f = aVar.f7183f;
            this.f7184g = aVar.f7184g;
            this.f7185h = aVar.f7185h;
            this.f7186i = aVar.f7186i;
        }
    }

    @Deprecated
    public p0() {
        this.f7161c = new ArrayList<>();
        this.f7168j = true;
        this.f7176r = false;
        this.f7159a = null;
        this.f7160b = null;
    }

    @NonNull
    public p0 b(int i11, @NonNull Fragment fragment, String str) {
        m(i11, fragment, str, 1);
        return this;
    }

    @NonNull
    public final p0 c(@NonNull ViewGroup viewGroup, @NonNull Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        fragment.mInDynamicContainer = true;
        return b(viewGroup.getId(), fragment, str);
    }

    @NonNull
    public p0 d(@NonNull Fragment fragment, String str) {
        m(0, fragment, str, 1);
        return this;
    }

    void e(a aVar) {
        this.f7161c.add(aVar);
        aVar.f7181d = this.f7162d;
        aVar.f7182e = this.f7163e;
        aVar.f7183f = this.f7164f;
        aVar.f7184g = this.f7165g;
    }

    @NonNull
    public p0 f(@NonNull View view, @NonNull String str) {
        if (!q0.f()) {
            return this;
        }
        String strG = ViewCompat.G(view);
        if (strG == null) {
            throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
        }
        if (this.f7174p == null) {
            this.f7174p = new ArrayList<>();
            this.f7175q = new ArrayList<>();
        } else {
            if (this.f7175q.contains(str)) {
                throw new IllegalArgumentException("A shared element with the target name '" + str + "' has already been added to the transaction.");
            }
            if (this.f7174p.contains(strG)) {
                throw new IllegalArgumentException("A shared element with the source name '" + strG + "' has already been added to the transaction.");
            }
        }
        this.f7174p.add(strG);
        this.f7175q.add(str);
        return this;
    }

    @NonNull
    public p0 g(String str) {
        if (!this.f7168j) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f7167i = true;
        this.f7169k = str;
        return this;
    }

    public abstract int h();

    public abstract int i();

    public abstract void j();

    public abstract void k();

    @NonNull
    public p0 l() {
        if (this.f7167i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f7168j = false;
        return this;
    }

    void m(int i11, Fragment fragment, String str, int i12) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            c8.b.f(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i11 != 0) {
            if (i11 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i13 = fragment.mFragmentId;
            if (i13 != 0 && i13 != i11) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i11);
            }
            fragment.mFragmentId = i11;
            fragment.mContainerId = i11;
        }
        e(new a(i12, fragment));
    }

    @NonNull
    public p0 n(@NonNull Fragment fragment) {
        e(new a(3, fragment));
        return this;
    }

    @NonNull
    public p0 o(int i11, @NonNull Fragment fragment) {
        return p(i11, fragment, null);
    }

    @NonNull
    public p0 p(int i11, @NonNull Fragment fragment, String str) {
        if (i11 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        m(i11, fragment, str, 2);
        return this;
    }

    @NonNull
    p0 q(boolean z11, @NonNull Runnable runnable) {
        if (!z11) {
            l();
        }
        if (this.f7177s == null) {
            this.f7177s = new ArrayList<>();
        }
        this.f7177s.add(runnable);
        return this;
    }

    @NonNull
    public p0 r(int i11, int i12, int i13, int i14) {
        this.f7162d = i11;
        this.f7163e = i12;
        this.f7164f = i13;
        this.f7165g = i14;
        return this;
    }

    @NonNull
    public p0 s(Fragment fragment) {
        e(new a(8, fragment));
        return this;
    }

    @NonNull
    public p0 t(boolean z11) {
        this.f7176r = z11;
        return this;
    }

    p0(@NonNull y yVar, ClassLoader classLoader) {
        this.f7161c = new ArrayList<>();
        this.f7168j = true;
        this.f7176r = false;
        this.f7159a = yVar;
        this.f7160b = classLoader;
    }

    p0(@NonNull y yVar, ClassLoader classLoader, @NonNull p0 p0Var) {
        this(yVar, classLoader);
        Iterator<a> it = p0Var.f7161c.iterator();
        while (it.hasNext()) {
            this.f7161c.add(new a(it.next()));
        }
        this.f7162d = p0Var.f7162d;
        this.f7163e = p0Var.f7163e;
        this.f7164f = p0Var.f7164f;
        this.f7165g = p0Var.f7165g;
        this.f7166h = p0Var.f7166h;
        this.f7167i = p0Var.f7167i;
        this.f7168j = p0Var.f7168j;
        this.f7169k = p0Var.f7169k;
        this.f7172n = p0Var.f7172n;
        this.f7173o = p0Var.f7173o;
        this.f7170l = p0Var.f7170l;
        this.f7171m = p0Var.f7171m;
        if (p0Var.f7174p != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            this.f7174p = arrayList;
            arrayList.addAll(p0Var.f7174p);
        }
        if (p0Var.f7175q != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            this.f7175q = arrayList2;
            arrayList2.addAll(p0Var.f7175q);
        }
        this.f7176r = p0Var.f7176r;
    }
}
