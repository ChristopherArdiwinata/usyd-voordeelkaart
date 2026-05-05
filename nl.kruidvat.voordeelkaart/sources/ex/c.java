package ex;

import android.content.Context;
import android.os.AsyncTask;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.CameraPosition;
import ex.b;
import hx.b;
import ir.c;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: ClusterManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class c<T extends ex.b> implements c.InterfaceC0567c, c.p, c.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final hx.b f26730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.a f26731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b.a f26732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private fx.f<T> f26733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private gx.a<T> f26734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ir.c f26735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CameraPosition f26736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c<T>.b f26737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ReadWriteLock f26738i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private f<T> f26739j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private g<T> f26740k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private InterfaceC0384c<T> f26741l;

    /* JADX INFO: compiled from: ClusterManager.java */
    private class b extends AsyncTask<Float, Void, Set<? extends ex.a<T>>> {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Set<? extends ex.a<T>> doInBackground(Float... fArr) {
            fx.b<T> bVarG = c.this.g();
            bVarG.lock();
            try {
                return bVarG.f(fArr[0].floatValue());
            } finally {
                bVarG.unlock();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Set<? extends ex.a<T>> set) {
            c.this.f26734e.h(set);
        }
    }

    /* JADX INFO: renamed from: ex.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClusterManager.java */
    public interface InterfaceC0384c<T extends ex.b> {
        boolean a(ex.a<T> aVar);
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface d<T extends ex.b> {
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface e<T extends ex.b> {
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface f<T extends ex.b> {
        boolean a(T t11);
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface g<T extends ex.b> {
        void a(T t11);
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface h<T extends ex.b> {
    }

    public c(Context context, ir.c cVar) {
        this(context, cVar, new hx.b(cVar));
    }

    @Override // ir.c.InterfaceC0567c
    public void a() {
        gx.a<T> aVar = this.f26734e;
        if (aVar instanceof c.InterfaceC0567c) {
            ((c.InterfaceC0567c) aVar).a();
        }
        this.f26733d.a(this.f26735f.e());
        if (this.f26733d.e()) {
            f();
            return;
        }
        CameraPosition cameraPosition = this.f26736g;
        if (cameraPosition == null || cameraPosition.f15840b != this.f26735f.e().f15840b) {
            this.f26736g = this.f26735f.e();
            f();
        }
    }

    public boolean c(Collection<T> collection) {
        fx.b<T> bVarG = g();
        bVarG.lock();
        try {
            return bVarG.c(collection);
        } finally {
            bVarG.unlock();
        }
    }

    public void d() {
        fx.b<T> bVarG = g();
        bVarG.lock();
        try {
            bVarG.d();
        } finally {
            bVarG.unlock();
        }
    }

    @Override // ir.c.j
    public void e(@NonNull kr.h hVar) {
        k().e(hVar);
    }

    public void f() {
        this.f26738i.writeLock().lock();
        try {
            this.f26737h.cancel(true);
            c<T>.b bVar = new b();
            this.f26737h = bVar;
            bVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Float.valueOf(this.f26735f.e().f15840b));
        } finally {
            this.f26738i.writeLock().unlock();
        }
    }

    public fx.b<T> g() {
        return this.f26733d;
    }

    @Override // ir.c.p
    public boolean h(@NonNull kr.h hVar) {
        return k().h(hVar);
    }

    public b.a i() {
        return this.f26732c;
    }

    public b.a j() {
        return this.f26731b;
    }

    public hx.b k() {
        return this.f26730a;
    }

    public gx.a<T> l() {
        return this.f26734e;
    }

    public void m(fx.f<T> fVar) {
        fVar.lock();
        try {
            fx.b<T> bVarG = g();
            this.f26733d = fVar;
            if (bVarG != null) {
                bVarG.lock();
                try {
                    fVar.c(bVarG.b());
                    bVarG.unlock();
                } catch (Throwable th2) {
                    bVarG.unlock();
                    throw th2;
                }
            }
            fVar.unlock();
            if (this.f26733d.e()) {
                this.f26733d.a(this.f26735f.e());
            }
            f();
        } catch (Throwable th3) {
            fVar.unlock();
            throw th3;
        }
    }

    public void n(InterfaceC0384c<T> interfaceC0384c) {
        this.f26741l = interfaceC0384c;
        this.f26734e.c(interfaceC0384c);
    }

    public void o(f<T> fVar) {
        this.f26739j = fVar;
        this.f26734e.f(fVar);
    }

    public void p(g<T> gVar) {
        this.f26740k = gVar;
        this.f26734e.g(gVar);
    }

    public void q(gx.a<T> aVar) {
        this.f26734e.c(null);
        this.f26734e.f(null);
        this.f26732c.b();
        this.f26731b.b();
        this.f26734e.d();
        this.f26734e = aVar;
        aVar.a();
        this.f26734e.c(this.f26741l);
        this.f26734e.b(null);
        this.f26734e.i(null);
        this.f26734e.f(this.f26739j);
        this.f26734e.g(this.f26740k);
        this.f26734e.e(null);
        f();
    }

    public c(Context context, ir.c cVar, hx.b bVar) {
        this.f26738i = new ReentrantReadWriteLock();
        this.f26735f = cVar;
        this.f26730a = bVar;
        this.f26732c = bVar.l();
        this.f26731b = bVar.l();
        this.f26734e = new gx.f(context, cVar, this);
        this.f26733d = new fx.g(new fx.e(new fx.c()));
        this.f26737h = new b();
        this.f26734e.a();
    }
}
