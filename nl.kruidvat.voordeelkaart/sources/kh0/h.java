package kh0;

import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;

/* JADX INFO: loaded from: classes6.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f44725b = new int[256];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f44726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f44727d;

    public h(a aVar) {
        this.f44726c = aVar;
        n nVarA = aVar.a();
        this.f44727d = nVarA;
        int i11 = nVarA.f44731a;
        this.f44724a = (i11 + 767) / i11;
    }

    private static int q(h hVar, int i11, int i12, byte[] bArr, int i13, int i14) {
        int i15 = 0;
        int i16 = 0;
        while (i15 < i12 && i16 < i13) {
            byte b11 = bArr[i16];
            int i17 = b11 & 15;
            i16++;
            int i18 = (b11 & 255) >> 4;
            if (i14 == 2) {
                if (i17 < 15) {
                    hVar.s(i11 + i15, 2 - (i17 - (((i17 * OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED) >> 10) * 5)));
                    i15++;
                }
                if (i18 < 15 && i15 < i12) {
                    hVar.s(i11 + i15, 2 - (i18 - (((i18 * OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED) >> 10) * 5)));
                    i15++;
                }
            } else if (i14 == 4) {
                if (i17 < 9) {
                    hVar.s(i11 + i15, 4 - i17);
                    i15++;
                }
                if (i18 < 9 && i15 < i12) {
                    hVar.s(i11 + i15, 4 - i18);
                    i15++;
                }
            }
        }
        return i15;
    }

    private static int r(h hVar, int i11, int i12, byte[] bArr, int i13) {
        int i14 = 0;
        int i15 = 0;
        while (i14 < i12 && i15 + 3 <= i13) {
            int i16 = i15 + 2;
            int i17 = ((bArr[i15 + 1] & 255) << 8) | (bArr[i15] & 255);
            i15 += 3;
            int i18 = (i17 | ((bArr[i16] & 255) << 16)) & 8388607;
            if (i18 < 8380417) {
                hVar.s(i11 + i14, i18);
                i14++;
            }
        }
        return i14;
    }

    public void a(h hVar) {
        for (int i11 = 0; i11 < 256; i11++) {
            s(i11, d(i11) + hVar.d(i11));
        }
    }

    public void b() {
        for (int i11 = 0; i11 < 256; i11++) {
            s(i11, l.a(d(i11)));
        }
    }

    void c(h hVar) {
        System.arraycopy(this.f44725b, 0, hVar.f44725b, 0, 256);
    }

    public int d(int i11) {
        return this.f44725b[i11];
    }

    public int[] e() {
        return this.f44725b;
    }

    public void f() {
        t(f.a(e()));
    }

    public void g(j jVar, j jVar2) {
        h hVar = new h(this.f44726c);
        h(jVar.b(0), jVar2.b(0));
        for (int i11 = 1; i11 < this.f44726c.g(); i11++) {
            hVar.h(jVar.b(i11), jVar2.b(i11));
            a(hVar);
        }
    }

    public void h(h hVar, h hVar2) {
        for (int i11 = 0; i11 < 256; i11++) {
            s(i11, l.b(((long) hVar.d(i11)) * ((long) hVar2.d(i11))));
        }
    }

    public byte[] i(byte[] bArr, int i11) {
        byte[] bArr2 = new byte[8];
        if (this.f44726c.e() == 2) {
            for (int i12 = 0; i12 < 32; i12++) {
                int i13 = i12 * 8;
                bArr2[0] = (byte) (this.f44726c.e() - d(i13));
                bArr2[1] = (byte) (this.f44726c.e() - d(i13 + 1));
                bArr2[2] = (byte) (this.f44726c.e() - d(i13 + 2));
                bArr2[3] = (byte) (this.f44726c.e() - d(i13 + 3));
                bArr2[4] = (byte) (this.f44726c.e() - d(i13 + 4));
                bArr2[5] = (byte) (this.f44726c.e() - d(i13 + 5));
                bArr2[6] = (byte) (this.f44726c.e() - d(i13 + 6));
                bArr2[7] = (byte) (this.f44726c.e() - d(i13 + 7));
                int i14 = (i12 * 3) + i11;
                bArr[i14] = (byte) (bArr2[0] | (bArr2[1] << 3) | (bArr2[2] << 6));
                bArr[i14 + 1] = (byte) ((bArr2[3] << 1) | (bArr2[2] >> 2) | (bArr2[4] << 4) | (bArr2[5] << 7));
                bArr[i14 + 2] = (byte) ((bArr2[5] >> 1) | (bArr2[6] << 2) | (bArr2[7] << 5));
            }
        } else {
            if (this.f44726c.e() != 4) {
                throw new RuntimeException("Eta needs to be 2 or 4!");
            }
            for (int i15 = 0; i15 < 128; i15++) {
                int i16 = i15 * 2;
                bArr2[0] = (byte) (this.f44726c.e() - d(i16));
                byte bE = (byte) (this.f44726c.e() - d(i16 + 1));
                bArr2[1] = bE;
                bArr[i11 + i15] = (byte) ((bE << 4) | bArr2[0]);
            }
        }
        return bArr;
    }

    public void j(byte[] bArr, int i11) {
        int iE = this.f44726c.e();
        int i12 = 0;
        if (this.f44726c.e() != 2) {
            if (this.f44726c.e() == 4) {
                while (i12 < 128) {
                    int i13 = i12 * 2;
                    int i14 = i11 + i12;
                    s(i13, bArr[i14] & 15);
                    int i15 = i13 + 1;
                    s(i15, (bArr[i14] & 255) >> 4);
                    s(i13, iE - d(i13));
                    s(i15, iE - d(i15));
                    i12++;
                }
                return;
            }
            return;
        }
        while (i12 < 32) {
            int i16 = (i12 * 3) + i11;
            int i17 = i12 * 8;
            s(i17, bArr[i16] & 7);
            int i18 = i17 + 1;
            s(i18, ((bArr[i16] & 255) >> 3) & 7);
            int i19 = i17 + 2;
            int i21 = i16 + 1;
            s(i19, ((bArr[i16] & 255) >> 6) | (((bArr[i21] & 255) << 2) & 7));
            int i22 = i17 + 3;
            s(i22, ((bArr[i21] & 255) >> 1) & 7);
            int i23 = i17 + 4;
            s(i23, ((bArr[i21] & 255) >> 4) & 7);
            int i24 = i17 + 5;
            int i25 = i16 + 2;
            s(i24, ((bArr[i21] & 255) >> 7) | (((bArr[i25] & 255) << 1) & 7));
            int i26 = i17 + 6;
            s(i26, ((bArr[i25] & 255) >> 2) & 7);
            int i27 = i17 + 7;
            s(i27, ((bArr[i25] & 255) >> 5) & 7);
            s(i17, iE - d(i17));
            s(i18, iE - d(i18));
            s(i19, iE - d(i19));
            s(i22, iE - d(i22));
            s(i23, iE - d(i23));
            s(i24, iE - d(i24));
            s(i26, iE - d(i26));
            s(i27, iE - d(i27));
            i12++;
        }
    }

    public void k() {
        t(f.b(this.f44725b));
    }

    public byte[] l(byte[] bArr, int i11) {
        for (int i12 = 0; i12 < 32; i12++) {
            int i13 = i12 * 8;
            int[] iArr = {4096 - d(i13), 4096 - d(i13 + 1), 4096 - d(i13 + 2), 4096 - d(i13 + 3), 4096 - d(i13 + 4), 4096 - d(i13 + 5), 4096 - d(i13 + 6), 4096 - d(i13 + 7)};
            int i14 = (i12 * 13) + i11;
            int i15 = iArr[0];
            bArr[i14] = (byte) i15;
            int i16 = i14 + 1;
            byte b11 = (byte) (i15 >> 8);
            bArr[i16] = b11;
            int i17 = iArr[1];
            bArr[i16] = (byte) (b11 | ((byte) (i17 << 5)));
            bArr[i14 + 2] = (byte) (i17 >> 3);
            int i18 = i14 + 3;
            byte b12 = (byte) (i17 >> 11);
            bArr[i18] = b12;
            int i19 = iArr[2];
            bArr[i18] = (byte) (b12 | ((byte) (i19 << 2)));
            int i21 = i14 + 4;
            byte b13 = (byte) (i19 >> 6);
            bArr[i21] = b13;
            int i22 = iArr[3];
            bArr[i21] = (byte) (b13 | ((byte) (i22 << 7)));
            bArr[i14 + 5] = (byte) (i22 >> 1);
            int i23 = i14 + 6;
            byte b14 = (byte) (i22 >> 9);
            bArr[i23] = b14;
            int i24 = iArr[4];
            bArr[i23] = (byte) (b14 | ((byte) (i24 << 4)));
            bArr[i14 + 7] = (byte) (i24 >> 4);
            int i25 = i14 + 8;
            byte b15 = (byte) (i24 >> 12);
            bArr[i25] = b15;
            int i26 = iArr[5];
            bArr[i25] = (byte) (b15 | ((byte) (i26 << 1)));
            int i27 = i14 + 9;
            byte b16 = (byte) (i26 >> 7);
            bArr[i27] = b16;
            int i28 = iArr[6];
            bArr[i27] = (byte) (b16 | ((byte) (i28 << 6)));
            bArr[i14 + 10] = (byte) (i28 >> 2);
            int i29 = i14 + 11;
            byte b17 = (byte) (i28 >> 10);
            bArr[i29] = b17;
            int i31 = iArr[7];
            bArr[i29] = (byte) (((byte) (i31 << 3)) | b17);
            bArr[i14 + 12] = (byte) (i31 >> 5);
        }
        return bArr;
    }

    public void m(byte[] bArr, int i11) {
        for (int i12 = 0; i12 < 32; i12++) {
            int i13 = (i12 * 13) + i11;
            int i14 = i12 * 8;
            int i15 = i13 + 1;
            s(i14, ((bArr[i13] & 255) | ((bArr[i15] & 255) << 8)) & 8191);
            int i16 = i14 + 1;
            int i17 = i13 + 3;
            s(i16, (((bArr[i15] & 255) >> 5) | ((bArr[i13 + 2] & 255) << 3) | ((bArr[i17] & 255) << 11)) & 8191);
            int i18 = i14 + 2;
            int i19 = i13 + 4;
            s(i18, (((bArr[i17] & 255) >> 2) | ((bArr[i19] & 255) << 6)) & 8191);
            int i21 = i14 + 3;
            int i22 = i13 + 6;
            s(i21, (((bArr[i19] & 255) >> 7) | ((bArr[i13 + 5] & 255) << 1) | ((bArr[i22] & 255) << 9)) & 8191);
            int i23 = i14 + 4;
            int i24 = i13 + 8;
            s(i23, (((bArr[i22] & 255) >> 4) | ((bArr[i13 + 7] & 255) << 4) | ((bArr[i24] & 255) << 12)) & 8191);
            int i25 = i14 + 5;
            int i26 = i13 + 9;
            s(i25, (((bArr[i24] & 255) >> 1) | ((bArr[i26] & 255) << 7)) & 8191);
            int i27 = i14 + 6;
            int i28 = i13 + 11;
            s(i27, (((bArr[i26] & 255) >> 6) | ((bArr[i13 + 10] & 255) << 2) | ((bArr[i28] & 255) << 10)) & 8191);
            int i29 = i14 + 7;
            s(i29, (((bArr[i13 + 12] & 255) << 5) | ((bArr[i28] & 255) >> 3)) & 8191);
            s(i14, 4096 - d(i14));
            s(i16, 4096 - d(i16));
            s(i18, 4096 - d(i18));
            s(i21, 4096 - d(i21));
            s(i23, 4096 - d(i23));
            s(i25, 4096 - d(i25));
            s(i27, 4096 - d(i27));
            s(i29, 4096 - d(i29));
        }
    }

    public byte[] n() {
        byte[] bArr = new byte[320];
        for (int i11 = 0; i11 < 64; i11++) {
            int i12 = i11 * 5;
            int[] iArr = this.f44725b;
            int i13 = i11 * 4;
            int i14 = iArr[i13];
            bArr[i12] = (byte) i14;
            int i15 = iArr[i13 + 1];
            bArr[i12 + 1] = (byte) ((i14 >> 8) | (i15 << 2));
            int i16 = i15 >> 6;
            int i17 = iArr[i13 + 2];
            bArr[i12 + 2] = (byte) (i16 | (i17 << 4));
            int i18 = iArr[i13 + 3];
            bArr[i12 + 3] = (byte) ((i18 << 6) | (i17 >> 4));
            bArr[i12 + 4] = (byte) (i18 >> 2);
        }
        return bArr;
    }

    public void o(h hVar) {
        for (int i11 = 0; i11 < 256; i11++) {
            int[] iArrA = m.a(d(i11));
            s(i11, iArrA[0]);
            hVar.s(i11, iArrA[1]);
        }
    }

    public void p() {
        for (int i11 = 0; i11 < 256; i11++) {
            s(i11, l.c(d(i11)));
        }
    }

    public void s(int i11, int i12) {
        this.f44725b[i11] = i12;
    }

    public void t(int[] iArr) {
        this.f44725b = iArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        int i11 = 0;
        while (true) {
            int[] iArr = this.f44725b;
            if (i11 >= iArr.length) {
                stringBuffer.append("]");
                return stringBuffer.toString();
            }
            stringBuffer.append(iArr[i11]);
            if (i11 != this.f44725b.length - 1) {
                stringBuffer.append(", ");
            }
            i11++;
        }
    }

    public void u(byte[] bArr, short s11) {
        int i11 = this.f44724a;
        n nVar = this.f44727d;
        int i12 = i11 * nVar.f44731a;
        byte[] bArr2 = new byte[i12 + 2];
        nVar.a(bArr, s11);
        this.f44727d.b(bArr2, 0, i12);
        int iR = r(this, 0, 256, bArr2, i12);
        while (iR < 256) {
            int i13 = i12 % 3;
            for (int i14 = 0; i14 < i13; i14++) {
                bArr2[i14] = bArr2[(i12 - i13) + i14];
            }
            n nVar2 = this.f44727d;
            nVar2.b(bArr2, i13, nVar2.f44731a);
            i12 = this.f44727d.f44731a + i13;
            iR += r(this, iR, 256 - iR, bArr2, i12);
        }
    }

    public void v(byte[] bArr, short s11) {
        int i11;
        int i12;
        int iE = this.f44726c.e();
        if (this.f44726c.e() == 2) {
            i11 = this.f44727d.f44732b;
            i12 = i11 + 135;
        } else {
            if (this.f44726c.e() != 4) {
                throw new RuntimeException("Wrong Dilithium Eta!");
            }
            i11 = this.f44727d.f44732b;
            i12 = i11 + 226;
        }
        int i13 = i12 / i11;
        n nVar = this.f44727d;
        int i14 = i13 * nVar.f44732b;
        byte[] bArr2 = new byte[i14];
        nVar.c(bArr, s11);
        this.f44727d.d(bArr2, 0, i14);
        h hVar = this;
        int iQ = q(hVar, 0, 256, bArr2, i14, iE);
        while (iQ < 256) {
            n nVar2 = hVar.f44727d;
            nVar2.d(bArr2, 0, nVar2.f44732b);
            iQ += q(hVar, iQ, 256 - iQ, bArr2, hVar.f44727d.f44732b, iE);
            hVar = this;
        }
    }
}
