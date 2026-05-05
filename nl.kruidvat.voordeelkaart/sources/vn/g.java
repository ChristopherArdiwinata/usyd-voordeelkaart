package vn;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bumptech.glide.k;
import fo.l;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: GifFrameLoader.java */
/* JADX INFO: loaded from: classes3.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final hn.a f81362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f81363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<b> f81364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final k f81365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final mn.d f81366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f81367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f81368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f81369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.bumptech.glide.j<Bitmap> f81370i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f81371j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f81372k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f81373l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f81374m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private jn.k<Bitmap> f81375n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f81376o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f81377p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f81378q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f81379r;

    /* JADX INFO: compiled from: GifFrameLoader.java */
    static class a extends bo.c<Bitmap> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Handler f81380d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f81381e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f81382f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bitmap f81383g;

        a(Handler handler, int i11, long j11) {
            this.f81380d = handler;
            this.f81381e = i11;
            this.f81382f = j11;
        }

        Bitmap a() {
            return this.f81383g;
        }

        @Override // bo.h
        public void f(Drawable drawable) {
            this.f81383g = null;
        }

        @Override // bo.h
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(@NonNull Bitmap bitmap, co.b<? super Bitmap> bVar) {
            this.f81383g = bitmap;
            this.f81380d.sendMessageAtTime(this.f81380d.obtainMessage(1, this), this.f81382f);
        }
    }

    /* JADX INFO: compiled from: GifFrameLoader.java */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: GifFrameLoader.java */
    private class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i11 = message.what;
            if (i11 == 1) {
                g.this.m((a) message.obj);
                return true;
            }
            if (i11 != 2) {
                return false;
            }
            g.this.f81365d.n((a) message.obj);
            return false;
        }
    }

    g(com.bumptech.glide.b bVar, hn.a aVar, int i11, int i12, jn.k<Bitmap> kVar, Bitmap bitmap) {
        this(bVar.f(), com.bumptech.glide.b.t(bVar.h()), aVar, null, i(com.bumptech.glide.b.t(bVar.h()), i11, i12), kVar, bitmap);
    }

    private static jn.e g() {
        return new eo.b(Double.valueOf(Math.random()));
    }

    private static com.bumptech.glide.j<Bitmap> i(k kVar, int i11, int i12) {
        return kVar.h().a(ao.i.w0(ln.a.f48707b).u0(true).l0(true).Y(i11, i12));
    }

    private void l() {
        if (!this.f81367f || this.f81368g) {
            return;
        }
        if (this.f81369h) {
            fo.k.b(this.f81376o == null, "Pending target must be null when starting from the first frame");
            this.f81362a.g();
            this.f81369h = false;
        }
        a aVar = this.f81376o;
        if (aVar != null) {
            this.f81376o = null;
            m(aVar);
            return;
        }
        this.f81368g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f81362a.f());
        this.f81362a.c();
        this.f81373l = new a(this.f81363b, this.f81362a.h(), jUptimeMillis);
        this.f81370i.a(ao.i.x0(g())).L0(this.f81362a).F0(this.f81373l);
    }

    private void n() {
        Bitmap bitmap = this.f81374m;
        if (bitmap != null) {
            this.f81366e.c(bitmap);
            this.f81374m = null;
        }
    }

    private void p() {
        if (this.f81367f) {
            return;
        }
        this.f81367f = true;
        this.f81372k = false;
        l();
    }

    private void q() {
        this.f81367f = false;
    }

    void a() {
        this.f81364c.clear();
        n();
        q();
        a aVar = this.f81371j;
        if (aVar != null) {
            this.f81365d.n(aVar);
            this.f81371j = null;
        }
        a aVar2 = this.f81373l;
        if (aVar2 != null) {
            this.f81365d.n(aVar2);
            this.f81373l = null;
        }
        a aVar3 = this.f81376o;
        if (aVar3 != null) {
            this.f81365d.n(aVar3);
            this.f81376o = null;
        }
        this.f81362a.clear();
        this.f81372k = true;
    }

    ByteBuffer b() {
        return this.f81362a.getData().asReadOnlyBuffer();
    }

    Bitmap c() {
        a aVar = this.f81371j;
        return aVar != null ? aVar.a() : this.f81374m;
    }

    int d() {
        a aVar = this.f81371j;
        if (aVar != null) {
            return aVar.f81381e;
        }
        return -1;
    }

    Bitmap e() {
        return this.f81374m;
    }

    int f() {
        return this.f81362a.d();
    }

    int h() {
        return this.f81379r;
    }

    int j() {
        return this.f81362a.a() + this.f81377p;
    }

    int k() {
        return this.f81378q;
    }

    void m(a aVar) {
        this.f81368g = false;
        if (this.f81372k) {
            this.f81363b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f81367f) {
            if (this.f81369h) {
                this.f81363b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f81376o = aVar;
                return;
            }
        }
        if (aVar.a() != null) {
            n();
            a aVar2 = this.f81371j;
            this.f81371j = aVar;
            for (int size = this.f81364c.size() - 1; size >= 0; size--) {
                this.f81364c.get(size).a();
            }
            if (aVar2 != null) {
                this.f81363b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        l();
    }

    void o(jn.k<Bitmap> kVar, Bitmap bitmap) {
        this.f81375n = (jn.k) fo.k.e(kVar);
        this.f81374m = (Bitmap) fo.k.e(bitmap);
        this.f81370i = this.f81370i.a(new ao.i().s0(kVar));
        this.f81377p = l.i(bitmap);
        this.f81378q = bitmap.getWidth();
        this.f81379r = bitmap.getHeight();
    }

    void r(b bVar) {
        if (this.f81372k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f81364c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f81364c.isEmpty();
        this.f81364c.add(bVar);
        if (zIsEmpty) {
            p();
        }
    }

    void s(b bVar) {
        this.f81364c.remove(bVar);
        if (this.f81364c.isEmpty()) {
            q();
        }
    }

    g(mn.d dVar, k kVar, hn.a aVar, Handler handler, com.bumptech.glide.j<Bitmap> jVar, jn.k<Bitmap> kVar2, Bitmap bitmap) {
        this.f81364c = new ArrayList();
        this.f81365d = kVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f81366e = dVar;
        this.f81363b = handler;
        this.f81370i = jVar;
        this.f81362a = aVar;
        o(kVar2, bitmap);
    }
}
