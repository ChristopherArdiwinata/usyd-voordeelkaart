package ao;

import ao.f;

/* JADX INFO: compiled from: ErrorRequestCoordinator.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements f, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f8799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f8800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile e f8801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile e f8802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f.a f8803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f.a f8804f;

    public b(Object obj, f fVar) {
        f.a aVar = f.a.CLEARED;
        this.f8803e = aVar;
        this.f8804f = aVar;
        this.f8799a = obj;
        this.f8800b = fVar;
    }

    private boolean l(e eVar) {
        f.a aVar = this.f8803e;
        f.a aVar2 = f.a.FAILED;
        if (aVar != aVar2) {
            return eVar.equals(this.f8801c);
        }
        if (!eVar.equals(this.f8802d)) {
            return false;
        }
        f.a aVar3 = this.f8804f;
        return aVar3 == f.a.SUCCESS || aVar3 == aVar2;
    }

    private boolean m() {
        f fVar = this.f8800b;
        return fVar == null || fVar.e(this);
    }

    private boolean n() {
        f fVar = this.f8800b;
        return fVar == null || fVar.h(this);
    }

    private boolean o() {
        f fVar = this.f8800b;
        return fVar == null || fVar.d(this);
    }

    @Override // ao.e
    public boolean a() {
        boolean z11;
        synchronized (this.f8799a) {
            try {
                f.a aVar = this.f8803e;
                f.a aVar2 = f.a.SUCCESS;
                z11 = aVar == aVar2 || this.f8804f == aVar2;
            } finally {
            }
        }
        return z11;
    }

    @Override // ao.f, ao.e
    public boolean b() {
        boolean z11;
        synchronized (this.f8799a) {
            try {
                z11 = this.f8801c.b() || this.f8802d.b();
            } finally {
            }
        }
        return z11;
    }

    @Override // ao.e
    public void c() {
        synchronized (this.f8799a) {
            try {
                f.a aVar = this.f8803e;
                f.a aVar2 = f.a.RUNNING;
                if (aVar == aVar2) {
                    this.f8803e = f.a.PAUSED;
                    this.f8801c.c();
                }
                if (this.f8804f == aVar2) {
                    this.f8804f = f.a.PAUSED;
                    this.f8802d.c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // ao.e
    public void clear() {
        synchronized (this.f8799a) {
            try {
                f.a aVar = f.a.CLEARED;
                this.f8803e = aVar;
                this.f8801c.clear();
                if (this.f8804f != aVar) {
                    this.f8804f = aVar;
                    this.f8802d.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // ao.f
    public boolean d(e eVar) {
        boolean zO;
        synchronized (this.f8799a) {
            zO = o();
        }
        return zO;
    }

    @Override // ao.f
    public boolean e(e eVar) {
        boolean z11;
        synchronized (this.f8799a) {
            try {
                z11 = m() && eVar.equals(this.f8801c);
            } finally {
            }
        }
        return z11;
    }

    @Override // ao.f
    public void f(e eVar) {
        synchronized (this.f8799a) {
            try {
                if (eVar.equals(this.f8801c)) {
                    this.f8803e = f.a.SUCCESS;
                } else if (eVar.equals(this.f8802d)) {
                    this.f8804f = f.a.SUCCESS;
                }
                f fVar = this.f8800b;
                if (fVar != null) {
                    fVar.f(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // ao.e
    public boolean g() {
        boolean z11;
        synchronized (this.f8799a) {
            try {
                f.a aVar = this.f8803e;
                f.a aVar2 = f.a.CLEARED;
                z11 = aVar == aVar2 && this.f8804f == aVar2;
            } finally {
            }
        }
        return z11;
    }

    @Override // ao.f
    public f getRoot() {
        f root;
        synchronized (this.f8799a) {
            try {
                f fVar = this.f8800b;
                root = fVar != null ? fVar.getRoot() : this;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return root;
    }

    @Override // ao.f
    public boolean h(e eVar) {
        boolean z11;
        synchronized (this.f8799a) {
            try {
                z11 = n() && l(eVar);
            } finally {
            }
        }
        return z11;
    }

    @Override // ao.e
    public void i() {
        synchronized (this.f8799a) {
            try {
                f.a aVar = this.f8803e;
                f.a aVar2 = f.a.RUNNING;
                if (aVar != aVar2) {
                    this.f8803e = aVar2;
                    this.f8801c.i();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // ao.e
    public boolean isRunning() {
        boolean z11;
        synchronized (this.f8799a) {
            try {
                f.a aVar = this.f8803e;
                f.a aVar2 = f.a.RUNNING;
                z11 = aVar == aVar2 || this.f8804f == aVar2;
            } finally {
            }
        }
        return z11;
    }

    @Override // ao.e
    public boolean j(e eVar) {
        if (eVar instanceof b) {
            b bVar = (b) eVar;
            if (this.f8801c.j(bVar.f8801c) && this.f8802d.j(bVar.f8802d)) {
                return true;
            }
        }
        return false;
    }

    @Override // ao.f
    public void k(e eVar) {
        synchronized (this.f8799a) {
            try {
                if (eVar.equals(this.f8802d)) {
                    this.f8804f = f.a.FAILED;
                    f fVar = this.f8800b;
                    if (fVar != null) {
                        fVar.k(this);
                    }
                    return;
                }
                this.f8803e = f.a.FAILED;
                f.a aVar = this.f8804f;
                f.a aVar2 = f.a.RUNNING;
                if (aVar != aVar2) {
                    this.f8804f = aVar2;
                    this.f8802d.i();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void p(e eVar, e eVar2) {
        this.f8801c = eVar;
        this.f8802d = eVar2;
    }
}
