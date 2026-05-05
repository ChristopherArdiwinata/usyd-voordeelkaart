package j$.time;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class OffsetDateTime implements Temporal, j$.time.temporal.l, Comparable<OffsetDateTime>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f40504c = 0;
    private static final long serialVersionUID = 2287754244819255394L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocalDateTime f40505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ZoneOffset f40506b;

    @Override // java.lang.Comparable
    public final int compareTo(OffsetDateTime offsetDateTime) {
        int iCompare;
        OffsetDateTime offsetDateTime2 = offsetDateTime;
        if (this.f40506b.equals(offsetDateTime2.f40506b)) {
            iCompare = toLocalDateTime().compareTo(offsetDateTime2.toLocalDateTime());
        } else {
            iCompare = Long.compare(this.f40505a.x(this.f40506b), offsetDateTime2.f40505a.x(offsetDateTime2.f40506b));
            if (iCompare == 0) {
                iCompare = this.f40505a.f40503b.f40704d - offsetDateTime2.f40505a.f40503b.f40704d;
            }
        }
        return iCompare == 0 ? toLocalDateTime().compareTo(offsetDateTime2.toLocalDateTime()) : iCompare;
    }

    static {
        LocalDateTime localDateTime = LocalDateTime.f40500c;
        ZoneOffset zoneOffset = ZoneOffset.f40515g;
        localDateTime.getClass();
        new OffsetDateTime(localDateTime, zoneOffset);
        LocalDateTime localDateTime2 = LocalDateTime.f40501d;
        ZoneOffset zoneOffset2 = ZoneOffset.f40514f;
        localDateTime2.getClass();
        new OffsetDateTime(localDateTime2, zoneOffset2);
    }

    public static OffsetDateTime y(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        ZoneOffset zoneOffsetD = zoneId.D().d(instant);
        return new OffsetDateTime(LocalDateTime.K(instant.getEpochSecond(), instant.getNano(), zoneOffsetD), zoneOffsetD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v15, types: [j$.time.OffsetDateTime] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // j$.time.temporal.Temporal
    public final long until(Temporal temporal, TemporalUnit temporalUnit) {
        if (temporal instanceof OffsetDateTime) {
            temporal = (OffsetDateTime) temporal;
        } else {
            try {
                ZoneOffset zoneOffsetC0 = ZoneOffset.c0(temporal);
                LocalDate localDate = (LocalDate) temporal.e(j$.time.temporal.p.f40749f);
                j jVar = (j) temporal.e(j$.time.temporal.p.f40750g);
                if (localDate != null && jVar != null) {
                    temporal = new OffsetDateTime(LocalDateTime.I(localDate, jVar), zoneOffsetC0);
                } else {
                    temporal = y(Instant.D(temporal), zoneOffsetC0);
                }
            } catch (DateTimeException e11) {
                throw new DateTimeException("Unable to obtain OffsetDateTime from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName(), e11);
            }
        }
        if (temporalUnit instanceof ChronoUnit) {
            ZoneOffset zoneOffset = this.f40506b;
            boolean zEquals = zoneOffset.equals(temporal.f40506b);
            OffsetDateTime offsetDateTime = temporal;
            if (!zEquals) {
                offsetDateTime = new OffsetDateTime(temporal.f40505a.Z(zoneOffset.f40516b - temporal.f40506b.f40516b), zoneOffset);
            }
            return this.f40505a.until(offsetDateTime.f40505a, temporalUnit);
        }
        return temporalUnit.between(this, temporal);
    }

    public OffsetDateTime(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "dateTime");
        this.f40505a = localDateTime;
        Objects.requireNonNull(zoneOffset, "offset");
        this.f40506b = zoneOffset;
    }

    public final OffsetDateTime I(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return (this.f40505a == localDateTime && this.f40506b.equals(zoneOffset)) ? this : new OffsetDateTime(localDateTime, zoneOffset);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return true;
        }
        return oVar != null && oVar.y(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r l(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (oVar != j$.time.temporal.a.INSTANT_SECONDS && oVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return this.f40505a.l(oVar);
            }
            return ((j$.time.temporal.a) oVar).f40727b;
        }
        return oVar.D(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i11 = o.f40712a[((j$.time.temporal.a) oVar).ordinal()];
            if (i11 == 1) {
                throw new j$.time.temporal.q("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i11 == 2) {
                return this.f40506b.f40516b;
            }
            return this.f40505a.h(oVar);
        }
        return super.h(oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i11 = o.f40712a[((j$.time.temporal.a) oVar).ordinal()];
            if (i11 == 1) {
                return this.f40505a.x(this.f40506b);
            }
            if (i11 == 2) {
                return this.f40506b.f40516b;
            }
            return this.f40505a.j(oVar);
        }
        return oVar.S(this);
    }

    public LocalDateTime toLocalDateTime() {
        return this.f40505a;
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: d */
    public final Temporal m(LocalDate localDate) {
        LocalDateTime localDateTime = this.f40505a;
        return I(localDateTime.e0(localDate, localDateTime.f40503b), this.f40506b);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal a(long j11, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
            int i11 = o.f40712a[aVar.ordinal()];
            if (i11 == 1) {
                return y(Instant.ofEpochSecond(j11, this.f40505a.f40503b.f40704d), this.f40506b);
            }
            if (i11 == 2) {
                return I(this.f40505a, ZoneOffset.f0(aVar.f40727b.a(j11, aVar)));
            }
            return I(this.f40505a.a(j11, oVar), this.f40506b);
        }
        return (OffsetDateTime) oVar.Z(this, j11);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final OffsetDateTime b(long j11, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            return I(this.f40505a.b(j11, temporalUnit), this.f40506b);
        }
        return (OffsetDateTime) temporalUnit.y(this, j11);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal c(long j11, TemporalUnit temporalUnit) {
        return j11 == Long.MIN_VALUE ? b(Long.MAX_VALUE, temporalUnit).b(1L, temporalUnit) : b(-j11, temporalUnit);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object e(f fVar) {
        if (fVar == j$.time.temporal.p.f40747d || fVar == j$.time.temporal.p.f40748e) {
            return this.f40506b;
        }
        if (fVar == j$.time.temporal.p.f40744a) {
            return null;
        }
        if (fVar == j$.time.temporal.p.f40749f) {
            return this.f40505a.f40502a;
        }
        if (fVar == j$.time.temporal.p.f40750g) {
            return this.f40505a.f40503b;
        }
        if (fVar == j$.time.temporal.p.f40745b) {
            return j$.time.chrono.q.f40565c;
        }
        if (fVar == j$.time.temporal.p.f40746c) {
            return ChronoUnit.NANOS;
        }
        return fVar.l(this);
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        return temporal.a(this.f40505a.f40502a.M(), j$.time.temporal.a.EPOCH_DAY).a(this.f40505a.f40503b.i0(), j$.time.temporal.a.NANO_OF_DAY).a(this.f40506b.f40516b, j$.time.temporal.a.OFFSET_SECONDS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OffsetDateTime) {
            OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
            if (this.f40505a.equals(offsetDateTime.f40505a) && this.f40506b.equals(offsetDateTime.f40506b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f40505a.hashCode() ^ this.f40506b.f40516b;
    }

    public final String toString() {
        return this.f40505a.toString() + this.f40506b.f40517c;
    }

    private Object writeReplace() {
        return new r((byte) 10, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
