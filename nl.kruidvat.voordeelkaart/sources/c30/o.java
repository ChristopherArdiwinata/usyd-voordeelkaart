package c30;

/* JADX INFO: compiled from: ConnectivityStateInfo.java */
/* JADX INFO: loaded from: classes5.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f12216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.grpc.x f12217b;

    private o(n nVar, io.grpc.x xVar) {
        this.f12216a = (n) ct.o.o(nVar, "state is null");
        this.f12217b = (io.grpc.x) ct.o.o(xVar, "status is null");
    }

    public static o a(n nVar) {
        ct.o.e(nVar != n.TRANSIENT_FAILURE, "state is TRANSIENT_ERROR. Use forError() instead");
        return new o(nVar, io.grpc.x.f39796e);
    }

    public static o b(io.grpc.x xVar) {
        ct.o.e(!xVar.o(), "The error status must not be OK");
        return new o(n.TRANSIENT_FAILURE, xVar);
    }

    public n c() {
        return this.f12216a;
    }

    public io.grpc.x d() {
        return this.f12217b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f12216a.equals(oVar.f12216a) && this.f12217b.equals(oVar.f12217b);
    }

    public int hashCode() {
        return this.f12216a.hashCode() ^ this.f12217b.hashCode();
    }

    public String toString() {
        if (this.f12217b.o()) {
            return this.f12216a.toString();
        }
        return this.f12216a + "(" + this.f12217b + ")";
    }
}
