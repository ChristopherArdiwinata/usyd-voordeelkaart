package h20;

import java.io.IOException;

/* JADX INFO: compiled from: CCITTFaxFilter.java */
/* JADX INFO: loaded from: classes5.dex */
final class e extends j {
    e() {
    }

    private void d(byte[] bArr) {
        int length = bArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            bArr[i11] = (byte) ((~bArr[i11]) & 255);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    @Override // h20.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public h20.i a(java.io.InputStream r18, java.io.OutputStream r19, g20.d r20, int r21) throws java.io.IOException {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r20
            r3 = r21
            g20.d r3 = r0.c(r2, r3)
            g20.i r4 = g20.i.f31091t3
            r5 = 1728(0x6c0, float:2.421E-42)
            int r8 = r3.c2(r4, r5)
            g20.i r4 = g20.i.f31054p9
            r5 = 0
            int r4 = r3.c2(r4, r5)
            g20.i r6 = g20.i.P5
            g20.i r7 = g20.i.N5
            int r6 = r2.d2(r6, r7, r5)
            if (r4 <= 0) goto L28
            if (r6 <= 0) goto L28
            goto L2c
        L28:
            int r6 = java.lang.Math.max(r4, r6)
        L2c:
            g20.i r4 = g20.i.f31136x6
            int r4 = r3.c2(r4, r5)
            g20.i r7 = g20.i.M4
            boolean r12 = r3.W0(r7, r5)
            int r7 = r8 + 7
            int r7 = r7 / 8
            int r7 = r7 * r6
            byte[] r13 = new byte[r7]
            r9 = 0
            if (r4 != 0) goto L91
            r4 = 20
            byte[] r11 = new byte[r4]
            int r14 = r1.read(r11)
            java.io.PushbackInputStream r15 = new java.io.PushbackInputStream
            r15.<init>(r1, r4)
            r15.unread(r11, r5, r14)
            r1 = r11[r5]
            r4 = 1
            r21 = 4
            if (r1 != 0) goto L65
            r6 = r11[r4]
            int r7 = r6 >> 4
            if (r7 == r4) goto L63
            if (r6 == r4) goto L63
            goto L65
        L63:
            r6 = 3
            goto L8d
        L65:
            int r1 = r1 << 8
            r6 = r11[r4]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r6
            int r1 = r1 >> 4
            short r1 = (short) r1
            r6 = 12
        L71:
            int r7 = r14 * 8
            if (r6 >= r7) goto L8b
            int r1 = r1 << r4
            int r7 = r6 / 8
            r7 = r11[r7]
            int r16 = r6 % 8
            int r16 = 7 - r16
            int r7 = r7 >> r16
            r7 = r7 & r4
            int r1 = r1 + r7
            short r1 = (short) r1
            r7 = r1 & 4095(0xfff, float:5.738E-42)
            if (r7 != r4) goto L88
            goto L63
        L88:
            int r6 = r6 + 1
            goto L71
        L8b:
            r1 = 2
            r6 = r1
        L8d:
            r10 = r9
            r7 = r15
            r9 = r6
            goto L9f
        L91:
            r21 = 4
            if (r4 <= 0) goto L9b
            r9 = 1
            r7 = r1
            r10 = r9
            r9 = 3
            goto L9f
        L9b:
            r7 = r1
            r10 = r9
            r9 = r21
        L9f:
            h20.d r6 = new h20.d
            r6.<init>(r7, r8, r9, r10, r12)
            r0.e(r6, r13)
            g20.i r1 = g20.i.f31058q2
            boolean r1 = r3.W0(r1, r5)
            if (r1 != 0) goto Lb2
            r0.d(r13)
        Lb2:
            r1 = r19
            r1.write(r13)
            h20.i r1 = new h20.i
            r1.<init>(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: h20.e.a(java.io.InputStream, java.io.OutputStream, g20.d, int):h20.i");
    }

    void e(d dVar, byte[] bArr) throws IOException {
        int i11 = 0;
        do {
            int i12 = dVar.read(bArr, i11, bArr.length - i11);
            if (i12 <= -1) {
                return;
            } else {
                i11 += i12;
            }
        } while (i11 < bArr.length);
    }
}
