package iw;

import com.google.firebase.f;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import jw.d;
import jw.g;
import jw.h;
import np.j;
import zv.e;

/* JADX INFO: compiled from: DaggerFirebasePerformanceComponent.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: compiled from: DaggerFirebasePerformanceComponent.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private jw.a f40078a;

        public iw.b a() {
            b30.b.a(this.f40078a, jw.a.class);
            return new c(this.f40078a);
        }

        public b b(jw.a aVar) {
            this.f40078a = (jw.a) b30.b.b(aVar);
            return this;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: DaggerFirebasePerformanceComponent.java */
    private static final class c implements iw.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f40079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b30.c<f> f40080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b30.c<yv.b<com.google.firebase.remoteconfig.c>> f40081c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b30.c<e> f40082d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private b30.c<yv.b<j>> f40083e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private b30.c<RemoteConfigManager> f40084f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private b30.c<com.google.firebase.perf.config.a> f40085g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private b30.c<SessionManager> f40086h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private b30.c<hw.e> f40087i;

        private void b(jw.a aVar) {
            this.f40080b = jw.c.a(aVar);
            this.f40081c = jw.e.a(aVar);
            this.f40082d = d.a(aVar);
            this.f40083e = h.a(aVar);
            this.f40084f = jw.f.a(aVar);
            this.f40085g = jw.b.a(aVar);
            g gVarA = g.a(aVar);
            this.f40086h = gVarA;
            this.f40087i = b30.a.a(hw.g.a(this.f40080b, this.f40081c, this.f40082d, this.f40083e, this.f40084f, this.f40085g, gVarA));
        }

        @Override // iw.b
        public hw.e a() {
            return this.f40087i.get();
        }

        private c(jw.a aVar) {
            this.f40079a = this;
            b(aVar);
        }
    }

    public static b a() {
        return new b();
    }
}
