package hg0;

/* JADX INFO: loaded from: classes6.dex */
public class f implements cg0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f35218a;

    private f(int i11) {
        this.f35218a = new byte[i11];
    }

    public byte[] a() {
        return this.f35218a;
    }

    public f(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public f(byte[] bArr, int i11, int i12) {
        this(i12);
        System.arraycopy(bArr, i11, this.f35218a, 0, i12);
    }
}
