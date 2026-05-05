package j$.time;

import j$.time.chrono.ChronoLocalDate;
import j$.time.chrono.ChronoLocalDateTime;
import j$.time.chrono.ChronoZonedDateTime;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class ZonedDateTime implements Temporal, ChronoZonedDateTime<LocalDate>, Serializable {
    private static final long serialVersionUID = -6260982410461394882L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocalDateTime f40518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ZoneOffset f40519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ZoneId f40520c;

    public static ZonedDateTime now(ZoneId zoneId) {
        a aVarD = b.d(zoneId);
        Objects.requireNonNull(aVarD, "clock");
        return I(Instant.ofEpochMilli(System.currentTimeMillis()), aVarD.f40522a);
    }

    public static ZonedDateTime K(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new ZonedDateTime(localDateTime, zoneId, (ZoneOffset) zoneId);
        }
        j$.time.zone.f fVarD = zoneId.D();
        List listF = fVarD.f(localDateTime);
        if (listF.size() == 1) {
            zoneOffset = (ZoneOffset) listF.get(0);
        } else if (listF.size() != 0) {
            if (zoneOffset == null || !listF.contains(zoneOffset)) {
                zoneOffset = (ZoneOffset) listF.get(0);
                Objects.requireNonNull(zoneOffset, "offset");
            }
        } else {
            Object objE = fVarD.e(localDateTime);
            j$.time.zone.b bVar = objE instanceof j$.time.zone.b ? (j$.time.zone.b) objE : null;
            localDateTime = localDateTime.Z(Duration.D(bVar.f40787d.f40516b - bVar.f40786c.f40516b, 0).getSeconds());
            zoneOffset = bVar.f40787d;
        }
        return new ZonedDateTime(localDateTime, zoneId, zoneOffset);
    }

    public static ZonedDateTime I(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return y(instant.getEpochSecond(), instant.getNano(), zoneId);
    }

    public static ZonedDateTime y(long j11, int i11, ZoneId zoneId) {
        ZoneOffset zoneOffsetD = zoneId.D().d(Instant.ofEpochSecond(j11, i11));
        return new ZonedDateTime(LocalDateTime.K(j11, i11, zoneOffsetD), zoneId, zoneOffsetD);
    }

    public static ZonedDateTime D(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof ZonedDateTime) {
            return (ZonedDateTime) temporalAccessor;
        }
        try {
            ZoneId zoneIdY = ZoneId.y(temporalAccessor);
            j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
            if (!temporalAccessor.i(aVar)) {
                return K(LocalDateTime.I(LocalDate.from(temporalAccessor), j.I(temporalAccessor)), zoneIdY, null);
            }
            return y(temporalAccessor.j(aVar), temporalAccessor.h(j$.time.temporal.a.NANO_OF_SECOND), zoneIdY);
        } catch (DateTimeException e11) {
            throw new DateTimeException("Unable to obtain ZonedDateTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e11);
        }
    }

    public static ZonedDateTime parse(CharSequence charSequence) {
        return parse(charSequence, DateTimeFormatter.f40587g);
    }

    public static ZonedDateTime parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (ZonedDateTime) dateTimeFormatter.b(charSequence, new f(2));
    }

    public ZonedDateTime(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        this.f40518a = localDateTime;
        this.f40519b = zoneOffset;
        this.f40520c = zoneId;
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
            if (oVar == j$.time.temporal.a.INSTANT_SECONDS || oVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return ((j$.time.temporal.a) oVar).f40727b;
            }
            return this.f40518a.l(oVar);
        }
        return oVar.D(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i11 = x.f40780a[((j$.time.temporal.a) oVar).ordinal()];
            if (i11 == 1) {
                throw new j$.time.temporal.q("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i11 == 2) {
                return this.f40519b.f40516b;
            }
            return this.f40518a.h(oVar);
        }
        return super.h(oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i11 = x.f40780a[((j$.time.temporal.a) oVar).ordinal()];
            if (i11 == 1) {
                return b0();
            }
            if (i11 == 2) {
                return this.f40519b.f40516b;
            }
            return this.f40518a.j(oVar);
        }
        return oVar.S(this);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneOffset o() {
        return this.f40519b;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneId L() {
        return this.f40520c;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoZonedDateTime G(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        return this.f40520c.equals(zoneId) ? this : K(this.f40518a, zoneId, this.f40519b);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    /* JADX INFO: renamed from: withZoneSameInstant, reason: merged with bridge method [inline-methods] */
    public ZonedDateTime p(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        return this.f40520c.equals(zoneId) ? this : y(this.f40518a.x(this.f40519b), this.f40518a.f40503b.f40704d, zoneId);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoLocalDateTime z() {
        return this.f40518a;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoLocalDate n() {
        return this.f40518a.f40502a;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final j k() {
        return this.f40518a.f40503b;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime m(LocalDate localDate) {
        return K(LocalDateTime.I(localDate, this.f40518a.f40503b), this.f40520c, this.f40519b);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime a(long j11, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
            int i11 = x.f40780a[aVar.ordinal()];
            if (i11 == 1) {
                return y(j11, this.f40518a.f40503b.f40704d, this.f40520c);
            }
            if (i11 != 2) {
                return K(this.f40518a.a(j11, oVar), this.f40520c, this.f40519b);
            }
            ZoneOffset zoneOffsetF0 = ZoneOffset.f0(aVar.f40727b.a(j11, aVar));
            return (zoneOffsetF0.equals(this.f40519b) || !this.f40520c.D().f(this.f40518a).contains(zoneOffsetF0)) ? this : new ZonedDateTime(this.f40518a, this.f40520c, zoneOffsetF0);
        }
        return (ZonedDateTime) oVar.Z(this, j11);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime b(long j11, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            ChronoUnit chronoUnit = (ChronoUnit) temporalUnit;
            if (chronoUnit.compareTo(ChronoUnit.DAYS) >= 0 && chronoUnit != ChronoUnit.FOREVER) {
                return K(this.f40518a.b(j11, temporalUnit), this.f40520c, this.f40519b);
            }
            LocalDateTime localDateTimeB = this.f40518a.b(j11, temporalUnit);
            ZoneOffset zoneOffset = this.f40519b;
            ZoneId zoneId = this.f40520c;
            Objects.requireNonNull(localDateTimeB, "localDateTime");
            Objects.requireNonNull(zoneOffset, "offset");
            Objects.requireNonNull(zoneId, "zone");
            if (zoneId.D().f(localDateTimeB).contains(zoneOffset)) {
                return new ZonedDateTime(localDateTimeB, zoneId, zoneOffset);
            }
            return y(localDateTimeB.x(zoneOffset), localDateTimeB.f40503b.f40704d, zoneId);
        }
        return (ZonedDateTime) temporalUnit.y(this, j11);
    }

    @Override // j$.time.temporal.Temporal
    public final ChronoZonedDateTime c(long j11, TemporalUnit temporalUnit) {
        return j11 == Long.MIN_VALUE ? b(Long.MAX_VALUE, temporalUnit).b(1L, temporalUnit) : b(-j11, temporalUnit);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal c(long j11, TemporalUnit temporalUnit) {
        return j11 == Long.MIN_VALUE ? b(Long.MAX_VALUE, temporalUnit).b(1L, temporalUnit) : b(-j11, temporalUnit);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object e(f fVar) {
        if (fVar == j$.time.temporal.p.f40749f) {
            return this.f40518a.f40502a;
        }
        return super.e(fVar);
    }

    @Override // j$.time.temporal.Temporal
    public final long until(Temporal temporal, TemporalUnit temporalUnit) {
        ZonedDateTime zonedDateTimeD = D(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            ZonedDateTime zonedDateTimeP = zonedDateTimeD.p(this.f40520c);
            ChronoUnit chronoUnit = (ChronoUnit) temporalUnit;
            if (chronoUnit.compareTo(ChronoUnit.DAYS) >= 0 && chronoUnit != ChronoUnit.FOREVER) {
                return this.f40518a.until(zonedDateTimeP.f40518a, temporalUnit);
            }
            return new OffsetDateTime(this.f40518a, this.f40519b).until(new OffsetDateTime(zonedDateTimeP.f40518a, zonedDateTimeP.f40519b), temporalUnit);
        }
        return temporalUnit.between(this, zonedDateTimeD);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZonedDateTime) {
            ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
            if (this.f40518a.equals(zonedDateTime.f40518a) && this.f40519b.equals(zonedDateTime.f40519b) && this.f40520c.equals(zonedDateTime.f40520c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f40518a.hashCode() ^ this.f40519b.f40516b) ^ Integer.rotateLeft(this.f40520c.hashCode(), 3);
    }

    public final String toString() {
        String str = this.f40518a.toString() + this.f40519b.f40517c;
        ZoneOffset zoneOffset = this.f40519b;
        ZoneId zoneId = this.f40520c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }

    private Object writeReplace() {
        return new r((byte) 6, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
