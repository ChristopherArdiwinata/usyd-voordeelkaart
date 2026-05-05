package fy;

import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: State.java */
/* JADX INFO: loaded from: classes4.dex */
final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final f f30790e = new f(g.f30795b, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f30791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f30792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f30794d;

    private f(g gVar, int i11, int i12, int i13) {
        this.f30792b = gVar;
        this.f30791a = i11;
        this.f30793c = i12;
        this.f30794d = i13;
    }

    f a(int i11) {
        g gVarA = this.f30792b;
        int i12 = this.f30791a;
        int i13 = this.f30794d;
        if (i12 == 4 || i12 == 2) {
            int i14 = d.f30783c[i12][0];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            gVarA = gVarA.a(i15, i16);
            i13 += i16;
            i12 = 0;
        }
        int i17 = this.f30793c;
        f fVar = new f(gVarA, i12, i17 + 1, i13 + ((i17 == 0 || i17 == 31) ? 18 : i17 == 62 ? 9 : 8));
        return fVar.f30793c == 2078 ? fVar.b(i11 + 1) : fVar;
    }

    f b(int i11) {
        int i12 = this.f30793c;
        return i12 == 0 ? this : new f(this.f30792b.b(i11 - i12, i12), this.f30791a, 0, this.f30794d);
    }

    int c() {
        return this.f30793c;
    }

    int d() {
        return this.f30794d;
    }

    int e() {
        return this.f30791a;
    }

    boolean f(f fVar) {
        int i11;
        int i12 = this.f30794d + (d.f30783c[this.f30791a][fVar.f30791a] >> 16);
        int i13 = fVar.f30793c;
        if (i13 > 0 && ((i11 = this.f30793c) == 0 || i11 > i13)) {
            i12 += 10;
        }
        return i12 <= fVar.f30794d;
    }

    f g(int i11, int i12) {
        int i13 = this.f30794d;
        g gVarA = this.f30792b;
        int i14 = this.f30791a;
        if (i11 != i14) {
            int i15 = d.f30783c[i14][i11];
            int i16 = 65535 & i15;
            int i17 = i15 >> 16;
            gVarA = gVarA.a(i16, i17);
            i13 += i17;
        }
        int i18 = i11 == 2 ? 4 : 5;
        return new f(gVarA.a(i12, i18), i11, 0, i13 + i18);
    }

    f h(int i11, int i12) {
        g gVar = this.f30792b;
        int i13 = this.f30791a;
        int i14 = i13 == 2 ? 4 : 5;
        return new f(gVar.a(d.f30785e[i13][i11], i14).a(i12, 5), this.f30791a, 0, this.f30794d + i14 + 5);
    }

    gy.a i(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (g gVarD = b(bArr.length).f30792b; gVarD != null; gVarD = gVarD.d()) {
            linkedList.addFirst(gVarD);
        }
        gy.a aVar = new gy.a();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((g) it.next()).c(aVar, bArr);
        }
        return aVar;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", d.f30782b[this.f30791a], Integer.valueOf(this.f30794d), Integer.valueOf(this.f30793c));
    }
}
