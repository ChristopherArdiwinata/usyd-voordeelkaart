package uu;

import java.io.IOException;

/* JADX INFO: compiled from: AutoRolloutAssignmentEncoder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements hv.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hv.a f76491a = new a();

    /* JADX INFO: renamed from: uu.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoRolloutAssignmentEncoder.java */
    private static final class C1155a implements gv.c<j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C1155a f76492a = new C1155a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f76493b = gv.b.d("rolloutId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f76494c = gv.b.d("parameterKey");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f76495d = gv.b.d("parameterValue");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f76496e = gv.b.d("variantId");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f76497f = gv.b.d("templateVersion");

        private C1155a() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(j jVar, gv.d dVar) throws IOException {
            dVar.a(f76493b, jVar.e());
            dVar.a(f76494c, jVar.c());
            dVar.a(f76495d, jVar.d());
            dVar.a(f76496e, jVar.g());
            dVar.c(f76497f, jVar.f());
        }
    }

    private a() {
    }

    @Override // hv.a
    public void a(hv.b<?> bVar) {
        C1155a c1155a = C1155a.f76492a;
        bVar.a(j.class, c1155a);
        bVar.a(b.class, c1155a);
    }
}
