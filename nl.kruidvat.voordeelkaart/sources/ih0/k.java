package ih0;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.WeakHashMap;
import org.bouncycastle.pqc.crypto.ExhaustedPrivateKeyException;

/* JADX INFO: loaded from: classes6.dex */
public class k extends j {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static a f38479l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static a[] f38480m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f38481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f38482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f38483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f38484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f38485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<a, byte[]> f38486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f38487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final cg0.j f38488i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f38489j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private l f38490k;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f38491a;

        a(int i11) {
            this.f38491a = i11;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && ((a) obj).f38491a == this.f38491a;
        }

        public int hashCode() {
            return this.f38491a;
        }
    }

    static {
        a aVar = new a(1);
        f38479l = aVar;
        a[] aVarArr = new a[129];
        f38480m = aVarArr;
        aVarArr[1] = aVar;
        int i11 = 2;
        while (true) {
            a[] aVarArr2 = f38480m;
            if (i11 >= aVarArr2.length) {
                return;
            }
            aVarArr2[i11] = new a(i11);
            i11++;
        }
    }

    public k(n nVar, e eVar, int i11, byte[] bArr, int i12, byte[] bArr2) {
        super(true);
        this.f38482c = nVar;
        this.f38483d = eVar;
        this.f38489j = i11;
        this.f38481b = ti0.a.f(bArr);
        this.f38484e = i12;
        this.f38485f = ti0.a.f(bArr2);
        this.f38487h = 1 << (nVar.c() + 1);
        this.f38486g = new WeakHashMap();
        this.f38488i = b.d(nVar);
    }

    private byte[] b(int i11) {
        int iC = 1 << n().c();
        if (i11 >= iC) {
            p.a(f(), this.f38488i);
            p.c(i11, this.f38488i);
            p.b((short) -32126, this.f38488i);
            p.a(o.d(l(), f(), i11 - iC, j()), this.f38488i);
            byte[] bArr = new byte[this.f38488i.d()];
            this.f38488i.a(bArr, 0);
            return bArr;
        }
        int i12 = i11 * 2;
        byte[] bArrC = c(i12);
        byte[] bArrC2 = c(i12 + 1);
        p.a(f(), this.f38488i);
        p.c(i11, this.f38488i);
        p.b((short) -31869, this.f38488i);
        p.a(bArrC, this.f38488i);
        p.a(bArrC2, this.f38488i);
        byte[] bArr2 = new byte[this.f38488i.d()];
        this.f38488i.a(bArr2, 0);
        return bArr2;
    }

    private byte[] d(a aVar) {
        byte[] bArrB;
        synchronized (this.f38486g) {
            try {
                bArrB = this.f38486g.get(aVar);
                if (bArrB == null) {
                    bArrB = b(aVar.f38491a);
                    this.f38486g.put(aVar, bArrB);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrB;
    }

    public static k i(Object obj) throws Throwable {
        Throwable th2;
        DataInputStream dataInputStream;
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream2 = (DataInputStream) obj;
            if (dataInputStream2.readInt() != 0) {
                throw new IllegalStateException("expected version 0 lms private key");
            }
            n nVarE = n.e(dataInputStream2.readInt());
            e eVarF = e.f(dataInputStream2.readInt());
            byte[] bArr = new byte[16];
            dataInputStream2.readFully(bArr);
            int i11 = dataInputStream2.readInt();
            int i12 = dataInputStream2.readInt();
            int i13 = dataInputStream2.readInt();
            if (i13 < 0) {
                throw new IllegalStateException("secret length less than zero");
            }
            if (i13 <= dataInputStream2.available()) {
                byte[] bArr2 = new byte[i13];
                dataInputStream2.readFully(bArr2);
                return new k(nVarE, eVarF, i11, bArr, i12, bArr2);
            }
            throw new IOException("secret length exceeded " + dataInputStream2.available());
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return i(vi0.a.c((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream3 = null;
        try {
            dataInputStream = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
        } catch (Throwable th3) {
            th2 = th3;
        }
        try {
            k kVarI = i(dataInputStream);
            dataInputStream.close();
            return kVarI;
        } catch (Throwable th4) {
            th2 = th4;
            dataInputStream3 = dataInputStream;
            if (dataInputStream3 == null) {
                throw th2;
            }
            dataInputStream3.close();
            throw th2;
        }
    }

    byte[] c(int i11) {
        if (i11 >= this.f38487h) {
            return b(i11);
        }
        a[] aVarArr = f38480m;
        return d(i11 < aVarArr.length ? aVarArr[i11] : new a(i11));
    }

    public i e() {
        int iC = n().c();
        int iG = g();
        f fVarK = k();
        int i11 = (1 << iC) + iG;
        byte[][] bArr = new byte[iC][];
        for (int i12 = 0; i12 < iC; i12++) {
            bArr[i12] = c((i11 / (1 << i12)) ^ 1);
        }
        return fVarK.e(n(), bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f38489j != kVar.f38489j || this.f38484e != kVar.f38484e || !ti0.a.c(this.f38481b, kVar.f38481b)) {
            return false;
        }
        n nVar = this.f38482c;
        if (nVar == null ? kVar.f38482c != null : !nVar.equals(kVar.f38482c)) {
            return false;
        }
        e eVar = this.f38483d;
        if (eVar == null ? kVar.f38483d == null : eVar.equals(kVar.f38483d)) {
            return ti0.a.c(this.f38485f, kVar.f38485f);
        }
        return false;
    }

    public byte[] f() {
        return ti0.a.f(this.f38481b);
    }

    public synchronized int g() {
        return this.f38489j;
    }

    @Override // ih0.j, ti0.c
    public byte[] getEncoded() throws IOException {
        return ih0.a.f().i(0).i(this.f38482c.f()).i(this.f38483d.g()).d(this.f38481b).i(this.f38489j).i(this.f38484e).i(this.f38485f.length).d(this.f38485f).b();
    }

    public int h() {
        return this.f38484e;
    }

    public int hashCode() {
        int iR = ((this.f38489j * 31) + ti0.a.r(this.f38481b)) * 31;
        n nVar = this.f38482c;
        int iHashCode = (iR + (nVar != null ? nVar.hashCode() : 0)) * 31;
        e eVar = this.f38483d;
        return ((((iHashCode + (eVar != null ? eVar.hashCode() : 0)) * 31) + this.f38484e) * 31) + ti0.a.r(this.f38485f);
    }

    public byte[] j() {
        return ti0.a.f(this.f38485f);
    }

    f k() {
        f fVar;
        synchronized (this) {
            try {
                int i11 = this.f38489j;
                if (i11 >= this.f38484e) {
                    throw new ExhaustedPrivateKeyException("ots private key exhausted");
                }
                fVar = new f(this.f38483d, this.f38481b, i11, this.f38485f);
                o();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fVar;
    }

    public e l() {
        return this.f38483d;
    }

    public l m() {
        l lVar;
        synchronized (this) {
            try {
                if (this.f38490k == null) {
                    this.f38490k = new l(this.f38482c, this.f38483d, d(f38479l), this.f38481b);
                }
                lVar = this.f38490k;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return lVar;
    }

    public n n() {
        return this.f38482c;
    }

    synchronized void o() {
        this.f38489j++;
    }
}
