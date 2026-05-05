package androidx.view;

import androidx.view.Lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LiveData.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1396f0<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final Object f7638k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f7639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o0.b<l0<? super T>, AbstractC1396f0<T>.d> f7640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f7641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f7643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile Object f7644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f7646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f7647i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f7648j;

    /* JADX INFO: renamed from: androidx.lifecycle.f0$a */
    /* JADX INFO: compiled from: LiveData.java */
    class a implements Runnable {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (AbstractC1396f0.this.f7639a) {
                obj = AbstractC1396f0.this.f7644f;
                AbstractC1396f0.this.f7644f = AbstractC1396f0.f7638k;
            }
            AbstractC1396f0.this.n(obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.f0$b */
    /* JADX INFO: compiled from: LiveData.java */
    private class b extends AbstractC1396f0<T>.d {
        b(l0<? super T> l0Var) {
            super(l0Var);
        }

        @Override // androidx.view.AbstractC1396f0.d
        boolean d() {
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.f0$c */
    /* JADX INFO: compiled from: LiveData.java */
    class c extends AbstractC1396f0<T>.d implements InterfaceC1415v {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final LifecycleOwner f7651e;

        c(LifecycleOwner lifecycleOwner, l0<? super T> l0Var) {
            super(l0Var);
            this.f7651e = lifecycleOwner;
        }

        @Override // androidx.view.AbstractC1396f0.d
        void b() {
            this.f7651e.getLifecycle().d(this);
        }

        @Override // androidx.view.AbstractC1396f0.d
        boolean c(LifecycleOwner lifecycleOwner) {
            return this.f7651e == lifecycleOwner;
        }

        @Override // androidx.view.AbstractC1396f0.d
        boolean d() {
            return this.f7651e.getLifecycle().b().b(Lifecycle.State.STARTED);
        }

        @Override // androidx.view.InterfaceC1415v
        public void g(LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
            Lifecycle.State stateB = this.f7651e.getLifecycle().b();
            if (stateB == Lifecycle.State.DESTROYED) {
                AbstractC1396f0.this.m(this.f7653a);
                return;
            }
            Lifecycle.State state = null;
            while (state != stateB) {
                a(d());
                state = stateB;
                stateB = this.f7651e.getLifecycle().b();
            }
        }
    }

    public AbstractC1396f0(T t11) {
        this.f7639a = new Object();
        this.f7640b = new o0.b<>();
        this.f7641c = 0;
        this.f7644f = f7638k;
        this.f7648j = new a();
        this.f7643e = t11;
        this.f7645g = 0;
    }

    static void a(String str) {
        if (n0.c.g().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void c(AbstractC1396f0<T>.d dVar) {
        if (dVar.f7654b) {
            if (!dVar.d()) {
                dVar.a(false);
                return;
            }
            int i11 = dVar.f7655c;
            int i12 = this.f7645g;
            if (i11 >= i12) {
                return;
            }
            dVar.f7655c = i12;
            dVar.f7653a.a((Object) this.f7643e);
        }
    }

    void b(int i11) {
        int i12 = this.f7641c;
        this.f7641c = i11 + i12;
        if (this.f7642d) {
            return;
        }
        this.f7642d = true;
        while (true) {
            try {
                int i13 = this.f7641c;
                if (i12 == i13) {
                    this.f7642d = false;
                    return;
                }
                boolean z11 = i12 == 0 && i13 > 0;
                boolean z12 = i12 > 0 && i13 == 0;
                if (z11) {
                    j();
                } else if (z12) {
                    k();
                }
                i12 = i13;
            } catch (Throwable th2) {
                this.f7642d = false;
                throw th2;
            }
        }
    }

    void d(AbstractC1396f0<T>.d dVar) {
        if (this.f7646h) {
            this.f7647i = true;
            return;
        }
        this.f7646h = true;
        do {
            this.f7647i = false;
            if (dVar != null) {
                c(dVar);
                dVar = null;
            } else {
                o0.b<l0<? super T>, AbstractC1396f0<T>.d>.d dVarC = this.f7640b.c();
                while (dVarC.hasNext()) {
                    c((d) dVarC.next().getValue());
                    if (this.f7647i) {
                        break;
                    }
                }
            }
        } while (this.f7647i);
        this.f7646h = false;
    }

    public T e() {
        T t11 = (T) this.f7643e;
        if (t11 != f7638k) {
            return t11;
        }
        return null;
    }

    int f() {
        return this.f7645g;
    }

    public boolean g() {
        return this.f7641c > 0;
    }

    public void h(LifecycleOwner lifecycleOwner, l0<? super T> l0Var) {
        a("observe");
        if (lifecycleOwner.getLifecycle().b() == Lifecycle.State.DESTROYED) {
            return;
        }
        c cVar = new c(lifecycleOwner, l0Var);
        AbstractC1396f0<T>.d dVarG = this.f7640b.g(l0Var, cVar);
        if (dVarG != null && !dVarG.c(lifecycleOwner)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarG != null) {
            return;
        }
        lifecycleOwner.getLifecycle().a(cVar);
    }

    public void i(l0<? super T> l0Var) {
        a("observeForever");
        b bVar = new b(l0Var);
        AbstractC1396f0<T>.d dVarG = this.f7640b.g(l0Var, bVar);
        if (dVarG instanceof c) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarG != null) {
            return;
        }
        bVar.a(true);
    }

    protected void l(T t11) {
        boolean z11;
        synchronized (this.f7639a) {
            z11 = this.f7644f == f7638k;
            this.f7644f = t11;
        }
        if (z11) {
            n0.c.g().c(this.f7648j);
        }
    }

    public void m(l0<? super T> l0Var) {
        a("removeObserver");
        AbstractC1396f0<T>.d dVarH = this.f7640b.h(l0Var);
        if (dVarH == null) {
            return;
        }
        dVarH.b();
        dVarH.a(false);
    }

    protected void n(T t11) {
        a("setValue");
        this.f7645g++;
        this.f7643e = t11;
        d(null);
    }

    public AbstractC1396f0() {
        this.f7639a = new Object();
        this.f7640b = new o0.b<>();
        this.f7641c = 0;
        Object obj = f7638k;
        this.f7644f = obj;
        this.f7648j = new a();
        this.f7643e = obj;
        this.f7645g = -1;
    }

    /* JADX INFO: renamed from: androidx.lifecycle.f0$d */
    /* JADX INFO: compiled from: LiveData.java */
    private abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final l0<? super T> f7653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f7654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7655c = -1;

        d(l0<? super T> l0Var) {
            this.f7653a = l0Var;
        }

        void a(boolean z11) {
            if (z11 == this.f7654b) {
                return;
            }
            this.f7654b = z11;
            AbstractC1396f0.this.b(z11 ? 1 : -1);
            if (this.f7654b) {
                AbstractC1396f0.this.d(this);
            }
        }

        boolean c(LifecycleOwner lifecycleOwner) {
            return false;
        }

        abstract boolean d();

        void b() {
        }
    }

    protected void j() {
    }

    protected void k() {
    }
}
