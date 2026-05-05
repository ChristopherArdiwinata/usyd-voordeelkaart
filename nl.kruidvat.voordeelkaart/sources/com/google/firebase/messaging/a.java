package com.google.firebase.messaging;

import java.io.IOException;

/* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements hv.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hv.a f19670a = new a();

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class C0267a implements gv.c<fw.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0267a f19671a = new C0267a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f19672b = gv.b.a("projectNumber").b(jv.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f19673c = gv.b.a("messageId").b(jv.a.b().c(2).a()).a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f19674d = gv.b.a("instanceId").b(jv.a.b().c(3).a()).a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f19675e = gv.b.a("messageType").b(jv.a.b().c(4).a()).a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f19676f = gv.b.a("sdkPlatform").b(jv.a.b().c(5).a()).a();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final gv.b f19677g = gv.b.a("packageName").b(jv.a.b().c(6).a()).a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final gv.b f19678h = gv.b.a("collapseKey").b(jv.a.b().c(7).a()).a();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final gv.b f19679i = gv.b.a("priority").b(jv.a.b().c(8).a()).a();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final gv.b f19680j = gv.b.a("ttl").b(jv.a.b().c(9).a()).a();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final gv.b f19681k = gv.b.a("topic").b(jv.a.b().c(10).a()).a();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final gv.b f19682l = gv.b.a("bulkId").b(jv.a.b().c(11).a()).a();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final gv.b f19683m = gv.b.a("event").b(jv.a.b().c(12).a()).a();

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final gv.b f19684n = gv.b.a("analyticsLabel").b(jv.a.b().c(13).a()).a();

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final gv.b f19685o = gv.b.a("campaignId").b(jv.a.b().c(14).a()).a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final gv.b f19686p = gv.b.a("composerLabel").b(jv.a.b().c(15).a()).a();

        private C0267a() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(fw.a aVar, gv.d dVar) throws IOException {
            dVar.c(f19672b, aVar.l());
            dVar.a(f19673c, aVar.h());
            dVar.a(f19674d, aVar.g());
            dVar.a(f19675e, aVar.i());
            dVar.a(f19676f, aVar.m());
            dVar.a(f19677g, aVar.j());
            dVar.a(f19678h, aVar.d());
            dVar.d(f19679i, aVar.k());
            dVar.d(f19680j, aVar.o());
            dVar.a(f19681k, aVar.n());
            dVar.c(f19682l, aVar.b());
            dVar.a(f19683m, aVar.f());
            dVar.a(f19684n, aVar.a());
            dVar.c(f19685o, aVar.c());
            dVar.a(f19686p, aVar.e());
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class b implements gv.c<fw.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f19687a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f19688b = gv.b.a("messagingClientEvent").b(jv.a.b().c(1).a()).a();

        private b() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(fw.b bVar, gv.d dVar) throws IOException {
            dVar.a(f19688b, bVar.a());
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class c implements gv.c<k0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f19689a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f19690b = gv.b.d("messagingClientEventExtension");

        private c() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(k0 k0Var, gv.d dVar) throws IOException {
            dVar.a(f19690b, k0Var.b());
        }
    }

    private a() {
    }

    @Override // hv.a
    public void a(hv.b<?> bVar) {
        bVar.a(k0.class, c.f19689a);
        bVar.a(fw.b.class, b.f19687a);
        bVar.a(fw.a.class, C0267a.f19671a);
    }
}
