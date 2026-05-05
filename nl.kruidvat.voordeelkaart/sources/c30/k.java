package c30;

import c30.a;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CompositeCallCredentials.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends c30.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c30.a f12190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c30.a f12191b;

    /* JADX INFO: compiled from: CompositeCallCredentials.java */
    private static final class a extends a.AbstractC0189a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a.AbstractC0189a f12192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.grpc.r f12193b;

        public a(a.AbstractC0189a abstractC0189a, io.grpc.r rVar) {
            this.f12192a = abstractC0189a;
            this.f12193b = rVar;
        }

        @Override // c30.a.AbstractC0189a
        public void a(io.grpc.r rVar) {
            ct.o.o(rVar, "headers");
            io.grpc.r rVar2 = new io.grpc.r();
            rVar2.m(this.f12193b);
            rVar2.m(rVar);
            this.f12192a.a(rVar2);
        }

        @Override // c30.a.AbstractC0189a
        public void b(io.grpc.x xVar) {
            this.f12192a.b(xVar);
        }
    }

    /* JADX INFO: compiled from: CompositeCallCredentials.java */
    private final class b extends a.AbstractC0189a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a.b f12194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f12195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a.AbstractC0189a f12196c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p f12197d;

        public b(a.b bVar, Executor executor, a.AbstractC0189a abstractC0189a, p pVar) {
            this.f12194a = bVar;
            this.f12195b = executor;
            this.f12196c = (a.AbstractC0189a) ct.o.o(abstractC0189a, "delegate");
            this.f12197d = (p) ct.o.o(pVar, "context");
        }

        @Override // c30.a.AbstractC0189a
        public void a(io.grpc.r rVar) {
            ct.o.o(rVar, "headers");
            p pVarB = this.f12197d.b();
            try {
                k.this.f12191b.a(this.f12194a, this.f12195b, new a(this.f12196c, rVar));
            } finally {
                this.f12197d.f(pVarB);
            }
        }

        @Override // c30.a.AbstractC0189a
        public void b(io.grpc.x xVar) {
            this.f12196c.b(xVar);
        }
    }

    public k(c30.a aVar, c30.a aVar2) {
        this.f12190a = (c30.a) ct.o.o(aVar, "creds1");
        this.f12191b = (c30.a) ct.o.o(aVar2, "creds2");
    }

    @Override // c30.a
    public void a(a.b bVar, Executor executor, a.AbstractC0189a abstractC0189a) {
        this.f12190a.a(bVar, executor, new b(bVar, executor, abstractC0189a, p.e()));
    }
}
