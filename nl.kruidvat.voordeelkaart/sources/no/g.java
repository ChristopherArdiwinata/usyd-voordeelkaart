package no;

import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.j;
import com.fasterxml.jackson.core.k;
import com.fasterxml.jackson.core.l;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import ko.i;

/* JADX INFO: compiled from: WriterBasedJsonGenerator.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends b {
    protected static final char[] L = ko.c.d(true);
    protected static final char[] M = ko.c.d(false);
    protected char[] A;
    protected int B;
    protected int C;
    protected int D;
    protected char[] E;
    protected l F;
    protected char[] H;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected final Writer f54994x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected char f54995y;

    public g(ko.f fVar, int i11, j jVar, Writer writer, char c11) {
        super(fVar, i11, jVar);
        this.f54994x = writer;
        char[] cArrE = fVar.e();
        this.A = cArrE;
        this.D = cArrE.length;
        this.f54995y = c11;
        if (c11 != '\"') {
            this.f54957l = ko.c.f(c11);
        }
    }

    private char[] I2() {
        char[] cArr = {'\\', 0, '\\', 'u', '0', '0', 0, 0, '\\', 'u', 0, 0, 0, 0};
        this.E = cArr;
        return cArr;
    }

    private void J2(char c11, int i11) throws IOException {
        int i12;
        if (i11 >= 0) {
            if (this.C + 2 > this.D) {
                K2();
            }
            char[] cArr = this.A;
            int i13 = this.C;
            int i14 = i13 + 1;
            this.C = i14;
            cArr[i13] = '\\';
            this.C = i13 + 2;
            cArr[i14] = (char) i11;
            return;
        }
        if (i11 == -2) {
            this.F.getClass();
            String value = this.F.getValue();
            this.F = null;
            int length = value.length();
            if (this.C + length > this.D) {
                K2();
                if (length > this.D) {
                    this.f54994x.write(value);
                    return;
                }
            }
            value.getChars(0, length, this.A, this.C);
            this.C += length;
            return;
        }
        if (this.C + 5 >= this.D) {
            K2();
        }
        int i15 = this.C;
        char[] cArr2 = this.A;
        char[] cArrL3 = l3();
        cArr2[i15] = '\\';
        int i16 = i15 + 2;
        cArr2[i15 + 1] = 'u';
        if (c11 > 255) {
            int i17 = c11 >> '\b';
            int i18 = i15 + 3;
            cArr2[i16] = cArrL3[(i17 & 255) >> 4];
            i12 = i15 + 4;
            cArr2[i18] = cArrL3[i17 & 15];
            c11 = (char) (c11 & 255);
        } else {
            int i19 = i15 + 3;
            cArr2[i16] = '0';
            i12 = i15 + 4;
            cArr2[i19] = '0';
        }
        cArr2[i12] = cArrL3[c11 >> 4];
        cArr2[i12 + 1] = cArrL3[c11 & 15];
        this.C = i12 + 2;
    }

    private int L2(char[] cArr, int i11, int i12, char c11, int i13) throws IOException {
        int i14;
        if (i13 >= 0) {
            if (i11 > 1 && i11 < i12) {
                int i15 = i11 - 2;
                cArr[i15] = '\\';
                cArr[i11 - 1] = (char) i13;
                return i15;
            }
            char[] cArrI2 = this.E;
            if (cArrI2 == null) {
                cArrI2 = I2();
            }
            cArrI2[1] = (char) i13;
            this.f54994x.write(cArrI2, 0, 2);
            return i11;
        }
        if (i13 == -2) {
            this.F.getClass();
            String value = this.F.getValue();
            this.F = null;
            int length = value.length();
            if (i11 < length || i11 >= i12) {
                this.f54994x.write(value);
                return i11;
            }
            int i16 = i11 - length;
            value.getChars(0, length, cArr, i16);
            return i16;
        }
        char[] cArrL3 = l3();
        if (i11 <= 5 || i11 >= i12) {
            char[] cArrI22 = this.E;
            if (cArrI22 == null) {
                cArrI22 = I2();
            }
            this.B = this.C;
            if (c11 <= 255) {
                cArrI22[6] = cArrL3[c11 >> 4];
                cArrI22[7] = cArrL3[c11 & 15];
                this.f54994x.write(cArrI22, 2, 6);
                return i11;
            }
            int i17 = c11 >> '\b';
            cArrI22[10] = cArrL3[(i17 & 255) >> 4];
            cArrI22[11] = cArrL3[i17 & 15];
            cArrI22[12] = cArrL3[(c11 & 255) >> 4];
            cArrI22[13] = cArrL3[c11 & 15];
            this.f54994x.write(cArrI22, 8, 6);
            return i11;
        }
        cArr[i11 - 6] = '\\';
        int i18 = i11 - 4;
        cArr[i11 - 5] = 'u';
        if (c11 > 255) {
            int i19 = c11 >> '\b';
            int i21 = i11 - 3;
            cArr[i18] = cArrL3[(i19 & 255) >> 4];
            i14 = i11 - 2;
            cArr[i21] = cArrL3[i19 & 15];
            c11 = (char) (c11 & 255);
        } else {
            int i22 = i11 - 3;
            cArr[i18] = '0';
            i14 = i11 - 2;
            cArr[i22] = '0';
        }
        cArr[i14] = cArrL3[c11 >> 4];
        cArr[i14 + 1] = cArrL3[c11 & 15];
        return i14 - 4;
    }

    private void M2(char c11, int i11) throws IOException {
        int i12;
        if (i11 >= 0) {
            int i13 = this.C;
            if (i13 >= 2) {
                int i14 = i13 - 2;
                this.B = i14;
                char[] cArr = this.A;
                cArr[i14] = '\\';
                cArr[i13 - 1] = (char) i11;
                return;
            }
            char[] cArrI2 = this.E;
            if (cArrI2 == null) {
                cArrI2 = I2();
            }
            this.B = this.C;
            cArrI2[1] = (char) i11;
            this.f54994x.write(cArrI2, 0, 2);
            return;
        }
        if (i11 == -2) {
            this.F.getClass();
            String value = this.F.getValue();
            this.F = null;
            int length = value.length();
            int i15 = this.C;
            if (i15 < length) {
                this.B = i15;
                this.f54994x.write(value);
                return;
            } else {
                int i16 = i15 - length;
                this.B = i16;
                value.getChars(0, length, this.A, i16);
                return;
            }
        }
        char[] cArrL3 = l3();
        int i17 = this.C;
        if (i17 < 6) {
            char[] cArrI22 = this.E;
            if (cArrI22 == null) {
                cArrI22 = I2();
            }
            this.B = this.C;
            if (c11 <= 255) {
                cArrI22[6] = cArrL3[c11 >> 4];
                cArrI22[7] = cArrL3[c11 & 15];
                this.f54994x.write(cArrI22, 2, 6);
                return;
            } else {
                int i18 = c11 >> '\b';
                cArrI22[10] = cArrL3[(i18 & 255) >> 4];
                cArrI22[11] = cArrL3[i18 & 15];
                cArrI22[12] = cArrL3[(c11 & 255) >> 4];
                cArrI22[13] = cArrL3[c11 & 15];
                this.f54994x.write(cArrI22, 8, 6);
                return;
            }
        }
        char[] cArr2 = this.A;
        int i19 = i17 - 6;
        this.B = i19;
        cArr2[i19] = '\\';
        cArr2[i17 - 5] = 'u';
        if (c11 > 255) {
            int i21 = c11 >> '\b';
            cArr2[i17 - 4] = cArrL3[(i21 & 255) >> 4];
            i12 = i17 - 3;
            cArr2[i12] = cArrL3[i21 & 15];
            c11 = (char) (c11 & 255);
        } else {
            cArr2[i17 - 4] = '0';
            i12 = i17 - 3;
            cArr2[i12] = '0';
        }
        cArr2[i12 + 1] = cArrL3[c11 >> 4];
        cArr2[i12 + 2] = cArrL3[c11 & 15];
    }

    private int N2(InputStream inputStream, byte[] bArr, int i11, int i12, int i13) throws IOException {
        int i14;
        int i15 = 0;
        while (i11 < i12) {
            bArr[i15] = bArr[i11];
            i15++;
            i11++;
        }
        int iMin = Math.min(i13, bArr.length);
        do {
            int i16 = iMin - i15;
            if (i16 == 0 || (i14 = inputStream.read(bArr, i15, i16)) < 0) {
                return i15;
            }
            i15 += i14;
        } while (i15 < 3);
        return i15;
    }

    private final void U2(l lVar) throws IOException {
        char[] cArrB = lVar.b();
        k2(cArrB, 0, cArrB.length);
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i11 = this.C;
        this.C = i11 + 1;
        cArr[i11] = this.f54995y;
    }

    private void V2(String str) throws IOException {
        K2();
        int length = str.length();
        int i11 = 0;
        while (true) {
            int i12 = this.D;
            if (i11 + i12 > length) {
                i12 = length - i11;
            }
            int i13 = i11 + i12;
            str.getChars(i11, i13, this.A, 0);
            int i14 = this.f54958m;
            if (i14 != 0) {
                e3(i12, i14);
            } else {
                d3(i12);
            }
            if (i13 >= length) {
                return;
            } else {
                i11 = i13;
            }
        }
    }

    private final void W2() throws IOException {
        if (this.C + 4 >= this.D) {
            K2();
        }
        int i11 = this.C;
        char[] cArr = this.A;
        cArr[i11] = 'n';
        cArr[i11 + 1] = 'u';
        cArr[i11 + 2] = 'l';
        cArr[i11 + 3] = 'l';
        this.C = i11 + 4;
    }

    private void Z2(int i11) throws IOException {
        if (this.C + 13 >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i12 = this.C;
        int i13 = i12 + 1;
        this.C = i13;
        cArr[i12] = this.f54995y;
        int iJ = i.j(i11, cArr, i13);
        char[] cArr2 = this.A;
        this.C = iJ + 1;
        cArr2[iJ] = this.f54995y;
    }

    private void a3(long j11) throws IOException {
        if (this.C + 23 >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i11 = this.C;
        int i12 = i11 + 1;
        this.C = i12;
        cArr[i11] = this.f54995y;
        int iK = i.k(j11, cArr, i12);
        char[] cArr2 = this.A;
        this.C = iK + 1;
        cArr2[iK] = this.f54995y;
    }

    private void b3(String str) throws IOException {
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i11 = this.C;
        this.C = i11 + 1;
        cArr[i11] = this.f54995y;
        j2(str);
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr2 = this.A;
        int i12 = this.C;
        this.C = i12 + 1;
        cArr2[i12] = this.f54995y;
    }

    private void c3(short s11) throws IOException {
        if (this.C + 8 >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i11 = this.C;
        int i12 = i11 + 1;
        this.C = i12;
        cArr[i11] = this.f54995y;
        int iJ = i.j(s11, cArr, i12);
        char[] cArr2 = this.A;
        this.C = iJ + 1;
        cArr2[iJ] = this.f54995y;
    }

    private void d3(int i11) throws IOException {
        char[] cArr;
        char c11;
        int[] iArr = this.f54957l;
        int length = iArr.length;
        int i12 = 0;
        int iL2 = 0;
        while (i12 < i11) {
            do {
                cArr = this.A;
                c11 = cArr[i12];
                if (c11 < length && iArr[c11] != 0) {
                    break;
                } else {
                    i12++;
                }
            } while (i12 < i11);
            int i13 = i12 - iL2;
            if (i13 > 0) {
                this.f54994x.write(cArr, iL2, i13);
                if (i12 >= i11) {
                    return;
                }
            }
            int i14 = i12 + 1;
            iL2 = L2(this.A, i14, i11, c11, iArr[c11]);
            i12 = i14;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e A[PHI: r4
      0x001e: PHI (r4v7 int) = (r4v2 int), (r4v8 int) binds: [B:9:0x001a, B:7:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void e3(int r13, int r14) throws java.io.IOException {
        /*
            r12 = this;
            int[] r0 = r12.f54957l
            int r1 = r0.length
            int r2 = r14 + 1
            int r1 = java.lang.Math.min(r1, r2)
            r2 = 0
            r3 = r2
            r4 = r3
        Lc:
            if (r2 >= r13) goto L3c
        Le:
            char[] r5 = r12.A
            char r10 = r5[r2]
            if (r10 >= r1) goto L1a
            r4 = r0[r10]
            if (r4 == 0) goto L1e
        L18:
            r11 = r4
            goto L23
        L1a:
            if (r10 <= r14) goto L1e
            r4 = -1
            goto L18
        L1e:
            int r2 = r2 + 1
            if (r2 < r13) goto Le
            goto L18
        L23:
            int r4 = r2 - r3
            if (r4 <= 0) goto L2f
            java.io.Writer r6 = r12.f54994x
            r6.write(r5, r3, r4)
            if (r2 < r13) goto L2f
            goto L3c
        L2f:
            int r8 = r2 + 1
            char[] r7 = r12.A
            r6 = r12
            r9 = r13
            int r3 = r6.L2(r7, r8, r9, r10, r11)
            r2 = r8
            r4 = r11
            goto Lc
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: no.g.e3(int, int):void");
    }

    private void f3(String str) throws IOException {
        int length = str.length();
        int i11 = this.D;
        if (length > i11) {
            V2(str);
            return;
        }
        if (this.C + length > i11) {
            K2();
        }
        str.getChars(0, length, this.A, this.C);
        int i12 = this.f54958m;
        if (i12 != 0) {
            j3(length, i12);
        } else {
            h3(length);
        }
    }

    private void g3(char[] cArr, int i11, int i12) throws IOException {
        int i13 = this.f54958m;
        if (i13 != 0) {
            k3(cArr, i11, i12, i13);
            return;
        }
        int i14 = i12 + i11;
        int[] iArr = this.f54957l;
        int length = iArr.length;
        while (i11 < i14) {
            int i15 = i11;
            do {
                char c11 = cArr[i15];
                if (c11 < length && iArr[c11] != 0) {
                    break;
                } else {
                    i15++;
                }
            } while (i15 < i14);
            int i16 = i15 - i11;
            if (i16 < 32) {
                if (this.C + i16 > this.D) {
                    K2();
                }
                if (i16 > 0) {
                    System.arraycopy(cArr, i11, this.A, this.C, i16);
                    this.C += i16;
                }
            } else {
                K2();
                this.f54994x.write(cArr, i11, i16);
            }
            if (i15 >= i14) {
                return;
            }
            i11 = i15 + 1;
            char c12 = cArr[i15];
            J2(c12, iArr[c12]);
        }
    }

    private void h3(int i11) throws IOException {
        int i12;
        int i13 = this.C + i11;
        int[] iArr = this.f54957l;
        int length = iArr.length;
        while (this.C < i13) {
            do {
                char[] cArr = this.A;
                int i14 = this.C;
                char c11 = cArr[i14];
                if (c11 >= length || iArr[c11] == 0) {
                    i12 = i14 + 1;
                    this.C = i12;
                } else {
                    int i15 = this.B;
                    int i16 = i14 - i15;
                    if (i16 > 0) {
                        this.f54994x.write(cArr, i15, i16);
                    }
                    char[] cArr2 = this.A;
                    int i17 = this.C;
                    this.C = i17 + 1;
                    char c12 = cArr2[i17];
                    M2(c12, iArr[c12]);
                }
            } while (i12 < i13);
            return;
        }
    }

    private void i3(l lVar) throws IOException {
        char[] cArrB = lVar.b();
        int length = cArrB.length;
        if (length < 32) {
            if (length > this.D - this.C) {
                K2();
            }
            System.arraycopy(cArrB, 0, this.A, this.C, length);
            this.C += length;
        } else {
            K2();
            this.f54994x.write(cArrB, 0, length);
        }
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i11 = this.C;
        this.C = i11 + 1;
        cArr[i11] = this.f54995y;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j3(int r9, int r10) throws java.io.IOException {
        /*
            r8 = this;
            int r0 = r8.C
            int r0 = r0 + r9
            int[] r9 = r8.f54957l
            int r1 = r9.length
            int r2 = r10 + 1
            int r1 = java.lang.Math.min(r1, r2)
        Lc:
            int r2 = r8.C
            if (r2 >= r0) goto L3a
        L10:
            char[] r2 = r8.A
            int r3 = r8.C
            char r4 = r2[r3]
            if (r4 >= r1) goto L1d
            r5 = r9[r4]
            if (r5 == 0) goto L34
            goto L20
        L1d:
            if (r4 <= r10) goto L34
            r5 = -1
        L20:
            int r6 = r8.B
            int r3 = r3 - r6
            if (r3 <= 0) goto L2a
            java.io.Writer r7 = r8.f54994x
            r7.write(r2, r6, r3)
        L2a:
            int r2 = r8.C
            int r2 = r2 + 1
            r8.C = r2
            r8.M2(r4, r5)
            goto Lc
        L34:
            int r3 = r3 + 1
            r8.C = r3
            if (r3 < r0) goto L10
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: no.g.j3(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b A[PHI: r2
      0x001b: PHI (r2v6 int) = (r2v3 int), (r2v7 int) binds: [B:10:0x0017, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void k3(char[] r9, int r10, int r11, int r12) throws java.io.IOException {
        /*
            r8 = this;
            int r11 = r11 + r10
            int[] r0 = r8.f54957l
            int r1 = r0.length
            int r2 = r12 + 1
            int r1 = java.lang.Math.min(r1, r2)
            r2 = 0
        Lb:
            if (r10 >= r11) goto L4f
            r3 = r10
        Le:
            char r4 = r9[r3]
            if (r4 >= r1) goto L17
            r2 = r0[r4]
            if (r2 == 0) goto L1b
            goto L1f
        L17:
            if (r4 <= r12) goto L1b
            r2 = -1
            goto L1f
        L1b:
            int r3 = r3 + 1
            if (r3 < r11) goto Le
        L1f:
            int r5 = r3 - r10
            r6 = 32
            if (r5 >= r6) goto L3e
            int r6 = r8.C
            int r6 = r6 + r5
            int r7 = r8.D
            if (r6 <= r7) goto L2f
            r8.K2()
        L2f:
            if (r5 <= 0) goto L46
            char[] r6 = r8.A
            int r7 = r8.C
            java.lang.System.arraycopy(r9, r10, r6, r7, r5)
            int r10 = r8.C
            int r10 = r10 + r5
            r8.C = r10
            goto L46
        L3e:
            r8.K2()
            java.io.Writer r6 = r8.f54994x
            r6.write(r9, r10, r5)
        L46:
            if (r3 < r11) goto L49
            goto L4f
        L49:
            int r10 = r3 + 1
            r8.J2(r4, r2)
            goto Lb
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: no.g.k3(char[], int, int, int):void");
    }

    private char[] l3() {
        return this.f54961p ? L : M;
    }

    private void m3(String str) throws IOException {
        int i11 = this.D;
        int i12 = this.C;
        int i13 = i11 - i12;
        str.getChars(0, i13, this.A, i12);
        this.C += i13;
        K2();
        int length = str.length() - i13;
        while (true) {
            int i14 = this.D;
            if (length <= i14) {
                str.getChars(i13, i13 + length, this.A, 0);
                this.B = 0;
                this.C = length;
                return;
            } else {
                int i15 = i13 + i14;
                str.getChars(i13, i15, this.A, 0);
                this.B = 0;
                this.C = i14;
                K2();
                length -= i14;
                i13 = i15;
            }
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public int D0(com.fasterxml.jackson.core.a aVar, InputStream inputStream, int i11) throws IOException {
        F2("write a binary value");
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i12 = this.C;
        this.C = i12 + 1;
        cArr[i12] = this.f54995y;
        byte[] bArrD = this.f54956k.d();
        try {
            if (i11 < 0) {
                i11 = P2(aVar, inputStream, bArrD);
            } else {
                int iQ2 = Q2(aVar, inputStream, bArrD, i11);
                if (iQ2 > 0) {
                    e("Too few bytes available: missing " + iQ2 + " bytes (out of " + i11 + ")");
                }
            }
            this.f54956k.l(bArrD);
            if (this.C >= this.D) {
                K2();
            }
            char[] cArr2 = this.A;
            int i13 = this.C;
            this.C = i13 + 1;
            cArr2[i13] = this.f54995y;
            return i11;
        } catch (Throwable th2) {
            this.f54956k.l(bArrD);
            throw th2;
        }
    }

    @Override // jo.a
    protected final void F2(String str) throws IOException {
        char c11;
        int iY = this.f42424h.y();
        if (this.f14811a != null) {
            H2(str, iY);
            return;
        }
        if (iY == 1) {
            c11 = ',';
        } else {
            if (iY != 2) {
                if (iY != 3) {
                    if (iY != 5) {
                        return;
                    }
                    G2(str);
                    return;
                } else {
                    l lVar = this.f54959n;
                    if (lVar != null) {
                        j2(lVar.getValue());
                        return;
                    }
                    return;
                }
            }
            c11 = ':';
        }
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i11 = this.C;
        this.C = i11 + 1;
        cArr[i11] = c11;
    }

    protected void K2() throws IOException {
        int i11 = this.C;
        int i12 = this.B;
        int i13 = i11 - i12;
        if (i13 > 0) {
            this.B = 0;
            this.C = 0;
            this.f54994x.write(this.A, i12, i13);
        }
    }

    protected void O2() {
        char[] cArr = this.A;
        if (cArr != null) {
            this.A = null;
            this.f54956k.m(cArr);
        }
        char[] cArr2 = this.H;
        if (cArr2 != null) {
            this.H = null;
            this.f54956k.n(cArr2);
        }
    }

    protected final int P2(com.fasterxml.jackson.core.a aVar, InputStream inputStream, byte[] bArr) throws IOException {
        byte[] bArr2 = bArr;
        int i11 = this.D - 6;
        int i12 = 2;
        int i13 = -3;
        int iN = aVar.n() >> 2;
        int i14 = 0;
        int iN2 = 0;
        int i15 = 0;
        while (true) {
            if (i14 > i13) {
                iN2 = N2(inputStream, bArr2, i14, iN2, bArr2.length);
                if (iN2 < 3) {
                    break;
                }
                i13 = iN2 - 3;
                i14 = 0;
            }
            if (this.C > i11) {
                K2();
            }
            int i16 = i14 + 2;
            int i17 = ((bArr[i14 + 1] & 255) | (bArr[i14] << 8)) << 8;
            i14 += 3;
            i15 += 3;
            int iJ = aVar.j(i17 | (bArr[i16] & 255), this.A, this.C);
            this.C = iJ;
            iN--;
            if (iN <= 0) {
                char[] cArr = this.A;
                int i18 = iJ + 1;
                this.C = i18;
                cArr[iJ] = '\\';
                this.C = iJ + 2;
                cArr[i18] = 'n';
                iN = aVar.n() >> 2;
            }
            bArr2 = bArr;
        }
        if (iN2 <= 0) {
            return i15;
        }
        if (this.C > i11) {
            K2();
        }
        int i19 = bArr[0] << 16;
        if (1 < iN2) {
            i19 |= (bArr[1] & 255) << 8;
        } else {
            i12 = 1;
        }
        int i21 = i15 + i12;
        this.C = aVar.l(i19, i12, this.A, this.C);
        return i21;
    }

    protected final int Q2(com.fasterxml.jackson.core.a aVar, InputStream inputStream, byte[] bArr, int i11) throws IOException {
        int iN2;
        int i12 = this.D - 6;
        int i13 = 2;
        int iN = aVar.n() >> 2;
        int i14 = -3;
        int i15 = i11;
        int i16 = 0;
        int iN22 = 0;
        while (true) {
            if (i15 <= 2) {
                break;
            }
            if (i16 > i14) {
                iN22 = N2(inputStream, bArr, i16, iN22, i15);
                if (iN22 < 3) {
                    i16 = 0;
                    break;
                }
                i14 = iN22 - 3;
                i16 = 0;
            }
            if (this.C > i12) {
                K2();
            }
            int i17 = i16 + 2;
            int i18 = ((bArr[i16 + 1] & 255) | (bArr[i16] << 8)) << 8;
            i16 += 3;
            i15 -= 3;
            int iJ = aVar.j(i18 | (bArr[i17] & 255), this.A, this.C);
            this.C = iJ;
            iN--;
            if (iN <= 0) {
                char[] cArr = this.A;
                int i19 = iJ + 1;
                this.C = i19;
                cArr[iJ] = '\\';
                this.C = iJ + 2;
                cArr[i19] = 'n';
                iN = aVar.n() >> 2;
            }
        }
        if (i15 <= 0 || (iN2 = N2(inputStream, bArr, i16, iN22, i15)) <= 0) {
            return i15;
        }
        if (this.C > i12) {
            K2();
        }
        int i21 = bArr[0] << 16;
        if (1 < iN2) {
            i21 |= (bArr[1] & 255) << 8;
        } else {
            i13 = 1;
        }
        this.C = aVar.l(i21, i13, this.A, this.C);
        return i15 - i13;
    }

    @Override // com.fasterxml.jackson.core.e
    public void R1() throws IOException {
        if (!this.f42424h.h()) {
            e("Current context not Object but " + this.f42424h.k());
        }
        k kVar = this.f14811a;
        if (kVar != null) {
            kVar.j(this, this.f42424h.d());
        } else {
            if (this.C >= this.D) {
                K2();
            }
            char[] cArr = this.A;
            int i11 = this.C;
            this.C = i11 + 1;
            cArr[i11] = '}';
        }
        this.f42424h = this.f42424h.m();
    }

    protected final void R2(com.fasterxml.jackson.core.a aVar, byte[] bArr, int i11, int i12) throws IOException {
        int iJ;
        int i13 = i12 - 3;
        int i14 = this.D - 6;
        int iN = aVar.n();
        loop0: while (true) {
            int i15 = iN >> 2;
            while (i11 <= i13) {
                if (this.C > i14) {
                    K2();
                }
                int i16 = i11 + 2;
                int i17 = ((bArr[i11 + 1] & 255) | (bArr[i11] << 8)) << 8;
                i11 += 3;
                iJ = aVar.j(i17 | (bArr[i16] & 255), this.A, this.C);
                this.C = iJ;
                i15--;
                if (i15 <= 0) {
                    break;
                }
            }
            char[] cArr = this.A;
            int i18 = iJ + 1;
            this.C = i18;
            cArr[iJ] = '\\';
            this.C = iJ + 2;
            cArr[i18] = 'n';
            iN = aVar.n();
        }
        int i19 = i12 - i11;
        if (i19 > 0) {
            if (this.C > i14) {
                K2();
            }
            int i21 = i11 + 1;
            int i22 = bArr[i11] << 16;
            if (i19 == 2) {
                i22 |= (bArr[i21] & 255) << 8;
            }
            this.C = aVar.l(i22, i19, this.A, this.C);
        }
    }

    protected final void S2(l lVar, boolean z11) throws IOException {
        if (this.f14811a != null) {
            X2(lVar, z11);
            return;
        }
        if (this.C + 1 >= this.D) {
            K2();
        }
        if (z11) {
            char[] cArr = this.A;
            int i11 = this.C;
            this.C = i11 + 1;
            cArr[i11] = ',';
        }
        if (this.f54960o) {
            char[] cArrB = lVar.b();
            k2(cArrB, 0, cArrB.length);
            return;
        }
        char[] cArr2 = this.A;
        int i12 = this.C;
        int i13 = i12 + 1;
        this.C = i13;
        cArr2[i12] = this.f54995y;
        int iA = lVar.a(cArr2, i13);
        if (iA < 0) {
            U2(lVar);
            return;
        }
        int i14 = this.C + iA;
        this.C = i14;
        if (i14 >= this.D) {
            K2();
        }
        char[] cArr3 = this.A;
        int i15 = this.C;
        this.C = i15 + 1;
        cArr3[i15] = this.f54995y;
    }

    @Override // com.fasterxml.jackson.core.e
    public void T0(com.fasterxml.jackson.core.a aVar, byte[] bArr, int i11, int i12) throws IOException {
        C2(bArr, i11, i12);
        F2("write a binary value");
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i13 = this.C;
        this.C = i13 + 1;
        cArr[i13] = this.f54995y;
        R2(aVar, bArr, i11, i12 + i11);
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr2 = this.A;
        int i14 = this.C;
        this.C = i14 + 1;
        cArr2[i14] = this.f54995y;
    }

    @Override // com.fasterxml.jackson.core.e
    public void T1(l lVar) throws IOException {
        int iX = this.f42424h.x(lVar.getValue());
        if (iX == 4) {
            e("Can not write a field name, expecting a value");
        }
        S2(lVar, iX == 1);
    }

    protected final void T2(String str, boolean z11) throws IOException {
        if (this.f14811a != null) {
            Y2(str, z11);
            return;
        }
        if (this.C + 1 >= this.D) {
            K2();
        }
        if (z11) {
            char[] cArr = this.A;
            int i11 = this.C;
            this.C = i11 + 1;
            cArr[i11] = ',';
        }
        if (this.f54960o) {
            f3(str);
            return;
        }
        char[] cArr2 = this.A;
        int i12 = this.C;
        this.C = i12 + 1;
        cArr2[i12] = this.f54995y;
        f3(str);
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr3 = this.A;
        int i13 = this.C;
        this.C = i13 + 1;
        cArr3[i13] = this.f54995y;
    }

    @Override // com.fasterxml.jackson.core.e
    public void U1(String str) throws IOException {
        int iX = this.f42424h.x(str);
        if (iX == 4) {
            e("Can not write a field name, expecting a value");
        }
        T2(str, iX == 1);
    }

    @Override // com.fasterxml.jackson.core.e
    public void V1() throws IOException {
        F2("write a null");
        W2();
    }

    @Override // com.fasterxml.jackson.core.e
    public void W1(double d11) throws IOException {
        if (this.f42423g || (i.h(d11) && b0(e.b.QUOTE_NON_NUMERIC_NUMBERS))) {
            v2(i.l(d11, b0(e.b.USE_FAST_DOUBLE_WRITER)));
        } else {
            F2("write a number");
            j2(i.l(d11, b0(e.b.USE_FAST_DOUBLE_WRITER)));
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public void X1(float f11) throws IOException {
        if (this.f42423g || (i.i(f11) && b0(e.b.QUOTE_NON_NUMERIC_NUMBERS))) {
            v2(i.m(f11, b0(e.b.USE_FAST_DOUBLE_WRITER)));
        } else {
            F2("write a number");
            j2(i.m(f11, b0(e.b.USE_FAST_DOUBLE_WRITER)));
        }
    }

    protected final void X2(l lVar, boolean z11) throws IOException {
        if (z11) {
            this.f14811a.f(this);
        } else {
            this.f14811a.d(this);
        }
        char[] cArrB = lVar.b();
        if (this.f54960o) {
            k2(cArrB, 0, cArrB.length);
            return;
        }
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i11 = this.C;
        this.C = i11 + 1;
        cArr[i11] = this.f54995y;
        k2(cArrB, 0, cArrB.length);
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr2 = this.A;
        int i12 = this.C;
        this.C = i12 + 1;
        cArr2[i12] = this.f54995y;
    }

    @Override // com.fasterxml.jackson.core.e
    public void Y1(int i11) throws IOException {
        F2("write a number");
        if (this.f42423g) {
            Z2(i11);
            return;
        }
        if (this.C + 11 >= this.D) {
            K2();
        }
        this.C = i.j(i11, this.A, this.C);
    }

    protected final void Y2(String str, boolean z11) throws IOException {
        if (z11) {
            this.f14811a.f(this);
        } else {
            this.f14811a.d(this);
        }
        if (this.f54960o) {
            f3(str);
            return;
        }
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i11 = this.C;
        this.C = i11 + 1;
        cArr[i11] = this.f54995y;
        f3(str);
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr2 = this.A;
        int i12 = this.C;
        this.C = i12 + 1;
        cArr2[i12] = this.f54995y;
    }

    @Override // com.fasterxml.jackson.core.e
    public void Z1(long j11) throws IOException {
        F2("write a number");
        if (this.f42423g) {
            a3(j11);
            return;
        }
        if (this.C + 21 >= this.D) {
            K2();
        }
        this.C = i.k(j11, this.A, this.C);
    }

    @Override // com.fasterxml.jackson.core.e
    public void a2(String str) throws IOException {
        F2("write a number");
        if (str == null) {
            W2();
        } else if (this.f42423g) {
            b3(str);
        } else {
            j2(str);
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public void b1(boolean z11) throws IOException {
        int i11;
        F2("write a boolean value");
        if (this.C + 5 >= this.D) {
            K2();
        }
        int i12 = this.C;
        char[] cArr = this.A;
        if (z11) {
            cArr[i12] = 't';
            cArr[i12 + 1] = 'r';
            cArr[i12 + 2] = 'u';
            i11 = i12 + 3;
            cArr[i11] = 'e';
        } else {
            cArr[i12] = 'f';
            cArr[i12 + 1] = 'a';
            cArr[i12 + 2] = 'l';
            cArr[i12 + 3] = 's';
            i11 = i12 + 4;
            cArr[i11] = 'e';
        }
        this.C = i11 + 1;
    }

    @Override // com.fasterxml.jackson.core.e
    public void b2(BigDecimal bigDecimal) throws IOException {
        F2("write a number");
        if (bigDecimal == null) {
            W2();
        } else if (this.f42423g) {
            b3(B2(bigDecimal));
        } else {
            j2(B2(bigDecimal));
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public void c2(BigInteger bigInteger) throws IOException {
        F2("write a number");
        if (bigInteger == null) {
            W2();
        } else if (this.f42423g) {
            b3(bigInteger.toString());
        } else {
            j2(bigInteger.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    @Override // jo.a, com.fasterxml.jackson.core.e, java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void close() throws java.lang.Throwable {
        /*
            r2 = this;
            super.close()
            char[] r0 = r2.A     // Catch: java.io.IOException -> L1d
            if (r0 == 0) goto L29
            com.fasterxml.jackson.core.e$b r0 = com.fasterxml.jackson.core.e.b.AUTO_CLOSE_JSON_CONTENT     // Catch: java.io.IOException -> L1d
            boolean r0 = r2.b0(r0)     // Catch: java.io.IOException -> L1d
            if (r0 == 0) goto L29
        Lf:
            com.fasterxml.jackson.core.h r0 = r2.S()     // Catch: java.io.IOException -> L1d
            boolean r1 = r0.g()     // Catch: java.io.IOException -> L1d
            if (r1 == 0) goto L1f
            r2.d1()     // Catch: java.io.IOException -> L1d
            goto Lf
        L1d:
            r0 = move-exception
            goto L2d
        L1f:
            boolean r0 = r0.h()     // Catch: java.io.IOException -> L1d
            if (r0 == 0) goto L29
            r2.R1()     // Catch: java.io.IOException -> L1d
            goto Lf
        L29:
            r2.K2()     // Catch: java.io.IOException -> L1d
            r0 = 0
        L2d:
            r1 = 0
            r2.B = r1
            r2.C = r1
            java.io.Writer r1 = r2.f54994x
            if (r1 == 0) goto L65
            ko.f r1 = r2.f54956k     // Catch: java.lang.RuntimeException -> L55 java.io.IOException -> L57
            boolean r1 = r1.k()     // Catch: java.lang.RuntimeException -> L55 java.io.IOException -> L57
            if (r1 != 0) goto L59
            com.fasterxml.jackson.core.e$b r1 = com.fasterxml.jackson.core.e.b.AUTO_CLOSE_TARGET     // Catch: java.lang.RuntimeException -> L55 java.io.IOException -> L57
            boolean r1 = r2.b0(r1)     // Catch: java.lang.RuntimeException -> L55 java.io.IOException -> L57
            if (r1 == 0) goto L47
            goto L59
        L47:
            com.fasterxml.jackson.core.e$b r1 = com.fasterxml.jackson.core.e.b.FLUSH_PASSED_TO_STREAM     // Catch: java.lang.RuntimeException -> L55 java.io.IOException -> L57
            boolean r1 = r2.b0(r1)     // Catch: java.lang.RuntimeException -> L55 java.io.IOException -> L57
            if (r1 == 0) goto L65
            java.io.Writer r1 = r2.f54994x     // Catch: java.lang.RuntimeException -> L55 java.io.IOException -> L57
            r1.flush()     // Catch: java.lang.RuntimeException -> L55 java.io.IOException -> L57
            goto L65
        L55:
            r1 = move-exception
            goto L5f
        L57:
            r1 = move-exception
            goto L5f
        L59:
            java.io.Writer r1 = r2.f54994x     // Catch: java.lang.RuntimeException -> L55 java.io.IOException -> L57
            r1.close()     // Catch: java.lang.RuntimeException -> L55 java.io.IOException -> L57
            goto L65
        L5f:
            if (r0 == 0) goto L64
            r1.addSuppressed(r0)
        L64:
            throw r1
        L65:
            r2.O2()
            if (r0 != 0) goto L6b
            return
        L6b:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: no.g.close():void");
    }

    @Override // com.fasterxml.jackson.core.e
    public void d1() throws IOException {
        if (!this.f42424h.g()) {
            e("Current context not Array but " + this.f42424h.k());
        }
        k kVar = this.f14811a;
        if (kVar != null) {
            kVar.g(this, this.f42424h.d());
        } else {
            if (this.C >= this.D) {
                K2();
            }
            char[] cArr = this.A;
            int i11 = this.C;
            this.C = i11 + 1;
            cArr[i11] = ']';
        }
        this.f42424h = this.f42424h.m();
    }

    @Override // com.fasterxml.jackson.core.e
    public void d2(short s11) throws IOException {
        F2("write a number");
        if (this.f42423g) {
            c3(s11);
            return;
        }
        if (this.C + 6 >= this.D) {
            K2();
        }
        this.C = i.j(s11, this.A, this.C);
    }

    @Override // com.fasterxml.jackson.core.e, java.io.Flushable
    public void flush() throws IOException {
        K2();
        if (this.f54994x == null || !b0(e.b.FLUSH_PASSED_TO_STREAM)) {
            return;
        }
        this.f54994x.flush();
    }

    @Override // com.fasterxml.jackson.core.e
    public void h2(char c11) throws IOException {
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i11 = this.C;
        this.C = i11 + 1;
        cArr[i11] = c11;
    }

    @Override // com.fasterxml.jackson.core.e
    public void i2(l lVar) throws IOException {
        int iC = lVar.c(this.A, this.C);
        if (iC < 0) {
            j2(lVar.getValue());
        } else {
            this.C += iC;
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public void j2(String str) throws IOException {
        int length = str.length();
        int i11 = this.D - this.C;
        if (i11 == 0) {
            K2();
            i11 = this.D - this.C;
        }
        if (i11 < length) {
            m3(str);
        } else {
            str.getChars(0, length, this.A, this.C);
            this.C += length;
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public void k2(char[] cArr, int i11, int i12) throws IOException {
        D2(cArr, i11, i12);
        if (i12 >= 32) {
            K2();
            this.f54994x.write(cArr, i11, i12);
        } else {
            if (i12 > this.D - this.C) {
                K2();
            }
            System.arraycopy(cArr, i11, this.A, this.C, i12);
            this.C += i12;
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public void n2() throws IOException {
        F2("start an array");
        this.f42424h = this.f42424h.n();
        k kVar = this.f14811a;
        if (kVar != null) {
            kVar.k(this);
            return;
        }
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i11 = this.C;
        this.C = i11 + 1;
        cArr[i11] = '[';
    }

    @Override // com.fasterxml.jackson.core.e
    public void p2(Object obj) throws IOException {
        F2("start an array");
        this.f42424h = this.f42424h.o(obj);
        k kVar = this.f14811a;
        if (kVar != null) {
            kVar.k(this);
            return;
        }
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i11 = this.C;
        this.C = i11 + 1;
        cArr[i11] = '[';
    }

    @Override // com.fasterxml.jackson.core.e
    public void q2(Object obj, int i11) throws IOException {
        F2("start an array");
        this.f42424h = this.f42424h.o(obj);
        k kVar = this.f14811a;
        if (kVar != null) {
            kVar.k(this);
            return;
        }
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i12 = this.C;
        this.C = i12 + 1;
        cArr[i12] = '[';
    }

    @Override // com.fasterxml.jackson.core.e
    public void r2() throws IOException {
        F2("start an object");
        this.f42424h = this.f42424h.p();
        k kVar = this.f14811a;
        if (kVar != null) {
            kVar.a(this);
            return;
        }
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i11 = this.C;
        this.C = i11 + 1;
        cArr[i11] = '{';
    }

    @Override // com.fasterxml.jackson.core.e
    public void s2(Object obj) throws IOException {
        F2("start an object");
        this.f42424h = this.f42424h.q(obj);
        k kVar = this.f14811a;
        if (kVar != null) {
            kVar.a(this);
            return;
        }
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i11 = this.C;
        this.C = i11 + 1;
        cArr[i11] = '{';
    }

    @Override // com.fasterxml.jackson.core.e
    public void t2(Object obj, int i11) throws IOException {
        s2(obj);
    }

    @Override // com.fasterxml.jackson.core.e
    public void u2(l lVar) throws IOException {
        F2("write a string");
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i11 = this.C;
        int i12 = i11 + 1;
        this.C = i12;
        cArr[i11] = this.f54995y;
        int iA = lVar.a(cArr, i12);
        if (iA < 0) {
            i3(lVar);
            return;
        }
        int i13 = this.C + iA;
        this.C = i13;
        if (i13 >= this.D) {
            K2();
        }
        char[] cArr2 = this.A;
        int i14 = this.C;
        this.C = i14 + 1;
        cArr2[i14] = this.f54995y;
    }

    @Override // com.fasterxml.jackson.core.e
    public void v2(String str) throws IOException {
        F2("write a string");
        if (str == null) {
            W2();
            return;
        }
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr = this.A;
        int i11 = this.C;
        this.C = i11 + 1;
        cArr[i11] = this.f54995y;
        f3(str);
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr2 = this.A;
        int i12 = this.C;
        this.C = i12 + 1;
        cArr2[i12] = this.f54995y;
    }

    @Override // com.fasterxml.jackson.core.e
    public void w2(char[] cArr, int i11, int i12) throws IOException {
        F2("write a string");
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr2 = this.A;
        int i13 = this.C;
        this.C = i13 + 1;
        cArr2[i13] = this.f54995y;
        g3(cArr, i11, i12);
        if (this.C >= this.D) {
            K2();
        }
        char[] cArr3 = this.A;
        int i14 = this.C;
        this.C = i14 + 1;
        cArr3[i14] = this.f54995y;
    }
}
