package h1;

import android.util.Log;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.e;
import h1.b1;
import h1.l1;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: TakePictureManagerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class f1 implements b1, e.a, l1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final c0 f33461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d0 f33462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private y0 f33463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<y0> f33464e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Deque<l1> f33460a = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f33465f = false;

    /* JADX INFO: compiled from: TakePictureManagerImpl.java */
    class a implements l1.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f33466a;

        a(m mVar) {
            this.f33466a = mVar;
        }

        @Override // l1.c
        public void b(Throwable th2) {
            if (this.f33466a.b()) {
                return;
            }
            int iF = this.f33466a.a().get(0).f();
            if (th2 instanceof ImageCaptureException) {
                f1.this.f33462c.j(b1.a.c(iF, (ImageCaptureException) th2));
            } else {
                f1.this.f33462c.j(b1.a.c(iF, new ImageCaptureException(2, "Failed to submit capture request", th2)));
            }
            f1.this.f33461b.c();
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Void r12) {
            f1.this.f33461b.c();
        }
    }

    public f1(c0 c0Var) {
        j1.v.b();
        this.f33461b = c0Var;
        this.f33464e = new ArrayList();
    }

    public static /* synthetic */ void h(f1 f1Var) {
        f1Var.f33463d = null;
        f1Var.j();
    }

    private com.google.common.util.concurrent.f<Void> k(m mVar) {
        j1.v.b();
        this.f33461b.b();
        com.google.common.util.concurrent.f<Void> fVarA = this.f33461b.a(mVar.a());
        l1.n.j(fVarA, new a(mVar), k1.a.d());
        return fVarA;
    }

    private void l(final y0 y0Var) {
        n7.g.i(!i());
        this.f33463d = y0Var;
        y0Var.n().h(new Runnable() { // from class: h1.d1
            @Override // java.lang.Runnable
            public final void run() {
                f1.h(this.f33453a);
            }
        }, k1.a.a());
        this.f33464e.add(y0Var);
        y0Var.o().h(new Runnable() { // from class: h1.e1
            @Override // java.lang.Runnable
            public final void run() {
                this.f33456a.f33464e.remove(y0Var);
            }
        }, k1.a.a());
    }

    @Override // h1.b1
    public void a(d0 d0Var) {
        j1.v.b();
        this.f33462c = d0Var;
        d0Var.k(this);
    }

    @Override // h1.b1
    public void b() {
        j1.v.b();
        ImageCaptureException imageCaptureException = new ImageCaptureException(3, "Camera is closed.", null);
        Iterator<l1> it = this.f33460a.iterator();
        while (it.hasNext()) {
            it.next().v(imageCaptureException);
        }
        this.f33460a.clear();
        Iterator it2 = new ArrayList(this.f33464e).iterator();
        while (it2.hasNext()) {
            ((y0) it2.next()).k(imageCaptureException);
        }
    }

    @Override // h1.b1
    public void c() {
        j1.v.b();
        this.f33465f = true;
        y0 y0Var = this.f33463d;
        if (y0Var != null) {
            y0Var.l();
        }
    }

    @Override // androidx.camera.core.e.a
    public void d(androidx.camera.core.o oVar) {
        k1.a.d().execute(new Runnable() { // from class: h1.c1
            @Override // java.lang.Runnable
            public final void run() {
                this.f33443a.j();
            }
        });
    }

    @Override // h1.b1
    public void e() {
        j1.v.b();
        this.f33465f = false;
        j();
    }

    @Override // h1.l1.a
    public void f(l1 l1Var) {
        j1.v.b();
        b1.y0.a("TakePictureManagerImpl", "Add a new request for retrying.");
        this.f33460a.addFirst(l1Var);
        j();
    }

    public boolean i() {
        return this.f33463d != null;
    }

    void j() {
        j1.v.b();
        Log.d("TakePictureManagerImpl", "Issue the next TakePictureRequest.");
        if (i()) {
            Log.d("TakePictureManagerImpl", "There is already a request in-flight.");
            return;
        }
        if (this.f33465f) {
            Log.d("TakePictureManagerImpl", "The class is paused.");
            return;
        }
        if (this.f33462c.h() == 0) {
            Log.d("TakePictureManagerImpl", "Too many acquire images. Close image to be able to process next.");
            return;
        }
        l1 l1VarPoll = this.f33460a.poll();
        if (l1VarPoll == null) {
            Log.d("TakePictureManagerImpl", "No new request.");
            return;
        }
        y0 y0Var = new y0(l1VarPoll, this);
        l(y0Var);
        n7.c<m, v0> cVarE = this.f33462c.e(l1VarPoll, y0Var, y0Var.n());
        m mVar = cVarE.f51498a;
        Objects.requireNonNull(mVar);
        v0 v0Var = cVarE.f51499b;
        Objects.requireNonNull(v0Var);
        this.f33462c.m(v0Var);
        y0Var.r(k(mVar));
    }
}
