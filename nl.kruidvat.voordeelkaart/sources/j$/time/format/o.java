package j$.time.format;

import j$.time.LocalDate;
import j$.time.chrono.ChronoLocalDate;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final LocalDate f40660h = LocalDate.g0(2000, 1, 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ChronoLocalDate f40661g;

    @Override // j$.time.format.i
    public final boolean b(u uVar) {
        if (uVar.f40680c) {
            return super.b(uVar);
        }
        return false;
    }

    public o(j$.time.temporal.o oVar, int i11, int i12, ChronoLocalDate chronoLocalDate, int i13) {
        super(oVar, i11, i12, d0.NOT_NEGATIVE, i13);
        this.f40661g = chronoLocalDate;
    }

    @Override // j$.time.format.i
    public final long a(x xVar, long j11) {
        long jAbs = Math.abs(j11);
        ChronoLocalDate chronoLocalDate = this.f40661g;
        long jH = chronoLocalDate != null ? j$.time.chrono.j.s(xVar.f40687a).J(chronoLocalDate).h(this.f40636a) : 0;
        long[] jArr = i.f40635f;
        if (j11 >= jH) {
            long j12 = jArr[this.f40637b];
            if (j11 < jH + j12) {
                return jAbs % j12;
            }
        }
        return jAbs % jArr[this.f40638c];
    }

    @Override // j$.time.format.i
    public final int c(u uVar, long j11, int i11, int i12) {
        final o oVar;
        final u uVar2;
        final long j12;
        final int i13;
        final int i14;
        int iH;
        long j13;
        ChronoLocalDate chronoLocalDate = this.f40661g;
        if (chronoLocalDate != null) {
            j$.time.chrono.j jVar = uVar.c().f40614c;
            if (jVar == null && (jVar = uVar.f40678a.f40593e) == null) {
                jVar = j$.time.chrono.q.f40565c;
            }
            iH = jVar.J(chronoLocalDate).h(this.f40636a);
            oVar = this;
            uVar2 = uVar;
            j12 = j11;
            i13 = i11;
            i14 = i12;
            Consumer consumer = new Consumer() { // from class: j$.time.format.n
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f40655a.c(uVar2, j12, i13, i14);
                }
            };
            if (uVar2.f40682e == null) {
                uVar2.f40682e = new ArrayList();
            }
            uVar2.f40682e.add(consumer);
        } else {
            oVar = this;
            uVar2 = uVar;
            j12 = j11;
            i13 = i11;
            i14 = i12;
            iH = 0;
        }
        int i15 = i14 - i13;
        int i16 = oVar.f40637b;
        if (i15 != i16 || j12 < 0) {
            j13 = j12;
        } else {
            long j14 = i.f40635f[i16];
            long j15 = iH;
            long j16 = j15 - (j15 % j14);
            long j17 = iH > 0 ? j16 + j12 : j16 - j12;
            j13 = j17 < j15 ? j17 + j14 : j17;
        }
        return uVar2.f(oVar.f40636a, j13, i13, i14);
    }

    @Override // j$.time.format.i
    public final i d() {
        if (this.f40640e == -1) {
            return this;
        }
        return new o(this.f40636a, this.f40637b, this.f40638c, this.f40661g, -1);
    }

    @Override // j$.time.format.i
    public final i e(int i11) {
        return new o(this.f40636a, this.f40637b, this.f40638c, this.f40661g, this.f40640e + i11);
    }

    @Override // j$.time.format.i
    public final String toString() {
        ChronoLocalDate chronoLocalDate = this.f40661g;
        return "ReducedValue(" + this.f40636a + "," + this.f40637b + "," + this.f40638c + "," + (chronoLocalDate != null ? chronoLocalDate : 0) + ")";
    }
}
