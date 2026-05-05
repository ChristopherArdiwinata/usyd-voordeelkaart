package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ia extends ja {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f15431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f15432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f15433g;

    ia(byte[] bArr, int i11, int i12) {
        super(null);
        int length = bArr.length;
        if (((length - i12) | i12) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i12)));
        }
        this.f15431e = bArr;
        this.f15433g = 0;
        this.f15432f = i12;
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void A(int i11) throws IOException {
        int i12 = this.f15433g;
        try {
            byte[] bArr = this.f15431e;
            bArr[i12] = (byte) i11;
            bArr[i12 + 1] = (byte) (i11 >> 8);
            bArr[i12 + 2] = (byte) (i11 >> 16);
            bArr[i12 + 3] = (byte) (i11 >> 24);
            this.f15433g = i12 + 4;
        } catch (IndexOutOfBoundsException e11) {
            throw new zzll(i12, this.f15432f, 4, e11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void B(long j11) throws IOException {
        int i11;
        IndexOutOfBoundsException indexOutOfBoundsException;
        boolean z11 = ja.f15463c;
        int i12 = this.f15433g;
        if (!z11 || this.f15432f - i12 < 10) {
            while ((j11 & (-128)) != 0) {
                try {
                    int i13 = i12 + 1;
                    try {
                        this.f15431e[i12] = (byte) (((int) j11) | 128);
                        j11 >>>= 7;
                        i12 = i13;
                    } catch (IndexOutOfBoundsException e11) {
                        indexOutOfBoundsException = e11;
                        i12 = i13;
                        throw new zzll(i12, this.f15432f, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e12) {
                    indexOutOfBoundsException = e12;
                }
            }
            i11 = i12 + 1;
            try {
                this.f15431e[i12] = (byte) j11;
            } catch (IndexOutOfBoundsException e13) {
                indexOutOfBoundsException = e13;
                i12 = i11;
                throw new zzll(i12, this.f15432f, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j11 & (-128)) != 0) {
                md.u(this.f15431e, i12, (byte) (((int) j11) | 128));
                j11 >>>= 7;
                i12++;
            }
            i11 = i12 + 1;
            md.u(this.f15431e, i12, (byte) j11);
        }
        this.f15433g = i11;
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void C(long j11) throws IOException {
        int i11 = this.f15433g;
        try {
            byte[] bArr = this.f15431e;
            bArr[i11] = (byte) j11;
            bArr[i11 + 1] = (byte) (j11 >> 8);
            bArr[i11 + 2] = (byte) (j11 >> 16);
            bArr[i11 + 3] = (byte) (j11 >> 24);
            bArr[i11 + 4] = (byte) (j11 >> 32);
            bArr[i11 + 5] = (byte) (j11 >> 40);
            bArr[i11 + 6] = (byte) (j11 >> 48);
            bArr[i11 + 7] = (byte) (j11 >> 56);
            this.f15433g = i11 + 8;
        } catch (IndexOutOfBoundsException e11) {
            throw new zzll(i11, this.f15432f, 8, e11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void D(byte[] bArr, int i11, int i12) throws IOException {
        H(bArr, 0, i12);
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void E(String str) throws IOException {
        int i11 = this.f15433g;
        try {
            int iG = ja.G(str.length() * 3);
            int iG2 = ja.G(str.length());
            if (iG2 != iG) {
                z(pd.b(str));
                byte[] bArr = this.f15431e;
                int i12 = this.f15433g;
                this.f15433g = pd.c(str, bArr, i12, this.f15432f - i12);
                return;
            }
            int i13 = i11 + iG2;
            this.f15433g = i13;
            int iC = pd.c(str, this.f15431e, i13, this.f15432f - i13);
            this.f15433g = i11;
            z((iC - i11) - iG2);
            this.f15433g = iC;
        } catch (od e11) {
            this.f15433g = i11;
            f(str, e11);
        } catch (IndexOutOfBoundsException e12) {
            throw new zzll(e12);
        }
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final int F() {
        return this.f15432f - this.f15433g;
    }

    public final void H(byte[] bArr, int i11, int i12) throws IOException {
        try {
            System.arraycopy(bArr, 0, this.f15431e, this.f15433g, i12);
            this.f15433g += i12;
        } catch (IndexOutOfBoundsException e11) {
            throw new zzll(this.f15433g, this.f15432f, i12, e11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void i(int i11, int i12) throws IOException {
        z((i11 << 3) | i12);
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void j(int i11, int i12) throws IOException {
        z(i11 << 3);
        y(i12);
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void k(int i11, int i12) throws IOException {
        z(i11 << 3);
        z(i12);
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void l(int i11, int i12) throws IOException {
        z((i11 << 3) | 5);
        A(i12);
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void m(int i11, long j11) throws IOException {
        z(i11 << 3);
        B(j11);
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void n(int i11, long j11) throws IOException {
        z((i11 << 3) | 1);
        C(j11);
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void o(int i11, boolean z11) throws IOException {
        z(i11 << 3);
        x(z11 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void p(int i11, String str) throws IOException {
        z((i11 << 3) | 2);
        E(str);
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void q(int i11, fa faVar) throws IOException {
        z((i11 << 3) | 2);
        r(faVar);
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void r(fa faVar) throws IOException {
        z(faVar.c());
        faVar.f(this);
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void s(byte[] bArr, int i11, int i12) throws IOException {
        z(i12);
        H(bArr, 0, i12);
    }

    @Override // com.google.android.gms.internal.measurement.ja
    final void t(int i11, jc jcVar, uc ucVar) throws IOException {
        z((i11 << 3) | 2);
        z(((p9) jcVar).g(ucVar));
        ucVar.g(jcVar, this.f15465a);
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void u(int i11, jc jcVar) throws IOException {
        z(11);
        k(2, i11);
        z(26);
        w(jcVar);
        z(12);
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void v(int i11, fa faVar) throws IOException {
        z(11);
        k(2, i11);
        q(3, faVar);
        z(12);
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void w(jc jcVar) throws IOException {
        z(jcVar.a());
        jcVar.c(this);
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void x(byte b11) throws IOException {
        int i11 = this.f15433g;
        try {
            int i12 = i11 + 1;
            try {
                this.f15431e[i11] = b11;
                this.f15433g = i12;
            } catch (IndexOutOfBoundsException e11) {
                e = e11;
                i11 = i12;
                throw new zzll(i11, this.f15432f, 1, e);
            }
        } catch (IndexOutOfBoundsException e12) {
            e = e12;
        }
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void y(int i11) throws IOException {
        if (i11 >= 0) {
            z(i11);
        } else {
            B(i11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final void z(int i11) throws IOException {
        int i12;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i13 = this.f15433g;
        while ((i11 & (-128)) != 0) {
            try {
                i12 = i13 + 1;
                try {
                    this.f15431e[i13] = (byte) (i11 | 128);
                    i11 >>>= 7;
                    i13 = i12;
                } catch (IndexOutOfBoundsException e11) {
                    indexOutOfBoundsException = e11;
                    i13 = i12;
                    throw new zzll(i13, this.f15432f, 1, indexOutOfBoundsException);
                }
            } catch (IndexOutOfBoundsException e12) {
                indexOutOfBoundsException = e12;
                throw new zzll(i13, this.f15432f, 1, indexOutOfBoundsException);
            }
        }
        i12 = i13 + 1;
        this.f15431e[i13] = (byte) i11;
        this.f15433g = i12;
    }
}
