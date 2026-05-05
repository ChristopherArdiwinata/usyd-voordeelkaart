package xh0;

import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;
import xh0.j;

/* JADX INFO: loaded from: classes6.dex */
public class b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Integer, a> f87463a = new TreeMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient long f87464b;

    b(long j11) {
        this.f87464b = j11;
    }

    a a(int i11) {
        return this.f87463a.get(ti0.e.c(i11));
    }

    public long b() {
        return this.f87464b;
    }

    void c(int i11, a aVar) {
        this.f87463a.put(ti0.e.c(i11), aVar);
    }

    a d(int i11, byte[] bArr, byte[] bArr2, j jVar) {
        return this.f87463a.put(ti0.e.c(i11), this.f87463a.get(ti0.e.c(i11)).d(bArr, bArr2, jVar));
    }

    void e(r rVar, long j11, byte[] bArr, byte[] bArr2) {
        x xVarH = rVar.h();
        int iB = xVarH.b();
        long j12 = a0.j(j11, iB);
        int i11 = a0.i(j11, iB);
        j jVar = (j) new j.b().h(j12).p(i11).l();
        int i12 = (1 << iB) - 1;
        if (i11 < i12) {
            if (a(0) == null || i11 == 0) {
                c(0, new a(xVarH, bArr, bArr2, jVar));
            }
            d(0, bArr, bArr2, jVar);
        }
        for (int i13 = 1; i13 < rVar.b(); i13++) {
            int i14 = a0.i(j12, iB);
            j12 = a0.j(j12, iB);
            j jVar2 = (j) new j.b().g(i13).h(j12).p(i14).l();
            if (this.f87463a.get(Integer.valueOf(i13)) == null || a0.n(j11, iB, i13)) {
                this.f87463a.put(Integer.valueOf(i13), new a(xVarH, bArr, bArr2, jVar2));
            }
            if (i14 < i12 && a0.m(j11, iB, i13)) {
                d(i13, bArr, bArr2, jVar2);
            }
        }
    }

    public b f(org.bouncycastle.asn1.t tVar) {
        b bVar = new b(this.f87464b);
        for (Integer num : this.f87463a.keySet()) {
            bVar.f87463a.put(num, this.f87463a.get(num).h(tVar));
        }
        return bVar;
    }

    b(b bVar, long j11) {
        for (Integer num : bVar.f87463a.keySet()) {
            this.f87463a.put(num, new a(bVar.f87463a.get(num)));
        }
        this.f87464b = j11;
    }

    b(r rVar, long j11, byte[] bArr, byte[] bArr2) {
        this.f87464b = (1 << rVar.a()) - 1;
        for (long j12 = 0; j12 < j11; j12++) {
            e(rVar, j12, bArr, bArr2);
        }
    }
}
