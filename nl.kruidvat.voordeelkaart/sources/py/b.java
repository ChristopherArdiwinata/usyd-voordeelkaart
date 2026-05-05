package py;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: ByteMatrix.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[][] f62064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f62065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f62066c;

    public b(int i11, int i12) {
        this.f62064a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i12, i11);
        this.f62065b = i11;
        this.f62066c = i12;
    }

    public void a(byte b11) {
        for (int i11 = 0; i11 < this.f62066c; i11++) {
            for (int i12 = 0; i12 < this.f62065b; i12++) {
                this.f62064a[i11][i12] = b11;
            }
        }
    }

    public byte b(int i11, int i12) {
        return this.f62064a[i12][i11];
    }

    public byte[][] c() {
        return this.f62064a;
    }

    public int d() {
        return this.f62066c;
    }

    public int e() {
        return this.f62065b;
    }

    public void f(int i11, int i12, int i13) {
        this.f62064a[i12][i11] = (byte) i13;
    }

    public void g(int i11, int i12, boolean z11) {
        this.f62064a[i12][i11] = z11 ? (byte) 1 : (byte) 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((this.f62065b * 2 * this.f62066c) + 2);
        for (int i11 = 0; i11 < this.f62066c; i11++) {
            for (int i12 = 0; i12 < this.f62065b; i12++) {
                byte b11 = this.f62064a[i11][i12];
                if (b11 == 0) {
                    sb2.append(" 0");
                } else if (b11 != 1) {
                    sb2.append("  ");
                } else {
                    sb2.append(" 1");
                }
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }
}
