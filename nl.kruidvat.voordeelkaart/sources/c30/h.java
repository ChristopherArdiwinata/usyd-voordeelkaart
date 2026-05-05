package c30;

import c30.e;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ClientInterceptors.java */
/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e<Object, Object> f12168a = new a();

    /* JADX INFO: compiled from: ClientInterceptors.java */
    private static class b extends c30.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c30.b f12169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f12170b;

        /* synthetic */ b(c30.b bVar, f fVar, g gVar) {
            this(bVar, fVar);
        }

        @Override // c30.b
        public String a() {
            return this.f12169a.a();
        }

        @Override // c30.b
        public <ReqT, RespT> e<ReqT, RespT> h(h0<ReqT, RespT> h0Var, io.grpc.b bVar) {
            return this.f12170b.a(h0Var, bVar, this.f12169a);
        }

        private b(c30.b bVar, f fVar) {
            this.f12169a = bVar;
            this.f12170b = (f) ct.o.o(fVar, "interceptor");
        }
    }

    public static c30.b a(c30.b bVar, List<? extends f> list) {
        ct.o.o(bVar, "channel");
        Iterator<? extends f> it = list.iterator();
        while (it.hasNext()) {
            bVar = new b(bVar, it.next(), null);
        }
        return bVar;
    }

    /* JADX INFO: compiled from: ClientInterceptors.java */
    class a extends e<Object, Object> {
        a() {
        }

        @Override // c30.e
        public void b() {
        }

        @Override // c30.e
        public void c(int i11) {
        }

        @Override // c30.e
        public void d(Object obj) {
        }

        @Override // c30.e
        public void a(String str, Throwable th2) {
        }

        @Override // c30.e
        public void e(e.a<Object> aVar, io.grpc.r rVar) {
        }
    }
}
