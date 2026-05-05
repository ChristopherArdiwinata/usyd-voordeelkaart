package pp;

import android.content.Context;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import pp.v;
import wp.x;
import xp.m0;
import xp.n0;
import xp.w0;

/* JADX INFO: compiled from: DaggerTransportRuntimeComponent.java */
/* JADX INFO: loaded from: classes4.dex */
final class e {

    /* JADX INFO: compiled from: DaggerTransportRuntimeComponent.java */
    private static final class b implements v.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f61836a;

        private b() {
        }

        @Override // pp.v.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(Context context) {
            this.f61836a = (Context) rp.d.b(context);
            return this;
        }

        @Override // pp.v.a
        public v build() {
            rp.d.a(this.f61836a, Context.class);
            return new c(this.f61836a);
        }
    }

    /* JADX INFO: compiled from: DaggerTransportRuntimeComponent.java */
    private static final class c extends v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f61837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Provider<Executor> f61838b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Provider<Context> f61839c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Provider f61840d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Provider f61841e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Provider f61842f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Provider<String> f61843g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Provider<m0> f61844h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Provider<wp.f> f61845i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Provider<x> f61846j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Provider<vp.c> f61847k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Provider<wp.r> f61848l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Provider<wp.v> f61849m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Provider<u> f61850n;

        private void g(Context context) {
            this.f61838b = rp.a.a(k.a());
            rp.b bVarA = rp.c.a(context);
            this.f61839c = bVarA;
            qp.j jVarA = qp.j.a(bVarA, zp.c.a(), zp.d.a());
            this.f61840d = jVarA;
            this.f61841e = rp.a.a(qp.l.a(this.f61839c, jVarA));
            this.f61842f = w0.a(this.f61839c, xp.g.a(), xp.i.a());
            this.f61843g = rp.a.a(xp.h.a(this.f61839c));
            this.f61844h = rp.a.a(n0.a(zp.c.a(), zp.d.a(), xp.j.a(), this.f61842f, this.f61843g));
            vp.g gVarB = vp.g.b(zp.c.a());
            this.f61845i = gVarB;
            vp.i iVarA = vp.i.a(this.f61839c, this.f61844h, gVarB, zp.d.a());
            this.f61846j = iVarA;
            Provider<Executor> provider = this.f61838b;
            Provider provider2 = this.f61841e;
            Provider<m0> provider3 = this.f61844h;
            this.f61847k = vp.d.a(provider, provider2, iVarA, provider3, provider3);
            Provider<Context> provider4 = this.f61839c;
            Provider provider5 = this.f61841e;
            Provider<m0> provider6 = this.f61844h;
            this.f61848l = wp.s.a(provider4, provider5, provider6, this.f61846j, this.f61838b, provider6, zp.c.a(), zp.d.a(), this.f61844h);
            Provider<Executor> provider7 = this.f61838b;
            Provider<m0> provider8 = this.f61844h;
            this.f61849m = wp.w.a(provider7, provider8, this.f61846j, provider8);
            this.f61850n = rp.a.a(w.a(zp.c.a(), zp.d.a(), this.f61847k, this.f61848l, this.f61849m));
        }

        @Override // pp.v
        xp.d e() {
            return this.f61844h.get();
        }

        @Override // pp.v
        u f() {
            return this.f61850n.get();
        }

        private c(Context context) {
            this.f61837a = this;
            g(context);
        }
    }

    public static v.a a() {
        return new b();
    }
}
