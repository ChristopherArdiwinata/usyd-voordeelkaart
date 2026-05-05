package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.e;
import i1.g1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SafeCloseImageReaderProxy.java */
/* JADX INFO: loaded from: classes.dex */
public class r implements g1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g1 f4125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Surface f4126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e.a f4127f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4122a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4123b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4124c = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e.a f4128g = new e.a() { // from class: b1.k1
        @Override // androidx.camera.core.e.a
        public final void d(androidx.camera.core.o oVar) {
            androidx.camera.core.r.j(this.f9464a, oVar);
        }
    };

    public r(g1 g1Var) {
        this.f4125d = g1Var;
        this.f4126e = g1Var.getSurface();
    }

    public static /* synthetic */ void d(r rVar, g1.a aVar, g1 g1Var) {
        rVar.getClass();
        aVar.a(rVar);
    }

    public static /* synthetic */ void j(r rVar, o oVar) {
        e.a aVar;
        synchronized (rVar.f4122a) {
            try {
                int i11 = rVar.f4123b - 1;
                rVar.f4123b = i11;
                if (rVar.f4124c && i11 == 0) {
                    rVar.close();
                }
                aVar = rVar.f4127f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            aVar.d(oVar);
        }
    }

    private o n(o oVar) {
        if (oVar == null) {
            return null;
        }
        this.f4123b++;
        t tVar = new t(oVar);
        tVar.e(this.f4128g);
        return tVar;
    }

    @Override // i1.g1
    public o a() {
        o oVarN;
        synchronized (this.f4122a) {
            oVarN = n(this.f4125d.a());
        }
        return oVarN;
    }

    @Override // i1.g1
    public int b() {
        int iB;
        synchronized (this.f4122a) {
            iB = this.f4125d.b();
        }
        return iB;
    }

    @Override // i1.g1
    public int c() {
        int iC;
        synchronized (this.f4122a) {
            iC = this.f4125d.c();
        }
        return iC;
    }

    @Override // i1.g1
    public void close() {
        synchronized (this.f4122a) {
            try {
                Surface surface = this.f4126e;
                if (surface != null) {
                    surface.release();
                }
                this.f4125d.close();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // i1.g1
    public int e() {
        int iE;
        synchronized (this.f4122a) {
            iE = this.f4125d.e();
        }
        return iE;
    }

    @Override // i1.g1
    public void f() {
        synchronized (this.f4122a) {
            this.f4125d.f();
        }
    }

    @Override // i1.g1
    public int g() {
        int iG;
        synchronized (this.f4122a) {
            iG = this.f4125d.g();
        }
        return iG;
    }

    @Override // i1.g1
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f4122a) {
            surface = this.f4125d.getSurface();
        }
        return surface;
    }

    @Override // i1.g1
    public void h(final g1.a aVar, Executor executor) {
        synchronized (this.f4122a) {
            this.f4125d.h(new g1.a() { // from class: b1.j1
                @Override // i1.g1.a
                public final void a(i1.g1 g1Var) {
                    androidx.camera.core.r.d(this.f9460a, aVar, g1Var);
                }
            }, executor);
        }
    }

    @Override // i1.g1
    public o i() {
        o oVarN;
        synchronized (this.f4122a) {
            oVarN = n(this.f4125d.i());
        }
        return oVarN;
    }

    public int k() {
        int iG;
        synchronized (this.f4122a) {
            iG = this.f4125d.g() - this.f4123b;
        }
        return iG;
    }

    public void l() {
        synchronized (this.f4122a) {
            try {
                this.f4124c = true;
                this.f4125d.f();
                if (this.f4123b == 0) {
                    close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void m(e.a aVar) {
        synchronized (this.f4122a) {
            this.f4127f = aVar;
        }
    }
}
