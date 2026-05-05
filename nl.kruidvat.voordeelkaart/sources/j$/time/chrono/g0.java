package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends c {
    private static final long serialVersionUID = -8722293800195731463L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient LocalDate f40542a;

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDateTime N(j$.time.j jVar) {
        return new e(this, jVar);
    }

    public g0(LocalDate localDate) {
        Objects.requireNonNull(localDate, "isoDate");
        this.f40542a = localDate;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final j g() {
        return e0.f40534c;
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        e0.f40534c.getClass();
        return this.f40542a.hashCode() ^ 146118545;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final k Q() {
        return Z() >= 1 ? h0.BE : h0.BEFORE_BE;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r l(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.D(this);
        }
        if (!i(oVar)) {
            throw new j$.time.temporal.q(j$.time.c.a("Unsupported field: ", oVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        int i11 = f0.f40540a[aVar.ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            return this.f40542a.l(oVar);
        }
        if (i11 != 4) {
            return e0.f40534c.B(aVar);
        }
        j$.time.temporal.r rVar = j$.time.temporal.a.YEAR.f40727b;
        return j$.time.temporal.r.f(1L, Z() <= 0 ? (-(rVar.f40751a + 543)) + 1 : 543 + rVar.f40754d);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i11 = f0.f40540a[((j$.time.temporal.a) oVar).ordinal()];
            if (i11 == 4) {
                int iZ = Z();
                if (iZ < 1) {
                    iZ = 1 - iZ;
                }
                return iZ;
            }
            if (i11 == 5) {
                return ((((long) Z()) * 12) + ((long) this.f40542a.getMonthValue())) - 1;
            }
            if (i11 == 6) {
                return Z();
            }
            if (i11 != 7) {
                return this.f40542a.j(oVar);
            }
            return Z() < 1 ? 0 : 1;
        }
        return oVar.S(this);
    }

    public final int Z() {
        return this.f40542a.getYear() + 543;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final j$.time.chrono.g0 a(long r8, j$.time.temporal.o r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof j$.time.temporal.a
            if (r0 == 0) goto La3
            r0 = r10
            j$.time.temporal.a r0 = (j$.time.temporal.a) r0
            long r1 = r7.j(r0)
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r1 != 0) goto L10
            return r7
        L10:
            int[] r1 = j$.time.chrono.f0.f40540a
            int r2 = r0.ordinal()
            r2 = r1[r2]
            r3 = 7
            r4 = 6
            r5 = 4
            if (r2 == r5) goto L4d
            r6 = 5
            if (r2 == r6) goto L25
            if (r2 == r4) goto L4d
            if (r2 == r3) goto L4d
            goto L63
        L25:
            j$.time.chrono.e0 r10 = j$.time.chrono.e0.f40534c
            j$.time.temporal.r r10 = r10.B(r0)
            r10.b(r8, r0)
            int r10 = r7.Z()
            long r0 = (long) r10
            r2 = 12
            long r0 = r0 * r2
            j$.time.LocalDate r10 = r7.f40542a
            int r10 = r10.getMonthValue()
            long r2 = (long) r10
            long r0 = r0 + r2
            r2 = 1
            long r0 = r0 - r2
            long r8 = r8 - r0
            j$.time.LocalDate r10 = r7.f40542a
            j$.time.LocalDate r8 = r10.plusMonths(r8)
            j$.time.chrono.g0 r8 = r7.d0(r8)
            return r8
        L4d:
            j$.time.chrono.e0 r2 = j$.time.chrono.e0.f40534c
            j$.time.temporal.r r2 = r2.B(r0)
            int r2 = r2.a(r8, r0)
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r5) goto L8c
            if (r0 == r4) goto L7f
            if (r0 == r3) goto L6e
        L63:
            j$.time.LocalDate r0 = r7.f40542a
            j$.time.LocalDate r8 = r0.a(r8, r10)
            j$.time.chrono.g0 r8 = r7.d0(r8)
            return r8
        L6e:
            j$.time.LocalDate r8 = r7.f40542a
            int r9 = r7.Z()
            int r9 = (-542) - r9
            j$.time.LocalDate r8 = r8.q0(r9)
            j$.time.chrono.g0 r8 = r7.d0(r8)
            return r8
        L7f:
            j$.time.LocalDate r8 = r7.f40542a
            int r2 = r2 + (-543)
            j$.time.LocalDate r8 = r8.q0(r2)
            j$.time.chrono.g0 r8 = r7.d0(r8)
            return r8
        L8c:
            j$.time.LocalDate r8 = r7.f40542a
            int r9 = r7.Z()
            r10 = 1
            if (r9 < r10) goto L96
            goto L98
        L96:
            int r2 = 1 - r2
        L98:
            int r2 = r2 + (-543)
            j$.time.LocalDate r8 = r8.q0(r2)
            j$.time.chrono.g0 r8 = r7.d0(r8)
            return r8
        La3:
            j$.time.chrono.ChronoLocalDate r8 = super.a(r8, r10)
            j$.time.chrono.g0 r8 = (j$.time.chrono.g0) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.chrono.g0.a(long, j$.time.temporal.o):j$.time.chrono.g0");
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: d */
    public final Temporal m(LocalDate localDate) {
        return (g0) super.m(localDate);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate m(j$.time.temporal.l lVar) {
        return (g0) super.m(lVar);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate U(j$.time.temporal.n nVar) {
        return (g0) super.U(nVar);
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate S(long j11) {
        return d0(this.f40542a.m0(j11));
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate K(long j11) {
        return d0(this.f40542a.plusMonths(j11));
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate I(long j11) {
        return d0(this.f40542a.k0(j11));
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate b(long j11, TemporalUnit temporalUnit) {
        return (g0) super.b(j11, temporalUnit);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal b(long j11, TemporalUnit temporalUnit) {
        return (g0) super.b(j11, temporalUnit);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate c(long j11, TemporalUnit temporalUnit) {
        return (g0) super.c(j11, temporalUnit);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal c(long j11, TemporalUnit temporalUnit) {
        return (g0) super.c(j11, temporalUnit);
    }

    public final g0 d0(LocalDate localDate) {
        return localDate.equals(this.f40542a) ? this : new g0(localDate);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final long M() {
        return this.f40542a.M();
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g0) {
            return this.f40542a.equals(((g0) obj).f40542a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new c0((byte) 8, this);
    }
}
