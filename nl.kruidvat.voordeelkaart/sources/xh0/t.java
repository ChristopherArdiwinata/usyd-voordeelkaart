package xh0;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends q implements ti0.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f87545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f87546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f87547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f87548f;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f87549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f87550b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f87551c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f87552d = null;

        public b(r rVar) {
            this.f87549a = rVar;
        }

        public t e() {
            return new t(this);
        }

        public b f(byte[] bArr) {
            this.f87552d = a0.c(bArr);
            return this;
        }

        public b g(byte[] bArr) {
            this.f87551c = a0.c(bArr);
            return this;
        }

        public b h(byte[] bArr) {
            this.f87550b = a0.c(bArr);
            return this;
        }
    }

    private t(b bVar) {
        super(false, bVar.f87549a.e());
        r rVar = bVar.f87549a;
        this.f87545c = rVar;
        if (rVar == null) {
            throw new NullPointerException("params == null");
        }
        int iF = rVar.f();
        byte[] bArr = bVar.f87552d;
        if (bArr != null) {
            if (bArr.length == iF + iF) {
                this.f87546d = 0;
                this.f87547e = a0.g(bArr, 0, iF);
                this.f87548f = a0.g(bArr, iF, iF);
                return;
            } else {
                if (bArr.length != iF + 4 + iF) {
                    throw new IllegalArgumentException("public key has wrong size");
                }
                this.f87546d = ti0.g.a(bArr, 0);
                this.f87547e = a0.g(bArr, 4, iF);
                this.f87548f = a0.g(bArr, 4 + iF, iF);
                return;
            }
        }
        if (rVar.d() != null) {
            this.f87546d = rVar.d().a();
        } else {
            this.f87546d = 0;
        }
        byte[] bArr2 = bVar.f87550b;
        if (bArr2 == null) {
            this.f87547e = new byte[iF];
        } else {
            if (bArr2.length != iF) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.f87547e = bArr2;
        }
        byte[] bArr3 = bVar.f87551c;
        if (bArr3 == null) {
            this.f87548f = new byte[iF];
        } else {
            if (bArr3.length != iF) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.f87548f = bArr3;
        }
    }

    public r c() {
        return this.f87545c;
    }

    public byte[] d() {
        return a0.c(this.f87548f);
    }

    public byte[] e() {
        return a0.c(this.f87547e);
    }

    public byte[] f() {
        byte[] bArr;
        int iF = this.f87545c.f();
        int i11 = this.f87546d;
        int i12 = 0;
        if (i11 != 0) {
            bArr = new byte[iF + 4 + iF];
            ti0.g.c(i11, bArr, 0);
            i12 = 4;
        } else {
            bArr = new byte[iF + iF];
        }
        a0.e(bArr, this.f87547e, i12);
        a0.e(bArr, this.f87548f, i12 + iF);
        return bArr;
    }

    @Override // ti0.c
    public byte[] getEncoded() throws IOException {
        return f();
    }
}
