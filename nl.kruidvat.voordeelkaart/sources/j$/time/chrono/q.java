package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZonedDateTime;
import j$.time.format.ResolverStyle;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends a implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f40565c = new q();
    private static final long serialVersionUID = -1440403870442975015L;

    @Override // j$.time.chrono.j
    public final k E(int i11) {
        if (i11 == 0) {
            return r.BCE;
        }
        if (i11 == 1) {
            return r.CE;
        }
        throw new DateTimeException("Invalid era: " + i11);
    }

    @Override // j$.time.chrono.j
    public final String r() {
        return "ISO";
    }

    @Override // j$.time.chrono.j
    public final String u() {
        return "iso8601";
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate T(int i11, int i12, int i13) {
        return LocalDate.g0(i11, i12, i13);
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate w(int i11, int i12) {
        return LocalDate.i0(i11, i12);
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate q(long j11) {
        return LocalDate.h0(j11);
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate J(TemporalAccessor temporalAccessor) {
        return LocalDate.from(temporalAccessor);
    }

    private q() {
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDateTime P(TemporalAccessor temporalAccessor) {
        return LocalDateTime.D(temporalAccessor);
    }

    @Override // j$.time.chrono.j
    public final ChronoZonedDateTime v(TemporalAccessor temporalAccessor) {
        return ZonedDateTime.D(temporalAccessor);
    }

    @Override // j$.time.chrono.j
    public final ChronoZonedDateTime W(Instant instant, ZoneId zoneId) {
        return ZonedDateTime.I(instant, zoneId);
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate O() {
        return LocalDate.from(LocalDate.f0(j$.time.b.e()));
    }

    @Override // j$.time.chrono.j
    public final boolean a0(long j11) {
        if ((3 & j11) == 0) {
            return j11 % 100 != 0 || j11 % 400 == 0;
        }
        return false;
    }

    @Override // j$.time.chrono.j
    public final int F(k kVar, int i11) {
        if (kVar instanceof r) {
            return kVar == r.CE ? i11 : 1 - i11;
        }
        throw new ClassCastException("Era must be IsoEra");
    }

    @Override // j$.time.chrono.j
    public final List C() {
        return j$.time.b.c(r.values());
    }

    @Override // j$.time.chrono.a, j$.time.chrono.j
    public final ChronoLocalDate V(Map map, ResolverStyle resolverStyle) {
        return (LocalDate) super.V(map, resolverStyle);
    }

    @Override // j$.time.chrono.a
    public final void K(Map map, ResolverStyle resolverStyle) {
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        Long l11 = (Long) map.remove(aVar);
        if (l11 != null) {
            if (resolverStyle != ResolverStyle.LENIENT) {
                aVar.c0(l11.longValue());
            }
            a.y(map, j$.time.temporal.a.MONTH_OF_YEAR, ((int) Math.floorMod(l11.longValue(), r4)) + 1);
            a.y(map, j$.time.temporal.a.YEAR, Math.floorDiv(l11.longValue(), 12));
        }
    }

    @Override // j$.time.chrono.a
    public final ChronoLocalDate Z(Map map, ResolverStyle resolverStyle) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR_OF_ERA;
        Long l11 = (Long) map.remove(aVar);
        if (l11 != null) {
            if (resolverStyle != ResolverStyle.LENIENT) {
                aVar.c0(l11.longValue());
            }
            Long l12 = (Long) map.remove(j$.time.temporal.a.ERA);
            if (l12 != null) {
                if (l12.longValue() == 1) {
                    a.y(map, j$.time.temporal.a.YEAR, l11.longValue());
                    return null;
                }
                if (l12.longValue() == 0) {
                    a.y(map, j$.time.temporal.a.YEAR, Math.subtractExact(1L, l11.longValue()));
                    return null;
                }
                throw new DateTimeException("Invalid value for era: " + l12);
            }
            j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
            Long l13 = (Long) map.get(aVar2);
            if (resolverStyle != ResolverStyle.STRICT) {
                a.y(map, aVar2, (l13 == null || l13.longValue() > 0) ? l11.longValue() : Math.subtractExact(1L, l11.longValue()));
                return null;
            }
            if (l13 != null) {
                long jLongValue = l13.longValue();
                long jLongValue2 = l11.longValue();
                if (jLongValue <= 0) {
                    jLongValue2 = Math.subtractExact(1L, jLongValue2);
                }
                a.y(map, aVar2, jLongValue2);
                return null;
            }
            map.put(aVar, l11);
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.ERA;
        if (!map.containsKey(aVar3)) {
            return null;
        }
        aVar3.c0(((Long) map.get(aVar3)).longValue());
        return null;
    }

    @Override // j$.time.chrono.a
    public final ChronoLocalDate S(Map map, ResolverStyle resolverStyle) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        int iA = aVar.f40727b.a(((Long) map.remove(aVar)).longValue(), aVar);
        boolean z11 = true;
        if (resolverStyle == ResolverStyle.LENIENT) {
            return LocalDate.g0(iA, 1, 1).plusMonths(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.MONTH_OF_YEAR)).longValue(), 1L)).k0(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.DAY_OF_MONTH)).longValue(), 1L));
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        int iA2 = aVar2.f40727b.a(((Long) map.remove(aVar2)).longValue(), aVar2);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        int iA3 = aVar3.f40727b.a(((Long) map.remove(aVar3)).longValue(), aVar3);
        if (resolverStyle == ResolverStyle.SMART) {
            if (iA2 == 4 || iA2 == 6 || iA2 == 9 || iA2 == 11) {
                iA3 = Math.min(iA3, 30);
            } else if (iA2 == 2) {
                j$.time.l lVar = j$.time.l.FEBRUARY;
                long j11 = iA;
                int i11 = j$.time.t.f40721b;
                if ((3 & j11) != 0 || (j11 % 100 == 0 && j11 % 400 != 0)) {
                    z11 = false;
                }
                iA3 = Math.min(iA3, lVar.D(z11));
            }
        }
        return LocalDate.g0(iA, iA2, iA3);
    }

    @Override // j$.time.chrono.j
    public final j$.time.temporal.r B(j$.time.temporal.a aVar) {
        return aVar.f40727b;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Object writeReplace() {
        return new c0((byte) 1, this);
    }
}
