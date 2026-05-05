package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.ChronoLocalDate;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public interface ChronoLocalDateTime<D extends ChronoLocalDate> extends Temporal, j$.time.temporal.l, Comparable<ChronoLocalDateTime<?>> {
    ChronoZonedDateTime H(ZoneId zoneId);

    @Override // j$.time.temporal.Temporal
    ChronoLocalDateTime a(long j11, j$.time.temporal.o oVar);

    @Override // j$.time.temporal.Temporal
    ChronoLocalDateTime b(long j11, TemporalUnit temporalUnit);

    j$.time.j k();

    ChronoLocalDate n();

    default j g() {
        return n().g();
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: d */
    default ChronoLocalDateTime m(LocalDate localDate) {
        return e.y(g(), localDate.f(this));
    }

    @Override // j$.time.temporal.Temporal
    default ChronoLocalDateTime c(long j11, TemporalUnit temporalUnit) {
        return e.y(g(), super.c(j11, temporalUnit));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object e(j$.time.f fVar) {
        if (fVar == j$.time.temporal.p.f40744a || fVar == j$.time.temporal.p.f40748e || fVar == j$.time.temporal.p.f40747d) {
            return null;
        }
        if (fVar == j$.time.temporal.p.f40750g) {
            return k();
        }
        if (fVar == j$.time.temporal.p.f40745b) {
            return g();
        }
        if (fVar == j$.time.temporal.p.f40746c) {
            return ChronoUnit.NANOS;
        }
        return fVar.l(this);
    }

    @Override // j$.time.temporal.l
    default Temporal f(Temporal temporal) {
        return temporal.a(n().M(), j$.time.temporal.a.EPOCH_DAY).a(k().i0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    default long x(ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        return ((n().M() * 86400) + ((long) k().j0())) - ((long) zoneOffset.f40516b);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: R */
    default int compareTo(ChronoLocalDateTime chronoLocalDateTime) {
        int iCompareTo = n().compareTo(chronoLocalDateTime.n());
        return (iCompareTo == 0 && (iCompareTo = k().compareTo(chronoLocalDateTime.k())) == 0) ? ((a) g()).r().compareTo(chronoLocalDateTime.g().r()) : iCompareTo;
    }
}
