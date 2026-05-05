package j20;

import g20.m;
import g20.n;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: PDFXrefStreamParser.java */
/* JADX INFO: loaded from: classes5.dex */
public class h extends j20.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f40980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f40981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f40982g;

    /* JADX INFO: compiled from: PDFXrefStreamParser.java */
    private static class b implements Iterator<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long[] f40983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f40984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f40985c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f40986d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f40987e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f40988f;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f40987e < this.f40988f;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b(g20.a aVar) throws IOException {
            this.f40985c = 0;
            this.f40986d = 0L;
            this.f40987e = 0L;
            this.f40988f = 0L;
            long[] jArr = new long[aVar.size() / 2];
            this.f40983a = jArr;
            this.f40984b = new long[jArr.length];
            Iterator<g20.b> it = aVar.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                g20.b next = it.next();
                if (!(next instanceof g20.h)) {
                    throw new IOException("Xref stream must have integer in /Index array");
                }
                long jW0 = ((g20.h) next).W0();
                if (!it.hasNext()) {
                    break;
                }
                g20.b next2 = it.next();
                if (!(next2 instanceof g20.h)) {
                    throw new IOException("Xref stream must have integer in /Index array");
                }
                long jW02 = ((g20.h) next2).W0();
                this.f40983a[i11] = jW0;
                this.f40984b[i11] = jW0 + jW02;
                i11++;
            }
            this.f40987e = this.f40983a[0];
            long[] jArr2 = this.f40984b;
            this.f40986d = jArr2[0];
            this.f40988f = jArr2[i11 - 1];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public Long next() {
            long j11 = this.f40987e;
            if (j11 >= this.f40988f) {
                throw new NoSuchElementException();
            }
            if (j11 < this.f40986d) {
                this.f40987e = 1 + j11;
                return Long.valueOf(j11);
            }
            long[] jArr = this.f40983a;
            int i11 = this.f40985c + 1;
            this.f40985c = i11;
            long j12 = jArr[i11];
            this.f40987e = j12;
            this.f40986d = this.f40984b[i11];
            this.f40987e = 1 + j12;
            return Long.valueOf(j12);
        }
    }

    public h(n nVar, g20.e eVar, k kVar) throws IOException {
        super(new d(nVar.J2()));
        this.f40981f = new int[3];
        this.f40982g = null;
        this.f40946c = eVar;
        this.f40980e = kVar;
        try {
            M(nVar);
        } catch (IOException e11) {
            L();
            throw e11;
        }
    }

    private void L() throws IOException {
        j jVar = this.f40945b;
        if (jVar != null) {
            jVar.close();
        }
        this.f40946c = null;
    }

    private void M(n nVar) throws IOException {
        g20.a aVarB1 = nVar.b1(g20.i.f31034nb);
        if (aVarB1 == null) {
            throw new IOException("/W array is missing in Xref stream");
        }
        if (aVarB1.size() != 3) {
            throw new IOException("Wrong number of values for /W array in XRef: " + Arrays.toString(this.f40981f));
        }
        for (int i11 = 0; i11 < 3; i11++) {
            this.f40981f[i11] = aVarB1.b1(i11, 0);
        }
        int[] iArr = this.f40981f;
        if (iArr[0] < 0 || iArr[1] < 0 || iArr[2] < 0) {
            throw new IOException("Incorrect /W array in XRef: " + Arrays.toString(this.f40981f));
        }
        g20.a aVarB12 = nVar.b1(g20.i.f30974i6);
        if (aVarB12 == null) {
            aVarB12 = new g20.a();
            aVarB12.A0(g20.h.f30875g);
            aVarB12.A0(g20.h.X0(nVar.c2(g20.i.H9, 0)));
        }
        if (aVarB12.size() != 0 && aVarB12.size() % 2 != 1) {
            this.f40982g = new b(aVarB12);
            return;
        }
        throw new IOException("Wrong number of values for /Index array in XRef: " + Arrays.toString(this.f40981f));
    }

    private long O(byte[] bArr, int i11, int i12) {
        long j11 = 0;
        for (int i13 = 0; i13 < i12; i13++) {
            j11 += (((long) bArr[i13 + i11]) & 255) << (((i12 - i13) - 1) * 8);
        }
        return j11;
    }

    public void N() throws IOException {
        int iO;
        int[] iArr = this.f40981f;
        byte[] bArr = new byte[iArr[0] + iArr[1] + iArr[2]];
        while (!this.f40945b.x() && this.f40982g.hasNext()) {
            this.f40945b.read(bArr);
            long jLongValue = this.f40982g.next().longValue();
            int i11 = this.f40981f[0];
            int iO2 = i11 == 0 ? 1 : (int) O(bArr, 0, i11);
            if (iO2 != 0) {
                int[] iArr2 = this.f40981f;
                long jO = O(bArr, iArr2[0], iArr2[1]);
                if (iO2 == 1) {
                    int[] iArr3 = this.f40981f;
                    iO = (int) O(bArr, iArr3[0] + iArr3[1], iArr3[2]);
                } else {
                    iO = 0;
                }
                m mVar = new m(jLongValue, iO);
                if (iO2 == 1) {
                    this.f40980e.i(mVar, jO);
                } else {
                    this.f40980e.i(mVar, -jO);
                }
            }
        }
        L();
    }
}
