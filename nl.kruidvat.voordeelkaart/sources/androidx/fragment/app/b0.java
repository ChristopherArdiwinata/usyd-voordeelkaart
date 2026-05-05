package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.adyen.threeds2.R;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: FragmentLifecycleCallbacksDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0013J'\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u0018J'\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u0018J/\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\u0013J\u001d\u0010 \u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b \u0010\u0013J\u001d\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0013J\u001d\u0010!\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b!\u0010\u0013J%\u0010#\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b#\u0010\u0018J\u001d\u0010$\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b$\u0010\u0013J\u001d\u0010%\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b%\u0010\u0013J\u001d\u0010&\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b&\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010*¨\u0006,"}, d2 = {"Landroidx/fragment/app/b0;", "", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "<init>", "(Landroidx/fragment/app/FragmentManager;)V", "Landroidx/fragment/app/FragmentManager$k;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.f.f21724i, "", "recursive", "Ll30/j0;", "o", "(Landroidx/fragment/app/FragmentManager$k;Z)V", "p", "(Landroidx/fragment/app/FragmentManager$k;)V", "Landroidx/fragment/app/Fragment;", "f", "onlyRecursive", "g", "(Landroidx/fragment/app/Fragment;Z)V", "b", "Landroid/os/Bundle;", "savedInstanceState", "h", "(Landroidx/fragment/app/Fragment;Landroid/os/Bundle;Z)V", "c", "a", "Landroid/view/View;", "v", "m", "(Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;Z)V", "k", "i", "l", "outState", "j", "n", "d", "e", "Landroidx/fragment/app/FragmentManager;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/fragment/app/b0$a;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "lifecycleCallbacks", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FragmentManager fragmentManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final CopyOnWriteArrayList<a> lifecycleCallbacks;

    /* JADX INFO: compiled from: FragmentLifecycleCallbacksDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/fragment/app/b0$a;", "", "Landroidx/fragment/app/FragmentManager$k;", "callback", "", "recursive", "<init>", "(Landroidx/fragment/app/FragmentManager$k;Z)V", "a", "Landroidx/fragment/app/FragmentManager$k;", "()Landroidx/fragment/app/FragmentManager$k;", "b", "Z", "()Z", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final FragmentManager.k callback;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean recursive;

        public a(FragmentManager.k callback, boolean z11) {
            kotlin.jvm.internal.s.i(callback, "callback");
            this.callback = callback;
            this.recursive = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final FragmentManager.k getCallback() {
            return this.callback;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getRecursive() {
            return this.recursive;
        }
    }

    public b0(FragmentManager fragmentManager) {
        kotlin.jvm.internal.s.i(fragmentManager, "fragmentManager");
        this.fragmentManager = fragmentManager;
        this.lifecycleCallbacks = new CopyOnWriteArrayList<>();
    }

    public final void a(Fragment f11, Bundle savedInstanceState, boolean onlyRecursive) {
        kotlin.jvm.internal.s.i(f11, "f");
        Fragment fragmentC0 = this.fragmentManager.C0();
        if (fragmentC0 != null) {
            FragmentManager parentFragmentManager = fragmentC0.getParentFragmentManager();
            kotlin.jvm.internal.s.h(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.B0().a(f11, savedInstanceState, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().a(this.fragmentManager, f11, savedInstanceState);
            }
        }
    }

    public final void b(Fragment f11, boolean onlyRecursive) {
        kotlin.jvm.internal.s.i(f11, "f");
        Context context = this.fragmentManager.z0().getContext();
        Fragment fragmentC0 = this.fragmentManager.C0();
        if (fragmentC0 != null) {
            FragmentManager parentFragmentManager = fragmentC0.getParentFragmentManager();
            kotlin.jvm.internal.s.h(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.B0().b(f11, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().b(this.fragmentManager, f11, context);
            }
        }
    }

    public final void c(Fragment f11, Bundle savedInstanceState, boolean onlyRecursive) {
        kotlin.jvm.internal.s.i(f11, "f");
        Fragment fragmentC0 = this.fragmentManager.C0();
        if (fragmentC0 != null) {
            FragmentManager parentFragmentManager = fragmentC0.getParentFragmentManager();
            kotlin.jvm.internal.s.h(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.B0().c(f11, savedInstanceState, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().c(this.fragmentManager, f11, savedInstanceState);
            }
        }
    }

    public final void d(Fragment f11, boolean onlyRecursive) {
        kotlin.jvm.internal.s.i(f11, "f");
        Fragment fragmentC0 = this.fragmentManager.C0();
        if (fragmentC0 != null) {
            FragmentManager parentFragmentManager = fragmentC0.getParentFragmentManager();
            kotlin.jvm.internal.s.h(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.B0().d(f11, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().d(this.fragmentManager, f11);
            }
        }
    }

    public final void e(Fragment f11, boolean onlyRecursive) {
        kotlin.jvm.internal.s.i(f11, "f");
        Fragment fragmentC0 = this.fragmentManager.C0();
        if (fragmentC0 != null) {
            FragmentManager parentFragmentManager = fragmentC0.getParentFragmentManager();
            kotlin.jvm.internal.s.h(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.B0().e(f11, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().e(this.fragmentManager, f11);
            }
        }
    }

    public final void f(Fragment f11, boolean onlyRecursive) {
        kotlin.jvm.internal.s.i(f11, "f");
        Fragment fragmentC0 = this.fragmentManager.C0();
        if (fragmentC0 != null) {
            FragmentManager parentFragmentManager = fragmentC0.getParentFragmentManager();
            kotlin.jvm.internal.s.h(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.B0().f(f11, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().f(this.fragmentManager, f11);
            }
        }
    }

    public final void g(Fragment f11, boolean onlyRecursive) {
        kotlin.jvm.internal.s.i(f11, "f");
        Context context = this.fragmentManager.z0().getContext();
        Fragment fragmentC0 = this.fragmentManager.C0();
        if (fragmentC0 != null) {
            FragmentManager parentFragmentManager = fragmentC0.getParentFragmentManager();
            kotlin.jvm.internal.s.h(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.B0().g(f11, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().g(this.fragmentManager, f11, context);
            }
        }
    }

    public final void h(Fragment f11, Bundle savedInstanceState, boolean onlyRecursive) {
        kotlin.jvm.internal.s.i(f11, "f");
        Fragment fragmentC0 = this.fragmentManager.C0();
        if (fragmentC0 != null) {
            FragmentManager parentFragmentManager = fragmentC0.getParentFragmentManager();
            kotlin.jvm.internal.s.h(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.B0().h(f11, savedInstanceState, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().h(this.fragmentManager, f11, savedInstanceState);
            }
        }
    }

    public final void i(Fragment f11, boolean onlyRecursive) {
        kotlin.jvm.internal.s.i(f11, "f");
        Fragment fragmentC0 = this.fragmentManager.C0();
        if (fragmentC0 != null) {
            FragmentManager parentFragmentManager = fragmentC0.getParentFragmentManager();
            kotlin.jvm.internal.s.h(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.B0().i(f11, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().i(this.fragmentManager, f11);
            }
        }
    }

    public final void j(Fragment f11, Bundle outState, boolean onlyRecursive) {
        kotlin.jvm.internal.s.i(f11, "f");
        kotlin.jvm.internal.s.i(outState, "outState");
        Fragment fragmentC0 = this.fragmentManager.C0();
        if (fragmentC0 != null) {
            FragmentManager parentFragmentManager = fragmentC0.getParentFragmentManager();
            kotlin.jvm.internal.s.h(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.B0().j(f11, outState, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().j(this.fragmentManager, f11, outState);
            }
        }
    }

    public final void k(Fragment f11, boolean onlyRecursive) {
        kotlin.jvm.internal.s.i(f11, "f");
        Fragment fragmentC0 = this.fragmentManager.C0();
        if (fragmentC0 != null) {
            FragmentManager parentFragmentManager = fragmentC0.getParentFragmentManager();
            kotlin.jvm.internal.s.h(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.B0().k(f11, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().k(this.fragmentManager, f11);
            }
        }
    }

    public final void l(Fragment f11, boolean onlyRecursive) {
        kotlin.jvm.internal.s.i(f11, "f");
        Fragment fragmentC0 = this.fragmentManager.C0();
        if (fragmentC0 != null) {
            FragmentManager parentFragmentManager = fragmentC0.getParentFragmentManager();
            kotlin.jvm.internal.s.h(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.B0().l(f11, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().l(this.fragmentManager, f11);
            }
        }
    }

    public final void m(Fragment f11, View v11, Bundle savedInstanceState, boolean onlyRecursive) {
        kotlin.jvm.internal.s.i(f11, "f");
        kotlin.jvm.internal.s.i(v11, "v");
        Fragment fragmentC0 = this.fragmentManager.C0();
        if (fragmentC0 != null) {
            FragmentManager parentFragmentManager = fragmentC0.getParentFragmentManager();
            kotlin.jvm.internal.s.h(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.B0().m(f11, v11, savedInstanceState, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().m(this.fragmentManager, f11, v11, savedInstanceState);
            }
        }
    }

    public final void n(Fragment f11, boolean onlyRecursive) {
        kotlin.jvm.internal.s.i(f11, "f");
        Fragment fragmentC0 = this.fragmentManager.C0();
        if (fragmentC0 != null) {
            FragmentManager parentFragmentManager = fragmentC0.getParentFragmentManager();
            kotlin.jvm.internal.s.h(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.B0().n(f11, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.getCallback().n(this.fragmentManager, f11);
            }
        }
    }

    public final void o(FragmentManager.k cb2, boolean recursive) {
        kotlin.jvm.internal.s.i(cb2, "cb");
        this.lifecycleCallbacks.add(new a(cb2, recursive));
    }

    public final void p(FragmentManager.k cb2) {
        kotlin.jvm.internal.s.i(cb2, "cb");
        synchronized (this.lifecycleCallbacks) {
            try {
                int size = this.lifecycleCallbacks.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        break;
                    }
                    if (this.lifecycleCallbacks.get(i11).getCallback() == cb2) {
                        this.lifecycleCallbacks.remove(i11);
                        break;
                    }
                    i11++;
                }
                l30.j0 j0Var = l30.j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
