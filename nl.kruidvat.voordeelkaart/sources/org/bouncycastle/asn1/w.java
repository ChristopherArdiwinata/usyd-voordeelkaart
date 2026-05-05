package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f58634a;

    w(OutputStream outputStream) {
        this.f58634a = outputStream;
    }

    public static w a(OutputStream outputStream) {
        return new w(outputStream);
    }

    public static w b(OutputStream outputStream, String str) {
        return str.equals("DER") ? new n1(outputStream) : str.equals("DL") ? new b2(outputStream) : new w(outputStream);
    }

    static int f(int i11) {
        if (i11 < 128) {
            return 1;
        }
        int i12 = 2;
        while (true) {
            i11 >>>= 8;
            if (i11 == 0) {
                return i12;
            }
            i12++;
        }
    }

    static int g(boolean z11, int i11) {
        return (z11 ? 1 : 0) + f(i11) + i11;
    }

    static int h(int i11) {
        if (i11 < 31) {
            return 1;
        }
        int i12 = 2;
        while (true) {
            i11 >>>= 7;
            if (i11 == 0) {
                return i12;
            }
            i12++;
        }
    }

    n1 d() {
        return new n1(this.f58634a);
    }

    b2 e() {
        return new b2(this.f58634a);
    }

    final void i(int i11) throws IOException {
        this.f58634a.write(i11);
    }

    final void j(byte[] bArr, int i11, int i12) throws IOException {
        this.f58634a.write(bArr, i11, i12);
    }

    final void k(int i11) throws IOException {
        if (i11 < 128) {
            i(i11);
            return;
        }
        int i12 = 5;
        byte[] bArr = new byte[5];
        while (true) {
            int i13 = i12 - 1;
            bArr[i13] = (byte) i11;
            i11 >>>= 8;
            if (i11 == 0) {
                int i14 = i12 - 2;
                bArr[i14] = (byte) ((5 - i13) | 128);
                j(bArr, i14, 6 - i13);
                return;
            }
            i12 = i13;
        }
    }

    void l(f[] fVarArr) throws IOException {
        for (f fVar : fVarArr) {
            fVar.d().i(this, true);
        }
    }

    final void m(boolean z11, int i11, byte b11) throws IOException {
        s(z11, i11);
        k(1);
        i(b11);
    }

    final void n(boolean z11, int i11, byte b11, byte[] bArr, int i12, int i13) throws IOException {
        s(z11, i11);
        k(i13 + 1);
        i(b11);
        j(bArr, i12, i13);
    }

    final void o(boolean z11, int i11, byte[] bArr) throws IOException {
        s(z11, i11);
        k(bArr.length);
        j(bArr, 0, bArr.length);
    }

    final void p(boolean z11, int i11, byte[] bArr, int i12, int i13) throws IOException {
        s(z11, i11);
        k(i13);
        j(bArr, i12, i13);
    }

    final void q(boolean z11, int i11, byte[] bArr, int i12, int i13, byte b11) throws IOException {
        s(z11, i11);
        k(i13 + 1);
        j(bArr, i12, i13);
        i(b11);
    }

    final void r(boolean z11, int i11, f[] fVarArr) throws IOException {
        s(z11, i11);
        i(128);
        l(fVarArr);
        i(0);
        i(0);
    }

    final void s(boolean z11, int i11) throws IOException {
        if (z11) {
            i(i11);
        }
    }

    final void t(boolean z11, int i11, int i12) throws IOException {
        if (z11) {
            if (i12 < 31) {
                i(i11 | i12);
                return;
            }
            byte[] bArr = new byte[6];
            int i13 = 5;
            bArr[5] = (byte) (i12 & 127);
            while (i12 > 127) {
                i12 >>>= 7;
                i13--;
                bArr[i13] = (byte) ((i12 & 127) | 128);
            }
            int i14 = i13 - 1;
            bArr[i14] = (byte) (31 | i11);
            j(bArr, i14, 6 - i14);
        }
    }

    public final void u(ASN1Primitive aSN1Primitive) throws IOException {
        if (aSN1Primitive == null) {
            throw new IOException("null object detected");
        }
        v(aSN1Primitive, true);
        c();
    }

    void v(ASN1Primitive aSN1Primitive, boolean z11) throws IOException {
        aSN1Primitive.i(this, z11);
    }

    void w(ASN1Primitive[] aSN1PrimitiveArr) throws IOException {
        for (ASN1Primitive aSN1Primitive : aSN1PrimitiveArr) {
            aSN1Primitive.i(this, true);
        }
    }

    void c() throws IOException {
    }
}
