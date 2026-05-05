package a2;

import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.view.InterfaceC1417x;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.m0;
import b1.m1;
import b1.o;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: LifecycleCameraRepository.java */
/* JADX INFO: loaded from: classes.dex */
final class h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f521f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static h f522g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f523a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<a, c> f524b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<b, Set<a>> f525c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque<LifecycleOwner> f526d = new ArrayDeque<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    c1.a f527e;

    /* JADX INFO: compiled from: LifecycleCameraRepository.java */
    static abstract class a {
        a() {
        }

        static a a(LifecycleOwner lifecycleOwner, o oVar) {
            return new a2.a(System.identityHashCode(lifecycleOwner), oVar);
        }

        public abstract o b();

        public abstract int c();
    }

    /* JADX INFO: compiled from: LifecycleCameraRepository.java */
    private static class b implements InterfaceC1417x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final LifecycleOwner f529b;

        b(LifecycleOwner lifecycleOwner, h hVar) {
            this.f529b = lifecycleOwner;
            this.f528a = hVar;
        }

        LifecycleOwner a() {
            return this.f529b;
        }

        @m0(Lifecycle.a.ON_DESTROY)
        public void onDestroy(LifecycleOwner lifecycleOwner) {
            this.f528a.o(lifecycleOwner);
        }

        @m0(Lifecycle.a.ON_START)
        public void onStart(LifecycleOwner lifecycleOwner) {
            this.f528a.j(lifecycleOwner);
        }

        @m0(Lifecycle.a.ON_STOP)
        public void onStop(LifecycleOwner lifecycleOwner) {
            this.f528a.k(lifecycleOwner);
        }
    }

    h() {
    }

    static h c() {
        h hVar;
        synchronized (f521f) {
            try {
                if (f522g == null) {
                    f522g = new h();
                }
                hVar = f522g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hVar;
    }

    private b e(LifecycleOwner lifecycleOwner) {
        synchronized (this.f523a) {
            try {
                for (b bVar : this.f525c.keySet()) {
                    if (lifecycleOwner.equals(bVar.a())) {
                        return bVar;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private boolean g(LifecycleOwner lifecycleOwner) {
        synchronized (this.f523a) {
            try {
                b bVarE = e(lifecycleOwner);
                if (bVarE == null) {
                    return false;
                }
                Iterator<a> it = this.f525c.get(bVarE).iterator();
                while (it.hasNext()) {
                    if (!((c) n7.g.g(this.f524b.get(it.next()))).u().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void h(c cVar) {
        synchronized (this.f523a) {
            try {
                LifecycleOwner lifecycleOwnerT = cVar.t();
                a aVarA = a.a(lifecycleOwnerT, cVar.s().I());
                b bVarE = e(lifecycleOwnerT);
                Set<a> hashSet = bVarE != null ? this.f525c.get(bVarE) : new HashSet<>();
                hashSet.add(aVarA);
                this.f524b.put(aVarA, cVar);
                if (bVarE == null) {
                    b bVar = new b(lifecycleOwnerT, this);
                    this.f525c.put(bVar, hashSet);
                    lifecycleOwnerT.getLifecycle().a(bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void l(LifecycleOwner lifecycleOwner) {
        synchronized (this.f523a) {
            try {
                b bVarE = e(lifecycleOwner);
                if (bVarE == null) {
                    return;
                }
                Iterator<a> it = this.f525c.get(bVarE).iterator();
                while (it.hasNext()) {
                    ((c) n7.g.g(this.f524b.get(it.next()))).x();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void n(c cVar) {
        synchronized (this.f523a) {
            try {
                LifecycleOwner lifecycleOwnerT = cVar.t();
                a aVarA = a.a(lifecycleOwnerT, cVar.s().I());
                this.f524b.remove(aVarA);
                HashSet hashSet = new HashSet();
                for (b bVar : this.f525c.keySet()) {
                    if (lifecycleOwnerT.equals(bVar.a())) {
                        Set<a> set = this.f525c.get(bVar);
                        set.remove(aVarA);
                        if (set.isEmpty()) {
                            hashSet.add(bVar.a());
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    o((LifecycleOwner) it.next());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void p(LifecycleOwner lifecycleOwner) {
        synchronized (this.f523a) {
            try {
                Iterator<a> it = this.f525c.get(e(lifecycleOwner)).iterator();
                while (it.hasNext()) {
                    c cVar = this.f524b.get(it.next());
                    if (!((c) n7.g.g(cVar)).u().isEmpty()) {
                        cVar.z();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    void a(c cVar, m1 m1Var, c1.a aVar) {
        synchronized (this.f523a) {
            try {
                n7.g.a(!m1Var.k().isEmpty());
                this.f527e = aVar;
                LifecycleOwner lifecycleOwnerT = cVar.t();
                b bVarE = e(lifecycleOwnerT);
                if (bVarE == null) {
                    return;
                }
                Set<a> set = this.f525c.get(bVarE);
                c1.a aVar2 = this.f527e;
                if (aVar2 == null || aVar2.e() != 2) {
                    Iterator<a> it = set.iterator();
                    while (it.hasNext()) {
                        c cVar2 = (c) n7.g.g(this.f524b.get(it.next()));
                        if (!cVar2.equals(cVar) && !cVar2.u().isEmpty()) {
                            if (cVar2.w() || m1Var.m()) {
                                throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner. Please unbind first.");
                            }
                            cVar2.y();
                        }
                    }
                }
                try {
                    cVar.n(m1Var);
                    if (lifecycleOwnerT.getLifecycle().getState().b(Lifecycle.State.STARTED)) {
                        j(lifecycleOwnerT);
                    }
                } catch (CameraUseCaseAdapter.CameraException e11) {
                    throw new IllegalArgumentException(e11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    c b(LifecycleOwner lifecycleOwner, CameraUseCaseAdapter cameraUseCaseAdapter) {
        synchronized (this.f523a) {
            try {
                n7.g.b(this.f524b.get(a.a(lifecycleOwner, cameraUseCaseAdapter.I())) == null, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
                c cVar = new c(lifecycleOwner, cameraUseCaseAdapter);
                if (cameraUseCaseAdapter.N().isEmpty()) {
                    cVar.x();
                }
                if (lifecycleOwner.getLifecycle().getState() == Lifecycle.State.DESTROYED) {
                    return cVar;
                }
                h(cVar);
                return cVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    c d(LifecycleOwner lifecycleOwner, o oVar) {
        c cVar;
        synchronized (this.f523a) {
            cVar = this.f524b.get(a.a(lifecycleOwner, oVar));
        }
        return cVar;
    }

    Collection<c> f() {
        Collection<c> collectionUnmodifiableCollection;
        synchronized (this.f523a) {
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.f524b.values());
        }
        return collectionUnmodifiableCollection;
    }

    void i(Set<a> set) {
        synchronized (this.f523a) {
            if (set == null) {
                try {
                    set = this.f524b.keySet();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (a aVar : set) {
                if (this.f524b.containsKey(aVar)) {
                    n(this.f524b.get(aVar));
                }
            }
        }
    }

    void j(LifecycleOwner lifecycleOwner) {
        synchronized (this.f523a) {
            try {
                if (g(lifecycleOwner)) {
                    if (this.f526d.isEmpty()) {
                        this.f526d.push(lifecycleOwner);
                    } else {
                        c1.a aVar = this.f527e;
                        if (aVar == null || aVar.e() != 2) {
                            LifecycleOwner lifecycleOwnerPeek = this.f526d.peek();
                            if (!lifecycleOwner.equals(lifecycleOwnerPeek)) {
                                l(lifecycleOwnerPeek);
                                this.f526d.remove(lifecycleOwner);
                                this.f526d.push(lifecycleOwner);
                            }
                        }
                    }
                    p(lifecycleOwner);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    void k(LifecycleOwner lifecycleOwner) {
        synchronized (this.f523a) {
            try {
                this.f526d.remove(lifecycleOwner);
                l(lifecycleOwner);
                if (!this.f526d.isEmpty()) {
                    p(this.f526d.peek());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    void m(Set<a> set) {
        synchronized (this.f523a) {
            if (set == null) {
                try {
                    set = this.f524b.keySet();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Iterator<a> it = set.iterator();
            while (it.hasNext()) {
                c cVar = this.f524b.get(it.next());
                if (cVar != null) {
                    cVar.y();
                    k(cVar.t());
                }
            }
        }
    }

    void o(LifecycleOwner lifecycleOwner) {
        synchronized (this.f523a) {
            try {
                b bVarE = e(lifecycleOwner);
                if (bVarE == null) {
                    return;
                }
                k(lifecycleOwner);
                Iterator<a> it = this.f525c.get(bVarE).iterator();
                while (it.hasNext()) {
                    this.f524b.remove(it.next());
                }
                this.f525c.remove(bVarE);
                bVarE.a().getLifecycle().d(bVarE);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
