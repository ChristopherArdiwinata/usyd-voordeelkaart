package qh0;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes6.dex */
class c extends SecureRandom {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f63215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f63216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f63217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private cg0.j f63218d;

    public c(byte[] bArr, cg0.j jVar) {
        this.f63215a = bArr;
        this.f63218d = jVar;
        c(256);
    }

    private void a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[48];
        for (int i11 = 0; i11 < 3; i11++) {
            int i12 = 15;
            while (true) {
                if (i12 >= 0) {
                    byte b11 = bArr3[i12];
                    if ((b11 & 255) != 255) {
                        bArr3[i12] = (byte) (b11 + 1);
                        break;
                    } else {
                        bArr3[i12] = 0;
                        i12--;
                    }
                }
            }
            b(bArr2, bArr3, bArr4, i11 * 16);
        }
        if (bArr != null) {
            for (int i13 = 0; i13 < 48; i13++) {
                bArr4[i13] = (byte) (bArr4[i13] ^ bArr[i13]);
            }
        }
        System.arraycopy(bArr4, 0, bArr2, 0, bArr2.length);
        System.arraycopy(bArr4, 32, bArr3, 0, bArr3.length);
    }

    private void b(byte[] bArr, byte[] bArr2, byte[] bArr3, int i11) {
        try {
            fg0.a aVar = new fg0.a();
            aVar.i(true, new hg0.f(bArr));
            for (int i12 = 0; i12 != bArr2.length; i12 += 16) {
                aVar.l(bArr2, i12, bArr3, i11 + i12);
            }
        } catch (Throwable th2) {
            throw new IllegalStateException("drbg failure: " + th2.getMessage(), th2);
        }
    }

    private void c(int i11) {
        byte[] bArr = this.f63215a;
        if (bArr.length >= 48) {
            d(bArr, i11);
        } else {
            d(ti0.a.h(this.f63215a, i.g(this.f63218d, bArr, 48 - bArr.length)), i11);
        }
    }

    private void d(byte[] bArr, int i11) {
        byte[] bArr2 = new byte[48];
        System.arraycopy(bArr, 0, bArr2, 0, 48);
        byte[] bArr3 = new byte[32];
        this.f63216b = bArr3;
        byte[] bArr4 = new byte[16];
        this.f63217c = bArr4;
        a(bArr2, bArr3, bArr4);
    }

    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int length = bArr.length;
        int i11 = 0;
        while (length > 0) {
            int i12 = 15;
            while (true) {
                if (i12 < 0) {
                    break;
                }
                byte[] bArr3 = this.f63217c;
                byte b11 = bArr3[i12];
                if ((b11 & 255) != 255) {
                    bArr3[i12] = (byte) (b11 + 1);
                    break;
                } else {
                    bArr3[i12] = 0;
                    i12--;
                }
            }
            b(this.f63216b, this.f63217c, bArr2, 0);
            if (length > 15) {
                System.arraycopy(bArr2, 0, bArr, i11, 16);
                i11 += 16;
                length -= 16;
            } else {
                System.arraycopy(bArr2, 0, bArr, i11, length);
                length = 0;
            }
        }
        a(null, this.f63216b, this.f63217c);
    }
}
