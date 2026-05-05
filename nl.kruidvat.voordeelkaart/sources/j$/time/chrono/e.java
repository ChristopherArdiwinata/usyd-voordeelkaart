package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements ChronoLocalDateTime, Temporal, j$.time.temporal.l, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient ChronoLocalDate f40532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient j$.time.j f40533b;

    public static e y(j jVar, Temporal temporal) {
        e eVar = (e) temporal;
        if (jVar.equals(eVar.g())) {
            return eVar;
        }
        throw new ClassCastException("Chronology mismatch, required: " + jVar.r() + ", actual: " + eVar.g().r());
    }

    public e(ChronoLocalDate chronoLocalDate, j$.time.j jVar) {
        Objects.requireNonNull(jVar, "time");
        this.f40532a = chronoLocalDate;
        this.f40533b = jVar;
    }

    public final e S(Temporal temporal, j$.time.j jVar) {
        ChronoLocalDate chronoLocalDate = this.f40532a;
        return (chronoLocalDate == temporal && this.f40533b == jVar) ? this : new e(c.y(chronoLocalDate.g(), temporal), jVar);
    }

    public final int hashCode() {
        return this.f40532a.hashCode() ^ this.f40533b.hashCode();
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final ChronoLocalDate n() {
        return this.f40532a;
    }

    public final String toString() {
        return this.f40532a.toString() + "T" + this.f40533b.toString();
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final j$.time.j k() {
        return this.f40533b;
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
            return (((j$.time.temporal.a) oVar).d0() ? this.f40533b : this.f40532a).l(oVar);
        }
        return oVar.D(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).d0() ? this.f40533b.h(oVar) : this.f40532a.h(oVar);
        }
        return l(oVar).a(j(oVar), oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).d0() ? this.f40533b.j(oVar) : this.f40532a.j(oVar);
        }
        return oVar.S(this);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: d */
    public final ChronoLocalDateTime m(LocalDate localDate) {
        return S(localDate, this.f40533b);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: d */
    public final Temporal m(LocalDate localDate) {
        return S(localDate, this.f40533b);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final e a(long j11, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) oVar).d0()) {
                return S(this.f40532a, this.f40533b.a(j11, oVar));
            }
            return S(this.f40532a.a(j11, oVar), this.f40533b);
        }
        return y(this.f40532a.g(), oVar.Z(this, j11));
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final e b(long j11, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return y(this.f40532a.g(), temporalUnit.y(this, j11));
        }
        switch (d.f40530a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return I(this.f40532a, 0L, 0L, 0L, j11);
            case 2:
                e eVarS = S(this.f40532a.b(j11 / 86400000000L, (TemporalUnit) ChronoUnit.DAYS), this.f40533b);
                return eVarS.I(eVarS.f40532a, 0L, 0L, 0L, (j11 % 86400000000L) * 1000);
            case 3:
                e eVarS2 = S(this.f40532a.b(j11 / 86400000, (TemporalUnit) ChronoUnit.DAYS), this.f40533b);
                return eVarS2.I(eVarS2.f40532a, 0L, 0L, 0L, (j11 % 86400000) * 1000000);
            case 4:
                return I(this.f40532a, 0L, 0L, j11, 0L);
            case 5:
                return I(this.f40532a, 0L, j11, 0L, 0L);
            case 6:
                return I(this.f40532a, j11, 0L, 0L, 0L);
            case 7:
                e eVarS3 = S(this.f40532a.b(j11 / 256, (TemporalUnit) ChronoUnit.DAYS), this.f40533b);
                return eVarS3.I(eVarS3.f40532a, (j11 % 256) * 12, 0L, 0L, 0L);
            default:
                return S(this.f40532a.b(j11, temporalUnit), this.f40533b);
        }
    }

    public final e I(ChronoLocalDate chronoLocalDate, long j11, long j12, long j13, long j14) {
        if ((j11 | j12 | j13 | j14) == 0) {
            return S(chronoLocalDate, this.f40533b);
        }
        long j15 = j11 / 24;
        long j16 = ((j11 % 24) * 3600000000000L) + ((j12 % 1440) * 60000000000L) + ((j13 % 86400) * 1000000000) + (j14 % 86400000000000L);
        long jI0 = this.f40533b.i0();
        long j17 = j16 + jI0;
        long jFloorDiv = Math.floorDiv(j17, 86400000000000L) + j15 + (j12 / 1440) + (j13 / 86400) + (j14 / 86400000000000L);
        long jFloorMod = Math.floorMod(j17, 86400000000000L);
        return S(chronoLocalDate.b(jFloorDiv, (TemporalUnit) ChronoUnit.DAYS), jFloorMod == jI0 ? this.f40533b : j$.time.j.Z(jFloorMod));
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final ChronoZonedDateTime H(ZoneId zoneId) {
        return i.D(zoneId, null, this);
    }

    @Override // j$.time.temporal.Temporal
    public final long until(Temporal temporal, TemporalUnit temporalUnit) {
        Objects.requireNonNull(temporal, "endExclusive");
        ChronoLocalDateTime chronoLocalDateTimeP = g().P(temporal);
        if (!(temporalUnit instanceof ChronoUnit)) {
            Objects.requireNonNull(temporalUnit, "unit");
            return temporalUnit.between(this, chronoLocalDateTimeP);
        }
        ChronoUnit chronoUnit = (ChronoUnit) temporalUnit;
        ChronoUnit chronoUnit2 = ChronoUnit.DAYS;
        if (chronoUnit.compareTo(chronoUnit2) >= 0) {
            ChronoLocalDate chronoLocalDateN = chronoLocalDateTimeP.n();
            if (chronoLocalDateTimeP.k().compareTo(this.f40533b) < 0) {
                chronoLocalDateN = chronoLocalDateN.c(1L, (TemporalUnit) chronoUnit2);
            }
            return this.f40532a.until(chronoLocalDateN, temporalUnit);
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        long j11 = chronoLocalDateTimeP.j(aVar) - this.f40532a.j(aVar);
        switch (d.f40530a[chronoUnit.ordinal()]) {
            case 1:
                j11 = Math.multiplyExact(j11, 86400000000000L);
                break;
            case 2:
                j11 = Math.multiplyExact(j11, 86400000000L);
                break;
            case 3:
                j11 = Math.multiplyExact(j11, 86400000L);
                break;
            case 4:
                j11 = Math.multiplyExact(j11, 86400);
                break;
            case 5:
                j11 = Math.multiplyExact(j11, 1440);
                break;
            case 6:
                j11 = Math.multiplyExact(j11, 24);
                break;
            case 7:
                j11 = Math.multiplyExact(j11, 2);
                break;
        }
        return Math.addExact(j11, this.f40533b.until(chronoLocalDateTimeP.k(), temporalUnit));
    }

    private Object writeReplace() {
        return new c0((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoLocalDateTime) && compareTo((ChronoLocalDateTime) obj) == 0;
    }
}
