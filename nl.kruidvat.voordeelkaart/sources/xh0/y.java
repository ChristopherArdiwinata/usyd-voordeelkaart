package xh0;

import java.io.IOException;
import xh0.j;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends p implements ti0.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f87564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f87565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f87566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f87567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f87568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile xh0.a f87569h;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x f87570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f87571b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f87572c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f87573d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f87574e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte[] f87575f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f87576g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private xh0.a f87577h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte[] f87578i = null;

        public b(x xVar) {
            this.f87570a = xVar;
        }

        public y j() {
            return new y(this);
        }

        public b k(xh0.a aVar) {
            this.f87577h = aVar;
            return this;
        }

        public b l(int i11) {
            this.f87571b = i11;
            return this;
        }

        public b m(int i11) {
            this.f87572c = i11;
            return this;
        }

        public b n(byte[] bArr) {
            this.f87575f = a0.c(bArr);
            return this;
        }

        public b o(byte[] bArr) {
            this.f87576g = a0.c(bArr);
            return this;
        }

        public b p(byte[] bArr) {
            this.f87574e = a0.c(bArr);
            return this;
        }

        public b q(byte[] bArr) {
            this.f87573d = a0.c(bArr);
            return this;
        }
    }

    private y(b bVar) {
        super(true, bVar.f87570a.f());
        x xVar = bVar.f87570a;
        this.f87564c = xVar;
        if (xVar == null) {
            throw new NullPointerException("params == null");
        }
        int iH = xVar.h();
        byte[] bArr = bVar.f87578i;
        if (bArr != null) {
            int iB = xVar.b();
            int iA = ti0.g.a(bArr, 0);
            if (!a0.l(iB, iA)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.f87565d = a0.g(bArr, 4, iH);
            int i11 = 4 + iH;
            this.f87566e = a0.g(bArr, i11, iH);
            int i12 = i11 + iH;
            this.f87567f = a0.g(bArr, i12, iH);
            int i13 = i12 + iH;
            this.f87568g = a0.g(bArr, i13, iH);
            int i14 = i13 + iH;
            try {
                xh0.a aVar = (xh0.a) a0.f(a0.g(bArr, i14, bArr.length - i14), xh0.a.class);
                if (aVar.b() != iA) {
                    throw new IllegalStateException("serialized BDS has wrong index");
                }
                this.f87569h = aVar.h(bVar.f87570a.g());
                return;
            } catch (IOException e11) {
                throw new IllegalArgumentException(e11.getMessage(), e11);
            } catch (ClassNotFoundException e12) {
                throw new IllegalArgumentException(e12.getMessage(), e12);
            }
        }
        byte[] bArr2 = bVar.f87573d;
        if (bArr2 == null) {
            this.f87565d = new byte[iH];
        } else {
            if (bArr2.length != iH) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f87565d = bArr2;
        }
        byte[] bArr3 = bVar.f87574e;
        if (bArr3 == null) {
            this.f87566e = new byte[iH];
        } else {
            if (bArr3.length != iH) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f87566e = bArr3;
        }
        byte[] bArr4 = bVar.f87575f;
        if (bArr4 == null) {
            this.f87567f = new byte[iH];
        } else {
            if (bArr4.length != iH) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f87567f = bArr4;
        }
        byte[] bArr5 = bVar.f87576g;
        if (bArr5 == null) {
            this.f87568g = new byte[iH];
        } else {
            if (bArr5.length != iH) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f87568g = bArr5;
        }
        xh0.a aVar2 = bVar.f87577h;
        if (aVar2 != null) {
            this.f87569h = aVar2;
        } else if (bVar.f87571b >= (1 << xVar.b()) - 2 || bArr4 == null || bArr2 == null) {
            aVar2 = new xh0.a(xVar, (1 << xVar.b()) - 1, bVar.f87571b);
            this.f87569h = aVar2;
        } else {
            this.f87569h = new xh0.a(xVar, bArr4, bArr2, (j) new j.b().l(), bVar.f87571b);
        }
        if (bVar.f87572c >= 0 && bVar.f87572c != this.f87569h.c()) {
            throw new IllegalArgumentException("maxIndex set but not reflected in state");
        }
    }

    public x c() {
        return this.f87564c;
    }

    public byte[] d() {
        byte[] bArrH;
        synchronized (this) {
            try {
                int iH = this.f87564c.h();
                byte[] bArr = new byte[iH + 4 + iH + iH + iH];
                ti0.g.c(this.f87569h.b(), bArr, 0);
                a0.e(bArr, this.f87565d, 4);
                int i11 = 4 + iH;
                a0.e(bArr, this.f87566e, i11);
                int i12 = i11 + iH;
                a0.e(bArr, this.f87567f, i12);
                a0.e(bArr, this.f87568g, i12 + iH);
                try {
                    bArrH = ti0.a.h(bArr, a0.p(this.f87569h));
                } catch (IOException e11) {
                    throw new RuntimeException("error serializing bds state: " + e11.getMessage());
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
