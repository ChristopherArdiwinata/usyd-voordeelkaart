package vw;

import java.io.IOException;

/* JADX INFO: compiled from: AutoRolloutAssignmentEncoder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements hv.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hv.a f82039a = new a();

    /* JADX INFO: renamed from: vw.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoRolloutAssignmentEncoder.java */
    private static final class C1226a implements gv.c<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C1226a f82040a = new C1226a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f82041b = gv.b.d("rolloutId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f82042c = gv.b.d("variantId");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f82043d = gv.b.d("parameterKey");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f82044e = gv.b.d("parameterValue");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f82045f = gv.b.d("templateVersion");

        private C1226a() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d dVar, gv.d dVar2) throws IOException {
            dVar2.a(f82041b, dVar.d());
            dVar2.a(f82042c, dVar.f());
            dVar2.a(f82043d, dVar.b());
            dVar2.a(f82044e, dVar.c());
            dVar2.c(f82045f, dVar.e());
        }
    }

    private a() {
    }

    @Override // hv.a
    public void a(hv.b<?> bVar) {
        C1226a c1226a = C1226a.f82040a;
        bVar.a(d.class, c1226a);
        bVar.a(b.class, c1226a);
    }
}
