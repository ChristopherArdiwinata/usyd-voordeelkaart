package xn;

import androidx.annotation.NonNull;
import androidx.view.InterfaceC1417x;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.m0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: LifecycleLifecycle.java */
/* JADX INFO: loaded from: classes3.dex */
final class k implements j, InterfaceC1417x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final Set<l> f87670a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final Lifecycle f87671b;

    k(Lifecycle lifecycle) {
        this.f87671b = lifecycle;
        lifecycle.a(this);
    }

    @Override // xn.j
    public void a(@NonNull l lVar) {
        this.f87670a.add(lVar);
        if (this.f87671b.getState() == Lifecycle.State.DESTROYED) {
            lVar.onDestroy();
        } else if (this.f87671b.getState().b(Lifecycle.State.STARTED)) {
            lVar.l();
        } else {
            lVar.k();
        }
    }

    @Override // xn.j
    public void b(@NonNull l lVar) {
        this.f87670a.remove(lVar);
    }

    @m0(Lifecycle.a.ON_DESTROY)
    public void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = fo.l.k(this.f87670a).iterator();
        while (it.hasNext()) {
            ((l) it.next()).onDestroy();
        }
        lifecycleOwner.getLifecycle().d(this);
    }

    @m0(Lifecycle.a.ON_START)
    public void onStart(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = fo.l.k(this.f87670a).iterator();
        while (it.hasNext()) {
            ((l) it.next()).l();
        }
    }

    @m0(Lifecycle.a.ON_STOP)
    public void onStop(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = fo.l.k(this.f87670a).iterator();
        while (it.hasNext()) {
            ((l) it.next()).k();
        }
    }
}
