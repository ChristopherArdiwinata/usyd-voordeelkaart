package lo;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;

/* JADX INFO: compiled from: BigSignificand.java */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f48715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f48716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48717c;

    public f(long j11) {
        if (j11 <= 0 || j11 >= 2147483647L) {
            throw new IllegalArgumentException("numBits=" + j11);
        }
        int i11 = (((int) ((j11 + 63) >>> 6)) + 1) << 1;
        this.f48715a = i11;
        this.f48716b = new int[i11];
        this.f48717c = i11;
    }

    private int d(int i11) {
        return this.f48716b[i11];
    }

    private void e(int i11, int i12) {
        this.f48716b[i11] = i12;
    }

    public void a(int i11) {
        if (i11 == 0) {
            return;
        }
        long j11 = ((long) i11) & 4294967295L;
        int i12 = this.f48715a;
        while (true) {
            i12--;
            if (j11 == 0) {
                this.f48717c = Math.min(this.f48717c, i12 + 1);
                return;
            } else {
                long jD = (((long) d(i12)) & 4294967295L) + j11;
                e(i12, (int) jD);
                j11 = jD >>> 32;
            }
        }
    }

    public void b(int i11, int i12) {
        long j11 = ((long) i11) & 4294967295L;
        long j12 = i12;
        int i13 = this.f48715a;
        while (true) {
            i13--;
            if (i13 < this.f48717c) {
                break;
            }
            long jD = ((((long) d(i13)) & 4294967295L) * j11) + j12;
            e(i13, (int) jD);
            j12 = jD >>> 32;
        }
        if (j12 != 0) {
            e(i13, (int) j12);
            this.f48717c = i13;
        }
    }

    public BigInteger c() {
        byte[] bArr = new byte[this.f48716b.length << 2];
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).asIntBuffer();
        int i11 = 0;
        while (true) {
            int[] iArr = this.f48716b;
            if (i11 >= iArr.length) {
                return new BigInteger(bArr);
            }
            intBufferAsIntBuffer.put(i11, iArr[i11]);
            i11++;
        }
    }
}
