package j30;

import c30.o;
import io.grpc.n;

/* JADX INFO: compiled from: HealthProducerHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n.e f41039a;

    /* JADX INFO: compiled from: HealthProducerHelper.java */
    static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n.i f41040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n.k f41041b;

        /* JADX INFO: renamed from: j30.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HealthProducerHelper.java */
        class C0576a implements n.k {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n.k f41042a;

            C0576a(n.k kVar) {
                this.f41042a = kVar;
            }

            @Override // io.grpc.n.k
            public void a(o oVar) {
                this.f41042a.a(oVar);
                a.this.f41041b.a(oVar);
            }
        }

        a(n.i iVar, n.k kVar) {
            this.f41040a = (n.i) ct.o.o(iVar, "delegate");
            this.f41041b = (n.k) ct.o.o(kVar, "healthListener");
        }

        @Override // j30.d, io.grpc.n.i
        public io.grpc.a c() {
            return super.c().d().d(n.f39663d, Boolean.TRUE).a();
        }

        @Override // j30.d, io.grpc.n.i
        public void h(n.k kVar) {
            this.f41040a.h(new C0576a(kVar));
        }

        @Override // j30.d
        public n.i j() {
            return this.f41040a;
        }
    }

    public f(n.e eVar) {
        this.f41039a = (n.e) ct.o.o(eVar, "helper");
    }

    @Override // j30.c, io.grpc.n.e
    public n.i a(n.b bVar) {
        n.k kVar = (n.k) bVar.c(n.f39662c);
        n.i iVarA = super.a(bVar);
        return (kVar == null || iVarA.c().b(n.f39663d) != null) ? iVarA : new a(iVarA, kVar);
    }

    @Override // j30.c
    protected n.e g() {
        return this.f41039a;
    }
}
