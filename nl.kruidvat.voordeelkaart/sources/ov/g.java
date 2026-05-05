package ov;

import com.google.protobuf.i;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: OrderedCodeWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[][] f59042c = {new byte[]{0, 0}, new byte[]{-128, 0}, new byte[]{-64, 0}, new byte[]{-32, 0}, new byte[]{-16, 0}, new byte[]{-8, 0}, new byte[]{-4, 0}, new byte[]{-2, 0}, new byte[]{-1, 0}, new byte[]{-1, -128}, new byte[]{-1, -64}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f59044b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f59043a = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];

    private void b(int i11) {
        int i12 = i11 + this.f59044b;
        byte[] bArr = this.f59043a;
        if (i12 <= bArr.length) {
            return;
        }
        int length = bArr.length * 2;
        if (length >= i12) {
            i12 = length;
        }
        this.f59043a = Arrays.copyOf(bArr, i12);
    }

    private int c(long j11) {
        if (j11 < 0) {
            j11 = ~j11;
        }
        return f.a(65 - Long.numberOfLeadingZeros(j11), 7, RoundingMode.UP);
    }

    private int d(long j11) {
        return f.a(64 - Long.numberOfLeadingZeros(j11), 8, RoundingMode.UP);
    }

    private void e(byte b11) {
        if (b11 == 0) {
            k((byte) 0);
            k((byte) -1);
        } else if (b11 != -1) {
            k(b11);
        } else {
            k((byte) -1);
            k((byte) 0);
        }
    }

    private void f(byte b11) {
        if (b11 == 0) {
            l((byte) 0);
            l((byte) -1);
        } else if (b11 != -1) {
            l(b11);
        } else {
            l((byte) -1);
            l((byte) 0);
        }
    }

    private void k(byte b11) {
        b(1);
        byte[] bArr = this.f59043a;
        int i11 = this.f59044b;
        this.f59044b = i11 + 1;
        bArr[i11] = b11;
    }

    private void l(byte b11) {
        b(1);
        byte[] bArr = this.f59043a;
        int i11 = this.f59044b;
        this.f59044b = i11 + 1;
        bArr[i11] = (byte) (~b11);
    }

    private void o() {
        k((byte) 0);
        k((byte) 1);
    }

    private void p() {
        l((byte) 0);
        l((byte) 1);
    }

    public byte[] a() {
        return Arrays.copyOf(this.f59043a, this.f59044b);
    }

    public void g(i iVar) {
        for (int i11 = 0; i11 < iVar.size(); i11++) {
            e(iVar.d(i11));
        }
        o();
    }

    public void h(i iVar) {
        for (int i11 = 0; i11 < iVar.size(); i11++) {
            f(iVar.d(i11));
        }
        p();
    }

    public void i(double d11) {
        long jDoubleToLongBits = Double.doubleToLongBits(d11);
        s(jDoubleToLongBits ^ (jDoubleToLongBits < 0 ? -1L : Long.MIN_VALUE));
    }

    public void j(double d11) {
        long jDoubleToLongBits = Double.doubleToLongBits(d11);
        t(jDoubleToLongBits ^ (jDoubleToLongBits < 0 ? -1L : Long.MIN_VALUE));
    }

    public void m() {
        k((byte) -1);
        k((byte) -1);
    }

    public void n() {
        l((byte) -1);
        l((byte) -1);
    }

    public void q(long j11) {
        int i11;
        long j12 = j11 < 0 ? ~j11 : j11;
        if (j12 < 64) {
            b(1);
            byte[] bArr = this.f59043a;
            int i12 = this.f59044b;
            this.f59044b = i12 + 1;
            bArr[i12] = (byte) (j11 ^ ((long) f59042c[1][0]));
            return;
        }
        int iC = c(j12);
        b(iC);
        if (iC < 2) {
            throw new AssertionError(String.format("Invalid length (%d) returned by signedNumLength", Integer.valueOf(iC)));
        }
        byte b11 = j11 < 0 ? (byte) -1 : (byte) 0;
        int i13 = this.f59044b;
        if (iC == 10) {
            i11 = i13 + 2;
            byte[] bArr2 = this.f59043a;
            bArr2[i13] = b11;
            bArr2[i13 + 1] = b11;
        } else if (iC == 9) {
            i11 = i13 + 1;
            this.f59043a[i13] = b11;
        } else {
            i11 = i13;
        }
        for (int i14 = (iC - 1) + i13; i14 >= i11; i14--) {
            this.f59043a[i14] = (byte) (255 & j11);
            j11 >>= 8;
        }
        byte[] bArr3 = this.f59043a;
        int i15 = this.f59044b;
        byte b12 = bArr3[i15];
        byte[] bArr4 = f59042c[iC];
        bArr3[i15] = (byte) (b12 ^ bArr4[0]);
        int i16 = i15 + 1;
        bArr3[i16] = (byte) (bArr4[1] ^ bArr3[i16]);
        this.f59044b = i15 + iC;
    }

    public void r(long j11) {
        q(~j11);
    }

    public void s(long j11) {
        int iD = d(j11);
        b(iD + 1);
        byte[] bArr = this.f59043a;
        int i11 = this.f59044b;
        int i12 = i11 + 1;
        this.f59044b = i12;
        bArr[i11] = (byte) iD;
        int i13 = i12 + iD;
        while (true) {
            i13--;
            int i14 = this.f59044b;
            if (i13 < i14) {
                this.f59044b = i14 + iD;
                return;
            } else {
                this.f59043a[i13] = (byte) (255 & j11);
                j11 >>>= 8;
            }
        }
    }

    public void t(long j11) {
        int iD = d(j11);
        b(iD + 1);
        byte[] bArr = this.f59043a;
        int i11 = this.f59044b;
        int i12 = i11 + 1;
        this.f59044b = i12;
        bArr[i11] = (byte) (~iD);
        int i13 = i12 + iD;
        while (true) {
            i13--;
            int i14 = this.f59044b;
            if (i13 < i14) {
                this.f59044b = i14 + iD;
                return;
            } else {
                this.f59043a[i13] = (byte) (~(255 & j11));
                j11 >>>= 8;
            }
        }
    }

    public void u(CharSequence charSequence) {
        int length = charSequence.length();
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt < 128) {
                e((byte) cCharAt);
            } else if (cCharAt < 2048) {
                e((byte) ((cCharAt >>> 6) | 960));
                e((byte) ((cCharAt & '?') | 128));
            } else if (cCharAt < 55296 || 57343 < cCharAt) {
                e((byte) ((cCharAt >>> '\f') | 480));
                e((byte) (((cCharAt >>> 6) & 63) | 128));
                e((byte) ((cCharAt & '?') | 128));
            } else {
                int iCodePointAt = Character.codePointAt(charSequence, i11);
                i11++;
                e((byte) ((iCodePointAt >>> 18) | 240));
                e((byte) (((iCodePointAt >>> 12) & 63) | 128));
                e((byte) (((iCodePointAt >>> 6) & 63) | 128));
                e((byte) ((iCodePointAt & 63) | 128));
            }
            i11++;
        }
        o();
    }

    public void v(CharSequence charSequence) {
        int length = charSequence.length();
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt < 128) {
                f((byte) cCharAt);
            } else if (cCharAt < 2048) {
                f((byte) ((cCharAt >>> 6) | 960));
                f((byte) ((cCharAt & '?') | 128));
            } else if (cCharAt < 55296 || 57343 < cCharAt) {
                f((byte) ((cCharAt >>> '\f') | 480));
                f((byte) (((cCharAt >>> 6) & 63) | 128));
                f((byte) ((cCharAt & '?') | 128));
            } else {
                int iCodePointAt = Character.codePointAt(charSequence, i11);
                i11++;
                f((byte) ((iCodePointAt >>> 18) | 240));
                f((byte) (((iCodePointAt >>> 12) & 63) | 128));
                f((byte) (((iCodePointAt >>> 6) & 63) | 128));
                f((byte) ((iCodePointAt & 63) | 128));
            }
            i11++;
        }
        p();
    }
}
