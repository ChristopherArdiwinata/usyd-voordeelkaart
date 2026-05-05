package xh0;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends q implements ti0.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f87528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f87529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f87530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f87531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f87532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile long f87533h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile xh0.b f87534i;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f87535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f87536b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f87537c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f87538d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f87539e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte[] f87540f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f87541g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private xh0.b f87542h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte[] f87543i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private x f87544j = null;

        public b(r rVar) {
            this.f87535a = rVar;
        }

        public s k() {
            return new s(this);
        }

        public b l(xh0.b bVar) {
            if (bVar.b() == 0) {
                this.f87542h = new xh0.b(bVar, (1 << this.f87535a.a()) - 1);
                return this;
            }
            this.f87542h = bVar;
            return this;
        }

        public b m(long j11) {
            this.f87536b = j11;
            return this;
        }

        public b n(long j11) {
            this.f87537c = j11;
            return this;
        }

        public b o(byte[] bArr) {
            this.f87540f = a0.c(bArr);
            return this;
        }

        public b p(byte[] bArr) {
            this.f87541g = a0.c(bArr);
            return this;
        }

        public b q(byte[] bArr) {
            this.f87539e = a0.c(bArr);
            return this;
        }

        public b r(byte[] bArr) {
            this.f87538d = a0.c(bArr);
            return this;
        }
    }

    private s(b bVar) {
        super(true, bVar.f87535a.e());
        r rVar = bVar.f87535a;
        this.f87528c = rVar;
        if (rVar == null) {
            throw new NullPointerException("params == null");
        }
        int iF = rVar.f();
        byte[] bArr = bVar.f87543i;
        if (bArr != null) {
            if (bVar.f87544j == null) {
                throw new NullPointerException("xmss == null");
            }
            int iA = rVar.a();
            int i11 = (iA + 7) / 8;
            this.f87533h = a0.a(bArr, 0, i11);
            if (!a0.l(iA, this.f87533h)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.f87529d = a0.g(bArr, i11, iF);
            int i12 = i11 + iF;
            this.f87530e = a0.g(bArr, i12, iF);
            int i13 = i12 + iF;
            this.f87531f = a0.g(bArr, i13, iF);
            int i14 = i13 + iF;
            this.f87532g = a0.g(bArr, i14, iF);
            int i15 = i14 + iF;
            try {
                this.f87534i = ((xh0.b) a0.f(a0.g(bArr, i15, bArr.length - i15), xh0.b.class)).f(bVar.f87544j.g());
                return;
            } catch (IOException e11) {
                throw new IllegalArgumentException(e11.getMessage(), e11);
            } catch (ClassNotFoundException e12) {
                throw new IllegalArgumentException(e12.getMessage(), e12);
            }
        }
        this.f87533h = bVar.f87536b;
        byte[] bArr2 = bVar.f87538d;
        if (bArr2 == null) {
            this.f87529d = new byte[iF];
        } else {
            if (bArr2.length != iF) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f87529d = bArr2;
        }
        byte[] bArr3 = bVar.f87539e;
        if (bArr3 == null) {
            this.f87530e = new byte[iF];
        } else {
            if (bArr3.length != iF) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f87530e = bArr3;
        }
        byte[] bArr4 = bVar.f87540f;
        if (bArr4 == null) {
            this.f87531f = new byte[iF];
        } else {
            if (bArr4.length != iF) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f87531f = bArr4;
        }
        byte[] bArr5 = bVar.f87541g;
        if (bArr5 == null) {
            this.f87532g = new byte[iF];
        } else {
            if (bArr5.length != iF) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f87532g = bArr5;
        }
        xh0.b bVar2 = bVar.f87542h;
        if (bVar2 != null) {
            this.f87534i = bVar2;
        } else {
            if (!a0.l(rVar.a(), bVar.f87536b) || bArr4 == null || bArr2 == null) {
                bVar2 = new xh0.b(bVar.f87537c + 1);
                this.f87534i = bVar2;
            } else {
                this.f87534i = new xh0.b(rVar, bVar.f87536b, bArr4, bArr2);
            }
        }
        if (bVar.f87537c >= 0 && bVar.f87537c != this.f87534i.b()) {
            throw new IllegalArgumentException("maxIndex set but not reflected in state");
        }
    }

    public r c() {
        return this.f87528c;
    }

    public byte[] d() {
        byte[] bArrH;
        synchronized (this) {
            try {
                int iF = this.f87528c.f();
                int iA = (this.f87528c.a() + 7) / 8;
                byte[] bArr = new byte[iA + iF + iF + iF + iF];
                a0.e(bArr, a0.q(this.f87533h, iA), 0);
                a0.e(bArr, this.f87529d, iA);
                int i11 = iA + iF;
                a0.e(bArr, this.f87530e, i11);
                int i12 = i11 + iF;
                a0.e(bArr, this.f87531f, i12);
                a0.e(bArr, this.f87532g, i12 + iF);
                try {
                    bArrH = ti0.a.h(bArr, a0.p(this.f87534i));
                } catch (IOException e11) {
                    throw new IllegalStateException("error serializing bds state: " + e11.getMessage(), e11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrH;
    }

    @Override // ti0.c
    public byte[] getEncoded() throws IOException {
        byte[] bArrD;
        synchronized (this) {
            bArrD = d();
        }
        return bArrD;
    }
}
