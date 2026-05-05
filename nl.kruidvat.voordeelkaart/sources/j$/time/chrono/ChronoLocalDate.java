package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;

/* JADX INFO: loaded from: classes2.dex */
public interface ChronoLocalDate extends Temporal, j$.time.temporal.l, Comparable<ChronoLocalDate> {
    boolean equals(Object obj);

    j g();

    int hashCode();

    String toString();

    @Override // j$.time.temporal.Temporal
    long until(Temporal temporal, TemporalUnit temporalUnit);

    default ChronoLocalDateTime N(j$.time.j jVar) {
        return new e(this, jVar);
    }

    default k Q() {
        return g().E(h(j$.time.temporal.a.ERA));
    }

    default boolean A() {
        return g().a0(j(j$.time.temporal.a.YEAR));
    }

    default int X() {
        return A() ? 366 : 365;
    }

    @Override // j$.time.temporal.TemporalAccessor
    default boolean i(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).isDateBased();
        }
        return oVar != null && oVar.y(this);
    }

    @Override // j$.time.temporal.Temporal
    default ChronoLocalDate m(j$.time.temporal.l lVar) {
        return c.y(g(), lVar.f(this));
    }

    @Override // j$.time.temporal.Temporal
    default ChronoLocalDate a(long j11, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.q(j$.time.c.a("Unsupported field: ", oVar));
        }
        return c.y(g(), oVar.Z(this, j11));
    }

    default ChronoLocalDate U(j$.time.temporal.n nVar) {
        return c.y(g(), nVar.y(this));
    }

    @Override // j$.time.temporal.Temporal
    default ChronoLocalDate b(long j11, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            throw new j$.time.temporal.q("Unsupported unit: " + temporalUnit);
        }
        return c.y(g(), temporalUnit.y(this, j11));
    }

    @Override // j$.time.temporal.Temporal
    default ChronoLocalDate c(long j11, TemporalUnit temporalUnit) {
        return c.y(g(), super.c(j11, temporalUnit));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object e(j$.time.f fVar) {
        if (fVar == j$.time.temporal.p.f40744a || fVar == j$.time.temporal.p.f40748e || fVar == j$.time.temporal.p.f40747d || fVar == j$.time.temporal.p.f40750g) {
            return null;
        }
        if (fVar == j$.time.temporal.p.f40745b) {
            return g();
        }
        if (fVar == j$.time.temporal.p.f40746c) {
            return ChronoUnit.DAYS;
        }
        return fVar.l(this);
    }

    @Override // j$.time.temporal.l
    default Temporal f(Temporal temporal) {
        return temporal.a(M(), j$.time.temporal.a.EPOCH_DAY);
    }

    default long M() {
        return j(j$.time.temporal.a.EPOCH_DAY);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: Y */
    default int compareTo(ChronoLocalDate chronoLocalDate) {
        int iCompare = Long.compare(M(), chronoLocalDate.M());
        if (iCompare != 0) {
            return iCompare;
        }
        return ((a) g()).r().compareTo(chronoLocalDate.g().r());
    }
}
