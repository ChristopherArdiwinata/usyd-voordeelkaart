package com.google.firebase.firestore.remote;

import c30.e;
import c30.h0;
import io.grpc.r;

/* JADX INFO: compiled from: FirestoreChannel.java */
/* JADX INFO: loaded from: classes4.dex */
public class r {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final r.g<String> f19533g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final r.g<String> f19534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final r.g<String> f19535i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile String f19536j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final vv.e f19537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lv.a<lv.j> f19538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final lv.a<String> f19539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f19540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f19541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final uv.k f19542f;

    /* JADX INFO: Add missing generic type declarations: [ReqT, RespT] */
    /* JADX INFO: compiled from: FirestoreChannel.java */
    class b<ReqT, RespT> extends c30.u<ReqT, RespT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c30.e[] f19546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ sr.j f19547b;

        b(c30.e[] eVarArr, sr.j jVar) {
            this.f19546a = eVarArr;
            this.f19547b = jVar;
        }

        @Override // c30.u, c30.i0, c30.e
        public void b() {
            if (this.f19546a[0] == null) {
                this.f19547b.g(r.this.f19537a.j(), new sr.g() { // from class: uv.c
                    @Override // sr.g
                    public final void a(Object obj) {
                        ((c30.e) obj).b();
                    }
                });
            } else {
                super.b();
            }
        }

        @Override // c30.u, c30.i0
        protected c30.e<ReqT, RespT> f() {
            vv.b.c(this.f19546a[0] != null, "ClientCall used before onOpen() callback", new Object[0]);
            return this.f19546a[0];
        }
    }

    static {
        r.d<String> dVar = io.grpc.r.f39747e;
        f19533g = r.g.e("x-goog-api-client", dVar);
        f19534h = r.g.e("google-cloud-resource-prefix", dVar);
        f19535i = r.g.e("x-goog-request-params", dVar);
        f19536j = "gl-java/";
    }

    r(vv.e eVar, lv.a<lv.j> aVar, lv.a<String> aVar2, pv.f fVar, uv.k kVar, s sVar) {
        this.f19537a = eVar;
        this.f19542f = kVar;
        this.f19538b = aVar;
        this.f19539c = aVar2;
        this.f19540d = sVar;
        this.f19541e = String.format("projects/%s/databases/%s", fVar.d(), fVar.c());
    }

    public static /* synthetic */ void a(r rVar, c30.e[] eVarArr, t tVar, sr.j jVar) {
        rVar.getClass();
        c30.e eVar = (c30.e) jVar.l();
        eVarArr[0] = eVar;
        eVar.e(rVar.new a(tVar, eVarArr), rVar.e());
        tVar.b();
        eVarArr[0].c(1);
    }

    private String c() {
        return String.format("%s fire/%s grpc/", f19536j, "26.1.0");
    }

    private io.grpc.r e() {
        io.grpc.r rVar = new io.grpc.r();
        rVar.p(f19533g, c());
        rVar.p(f19534h, this.f19541e);
        rVar.p(f19535i, this.f19541e);
        uv.k kVar = this.f19542f;
        if (kVar != null) {
            kVar.a(rVar);
        }
        return rVar;
    }

    public static void g(String str) {
        f19536j = str;
    }

    public void d() {
        this.f19538b.b();
        this.f19539c.b();
    }

    <ReqT, RespT> c30.e<ReqT, RespT> f(h0<ReqT, RespT> h0Var, final t<RespT> tVar) {
        final c30.e[] eVarArr = {null};
        sr.j<c30.e<ReqT, RespT>> jVarI = this.f19540d.i(h0Var);
        jVarI.c(this.f19537a.j(), new sr.e() { // from class: com.google.firebase.firestore.remote.q
            @Override // sr.e
            public final void a(sr.j jVar) {
                r.a(this.f19530a, eVarArr, tVar, jVar);
            }
        });
        return new b(eVarArr, jVarI);
    }

    /* JADX INFO: Add missing generic type declarations: [RespT] */
    /* JADX INFO: compiled from: FirestoreChannel.java */
    class a<RespT> extends e.a<RespT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t f19543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c30.e[] f19544b;

        a(t tVar, c30.e[] eVarArr) {
            this.f19543a = tVar;
            this.f19544b = eVarArr;
        }

        @Override // c30.e.a
        public void a(io.grpc.x xVar, io.grpc.r rVar) {
            try {
                this.f19543a.a(xVar);
            } catch (Throwable th2) {
                r.this.f19537a.l(th2);
            }
        }

        @Override // c30.e.a
        public void b(io.grpc.r rVar) {
            try {
                this.f19543a.c(rVar);
            } catch (Throwable th2) {
                r.this.f19537a.l(th2);
            }
        }

        @Override // c30.e.a
        public void c(RespT respt) {
            try {
                this.f19543a.onNext(respt);
                this.f19544b[0].c(1);
            } catch (Throwable th2) {
                r.this.f19537a.l(th2);
            }
        }

        @Override // c30.e.a
        public void d() {
        }
    }
}
