package c30;

/* JADX INFO: compiled from: PartialForwardingClientCall.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class i0<ReqT, RespT> extends e<ReqT, RespT> {
    i0() {
    }

    @Override // c30.e
    public void a(String str, Throwable th2) {
        f().a(str, th2);
    }

    @Override // c30.e
    public void b() {
        f().b();
    }

    @Override // c30.e
    public void c(int i11) {
        f().c(i11);
    }

    protected abstract e<?, ?> f();

    public String toString() {
        return ct.i.c(this).d("delegate", f()).toString();
    }
}
