package e30;

import io.grpc.internal.v2;

/* JADX INFO: compiled from: OkHttpWritableBuffer.java */
/* JADX INFO: loaded from: classes5.dex */
class p implements v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final jf0.e f24861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24863c;

    p(jf0.e eVar, int i11) {
        this.f24861a = eVar;
        this.f24862b = i11;
    }

    @Override // io.grpc.internal.v2
    public int b() {
        return this.f24862b;
    }

    @Override // io.grpc.internal.v2
    public void c(byte b11) {
        this.f24861a.writeByte(b11);
        this.f24862b--;
        this.f24863c++;
    }

    jf0.e d() {
        return this.f24861a;
    }

    @Override // io.grpc.internal.v2
    public int n() {
        return this.f24863c;
    }

    @Override // io.grpc.internal.v2
    public void write(byte[] bArr, int i11, int i12) {
        this.f24861a.write(bArr, i11, i12);
        this.f24862b -= i12;
        this.f24863c += i12;
    }

    @Override // io.grpc.internal.v2
    public void a() {
    }
}
