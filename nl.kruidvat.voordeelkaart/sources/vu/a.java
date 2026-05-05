package vu;

import java.io.IOException;
import vu.f0;

/* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements hv.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hv.a f81545a = new a();

    /* JADX INFO: renamed from: vu.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class C1205a implements gv.c<f0.a.AbstractC1207a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C1205a f81546a = new C1205a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81547b = gv.b.d("arch");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81548c = gv.b.d("libraryName");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81549d = gv.b.d("buildId");

        private C1205a() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.a.AbstractC1207a abstractC1207a, gv.d dVar) throws IOException {
            dVar.a(f81547b, abstractC1207a.b());
            dVar.a(f81548c, abstractC1207a.d());
            dVar.a(f81549d, abstractC1207a.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class b implements gv.c<f0.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f81550a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81551b = gv.b.d("pid");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81552c = gv.b.d("processName");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81553d = gv.b.d("reasonCode");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f81554e = gv.b.d("importance");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f81555f = gv.b.d("pss");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final gv.b f81556g = gv.b.d("rss");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final gv.b f81557h = gv.b.d("timestamp");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final gv.b f81558i = gv.b.d("traceFile");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final gv.b f81559j = gv.b.d("buildIdMappingForArch");

        private b() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.a aVar, gv.d dVar) throws IOException {
            dVar.d(f81551b, aVar.d());
            dVar.a(f81552c, aVar.e());
            dVar.d(f81553d, aVar.g());
            dVar.d(f81554e, aVar.c());
            dVar.c(f81555f, aVar.f());
            dVar.c(f81556g, aVar.h());
            dVar.c(f81557h, aVar.i());
            dVar.a(f81558i, aVar.j());
            dVar.a(f81559j, aVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class c implements gv.c<f0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f81560a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81561b = gv.b.d("key");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81562c = gv.b.d("value");

        private c() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.c cVar, gv.d dVar) throws IOException {
            dVar.a(f81561b, cVar.b());
            dVar.a(f81562c, cVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class d implements gv.c<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f81563a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81564b = gv.b.d("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81565c = gv.b.d("gmpAppId");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81566d = gv.b.d("platform");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f81567e = gv.b.d("installationUuid");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f81568f = gv.b.d("firebaseInstallationId");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final gv.b f81569g = gv.b.d("firebaseAuthenticationToken");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final gv.b f81570h = gv.b.d("appQualitySessionId");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final gv.b f81571i = gv.b.d("buildVersion");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final gv.b f81572j = gv.b.d("displayVersion");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final gv.b f81573k = gv.b.d("session");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final gv.b f81574l = gv.b.d("ndkPayload");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final gv.b f81575m = gv.b.d("appExitInfo");

        private d() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0 f0Var, gv.d dVar) throws IOException {
            dVar.a(f81564b, f0Var.m());
            dVar.a(f81565c, f0Var.i());
            dVar.d(f81566d, f0Var.l());
            dVar.a(f81567e, f0Var.j());
            dVar.a(f81568f, f0Var.h());
            dVar.a(f81569g, f0Var.g());
            dVar.a(f81570h, f0Var.d());
            dVar.a(f81571i, f0Var.e());
            dVar.a(f81572j, f0Var.f());
            dVar.a(f81573k, f0Var.n());
            dVar.a(f81574l, f0Var.k());
            dVar.a(f81575m, f0Var.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class e implements gv.c<f0.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f81576a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81577b = gv.b.d("files");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81578c = gv.b.d("orgId");

        private e() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.d dVar, gv.d dVar2) throws IOException {
            dVar2.a(f81577b, dVar.b());
            dVar2.a(f81578c, dVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class f implements gv.c<f0.d.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f81579a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81580b = gv.b.d("filename");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81581c = gv.b.d("contents");

        private f() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.d.b bVar, gv.d dVar) throws IOException {
            dVar.a(f81580b, bVar.c());
            dVar.a(f81581c, bVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class g implements gv.c<f0.e.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f81582a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81583b = gv.b.d("identifier");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81584c = gv.b.d("version");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81585d = gv.b.d("displayVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f81586e = gv.b.d("organization");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f81587f = gv.b.d("installationUuid");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final gv.b f81588g = gv.b.d("developmentPlatform");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final gv.b f81589h = gv.b.d("developmentPlatformVersion");

        private g() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.a aVar, gv.d dVar) throws IOException {
            dVar.a(f81583b, aVar.e());
            dVar.a(f81584c, aVar.h());
            dVar.a(f81585d, aVar.d());
            dVar.a(f81586e, aVar.g());
            dVar.a(f81587f, aVar.f());
            dVar.a(f81588g, aVar.b());
            dVar.a(f81589h, aVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class h implements gv.c<f0.e.a.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final h f81590a = new h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81591b = gv.b.d("clsId");

        private h() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.a.b bVar, gv.d dVar) throws IOException {
            dVar.a(f81591b, bVar.a());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class i implements gv.c<f0.e.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final i f81592a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81593b = gv.b.d("arch");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81594c = gv.b.d("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81595d = gv.b.d("cores");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f81596e = gv.b.d("ram");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f81597f = gv.b.d("diskSpace");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final gv.b f81598g = gv.b.d("simulator");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final gv.b f81599h = gv.b.d("state");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final gv.b f81600i = gv.b.d("manufacturer");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final gv.b f81601j = gv.b.d("modelClass");

        private i() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.c cVar, gv.d dVar) throws IOException {
            dVar.d(f81593b, cVar.b());
            dVar.a(f81594c, cVar.f());
            dVar.d(f81595d, cVar.c());
            dVar.c(f81596e, cVar.h());
            dVar.c(f81597f, cVar.d());
            dVar.e(f81598g, cVar.j());
            dVar.d(f81599h, cVar.i());
            dVar.a(f81600i, cVar.e());
            dVar.a(f81601j, cVar.g());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class j implements gv.c<f0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f81602a = new j();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81603b = gv.b.d("generator");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81604c = gv.b.d("identifier");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81605d = gv.b.d("appQualitySessionId");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f81606e = gv.b.d("startedAt");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f81607f = gv.b.d("endedAt");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final gv.b f81608g = gv.b.d("crashed");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final gv.b f81609h = gv.b.d("app");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final gv.b f81610i = gv.b.d("user");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final gv.b f81611j = gv.b.d("os");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final gv.b f81612k = gv.b.d("device");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final gv.b f81613l = gv.b.d("events");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final gv.b f81614m = gv.b.d("generatorType");

        private j() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e eVar, gv.d dVar) throws IOException {
            dVar.a(f81603b, eVar.g());
            dVar.a(f81604c, eVar.j());
            dVar.a(f81605d, eVar.c());
            dVar.c(f81606e, eVar.l());
            dVar.a(f81607f, eVar.e());
            dVar.e(f81608g, eVar.n());
            dVar.a(f81609h, eVar.b());
            dVar.a(f81610i, eVar.m());
            dVar.a(f81611j, eVar.k());
            dVar.a(f81612k, eVar.d());
            dVar.a(f81613l, eVar.f());
            dVar.d(f81614m, eVar.h());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class k implements gv.c<f0.e.d.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final k f81615a = new k();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81616b = gv.b.d("execution");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81617c = gv.b.d("customAttributes");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81618d = gv.b.d("internalKeys");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f81619e = gv.b.d("background");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f81620f = gv.b.d("currentProcessDetails");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final gv.b f81621g = gv.b.d("appProcessDetails");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final gv.b f81622h = gv.b.d("uiOrientation");

        private k() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.d.a aVar, gv.d dVar) throws IOException {
            dVar.a(f81616b, aVar.f());
            dVar.a(f81617c, aVar.e());
            dVar.a(f81618d, aVar.g());
            dVar.a(f81619e, aVar.c());
            dVar.a(f81620f, aVar.d());
            dVar.a(f81621g, aVar.b());
            dVar.d(f81622h, aVar.h());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class l implements gv.c<f0.e.d.a.b.AbstractC1211a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final l f81623a = new l();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81624b = gv.b.d("baseAddress");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81625c = gv.b.d("size");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81626d = gv.b.d("name");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f81627e = gv.b.d("uuid");

        private l() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.d.a.b.AbstractC1211a abstractC1211a, gv.d dVar) throws IOException {
            dVar.c(f81624b, abstractC1211a.b());
            dVar.c(f81625c, abstractC1211a.d());
            dVar.a(f81626d, abstractC1211a.c());
            dVar.a(f81627e, abstractC1211a.f());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class m implements gv.c<f0.e.d.a.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final m f81628a = new m();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81629b = gv.b.d("threads");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81630c = gv.b.d("exception");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81631d = gv.b.d("appExitInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f81632e = gv.b.d("signal");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f81633f = gv.b.d("binaries");

        private m() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.d.a.b bVar, gv.d dVar) throws IOException {
            dVar.a(f81629b, bVar.f());
            dVar.a(f81630c, bVar.d());
            dVar.a(f81631d, bVar.b());
            dVar.a(f81632e, bVar.e());
            dVar.a(f81633f, bVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class n implements gv.c<f0.e.d.a.b.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final n f81634a = new n();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81635b = gv.b.d("type");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81636c = gv.b.d("reason");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81637d = gv.b.d("frames");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f81638e = gv.b.d("causedBy");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f81639f = gv.b.d("overflowCount");

        private n() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.d.a.b.c cVar, gv.d dVar) throws IOException {
            dVar.a(f81635b, cVar.f());
            dVar.a(f81636c, cVar.e());
            dVar.a(f81637d, cVar.c());
            dVar.a(f81638e, cVar.b());
            dVar.d(f81639f, cVar.d());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class o implements gv.c<f0.e.d.a.b.AbstractC1215d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final o f81640a = new o();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81641b = gv.b.d("name");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81642c = gv.b.d("code");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81643d = gv.b.d("address");

        private o() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.d.a.b.AbstractC1215d abstractC1215d, gv.d dVar) throws IOException {
            dVar.a(f81641b, abstractC1215d.d());
            dVar.a(f81642c, abstractC1215d.c());
            dVar.c(f81643d, abstractC1215d.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class p implements gv.c<f0.e.d.a.b.AbstractC1217e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final p f81644a = new p();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81645b = gv.b.d("name");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81646c = gv.b.d("importance");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81647d = gv.b.d("frames");

        private p() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.d.a.b.AbstractC1217e abstractC1217e, gv.d dVar) throws IOException {
            dVar.a(f81645b, abstractC1217e.d());
            dVar.d(f81646c, abstractC1217e.c());
            dVar.a(f81647d, abstractC1217e.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class q implements gv.c<f0.e.d.a.b.AbstractC1217e.AbstractC1219b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final q f81648a = new q();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81649b = gv.b.d("pc");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81650c = gv.b.d("symbol");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81651d = gv.b.d("file");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f81652e = gv.b.d("offset");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f81653f = gv.b.d("importance");

        private q() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.d.a.b.AbstractC1217e.AbstractC1219b abstractC1219b, gv.d dVar) throws IOException {
            dVar.c(f81649b, abstractC1219b.e());
            dVar.a(f81650c, abstractC1219b.f());
            dVar.a(f81651d, abstractC1219b.b());
            dVar.c(f81652e, abstractC1219b.d());
            dVar.d(f81653f, abstractC1219b.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class r implements gv.c<f0.e.d.a.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r f81654a = new r();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81655b = gv.b.d("processName");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81656c = gv.b.d("pid");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81657d = gv.b.d("importance");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f81658e = gv.b.d("defaultProcess");

        private r() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.d.a.c cVar, gv.d dVar) throws IOException {
            dVar.a(f81655b, cVar.d());
            dVar.d(f81656c, cVar.c());
            dVar.d(f81657d, cVar.b());
            dVar.e(f81658e, cVar.e());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class s implements gv.c<f0.e.d.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final s f81659a = new s();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81660b = gv.b.d("batteryLevel");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81661c = gv.b.d("batteryVelocity");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81662d = gv.b.d("proximityOn");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f81663e = gv.b.d("orientation");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f81664f = gv.b.d("ramUsed");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final gv.b f81665g = gv.b.d("diskUsed");

        private s() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.d.c cVar, gv.d dVar) throws IOException {
            dVar.a(f81660b, cVar.b());
            dVar.d(f81661c, cVar.c());
            dVar.e(f81662d, cVar.g());
            dVar.d(f81663e, cVar.e());
            dVar.c(f81664f, cVar.f());
            dVar.c(f81665g, cVar.d());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class t implements gv.c<f0.e.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final t f81666a = new t();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81667b = gv.b.d("timestamp");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81668c = gv.b.d("type");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81669d = gv.b.d("app");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f81670e = gv.b.d("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f81671f = gv.b.d("log");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final gv.b f81672g = gv.b.d("rollouts");

        private t() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.d dVar, gv.d dVar2) throws IOException {
            dVar2.c(f81667b, dVar.f());
            dVar2.a(f81668c, dVar.g());
            dVar2.a(f81669d, dVar.b());
            dVar2.a(f81670e, dVar.c());
            dVar2.a(f81671f, dVar.d());
            dVar2.a(f81672g, dVar.e());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class u implements gv.c<f0.e.d.AbstractC1222d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final u f81673a = new u();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81674b = gv.b.d("content");

        private u() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.d.AbstractC1222d abstractC1222d, gv.d dVar) throws IOException {
            dVar.a(f81674b, abstractC1222d.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class v implements gv.c<f0.e.d.AbstractC1223e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final v f81675a = new v();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81676b = gv.b.d("rolloutVariant");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81677c = gv.b.d("parameterKey");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81678d = gv.b.d("parameterValue");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f81679e = gv.b.d("templateVersion");

        private v() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.d.AbstractC1223e abstractC1223e, gv.d dVar) throws IOException {
            dVar.a(f81676b, abstractC1223e.d());
            dVar.a(f81677c, abstractC1223e.b());
            dVar.a(f81678d, abstractC1223e.c());
            dVar.c(f81679e, abstractC1223e.e());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class w implements gv.c<f0.e.d.AbstractC1223e.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final w f81680a = new w();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81681b = gv.b.d("rolloutId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81682c = gv.b.d("variantId");

        private w() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.d.AbstractC1223e.b bVar, gv.d dVar) throws IOException {
            dVar.a(f81681b, bVar.b());
            dVar.a(f81682c, bVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class x implements gv.c<f0.e.d.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final x f81683a = new x();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81684b = gv.b.d("assignments");

        private x() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.d.f fVar, gv.d dVar) throws IOException {
            dVar.a(f81684b, fVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class y implements gv.c<f0.e.AbstractC1224e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final y f81685a = new y();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81686b = gv.b.d("platform");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f81687c = gv.b.d("version");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f81688d = gv.b.d("buildVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f81689e = gv.b.d("jailbroken");

        private y() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.AbstractC1224e abstractC1224e, gv.d dVar) throws IOException {
            dVar.d(f81686b, abstractC1224e.c());
            dVar.a(f81687c, abstractC1224e.d());
            dVar.a(f81688d, abstractC1224e.b());
            dVar.e(f81689e, abstractC1224e.e());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class z implements gv.c<f0.e.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final z f81690a = new z();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f81691b = gv.b.d("identifier");

        private z() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.e.f fVar, gv.d dVar) throws IOException {
            dVar.a(f81691b, fVar.b());
        }
    }

    private a() {
    }

    @Override // hv.a
    public void a(hv.b<?> bVar) {
        d dVar = d.f81563a;
        bVar.a(f0.class, dVar);
        bVar.a(vu.b.class, dVar);
        j jVar = j.f81602a;
        bVar.a(f0.e.class, jVar);
        bVar.a(vu.h.class, jVar);
        g gVar = g.f81582a;
        bVar.a(f0.e.a.class, gVar);
        bVar.a(vu.i.class, gVar);
        h hVar = h.f81590a;
        bVar.a(f0.e.a.b.class, hVar);
        bVar.a(vu.j.class, hVar);
        z zVar = z.f81690a;
        bVar.a(f0.e.f.class, zVar);
        bVar.a(a0.class, zVar);
        y yVar = y.f81685a;
        bVar.a(f0.e.AbstractC1224e.class, yVar);
        bVar.a(vu.z.class, yVar);
        i iVar = i.f81592a;
        bVar.a(f0.e.c.class, iVar);
        bVar.a(vu.k.class, iVar);
        t tVar = t.f81666a;
        bVar.a(f0.e.d.class, tVar);
        bVar.a(vu.l.class, tVar);
        k kVar = k.f81615a;
        bVar.a(f0.e.d.a.class, kVar);
        bVar.a(vu.m.class, kVar);
        m mVar = m.f81628a;
        bVar.a(f0.e.d.a.b.class, mVar);
        bVar.a(vu.n.class, mVar);
        p pVar = p.f81644a;
        bVar.a(f0.e.d.a.b.AbstractC1217e.class, pVar);
        bVar.a(vu.r.class, pVar);
        q qVar = q.f81648a;
        bVar.a(f0.e.d.a.b.AbstractC1217e.AbstractC1219b.class, qVar);
        bVar.a(vu.s.class, qVar);
        n nVar = n.f81634a;
        bVar.a(f0.e.d.a.b.c.class, nVar);
        bVar.a(vu.p.class, nVar);
        b bVar2 = b.f81550a;
        bVar.a(f0.a.class, bVar2);
        bVar.a(vu.c.class, bVar2);
        C1205a c1205a = C1205a.f81546a;
        bVar.a(f0.a.AbstractC1207a.class, c1205a);
        bVar.a(vu.d.class, c1205a);
        o oVar = o.f81640a;
        bVar.a(f0.e.d.a.b.AbstractC1215d.class, oVar);
        bVar.a(vu.q.class, oVar);
        l lVar = l.f81623a;
        bVar.a(f0.e.d.a.b.AbstractC1211a.class, lVar);
        bVar.a(vu.o.class, lVar);
        c cVar = c.f81560a;
        bVar.a(f0.c.class, cVar);
        bVar.a(vu.e.class, cVar);
        r rVar = r.f81654a;
        bVar.a(f0.e.d.a.c.class, rVar);
        bVar.a(vu.t.class, rVar);
        s sVar = s.f81659a;
        bVar.a(f0.e.d.c.class, sVar);
        bVar.a(vu.u.class, sVar);
        u uVar = u.f81673a;
        bVar.a(f0.e.d.AbstractC1222d.class, uVar);
        bVar.a(vu.v.class, uVar);
        x xVar = x.f81683a;
        bVar.a(f0.e.d.f.class, xVar);
        bVar.a(vu.y.class, xVar);
        v vVar = v.f81675a;
        bVar.a(f0.e.d.AbstractC1223e.class, vVar);
        bVar.a(vu.w.class, vVar);
        w wVar = w.f81680a;
        bVar.a(f0.e.d.AbstractC1223e.b.class, wVar);
        bVar.a(vu.x.class, wVar);
        e eVar = e.f81576a;
        bVar.a(f0.d.class, eVar);
        bVar.a(vu.f.class, eVar);
        f fVar = f.f81579a;
        bVar.a(f0.d.b.class, fVar);
        bVar.a(vu.g.class, fVar);
    }
}
