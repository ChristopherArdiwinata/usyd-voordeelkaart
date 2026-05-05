package ro;

import io.k;
import io.r;
import java.io.Serializable;

/* JADX INFO: compiled from: BeanProperty.java */
/* JADX INFO: loaded from: classes4.dex */
public interface d extends ip.t {

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final k.d f66105y0 = new k.d();

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final r.b f66106z0 = r.b.c();

    /* JADX INFO: compiled from: BeanProperty.java */
    public static class a implements d {
        @Override // ro.d
        public yo.k a() {
            return null;
        }

        @Override // ro.d
        public r.b b(to.q<?> qVar, Class<?> cls) {
            return null;
        }

        @Override // ro.d
        public k.d c(to.q<?> qVar, Class<?> cls) {
            return k.d.b();
        }

        @Override // ro.d
        public w getFullName() {
            return w.f66184e;
        }

        @Override // ro.d, ip.t
        public String getName() {
            return "";
        }

        @Override // ro.d
        public k getType() {
            return hp.p.P();
        }

        @Override // ro.d
        public v i() {
            return v.f66173j;
        }
    }

    /* JADX INFO: compiled from: BeanProperty.java */
    public static class b implements d, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final w f66107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final k f66108b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final w f66109c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final v f66110d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final yo.k f66111e;

        public b(w wVar, k kVar, w wVar2, yo.k kVar2, v vVar) {
            this.f66107a = wVar;
            this.f66108b = kVar;
            this.f66109c = wVar2;
            this.f66110d = vVar;
            this.f66111e = kVar2;
        }

        @Override // ro.d
        public yo.k a() {
            return this.f66111e;
        }

        @Override // ro.d
        public r.b b(to.q<?> qVar, Class<?> cls) {
            yo.k kVar;
            r.b bVarO;
            r.b bVarL = qVar.l(cls, this.f66108b.q());
            ro.b bVarG = qVar.g();
            return (bVarG == null || (kVar = this.f66111e) == null || (bVarO = bVarG.O(kVar)) == null) ? bVarL : bVarL.m(bVarO);
        }

        @Override // ro.d
        public k.d c(to.q<?> qVar, Class<?> cls) {
            yo.k kVar;
            k.d dVarR;
            k.d dVarO = qVar.o(cls);
            ro.b bVarG = qVar.g();
            return (bVarG == null || (kVar = this.f66111e) == null || (dVarR = bVarG.r(kVar)) == null) ? dVarO : dVarO.r(dVarR);
        }

        public w d() {
            return this.f66109c;
        }

        @Override // ro.d
        public w getFullName() {
            return this.f66107a;
        }

        @Override // ro.d, ip.t
        public String getName() {
            return this.f66107a.c();
        }

        @Override // ro.d
        public k getType() {
            return this.f66108b;
        }

        @Override // ro.d
        public v i() {
            return this.f66110d;
        }
    }

    yo.k a();

    r.b b(to.q<?> qVar, Class<?> cls);

    k.d c(to.q<?> qVar, Class<?> cls);

    w getFullName();

    @Override // ip.t
    String getName();

    k getType();

    v i();
}
