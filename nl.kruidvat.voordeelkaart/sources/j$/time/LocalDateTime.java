package j$.time;

import j$.time.chrono.ChronoLocalDate;
import j$.time.chrono.ChronoLocalDateTime;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class LocalDateTime implements Temporal, j$.time.temporal.l, ChronoLocalDateTime<LocalDate>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LocalDateTime f40500c = I(LocalDate.f40495d, j.f40697e);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LocalDateTime f40501d = I(LocalDate.f40496e, j.f40698f);
    private static final long serialVersionUID = 6207766400415563566L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocalDate f40502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f40503b;

    public static LocalDateTime now() {
        a aVarE = b.e();
        Instant instantOfEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
        return K(instantOfEpochMilli.getEpochSecond(), instantOfEpochMilli.getNano(), aVarE.f40522a.D().d(instantOfEpochMilli));
    }

    public static LocalDateTime now(ZoneId zoneId) {
        a aVarD = b.d(zoneId);
        Objects.requireNonNull(aVarD, "clock");
        Instant instantOfEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
        return K(instantOfEpochMilli.getEpochSecond(), instantOfEpochMilli.getNano(), aVarD.f40522a.D().d(instantOfEpochMilli));
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    /* JADX INFO: renamed from: atZone, reason: merged with bridge method [inline-methods] */
    public ZonedDateTime H(ZoneId zoneId) {
        return ZonedDateTime.K(this, zoneId, null);
    }

    public static LocalDateTime I(LocalDate localDate, j jVar) {
        Objects.requireNonNull(localDate, "date");
        Objects.requireNonNull(jVar, "time");
        return new LocalDateTime(localDate, jVar);
    }

    public static LocalDateTime K(long j11, int i11, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        long j12 = i11;
        j$.time.temporal.a.NANO_OF_SECOND.c0(j12);
        long j13 = j11 + ((long) zoneOffset.f40516b);
        long j14 = 86400;
        return new LocalDateTime(LocalDate.h0(Math.floorDiv(j13, j14)), j.Z((((long) ((int) Math.floorMod(j13, j14))) * 1000000000) + j12));
    }

    public static LocalDateTime D(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof LocalDateTime) {
            return (LocalDateTime) temporalAccessor;
        }
        if (!(temporalAccessor instanceof ZonedDateTime)) {
            if (temporalAccessor instanceof OffsetDateTime) {
                return ((OffsetDateTime) temporalAccessor).toLocalDateTime();
            }
            try {
                return new LocalDateTime(LocalDate.from(temporalAccessor), j.I(temporalAccessor));
            } catch (DateTimeException e11) {
                throw new DateTimeException("Unable to obtain LocalDateTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e11);
            }
        }
        return ((ZonedDateTime) temporalAccessor).f40518a;
    }

    public static LocalDateTime parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalDateTime) dateTimeFormatter.b(charSequence, new f(1));
    }

    public LocalDateTime(LocalDate localDate, j jVar) {
        this.f40502a = localDate;
        this.f40503b = jVar;
    }

    public final LocalDateTime e0(LocalDate localDate, j jVar) {
        return (this.f40502a == localDate && this.f40503b == jVar) ? this : new LocalDateTime(localDate, jVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar != null && oVar.y(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        return aVar.isDateBased() || aVar.d0();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r l(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).d0() ? this.f40503b.l(oVar) : this.f40502a.l(oVar);
        }
        return oVar.D(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).d0() ? this.f40503b.h(oVar) : this.f40502a.h(oVar);
        }
        return super.h(oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).d0() ? this.f40503b.j(oVar) : this.f40502a.j(oVar);
        }
        return oVar.S(this);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final ChronoLocalDate n() {
        return this.f40502a;
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final j k() {
        return this.f40503b;
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: d */
    public final ChronoLocalDateTime m(LocalDate localDate) {
        return e0(localDate, this.f40503b);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: d */
    public final Temporal m(LocalDate localDate) {
        return e0(localDate, this.f40503b);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime a(long j11, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) oVar).d0()) {
                return e0(this.f40502a, this.f40503b.a(j11, oVar));
            }
            return e0(this.f40502a.a(j11, oVar), this.f40503b);
        }
        return (LocalDateTime) oVar.Z(this, j11);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime b(long j11, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (LocalDateTime) temporalUnit.y(this, j11);
        }
        switch (h.f40694a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return c0(this.f40502a, 0L, 0L, 0L, j11, 1);
            case 2:
                LocalDateTime localDateTimePlusDays = plusDays(j11 / 86400000000L);
                return localDateTimePlusDays.c0(localDateTimePlusDays.f40502a, 0L, 0L, 0L, (j11 % 86400000000L) * 1000, 1);
            case 3:
                LocalDateTime localDateTimePlusDays2 = plusDays(j11 / 86400000);
                return localDateTimePlusDays2.c0(localDateTimePlusDays2.f40502a, 0L, 0L, 0L, (j11 % 86400000) * 1000000, 1);
            case 4:
                return Z(j11);
            case 5:
                return c0(this.f40502a, 0L, j11, 0L, 0L, 1);
            case 6:
                return c0(this.f40502a, j11, 0L, 0L, 0L, 1);
            case 7:
                LocalDateTime localDateTimePlusDays3 = plusDays(j11 / 256);
                return localDateTimePlusDays3.c0(localDateTimePlusDays3.f40502a, (j11 % 256) * 12, 0L, 0L, 0L, 1);
            default:
                return e0(this.f40502a.b(j11, temporalUnit), this.f40503b);
        }
    }

    public LocalDateTime plusYears(long j11) {
        return e0(this.f40502a.m0(j11), this.f40503b);
    }

    public LocalDateTime plusWeeks(long j11) {
        return e0(this.f40502a.l0(j11), this.f40503b);
    }

    public LocalDateTime plusDays(long j11) {
        return e0(this.f40502a.k0(j11), this.f40503b);
    }

    public final LocalDateTime Z(long j11) {
        return c0(this.f40502a, 0L, 0L, j11, 0L, 1);
    }

    @Override // j$.time.temporal.Temporal
    public final ChronoLocalDateTime c(long j11, TemporalUnit temporalUnit) {
        return j11 == Long.MIN_VALUE ? b(Long.MAX_VALUE, temporalUnit).b(1L, temporalUnit) : b(-j11, temporalUnit);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal c(long j11, TemporalUnit temporalUnit) {
        return j11 == Long.MIN_VALUE ? b(Long.MAX_VALUE, temporalUnit).b(1L, temporalUnit) : b(-j11, temporalUnit);
    }

    public LocalDateTime minusDays(long j11) {
        return j11 == Long.MIN_VALUE ? plusDays(Long.MAX_VALUE).plusDays(1L) : plusDays(-j11);
    }

    public LocalDateTime minusHours(long j11) {
        return c0(this.f40502a, j11, 0L, 0L, 0L, -1);
    }

    public LocalDateTime minusMinutes(long j11) {
        return c0(this.f40502a, 0L, j11, 0L, 0L, -1);
    }

    public final LocalDateTime c0(LocalDate localDate, long j11, long j12, long j13, long j14, int i11) {
        if ((j11 | j12 | j13 | j14) == 0) {
            return e0(localDate, this.f40503b);
        }
        long j15 = i11;
        long jI0 = this.f40503b.i0();
        long j16 = ((((j11 % 24) * 3600000000000L) + ((j12 % 1440) * 60000000000L) + ((j13 % 86400) * 1000000000) + (j14 % 86400000000000L)) * j15) + jI0;
        long jFloorDiv = Math.floorDiv(j16, 86400000000000L) + (((j11 / 24) + (j12 / 1440) + (j13 / 86400) + (j14 / 86400000000000L)) * j15);
        long jFloorMod = Math.floorMod(j16, 86400000000000L);
        return e0(localDate.k0(jFloorDiv), jFloorMod == jI0 ? this.f40503b : j.Z(jFloorMod));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object e(f fVar) {
        if (fVar == j$.time.temporal.p.f40749f) {
            return this.f40502a;
        }
        return super.e(fVar);
    }

    @Override // j$.time.temporal.Temporal
    public long until(Temporal temporal, TemporalUnit temporalUnit) {
        long jMultiplyExact;
        long j11;
        LocalDateTime localDateTimeD = D(temporal);
        if (!(temporalUnit instanceof ChronoUnit)) {
            return temporalUnit.between(this, localDateTimeD);
        }
        ChronoUnit chronoUnit = (ChronoUnit) temporalUnit;
        if (chronoUnit.compareTo(ChronoUnit.DAYS) >= 0) {
            LocalDate localDateK0 = localDateTimeD.f40502a;
            if (localDateK0.isAfter(this.f40502a) && localDateTimeD.f40503b.compareTo(this.f40503b) < 0) {
                localDateK0 = localDateK0.minusDays(1L);
            } else if (localDateK0.isBefore(this.f40502a) && localDateTimeD.f40503b.compareTo(this.f40503b) > 0) {
                localDateK0 = localDateK0.k0(1L);
            }
            return this.f40502a.until(localDateK0, temporalUnit);
        }
        LocalDate localDate = this.f40502a;
        LocalDate localDate2 = localDateTimeD.f40502a;
        localDate.getClass();
        long jM = localDate2.M() - localDate.M();
        if (jM == 0) {
            return this.f40503b.until(localDateTimeD.f40503b, temporalUnit);
        }
        long jI0 = localDateTimeD.f40503b.i0() - this.f40503b.i0();
        if (jM > 0) {
            jMultiplyExact = jM - 1;
            j11 = jI0 + 86400000000000L;
        } else {
            jMultiplyExact = jM + 1;
            j11 = jI0 - 86400000000000L;
        }
        switch (h.f40694a[chronoUnit.ordinal()]) {
            case 1:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 86400000000000L);
                break;
            case 2:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 86400000000L);
                j11 /= 1000;
                break;
            case 3:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 86400000L);
                j11 /= 1000000;
                break;
            case 4:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 86400);
                j11 /= 1000000000;
                break;
            case 5:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 1440);
                j11 /= 60000000000L;
                break;
            case 6:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 24);
                j11 /= 3600000000000L;
                break;
            case 7:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 2);
                j11 /= 43200000000000L;
                break;
        }
        return Math.addExact(jMultiplyExact, j11);
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.format(this);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, java.lang.Comparable
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ChronoLocalDateTime chronoLocalDateTime) {
        if (chronoLocalDateTime instanceof LocalDateTime) {
            return y((LocalDateTime) chronoLocalDateTime);
        }
        return super.compareTo(chronoLocalDateTime);
    }

    public final int y(LocalDateTime localDateTime) {
        int iY = this.f40502a.y(localDateTime.f40502a);
        return iY == 0 ? this.f40503b.compareTo(localDateTime.f40503b) : iY;
    }

    public boolean isAfter(ChronoLocalDateTime<?> chronoLocalDateTime) {
        if (chronoLocalDateTime instanceof LocalDateTime) {
            return y((LocalDateTime) chronoLocalDateTime) > 0;
        }
        long jM = this.f40502a.M();
        long jM2 = chronoLocalDateTime.n().M();
        if (jM <= jM2) {
            return jM == jM2 && this.f40503b.i0() > chronoLocalDateTime.k().i0();
        }
        return true;
    }

    public boolean isBefore(ChronoLocalDateTime<?> chronoLocalDateTime) {
        if (chronoLocalDateTime instanceof LocalDateTime) {
            return y((LocalDateTime) chronoLocalDateTime) < 0;
        }
        long jM = this.f40502a.M();
        long jM2 = chronoLocalDateTime.n().M();
        if (jM >= jM2) {
            return jM == jM2 && this.f40503b.i0() < chronoLocalDateTime.k().i0();
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            if (this.f40502a.equals(localDateTime.f40502a) && this.f40503b.equals(localDateTime.f40503b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f40502a.hashCode() ^ this.f40503b.hashCode();
    }

    public final String toString() {
        return this.f40502a.toString() + "T" + this.f40503b.toString();
    }

    private Object writeReplace() {
        return new r((byte) 5, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
