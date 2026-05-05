package j1;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: ExifAttribute.java */
/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Charset f40885e = StandardCharsets.US_ASCII;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String[] f40886f = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int[] f40887g = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final byte[] f40888h = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f40889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f40891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f40892d;

    g(int i11, int i12, byte[] bArr) {
        this(i11, i12, -1L, bArr);
    }

    public static g a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new g(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
        }
        byte[] bytes = str.getBytes(f40885e);
        return new g(1, bytes.length, bytes);
    }

    public static g b(double[] dArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f40887g[12] * dArr.length]);
        byteBufferWrap.order(byteOrder);
        for (double d11 : dArr) {
            byteBufferWrap.putDouble(d11);
        }
        return new g(12, dArr.length, byteBufferWrap.array());
    }

    public static g c(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f40887g[9] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i11 : iArr) {
            byteBufferWrap.putInt(i11);
        }
        return new g(9, iArr.length, byteBufferWrap.array());
    }

    public static g d(k[] kVarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f40887g[10] * kVarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (k kVar : kVarArr) {
            byteBufferWrap.putInt((int) kVar.b());
            byteBufferWrap.putInt((int) kVar.a());
        }
        return new g(10, kVarArr.length, byteBufferWrap.array());
    }

    public static g e(String str) {
        byte[] bytes = (str + (char) 0).getBytes(f40885e);
        return new g(2, bytes.length, bytes);
    }

    public static g f(long j11, ByteOrder byteOrder) {
        return g(new long[]{j11}, byteOrder);
    }

    public static g g(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f40887g[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j11 : jArr) {
            byteBufferWrap.putInt((int) j11);
        }
        return new g(4, jArr.length, byteBufferWrap.array());
    }

    public static g h(k[] kVarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f40887g[5] * kVarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (k kVar : kVarArr) {
            byteBufferWrap.putInt((int) kVar.b());
            byteBufferWrap.putInt((int) kVar.a());
        }
        return new g(5, kVarArr.length, byteBufferWrap.array());
    }

    public static g i(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f40887g[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i11 : iArr) {
            byteBufferWrap.putShort((short) i11);
        }
        return new g(3, iArr.length, byteBufferWrap.array());
    }

    public int j() {
        return f40887g[this.f40889a] * this.f40890b;
    }

    public String toString() {
        return "(" + f40886f[this.f40889a] + ", data length:" + this.f40892d.length + ")";
    }

    g(int i11, int i12, long j11, byte[] bArr) {
        this.f40889a = i11;
        this.f40890b = i12;
        this.f40891c = j11;
        this.f40892d = bArr;
    }
}
