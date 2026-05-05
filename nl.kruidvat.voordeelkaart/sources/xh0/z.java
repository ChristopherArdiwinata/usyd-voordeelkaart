package xh0;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class z extends p implements ti0.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f87579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f87580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f87581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f87582f;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x f87583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f87584b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f87585c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f87586d = null;

        public b(x xVar) {
            this.f87583a = xVar;
        }

        public z e() {
            return new z(this);
        }

        public b f(byte[] bArr) {
            this.f87586d = a0.c(bArr);
            return this;
        }

        public b g(byte[] bArr) {
            this.f87585c = a0.c(bArr);
            return this;
        }

        public b h(byte[] bArr) {
            this.f87584b = a0.c(bArr);
            return this;
        }
    }

    private z(b bVar) {
        super(false, bVar.f87583a.f());
        x xVar = bVar.f87583a;
        this.f87579c = xVar;
        if (xVar == null) {
            throw new NullPointerException("params == null");
        }
        int iH = xVar.h();
        byte[] bArr = bVar.f87586d;
        if (bArr != null) {
            if (bArr.length == iH + iH) {
                this.f87580d = 0;
                this.f87581e = a0.g(bArr, 0, iH);
                this.f87582f = a0.g(bArr, iH, iH);
                return;
            } else {
                if (bArr.length != iH + 4 + iH) {
                    throw new IllegalArgumentException("public key has wrong size");
                }
                this.f87580d = ti0.g.a(bArr, 0);
                this.f87581e = a0.g(bArr, 4, iH);
                this.f87582f = a0.g(bArr, 4 + iH, iH);
                return;
            }
        }
        if (xVar.e() != null) {
            this.f87580d = xVar.e().a();
        } else {
            this.f87580d = 0;
        }
        byte[] bArr2 = bVar.f87584b;
        if (bArr2 == null) {
            this.f87581e = new byte[iH];
        } else {
            if (bArr2.length != iH) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.f87581e = bArr2;
        }
        byte[] bArr3 = bVar.f87585c;
        if (bArr3 == null) {
            this.f87582f = new byte[iH];
        } else {
            if (bArr3.length != iH) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.f87582f = bArr3;
        }
    }

    public x c() {
        return this.f87579c;
    }

    public byte[] d() {
        return a0.c(this.f87582f);
    }

    public byte[] e() {
        return a0.c(this.f87581e);
    }

    public byte[] f() {
        byte[] bArr;
        int iH = this.f87579c.h();
        int i11 = this.f87580d;
        int i12 = 0;
        if (i11 != 0) {
            bArr = new byte[iH + 4 + iH];
            ti0.g.c(i11, bArr, 0);
            i12 = 4;
        } else {
            bArr = new byte[iH + iH];
        }
        a0.e(bArr, this.f87581e, i12);
        a0.e(bArr, this.f87582f, i12 + iH);
        return bArr;
    }

    @Override // ti0.c
    public byte[] getEncoded() throws IOException {
        return f();
    }
}
