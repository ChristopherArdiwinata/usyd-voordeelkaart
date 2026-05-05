package op;

import java.io.IOException;

/* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements hv.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hv.a f58351a = new b();

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class a implements gv.c<op.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f58352a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f58353b = gv.b.d("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f58354c = gv.b.d("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f58355d = gv.b.d("hardware");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f58356e = gv.b.d("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f58357f = gv.b.d("product");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final gv.b f58358g = gv.b.d("osBuild");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final gv.b f58359h = gv.b.d("manufacturer");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final gv.b f58360i = gv.b.d("fingerprint");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final gv.b f58361j = gv.b.d("locale");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final gv.b f58362k = gv.b.d("country");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final gv.b f58363l = gv.b.d("mccMnc");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final gv.b f58364m = gv.b.d("applicationBuild");

        private a() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(op.a aVar, gv.d dVar) throws IOException {
            dVar.a(f58353b, aVar.m());
            dVar.a(f58354c, aVar.j());
            dVar.a(f58355d, aVar.f());
            dVar.a(f58356e, aVar.d());
            dVar.a(f58357f, aVar.l());
            dVar.a(f58358g, aVar.k());
            dVar.a(f58359h, aVar.h());
            dVar.a(f58360i, aVar.e());
            dVar.a(f58361j, aVar.g());
            dVar.a(f58362k, aVar.c());
            dVar.a(f58363l, aVar.i());
            dVar.a(f58364m, aVar.b());
        }
    }

    /* JADX INFO: renamed from: op.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class C0904b implements gv.c<n> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0904b f58365a = new C0904b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f58366b = gv.b.d("logRequest");

        private C0904b() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(n nVar, gv.d dVar) throws IOException {
            dVar.a(f58366b, nVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class c implements gv.c<o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f58367a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f58368b = gv.b.d("clientType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f58369c = gv.b.d("androidClientInfo");

        private c() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(o oVar, gv.d dVar) throws IOException {
            dVar.a(f58368b, oVar.c());
            dVar.a(f58369c, oVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class d implements gv.c<p> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f58370a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f58371b = gv.b.d("privacyContext");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f58372c = gv.b.d("productIdOrigin");

        private d() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p pVar, gv.d dVar) throws IOException {
            dVar.a(f58371b, pVar.b());
            dVar.a(f58372c, pVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class e implements gv.c<q> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f58373a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f58374b = gv.b.d("clearBlob");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f58375c = gv.b.d("encryptedBlob");

        private e() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(q qVar, gv.d dVar) throws IOException {
            dVar.a(f58374b, qVar.b());
            dVar.a(f58375c, qVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class f implements gv.c<r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f58376a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f58377b = gv.b.d("originAssociatedProductId");

        private f() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(r rVar, gv.d dVar) throws IOException {
            dVar.a(f58377b, rVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class g implements gv.c<s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f58378a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f58379b = gv.b.d("prequest");

        private g() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(s sVar, gv.d dVar) throws IOException {
            dVar.a(f58379b, sVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class h implements gv.c<t> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final h f58380a = new h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f58381b = gv.b.d("eventTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f58382c = gv.b.d("eventCode");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f58383d = gv.b.d("complianceData");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f58384e = gv.b.d("eventUptimeMs");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f58385f = gv.b.d("sourceExtension");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final gv.b f58386g = gv.b.d("sourceExtensionJsonProto3");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final gv.b f58387h = gv.b.d("timezoneOffsetSeconds");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final gv.b f58388i = gv.b.d("networkConnectionInfo");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final gv.b f58389j = gv.b.d("experimentIds");

        private h() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(t tVar, gv.d dVar) throws IOException {
            dVar.c(f58381b, tVar.d());
            dVar.a(f58382c, tVar.c());
            dVar.a(f58383d, tVar.b());
            dVar.c(f58384e, tVar.e());
            dVar.a(f58385f, tVar.h());
            dVar.a(f58386g, tVar.i());
            dVar.c(f58387h, tVar.j());
            dVar.a(f58388i, tVar.g());
            dVar.a(f58389j, tVar.f());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class i implements gv.c<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final i f58390a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f58391b = gv.b.d("requestTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f58392c = gv.b.d("requestUptimeMs");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f58393d = gv.b.d("clientInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f58394e = gv.b.d("logSource");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f58395f = gv.b.d("logSourceName");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final gv.b f58396g = gv.b.d("logEvent");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final gv.b f58397h = gv.b.d("qosTier");

        private i() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(u uVar, gv.d dVar) throws IOException {
            dVar.c(f58391b, uVar.g());
            dVar.c(f58392c, uVar.h());
            dVar.a(f58393d, uVar.b());
            dVar.a(f58394e, uVar.d());
            dVar.a(f58395f, uVar.e());
            dVar.a(f58396g, uVar.c());
            dVar.a(f58397h, uVar.f());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class j implements gv.c<w> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f58398a = new j();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f58399b = gv.b.d("networkType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f58400c = gv.b.d("mobileSubtype");

        private j() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(w wVar, gv.d dVar) throws IOException {
            dVar.a(f58399b, wVar.c());
            dVar.a(f58400c, wVar.b());
        }
    }

    private b() {
    }

    @Override // hv.a
    public void a(hv.b<?> bVar) {
        C0904b c0904b = C0904b.f58365a;
        bVar.a(n.class, c0904b);
        bVar.a(op.d.class, c0904b);
        i iVar = i.f58390a;
        bVar.a(u.class, iVar);
        bVar.a(k.class, iVar);
        c cVar = c.f58367a;
        bVar.a(o.class, cVar);
        bVar.a(op.e.class, cVar);
        a aVar = a.f58352a;
        bVar.a(op.a.class, aVar);
        bVar.a(op.c.class, aVar);
        h hVar = h.f58380a;
        bVar.a(t.class, hVar);
        bVar.a(op.j.class, hVar);
        d dVar = d.f58370a;
        bVar.a(p.class, dVar);
        bVar.a(op.f.class, dVar);
        g gVar = g.f58378a;
        bVar.a(s.class, gVar);
        bVar.a(op.i.class, gVar);
        f fVar = f.f58376a;
        bVar.a(r.class, fVar);
        bVar.a(op.h.class, fVar);
        j jVar = j.f58398a;
        bVar.a(w.class, jVar);
        bVar.a(m.class, jVar);
        e eVar = e.f58373a;
        bVar.a(q.class, eVar);
        bVar.a(op.g.class, eVar);
    }
}
