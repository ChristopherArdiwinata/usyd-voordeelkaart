package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.view.InterfaceC1415v;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MenuHostHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f6676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList<MenuProvider> f6677b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<MenuProvider, a> f6678c = new HashMap();

    /* JADX INFO: compiled from: MenuHostHelper.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lifecycle f6679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private InterfaceC1415v f6680b;

        a(Lifecycle lifecycle, InterfaceC1415v interfaceC1415v) {
            this.f6679a = lifecycle;
            this.f6680b = interfaceC1415v;
            lifecycle.a(interfaceC1415v);
        }

        void a() {
            this.f6679a.d(this.f6680b);
            this.f6680b = null;
        }
    }

    public t(Runnable runnable) {
        this.f6676a = runnable;
    }

    public static /* synthetic */ void a(t tVar, Lifecycle.State state, MenuProvider menuProvider, LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
        tVar.getClass();
        if (aVar == Lifecycle.a.d(state)) {
            tVar.c(menuProvider);
            return;
        }
        if (aVar == Lifecycle.a.ON_DESTROY) {
            tVar.j(menuProvider);
        } else if (aVar == Lifecycle.a.b(state)) {
            tVar.f6677b.remove(menuProvider);
            tVar.f6676a.run();
        }
    }

    public static /* synthetic */ void b(t tVar, MenuProvider menuProvider, LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
        tVar.getClass();
        if (aVar == Lifecycle.a.ON_DESTROY) {
            tVar.j(menuProvider);
        }
    }

    public void c(MenuProvider menuProvider) {
        this.f6677b.add(menuProvider);
        this.f6676a.run();
    }

    public void d(final MenuProvider menuProvider, LifecycleOwner lifecycleOwner) {
        c(menuProvider);
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        a aVarRemove = this.f6678c.remove(menuProvider);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f6678c.put(menuProvider, new a(lifecycle, new InterfaceC1415v() { // from class: androidx.core.view.s
            @Override // androidx.view.InterfaceC1415v
            public final void g(LifecycleOwner lifecycleOwner2, Lifecycle.a aVar) {
                t.b(this.f6669a, menuProvider, lifecycleOwner2, aVar);
            }
        }));
    }

    public void e(final MenuProvider menuProvider, LifecycleOwner lifecycleOwner, final Lifecycle.State state) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        a aVarRemove = this.f6678c.remove(menuProvider);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f6678c.put(menuProvider, new a(lifecycle, new InterfaceC1415v() { // from class: androidx.core.view.r
            @Override // androidx.view.InterfaceC1415v
            public final void g(LifecycleOwner lifecycleOwner2, Lifecycle.a aVar) {
                t.a(this.f6664a, state, menuProvider, lifecycleOwner2, aVar);
            }
        }));
    }

    public void f(Menu menu, MenuInflater menuInflater) {
        Iterator<MenuProvider> it = this.f6677b.iterator();
        while (it.hasNext()) {
            it.next().d(menu, menuInflater);
        }
    }

    public void g(Menu menu) {
        Iterator<MenuProvider> it = this.f6677b.iterator();
        while (it.hasNext()) {
            it.next().a(menu);
        }
    }

    public boolean h(MenuItem menuItem) {
        Iterator<MenuProvider> it = this.f6677b.iterator();
        while (it.hasNext()) {
            if (it.next().c(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void i(Menu menu) {
        Iterator<MenuProvider> it = this.f6677b.iterator();
        while (it.hasNext()) {
            it.next().b(menu);
        }
    }

    public void j(MenuProvider menuProvider) {
        this.f6677b.remove(menuProvider);
        a aVarRemove = this.f6678c.remove(menuProvider);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f6676a.run();
    }
}
