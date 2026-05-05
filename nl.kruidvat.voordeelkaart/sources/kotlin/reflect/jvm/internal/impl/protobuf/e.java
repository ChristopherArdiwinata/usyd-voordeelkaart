package kotlin.reflect.jvm.internal.impl.protobuf;

import com.adjust.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.protobuf.o;

/* JADX INFO: compiled from: CodedInputStream.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f45163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f45164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f45166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f45167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InputStream f45168f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f45169g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f45170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f45171i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f45172j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f45173k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f45174l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f45175m;

    private e(InputStream inputStream) {
        this.f45170h = false;
        this.f45172j = Integer.MAX_VALUE;
        this.f45174l = 64;
        this.f45175m = 67108864;
        this.f45163a = new byte[4096];
        this.f45165c = 0;
        this.f45167e = 0;
        this.f45171i = 0;
        this.f45168f = inputStream;
        this.f45164b = false;
    }

    public static int B(int i11, InputStream inputStream) throws IOException {
        if ((i11 & 128) == 0) {
            return i11;
        }
        int i12 = i11 & 127;
        int i13 = 7;
        while (i13 < 32) {
            int i14 = inputStream.read();
            if (i14 == -1) {
                throw InvalidProtocolBufferException.k();
            }
            i12 |= (i14 & 127) << i13;
            if ((i14 & 128) == 0) {
                return i12;
            }
            i13 += 7;
        }
        while (i13 < 64) {
            int i15 = inputStream.read();
            if (i15 == -1) {
                throw InvalidProtocolBufferException.k();
            }
            if ((i15 & 128) == 0) {
                return i12;
            }
            i13 += 7;
        }
        throw InvalidProtocolBufferException.f();
    }

    private void N() {
        int i11 = this.f45165c + this.f45166d;
        this.f45165c = i11;
        int i12 = this.f45171i + i11;
        int i13 = this.f45172j;
        if (i12 <= i13) {
            this.f45166d = 0;
            return;
        }
        int i14 = i12 - i13;
        this.f45166d = i14;
        this.f45165c = i11 - i14;
    }

    private void O(int i11) throws IOException {
        if (!T(i11)) {
            throw InvalidProtocolBufferException.k();
        }
    }

    private void S(int i11) throws IOException {
        if (i11 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        int i12 = this.f45171i;
        int i13 = this.f45167e;
        int i14 = i12 + i13 + i11;
        int i15 = this.f45172j;
        if (i14 > i15) {
            R((i15 - i12) - i13);
            throw InvalidProtocolBufferException.k();
        }
        int i16 = this.f45165c;
        int i17 = i16 - i13;
        this.f45167e = i16;
        O(1);
        while (true) {
            int i18 = i11 - i17;
            int i19 = this.f45165c;
            if (i18 <= i19) {
                this.f45167e = i18;
                return;
            } else {
                i17 += i19;
                this.f45167e = i19;
                O(1);
            }
        }
    }

    private boolean T(int i11) throws IOException {
        int i12 = this.f45167e;
        int i13 = i12 + i11;
        int i14 = this.f45165c;
        if (i13 <= i14) {
            StringBuilder sb2 = new StringBuilder(77);
            sb2.append("refillBuffer() called when ");
            sb2.append(i11);
            sb2.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb2.toString());
        }
        if (this.f45171i + i12 + i11 <= this.f45172j && this.f45168f != null) {
            if (i12 > 0) {
                if (i14 > i12) {
                    byte[] bArr = this.f45163a;
                    System.arraycopy(bArr, i12, bArr, 0, i14 - i12);
                }
                this.f45171i += i12;
                this.f45165c -= i12;
                this.f45167e = 0;
            }
            InputStream inputStream = this.f45168f;
            byte[] bArr2 = this.f45163a;
            int i15 = this.f45165c;
            int i16 = inputStream.read(bArr2, i15, bArr2.length - i15);
            if (i16 == 0 || i16 < -1 || i16 > this.f45163a.length) {
                StringBuilder sb3 = new StringBuilder(102);
                sb3.append("InputStream#read(byte[]) returned invalid result: ");
                sb3.append(i16);
                sb3.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb3.toString());
            }
            if (i16 > 0) {
                this.f45165c += i16;
                if ((this.f45171i + i11) - this.f45175m > 0) {
                    throw InvalidProtocolBufferException.j();
                }
                N();
                if (this.f45165c >= i11) {
                    return true;
                }
                return T(i11);
            }
        }
        return false;
    }

    public static int b(int i11) {
        return (-(i11 & 1)) ^ (i11 >>> 1);
    }

    public static long c(long j11) {
        return (-(j11 & 1)) ^ (j11 >>> 1);
    }

    private void d(int i11) throws IOException {
        if (this.f45165c - this.f45167e < i11) {
            O(i11);
        }
    }

    public static e g(InputStream inputStream) {
        return new e(inputStream);
    }

    static e h(n nVar) {
        e eVar = new e(nVar);
        try {
            eVar.j(nVar.size());
            return eVar;
        } catch (InvalidProtocolBufferException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    private byte[] x(int i11) throws IOException {
        if (i11 <= 0) {
            if (i11 == 0) {
                return i.f45206a;
            }
            throw InvalidProtocolBufferException.g();
        }
        int i12 = this.f45171i;
        int i13 = this.f45167e;
        int i14 = i12 + i13 + i11;
        int i15 = this.f45172j;
        if (i14 > i15) {
            R((i15 - i12) - i13);
            throw InvalidProtocolBufferException.k();
        }
        if (i11 < 4096) {
            byte[] bArr = new byte[i11];
            int i16 = this.f45165c - i13;
            System.arraycopy(this.f45163a, i13, bArr, 0, i16);
            this.f45167e = this.f45165c;
            int i17 = i11 - i16;
            d(i17);
            System.arraycopy(this.f45163a, 0, bArr, i16, i17);
            this.f45167e = i17;
            return bArr;
        }
        int i18 = this.f45165c;
        this.f45171i = i12 + i18;
        this.f45167e = 0;
        this.f45165c = 0;
        int length = i18 - i13;
        int i19 = i11 - length;
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i19 > 0) {
            int iMin = Math.min(i19, 4096);
            byte[] bArr2 = new byte[iMin];
            int i21 = 0;
            while (i21 < iMin) {
                InputStream inputStream = this.f45168f;
                int i22 = inputStream == null ? -1 : inputStream.read(bArr2, i21, iMin - i21);
                if (i22 == -1) {
                    throw InvalidProtocolBufferException.k();
                }
                this.f45171i += i22;
                i21 += i22;
            }
            i19 -= iMin;
            arrayList.add(bArr2);
        }
        byte[] bArr3 = new byte[i11];
        System.arraycopy(this.f45163a, i13, bArr3, 0, length);
        for (byte[] bArr4 : arrayList) {
            System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
            length += bArr4.length;
        }
        return bArr3;
    }

    public int A() throws IOException {
        int i11;
        int i12 = this.f45167e;
        int i13 = this.f45165c;
        if (i13 != i12) {
            byte[] bArr = this.f45163a;
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            if (b11 >= 0) {
                this.f45167e = i14;
                return b11;
            }
            if (i13 - i14 >= 9) {
                int i15 = i12 + 2;
                int i16 = (bArr[i14] << 7) ^ b11;
                long j11 = i16;
                if (j11 < 0) {
                    i11 = (int) ((-128) ^ j11);
                } else {
                    int i17 = i12 + 3;
                    int i18 = (bArr[i15] << 14) ^ i16;
                    long j12 = i18;
                    if (j12 >= 0) {
                        i11 = (int) (16256 ^ j12);
                    } else {
                        int i19 = i12 + 4;
                        int i21 = i18 ^ (bArr[i17] << 21);
                        long j13 = i21;
                        if (j13 < 0) {
                            i11 = (int) ((-2080896) ^ j13);
                        } else {
                            i17 = i12 + 5;
                            byte b12 = bArr[i19];
                            int i22 = (int) (((long) (i21 ^ (b12 << 28))) ^ 266354560);
                            if (b12 < 0) {
                                i19 = i12 + 6;
                                if (bArr[i17] < 0) {
                                    i17 = i12 + 7;
                                    if (bArr[i19] < 0) {
                                        i19 = i12 + 8;
                                        if (bArr[i17] < 0) {
                                            i17 = i12 + 9;
                                            if (bArr[i19] < 0) {
                                                int i23 = i12 + 10;
                                                if (bArr[i17] >= 0) {
                                                    i15 = i23;
                                                    i11 = i22;
                                                }
                                            }
                                        }
                                    }
                                }
                                i11 = i22;
                            }
                            i11 = i22;
                        }
                        i15 = i19;
                    }
                    i15 = i17;
                }
                this.f45167e = i15;
                return i11;
            }
        }
        return (int) D();
    }

    public long C() throws IOException {
        long j11;
        long j12;
        long j13;
        int i11 = this.f45167e;
        int i12 = this.f45165c;
        if (i12 != i11) {
            byte[] bArr = this.f45163a;
            int i13 = i11 + 1;
            byte b11 = bArr[i11];
            if (b11 >= 0) {
                this.f45167e = i13;
                return b11;
            }
            if (i12 - i13 >= 9) {
                int i14 = i11 + 2;
                long j14 = (bArr[i13] << 7) ^ b11;
                if (j14 >= 0) {
                    int i15 = i11 + 3;
                    long j15 = j14 ^ ((long) (bArr[i14] << 14));
                    if (j15 >= 0) {
                        j13 = 16256;
                    } else {
                        i14 = i11 + 4;
                        j14 = j15 ^ ((long) (bArr[i15] << 21));
                        if (j14 < 0) {
                            j12 = -2080896;
                        } else {
                            i15 = i11 + 5;
                            j15 = j14 ^ (((long) bArr[i14]) << 28);
                            if (j15 >= 0) {
                                j13 = 266354560;
                            } else {
                                i14 = i11 + 6;
                                j14 = j15 ^ (((long) bArr[i15]) << 35);
                                if (j14 < 0) {
                                    j12 = -34093383808L;
                                } else {
                                    i15 = i11 + 7;
                                    j15 = j14 ^ (((long) bArr[i14]) << 42);
                                    if (j15 >= 0) {
                                        j13 = 4363953127296L;
                                    } else {
                                        i14 = i11 + 8;
                                        j14 = j15 ^ (((long) bArr[i15]) << 49);
                                        if (j14 < 0) {
                                            j12 = -558586000294016L;
                                        } else {
                                            i15 = i11 + 9;
                                            long j16 = (j14 ^ (((long) bArr[i14]) << 56)) ^ 71499008037633920L;
                                            if (j16 >= 0) {
                                                j11 = j16;
                                                i14 = i15;
                                                this.f45167e = i14;
                                                return j11;
                                            }
                                            i14 = i11 + 10;
                                            if (bArr[i15] >= 0) {
                                                j11 = j16;
                                                this.f45167e = i14;
                                                return j11;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    j11 = j15 ^ j13;
                    i14 = i15;
                    this.f45167e = i14;
                    return j11;
                }
                j12 = -128;
                j11 = j14 ^ j12;
                this.f45167e = i14;
                return j11;
            }
        }
        return D();
    }

    long D() throws IOException {
        long j11 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            byte bW = w();
            j11 |= ((long) (bW & 127)) << i11;
            if ((bW & 128) == 0) {
                return j11;
            }
        }
        throw InvalidProtocolBufferException.f();
    }

    public int E() throws IOException {
        return y();
    }

    public long F() throws IOException {
        return z();
    }

    public int G() throws IOException {
        return b(A());
    }

    public long H() throws IOException {
        return c(C());
    }

    public String I() throws IOException {
        int iA = A();
        int i11 = this.f45165c;
        int i12 = this.f45167e;
        if (iA > i11 - i12 || iA <= 0) {
            return iA == 0 ? "" : new String(x(iA), Constants.ENCODING);
        }
        String str = new String(this.f45163a, i12, iA, Constants.ENCODING);
        this.f45167e += iA;
        return str;
    }

    public String J() throws IOException {
        byte[] bArrX;
        int iA = A();
        int i11 = this.f45167e;
        if (iA <= this.f45165c - i11 && iA > 0) {
            bArrX = this.f45163a;
            this.f45167e = i11 + iA;
        } else {
            if (iA == 0) {
                return "";
            }
            bArrX = x(iA);
            i11 = 0;
        }
        if (v.f(bArrX, i11, i11 + iA)) {
            return new String(bArrX, i11, iA, Constants.ENCODING);
        }
        throw InvalidProtocolBufferException.d();
    }

    public int K() throws IOException {
        if (f()) {
            this.f45169g = 0;
            return 0;
        }
        int iA = A();
        this.f45169g = iA;
        if (w.a(iA) != 0) {
            return this.f45169g;
        }
        throw InvalidProtocolBufferException.c();
    }

    public int L() throws IOException {
        return A();
    }

    public long M() throws IOException {
        return C();
    }

    public boolean P(int i11, CodedOutputStream codedOutputStream) throws IOException {
        int iB = w.b(i11);
        if (iB == 0) {
            long jT = t();
            codedOutputStream.o0(i11);
            codedOutputStream.z0(jT);
            return true;
        }
        if (iB == 1) {
            long jZ = z();
            codedOutputStream.o0(i11);
            codedOutputStream.V(jZ);
            return true;
        }
        if (iB == 2) {
            d dVarL = l();
            codedOutputStream.o0(i11);
            codedOutputStream.P(dVarL);
            return true;
        }
        if (iB == 3) {
            codedOutputStream.o0(i11);
            Q(codedOutputStream);
            int iC = w.c(w.a(i11), 4);
            a(iC);
            codedOutputStream.o0(iC);
            return true;
        }
        if (iB == 4) {
            return false;
        }
        if (iB != 5) {
            throw InvalidProtocolBufferException.e();
        }
        int iY = y();
        codedOutputStream.o0(i11);
        codedOutputStream.U(iY);
        return true;
    }

    public void Q(CodedOutputStream codedOutputStream) throws IOException {
        int iK;
        do {
            iK = K();
            if (iK == 0) {
                return;
            }
        } while (P(iK, codedOutputStream));
    }

    public void R(int i11) throws IOException {
        int i12 = this.f45165c;
        int i13 = this.f45167e;
        if (i11 > i12 - i13 || i11 < 0) {
            S(i11);
        } else {
            this.f45167e = i13 + i11;
        }
    }

    public void a(int i11) throws InvalidProtocolBufferException {
        if (this.f45169g != i11) {
            throw InvalidProtocolBufferException.b();
        }
    }

    public int e() {
        int i11 = this.f45172j;
        if (i11 == Integer.MAX_VALUE) {
            return -1;
        }
        return i11 - (this.f45171i + this.f45167e);
    }

    public boolean f() throws IOException {
        return this.f45167e == this.f45165c && !T(1);
    }

    public void i(int i11) {
        this.f45172j = i11;
        N();
    }

    public int j(int i11) throws InvalidProtocolBufferException {
        if (i11 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        int i12 = i11 + this.f45171i + this.f45167e;
        int i13 = this.f45172j;
        if (i12 > i13) {
            throw InvalidProtocolBufferException.k();
        }
        this.f45172j = i12;
        N();
        return i13;
    }

    public boolean k() throws IOException {
        return C() != 0;
    }

    public d l() throws IOException {
        int iA = A();
        int i11 = this.f45165c;
        int i12 = this.f45167e;
        if (iA > i11 - i12 || iA <= 0) {
            return iA == 0 ? d.f45156a : new n(x(iA));
        }
        d cVar = (this.f45164b && this.f45170h) ? new c(this.f45163a, this.f45167e, iA) : d.f(this.f45163a, i12, iA);
        this.f45167e += iA;
        return cVar;
    }

    public double m() throws IOException {
        return Double.longBitsToDouble(z());
    }

    public int n() throws IOException {
        return A();
    }

    public int o() throws IOException {
        return y();
    }

    public long p() throws IOException {
        return z();
    }

    public float q() throws IOException {
        return Float.intBitsToFloat(y());
    }

    public void r(int i11, o.a aVar, f fVar) throws IOException {
        int i12 = this.f45173k;
        if (i12 >= this.f45174l) {
            throw InvalidProtocolBufferException.h();
        }
        this.f45173k = i12 + 1;
        aVar.b(this, fVar);
        a(w.c(i11, 4));
        this.f45173k--;
    }

    public int s() throws IOException {
        return A();
    }

    public long t() throws IOException {
        return C();
    }

    public <T extends o> T u(q<T> qVar, f fVar) throws IOException {
        int iA = A();
        if (this.f45173k >= this.f45174l) {
            throw InvalidProtocolBufferException.h();
        }
        int iJ = j(iA);
        this.f45173k++;
        T tC = qVar.c(this, fVar);
        a(0);
        this.f45173k--;
        i(iJ);
        return tC;
    }

    public void v(o.a aVar, f fVar) throws IOException {
        int iA = A();
        if (this.f45173k >= this.f45174l) {
            throw InvalidProtocolBufferException.h();
        }
        int iJ = j(iA);
        this.f45173k++;
        aVar.b(this, fVar);
        a(0);
        this.f45173k--;
        i(iJ);
    }

    public byte w() throws IOException {
        if (this.f45167e == this.f45165c) {
            O(1);
        }
        byte[] bArr = this.f45163a;
        int i11 = this.f45167e;
        this.f45167e = i11 + 1;
        return bArr[i11];
    }

    public int y() throws IOException {
        int i11 = this.f45167e;
        if (this.f45165c - i11 < 4) {
            O(4);
            i11 = this.f45167e;
        }
        byte[] bArr = this.f45163a;
        this.f45167e = i11 + 4;
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    public long z() throws IOException {
        int i11 = this.f45167e;
        if (this.f45165c - i11 < 8) {
            O(8);
            i11 = this.f45167e;
        }
        byte[] bArr = this.f45163a;
        this.f45167e = i11 + 8;
        return ((((long) bArr[i11 + 7]) & 255) << 56) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48);
    }

    private e(n nVar) {
        this.f45170h = false;
        this.f45172j = Integer.MAX_VALUE;
        this.f45174l = 64;
        this.f45175m = 67108864;
        this.f45163a = nVar.f45217b;
        int iD = nVar.D();
        this.f45167e = iD;
        this.f45165c = iD + nVar.size();
        this.f45171i = -this.f45167e;
        this.f45168f = null;
        this.f45164b = true;
    }
}
