package ao;

import ao.f;

/* JADX INFO: compiled from: ThumbnailRequestCoordinator.java */
/* JADX INFO: loaded from: classes3.dex */
public class l implements f, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f8842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f8843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile e f8844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile e f8845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f.a f8846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f.a f8847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f8848g;

    public l(Object obj, f fVar) {
        f.a aVar = f.a.CLEARED;
        this.f8846e = aVar;
        this.f8847f = aVar;
        this.f8843b = obj;
        this.f8842a = fVar;
    }

    private boolean l() {
        f fVar = this.f8842a;
        return fVar == null || fVar.e(this);
    }

    private boolean m() {
        f fVar = this.f8842a;
        return fVar == null || fVar.h(this);
    }

    private boolean n() {
        f fVar = this.f8842a;
        return fVar == null || fVar.d(this);
    }

    @Override // ao.e
    public boolean a() {
        boolean z11;
        synchronized (this.f8843b) {
            z11 = this.f8846e == f.a.SUCCESS;
        }
        return z11;
    }

    @Override // ao.f, ao.e
    public boolean b() {
        boolean z11;
        synchronized (this.f8843b) {
            try {
                z11 = this.f8845d.b() || this.f8844c.b();
            } finally {
            }
        }
        return z11;
    }

    @Override // ao.e
    public void c() {
        synchronized (this.f8843b) {
            try {
                if (!this.f8847f.b()) {
                    this.f8847f = f.a.PAUSED;
                    this.f8845d.c();
                }
                if (!this.f8846e.b()) {
                    this.f8846e = f.a.PAUSED;
                    this.f8844c.c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // ao.e
    public void clear() {
        synchronized (this.f8843b) {
            this.f8848g = false;
            f.a aVar = f.a.CLEARED;
            this.f8846e = aVar;
            this.f8847f = aVar;
            this.f8845d.clear();
            this.f8844c.clear();
        }
    }

    @Override // ao.f
    public boolean d(e eVar) {
        boolean z11;
        synchronized (this.f8843b) {
            try {
                z11 = n() && (eVar.equals(this.f8844c) || this.f8846e != f.a.SUCCESS);
            } finally {
            }
        }
        return z11;
    }

    @Override // ao.f
    public boolean e(e eVar) {
        boolean z11;
        synchronized (this.f8843b) {
            try {
                z11 = l() && eVar.equals(this.f8844c) && this.f8846e != f.a.PAUSED;
            } finally {
            }
        }
        return z11;
    }

    @Override // ao.f
    public void f(e eVar) {
        synchronized (this.f8843b) {
            try {
                if (eVar.equals(this.f8845d)) {
                    this.f8847f = f.a.SUCCESS;
                    return;
                }
                this.f8846e = f.a.SUCCESS;
                f fVar = this.f8842a;
                if (fVar != null) {
                    fVar.f(this);
                }
                if (!this.f8847f.b()) {
                    this.f8845d.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // ao.e
    public boolean g() {
        boolean z11;
        synchronized (this.f8843b) {
            z11 = this.f8846e == f.a.CLEARED;
        }
        return z11;
    }

    @Override // ao.f
    public f getRoot() {
        f root;
        synchronized (this.f8843b) {
            try {
                f fVar = this.f8842a;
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
        synchronized (this.f8843b) {
            try {
                z11 = m() && eVar.equals(this.f8844c) && !b();
            } finally {
            }
        }
        return z11;
    }

    @Override // ao.e
    public void i() {
        synchronized (this.f8843b) {
            try {
                this.f8848g = true;
                try {
                    if (this.f8846e != f.a.SUCCESS) {
                        f.a aVar = this.f8847f;
                        f.a aVar2 = f.a.RUNNING;
                        if (aVar != aVar2) {
                            this.f8847f = aVar2;
                            this.f8845d.i();
                        }
                    }
                    if (this.f8848g) {
                        f.a aVar3 = this.f8846e;
                        f.a aVar4 = f.a.RUNNING;
                        if (aVar3 != aVar4) {
                            this.f8846e = aVar4;
                            this.f8844c.i();
                        }
                    }
                    this.f8848g = false;
                } catch (Throwable th2) {
                    this.f8848g = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // ao.e
    public boolean isRunning() {
        boolean z11;
        synchronized (this.f8843b) {
            z11 = this.f8846e == f.a.RUNNING;
        }
        return z11;
    }

    @Override // ao.e
    public boolean j(e eVar) {
        if (eVar instanceof l) {
            l lVar = (l) eVar;
            if (this.f8844c != null ? this.f8844c.j(lVar.f8844c) : lVar.f8844c == null) {
                if (this.f8845d == null) {
                    if (lVar.f8845d == null) {
                        return true;
                    }
                } else if (this.f8845d.j(lVar.f8845d)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ao.f
    public void k(e eVar) {
        synchronized (this.f8843b) {
            try {
                if (!eVar.equals(this.f8844c)) {
                    this.f8847f = f.a.FAILED;
                    return;
                }
                this.f8846e = f.a.FAILED;
                f fVar = this.f8842a;
                if (fVar != null) {
                    fVar.k(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void o(e eVar, e eVar2) {
        this.f8844c = eVar;
        this.f8845d = eVar2;
    }
}
