package b20;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: RandomAccessMemoryCache.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f9604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9605b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<byte[]> f9606c = new ArrayList<>();

    private void e(long j11) {
        int size = (((int) (j11 >> 9)) - this.f9606c.size()) + 1;
        for (int i11 = 0; i11 < size; i11++) {
            this.f9606c.add(new byte[512]);
        }
        this.f9604a = j11 + 1;
    }

    public int a(InputStream inputStream, int i11) throws IOException {
        if (i11 <= 0) {
            return 0;
        }
        long j11 = this.f9604a;
        e((((long) i11) + j11) - 1);
        int i12 = (int) (j11 >> 9);
        int i13 = (int) (j11 & 511);
        int i14 = 0;
        while (i11 > 0) {
            byte[] bArr = this.f9606c.get(i12);
            int iMin = Math.min(512 - i13, i11);
            i11 -= iMin;
            i14 += iMin;
            while (iMin > 0) {
                int i15 = inputStream.read(bArr, i13, iMin);
                if (i15 < 0) {
                    this.f9604a -= (long) (i11 - i14);
                    return i14;
                }
                iMin -= i15;
                i13 += i15;
            }
            i12++;
            i13 = 0;
        }
        return i14;
    }

    public void b() {
        this.f9606c.clear();
        this.f9604a = 0L;
    }

    public int c(long j11) {
        if (j11 >= this.f9604a) {
            return -1;
        }
        return this.f9606c.get((int) (j11 >> 9))[(int) (j11 & 511)] & 255;
    }

    public int d(byte[] bArr, int i11, int i12, long j11) {
        if (i12 > bArr.length - i11 || i12 < 0 || i11 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i12 == 0) {
            return 0;
        }
        long j12 = this.f9604a;
        if (j11 >= j12) {
            return -1;
        }
        if (((long) i12) + j11 > j12) {
            i12 = (int) (j12 - j11);
        }
        byte[] bArr2 = this.f9606c.get((int) (j11 >> 9));
        int i13 = (int) (j11 & 511);
        int iMin = Math.min(i12, 512 - i13);
        System.arraycopy(bArr2, i13, bArr, i11, iMin);
        return iMin;
    }

    public long f() {
        return this.f9604a;
    }
}
