package j$.time.chrono;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.ChronoLocalDate;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;

/* JADX INFO: loaded from: classes2.dex */
public interface ChronoZonedDateTime<D extends ChronoLocalDate> extends Temporal, Comparable<ChronoZonedDateTime<?>> {
    ChronoZonedDateTime G(ZoneId zoneId);

    ZoneId L();

    @Override // j$.time.temporal.Temporal
    ChronoZonedDateTime a(long j11, j$.time.temporal.o oVar);

    @Override // j$.time.temporal.Temporal
    ChronoZonedDateTime b(long j11, TemporalUnit temporalUnit);

    ZoneOffset o();

    ChronoZonedDateTime p(ZoneId zoneId);

    ChronoLocalDateTime z();

    @Override // j$.time.temporal.TemporalAccessor
    default j$.time.temporal.r l(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (oVar != j$.time.temporal.a.INSTANT_SECONDS && oVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return z().l(oVar);
            }
            return ((j$.time.temporal.a) oVar).f40727b;
        }
        return oVar.D(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    default int h(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i11 = g.f40541a[((j$.time.temporal.a) oVar).ordinal()];
            if (i11 == 1) {
                throw new j$.time.temporal.q("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i11 != 2) {
                return z().h(oVar);
            }
            return o().f40516b;
        }
        return super.h(oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    default long j(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i11 = g.f40541a[((j$.time.temporal.a) oVar).ordinal()];
            if (i11 == 1) {
                return b0();
            }
            if (i11 != 2) {
                return z().j(oVar);
            }
            return o().f40516b;
        }
        return oVar.S(this);
    }

    default ChronoLocalDate n() {
        return z().n();
    }

    default j$.time.j k() {
        return z().k();
    }

    default j g() {
        return n().g();
    }

    @Override // j$.time.temporal.Temporal
    default ChronoZonedDateTime m(j$.time.temporal.l lVar) {
        return i.y(g(), lVar.f(this));
    }

    @Override // j$.time.temporal.Temporal
    default ChronoZonedDateTime c(long j11, TemporalUnit temporalUnit) {
        return i.y(g(), super.c(j11, temporalUnit));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object e(j$.time.f fVar) {
        if (fVar == j$.time.temporal.p.f40748e || fVar == j$.time.temporal.p.f40744a) {
            return L();
        }
        if (fVar == j$.time.temporal.p.f40747d) {
            return o();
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

    default Instant toInstant() {
        return Instant.ofEpochSecond(b0(), k().f40704d);
    }

    default long b0() {
        return ((n().M() * 86400) + ((long) k().j0())) - ((long) o().f40516b);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    default int compareTo(ChronoZonedDateTime chronoZonedDateTime) {
        int iCompare = Long.compare(b0(), chronoZonedDateTime.b0());
        return (iCompare == 0 && (iCompare = k().f40704d - chronoZonedDateTime.k().f40704d) == 0 && (iCompare = z().compareTo(chronoZonedDateTime.z())) == 0 && (iCompare = L().r().compareTo(chronoZonedDateTime.L().r())) == 0) ? ((a) g()).r().compareTo(chronoZonedDateTime.g().r()) : iCompare;
    }

    default boolean isBefore(ChronoZonedDateTime<?> chronoZonedDateTime) {
        long jB0 = b0();
        long jB02 = chronoZonedDateTime.b0();
        if (jB0 >= jB02) {
            return jB0 == jB02 && k().f40704d < chronoZonedDateTime.k().f40704d;
        }
        return true;
    }

    default boolean isEqual(ChronoZonedDateTime<?> chronoZonedDateTime) {
        return b0() == chronoZonedDateTime.b0() && k().f40704d == chronoZonedDateTime.k().f40704d;
    }
}
