package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.LocalDate;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LocalDate f40570d = LocalDate.g0(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient LocalDate f40571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient w f40572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f40573c;

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDateTime N(j$.time.j jVar) {
        return new e(this, jVar);
    }

    public v(LocalDate localDate) {
        if (localDate.isBefore(f40570d)) {
            throw new DateTimeException("JapaneseDate before Meiji 6 is not supported");
        }
        w wVarQ = w.q(localDate);
        this.f40572b = wVarQ;
        this.f40573c = (localDate.getYear() - wVarQ.f40577b.getYear()) + 1;
        this.f40571a = localDate;
    }

    public v(w wVar, int i11, LocalDate localDate) {
        if (localDate.isBefore(f40570d)) {
            throw new DateTimeException("JapaneseDate before Meiji 6 is not supported");
        }
        this.f40572b = wVar;
        this.f40573c = i11;
        this.f40571a = localDate;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final j g() {
        return t.f40568c;
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        t.f40568c.getClass();
        return this.f40571a.hashCode() ^ (-688086063);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final k Q() {
        return this.f40572b;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final int X() {
        int iX;
        w wVarR = this.f40572b.r();
        if (wVarR != null && wVarR.f40577b.getYear() == this.f40571a.getYear()) {
            iX = wVarR.f40577b.S() - 1;
        } else {
            iX = this.f40571a.X();
        }
        return this.f40573c == 1 ? iX - (this.f40572b.f40577b.S() - 1) : iX;
    }

    @Override // j$.time.chrono.ChronoLocalDate, j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.o oVar) {
        if (oVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH || oVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR || oVar == j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH || oVar == j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).isDateBased();
        }
        return oVar != null && oVar.y(this);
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
        int i11 = u.f40569a[aVar.ordinal()];
        if (i11 == 1) {
            return j$.time.temporal.r.f(1L, this.f40571a.c0());
        }
        if (i11 == 2) {
            return j$.time.temporal.r.f(1L, X());
        }
        if (i11 != 3) {
            return t.f40568c.B(aVar);
        }
        int year = this.f40572b.f40577b.getYear();
        return this.f40572b.r() != null ? j$.time.temporal.r.f(1L, (r0.f40577b.getYear() - year) + 1) : j$.time.temporal.r.f(1L, 999999999 - year);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.S(this);
        }
        switch (u.f40569a[((j$.time.temporal.a) oVar).ordinal()]) {
            case 2:
                return this.f40573c == 1 ? (this.f40571a.S() - this.f40572b.f40577b.S()) + 1 : this.f40571a.S();
            case 3:
                return this.f40573c;
            case 4:
            case 5:
            case 6:
            case 7:
                throw new j$.time.temporal.q(j$.time.c.a("Unsupported field: ", oVar));
            case 8:
                return this.f40572b.f40576a;
            default:
                return this.f40571a.j(oVar);
        }
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final v a(long j11, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
            if (j(aVar) == j11) {
                return this;
            }
            int[] iArr = u.f40569a;
            int i11 = iArr[aVar.ordinal()];
            if (i11 == 3 || i11 == 8 || i11 == 9) {
                t tVar = t.f40568c;
                int iA = tVar.B(aVar).a(j11, aVar);
                int i12 = iArr[aVar.ordinal()];
                if (i12 == 3) {
                    return e0(this.f40571a.q0(tVar.F(this.f40572b, iA)));
                }
                if (i12 == 8) {
                    return e0(this.f40571a.q0(tVar.F(w.s(iA), this.f40573c)));
                }
                if (i12 == 9) {
                    return e0(this.f40571a.q0(iA));
                }
            }
            return e0(this.f40571a.a(j11, oVar));
        }
        return (v) super.a(j11, oVar);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: d */
    public final Temporal m(LocalDate localDate) {
        return (v) super.m(localDate);
    }

    public final v d0(j$.time.f fVar) {
        return (v) super.m(fVar);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate m(j$.time.temporal.l lVar) {
        return (v) super.m(lVar);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate U(j$.time.temporal.n nVar) {
        return (v) super.U(nVar);
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate S(long j11) {
        return e0(this.f40571a.m0(j11));
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate K(long j11) {
        return e0(this.f40571a.plusMonths(j11));
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate I(long j11) {
        return e0(this.f40571a.k0(j11));
    }

    public final v Z(long j11, ChronoUnit chronoUnit) {
        return (v) super.b(j11, (TemporalUnit) chronoUnit);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate b(long j11, TemporalUnit temporalUnit) {
        return (v) super.b(j11, temporalUnit);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal b(long j11, TemporalUnit temporalUnit) {
        return (v) super.b(j11, temporalUnit);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate c(long j11, TemporalUnit temporalUnit) {
        return (v) super.c(j11, temporalUnit);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal c(long j11, TemporalUnit temporalUnit) {
        return (v) super.c(j11, temporalUnit);
    }

    public final v e0(LocalDate localDate) {
        return localDate.equals(this.f40571a) ? this : new v(localDate);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final long M() {
        return this.f40571a.M();
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v) {
            return this.f40571a.equals(((v) obj).f40571a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new c0((byte) 4, this);
    }
}
