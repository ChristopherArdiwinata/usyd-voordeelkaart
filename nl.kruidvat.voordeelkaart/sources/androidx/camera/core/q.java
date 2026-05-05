package androidx.camera.core;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.camera.core.e;
import b1.r0;
import b1.y0;
import i1.g1;
import i1.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MetadataImageReader.java */
/* JADX INFO: loaded from: classes.dex */
public class q implements g1, e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i1.l f4109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g1.a f4111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g1 f4113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    g1.a f4114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Executor f4115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final LongSparseArray<r0> f4116i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LongSparseArray<o> f4117j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f4118k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<o> f4119l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<o> f4120m;

    /* JADX INFO: compiled from: MetadataImageReader.java */
    class a extends i1.l {
        a() {
        }

        @Override // i1.l
        public void b(int i11, v vVar) {
            super.b(i11, vVar);
            q.this.s(vVar);
        }
    }

    public q(int i11, int i12, int i13, int i14) {
        this(l(i11, i12, i13, i14));
    }

    public static /* synthetic */ void j(q qVar, g1.a aVar) {
        qVar.getClass();
        aVar.a(qVar);
    }

    public static /* synthetic */ void k(q qVar, g1 g1Var) {
        synchronized (qVar.f4108a) {
            qVar.f4110c++;
        }
        qVar.p(g1Var);
    }

    private static g1 l(int i11, int i12, int i13, int i14) {
        return new d(ImageReader.newInstance(i11, i12, i13, i14));
    }

    private void m(o oVar) {
        synchronized (this.f4108a) {
            try {
                int iIndexOf = this.f4119l.indexOf(oVar);
                if (iIndexOf >= 0) {
                    this.f4119l.remove(iIndexOf);
                    int i11 = this.f4118k;
                    if (iIndexOf <= i11) {
                        this.f4118k = i11 - 1;
                    }
                }
                this.f4120m.remove(oVar);
                if (this.f4110c > 0) {
                    p(this.f4113f);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void n(s sVar) {
        final g1.a aVar;
        Executor executor;
        synchronized (this.f4108a) {
            try {
                if (this.f4119l.size() < g()) {
                    sVar.e(this);
                    this.f4119l.add(sVar);
                    aVar = this.f4114g;
                    executor = this.f4115h;
                } else {
                    y0.a("TAG", "Maximum image number reached.");
                    sVar.close();
                    aVar = null;
                    executor = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            if (executor != null) {
                executor.execute(new Runnable() { // from class: b1.a1
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.camera.core.q.j(this.f9326a, aVar);
                    }
                });
            } else {
                aVar.a(this);
            }
        }
    }

    private void q() {
        synchronized (this.f4108a) {
            try {
                for (int size = this.f4116i.size() - 1; size >= 0; size--) {
                    r0 r0VarValueAt = this.f4116i.valueAt(size);
                    long jD = r0VarValueAt.d();
                    o oVar = this.f4117j.get(jD);
                    if (oVar != null) {
                        this.f4117j.remove(jD);
                        this.f4116i.removeAt(size);
                        n(new s(oVar, r0VarValueAt));
                    }
                }
                r();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void r() {
        synchronized (this.f4108a) {
            try {
                if (this.f4117j.size() != 0 && this.f4116i.size() != 0) {
                    long jKeyAt = this.f4117j.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.f4116i.keyAt(0);
                    n7.g.a(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.f4117j.size() - 1; size >= 0; size--) {
                            if (this.f4117j.keyAt(size) < jKeyAt2) {
                                this.f4117j.valueAt(size).close();
                                this.f4117j.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f4116i.size() - 1; size2 >= 0; size2--) {
                            if (this.f4116i.keyAt(size2) < jKeyAt) {
                                this.f4116i.removeAt(size2);
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // i1.g1
    public o a() {
        synchronized (this.f4108a) {
            try {
                if (this.f4119l.isEmpty()) {
                    return null;
                }
                if (this.f4118k >= this.f4119l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < this.f4119l.size() - 1; i11++) {
                    if (!this.f4120m.contains(this.f4119l.get(i11))) {
                        arrayList.add(this.f4119l.get(i11));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((o) it.next()).close();
                }
                int size = this.f4119l.size();
                List<o> list = this.f4119l;
                this.f4118k = size;
                o oVar = list.get(size - 1);
                this.f4120m.add(oVar);
                return oVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // i1.g1
    public int b() {
        int iB;
        synchronized (this.f4108a) {
            iB = this.f4113f.b();
        }
        return iB;
    }

    @Override // i1.g1
    public int c() {
        int iC;
        synchronized (this.f4108a) {
            iC = this.f4113f.c();
        }
        return iC;
    }

    @Override // i1.g1
    public void close() {
        synchronized (this.f4108a) {
            try {
                if (this.f4112e) {
                    return;
                }
                Iterator it = new ArrayList(this.f4119l).iterator();
                while (it.hasNext()) {
                    ((o) it.next()).close();
                }
                this.f4119l.clear();
                this.f4113f.close();
                this.f4112e = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.e.a
    public void d(o oVar) {
        synchronized (this.f4108a) {
            m(oVar);
        }
    }

    @Override // i1.g1
    public int e() {
        int iE;
        synchronized (this.f4108a) {
            iE = this.f4113f.e();
        }
        return iE;
    }

    @Override // i1.g1
    public void f() {
        synchronized (this.f4108a) {
            this.f4113f.f();
            this.f4114g = null;
            this.f4115h = null;
            this.f4110c = 0;
        }
    }

    @Override // i1.g1
    public int g() {
        int iG;
        synchronized (this.f4108a) {
            iG = this.f4113f.g();
        }
        return iG;
    }

    @Override // i1.g1
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f4108a) {
            surface = this.f4113f.getSurface();
        }
        return surface;
    }

    @Override // i1.g1
    public void h(g1.a aVar, Executor executor) {
        synchronized (this.f4108a) {
            this.f4114g = (g1.a) n7.g.g(aVar);
            this.f4115h = (Executor) n7.g.g(executor);
            this.f4113f.h(this.f4111d, executor);
        }
    }

    @Override // i1.g1
    public o i() {
        synchronized (this.f4108a) {
            try {
                if (this.f4119l.isEmpty()) {
                    return null;
                }
                if (this.f4118k >= this.f4119l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                List<o> list = this.f4119l;
                int i11 = this.f4118k;
                this.f4118k = i11 + 1;
                o oVar = list.get(i11);
                this.f4120m.add(oVar);
                return oVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public i1.l o() {
        return this.f4109b;
    }

    void p(g1 g1Var) {
        o oVarI;
        synchronized (this.f4108a) {
            try {
                if (this.f4112e) {
                    return;
                }
                int size = this.f4117j.size() + this.f4119l.size();
                if (size >= g1Var.g()) {
                    y0.a("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        oVarI = g1Var.i();
                        if (oVarI != null) {
                            this.f4110c--;
                            size++;
                            this.f4117j.put(oVarI.v1().d(), oVarI);
                            q();
                        }
                    } catch (IllegalStateException e11) {
                        y0.b("MetadataImageReader", "Failed to acquire next image.", e11);
                        oVarI = null;
                    }
                    if (oVarI == null || this.f4110c <= 0) {
                        break;
                    }
                } while (size < g1Var.g());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    void s(v vVar) {
        synchronized (this.f4108a) {
            try {
                if (this.f4112e) {
                    return;
                }
                this.f4116i.put(vVar.d(), new m1.b(vVar));
                q();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    q(g1 g1Var) {
        this.f4108a = new Object();
        this.f4109b = new a();
        this.f4110c = 0;
        this.f4111d = new g1.a() { // from class: b1.z0
            @Override // i1.g1.a
            public final void a(i1.g1 g1Var2) {
                androidx.camera.core.q.k(this.f9549a, g1Var2);
            }
        };
        this.f4112e = false;
        this.f4116i = new LongSparseArray<>();
        this.f4117j = new LongSparseArray<>();
        this.f4120m = new ArrayList();
        this.f4113f = g1Var;
        this.f4118k = 0;
        this.f4119l = new ArrayList(g());
    }
}
