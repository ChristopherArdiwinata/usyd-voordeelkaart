package org.bouncycastle.util.encoders;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final byte[] f58723a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final byte[] f58724b = new byte[128];

    public b() {
        d();
    }

    byte[] a(String str, int i11, int i12) throws IOException {
        if (str == null) {
            throw new NullPointerException("'str' cannot be null");
        }
        if (i11 < 0 || i12 < 0 || i11 > str.length() - i12) {
            throw new IndexOutOfBoundsException("invalid offset and/or length specified");
        }
        if ((i12 & 1) != 0) {
            throw new IOException("a hexadecimal encoding must have an even number of characters");
        }
        int i13 = i12 >>> 1;
        byte[] bArr = new byte[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = i11 + 1;
            byte b11 = this.f58724b[str.charAt(i11)];
            i11 += 2;
            int i16 = (b11 << 4) | this.f58724b[str.charAt(i15)];
            if (i16 < 0) {
                throw new IOException("invalid characters encountered in Hex string");
            }
            bArr[i14] = (byte) i16;
        }
        return bArr;
    }

    public int b(byte[] bArr, int i11, int i12, OutputStream outputStream) throws IOException {
        if (i12 < 0) {
            return 0;
        }
        byte[] bArr2 = new byte[72];
        int i13 = i11;
        int i14 = i12;
        while (i14 > 0) {
            int iMin = Math.min(36, i14);
            byte[] bArr3 = bArr;
            outputStream.write(bArr2, 0, c(bArr3, i13, iMin, bArr2, 0));
            i13 += iMin;
            i14 -= iMin;
            bArr = bArr3;
        }
        return i12 * 2;
    }

    public int c(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws IOException {
        int i14 = i12 + i11;
        int i15 = i13;
        while (i11 < i14) {
            int i16 = i11 + 1;
            byte b11 = bArr[i11];
            int i17 = i15 + 1;
            byte[] bArr3 = this.f58723a;
            bArr2[i15] = bArr3[(b11 & 255) >>> 4];
            i15 += 2;
            bArr2[i17] = bArr3[b11 & 15];
            i11 = i16;
        }
        return i15 - i13;
    }

    protected void d() {
        int i11 = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr = this.f58724b;
            if (i12 >= bArr.length) {
                break;
            }
            bArr[i12] = -1;
            i12++;
        }
        while (true) {
            byte[] bArr2 = this.f58723a;
            if (i11 >= bArr2.length) {
                byte[] bArr3 = this.f58724b;
                bArr3[65] = bArr3[97];
                bArr3[66] = bArr3[98];
                bArr3[67] = bArr3[99];
                bArr3[68] = bArr3[100];
                bArr3[69] = bArr3[101];
                bArr3[70] = bArr3[102];
                return;
            }
            this.f58724b[bArr2[i11]] = (byte) i11;
            i11++;
        }
    }
}
