package j$.time.chrono;

import j$.time.Duration;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements ChronoZonedDateTime, Serializable {
    private static final long serialVersionUID = -5261813987200935591L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient e f40545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient ZoneOffset f40546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient ZoneId f40547c;

    public static i D(ZoneId zoneId, ZoneOffset zoneOffset, e eVar) {
        Objects.requireNonNull(eVar, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new i(zoneId, (ZoneOffset) zoneId, eVar);
        }
        j$.time.zone.f fVarD = zoneId.D();
        LocalDateTime localDateTimeD = LocalDateTime.D(eVar);
        List listF = fVarD.f(localDateTimeD);
        if (listF.size() == 1) {
            zoneOffset = (ZoneOffset) listF.get(0);
        } else if (listF.size() != 0) {
            if (zoneOffset == null || !listF.contains(zoneOffset)) {
                zoneOffset = (ZoneOffset) listF.get(0);
            }
            eVar = eVar;
        } else {
            Object objE = fVarD.e(localDateTimeD);
            j$.time.zone.b bVar = objE instanceof j$.time.zone.b ? (j$.time.zone.b) objE : null;
            eVar = eVar.I(eVar.f40532a, 0L, 0L, Duration.D(bVar.f40787d.f40516b - bVar.f40786c.f40516b, 0).getSeconds(), 0L);
            zoneOffset = bVar.f40787d;
        }
        Objects.requireNonNull(zoneOffset, "offset");
        return new i(zoneId, zoneOffset, eVar);
    }

    public static i I(j jVar, Instant instant, ZoneId zoneId) {
        ZoneOffset zoneOffsetD = zoneId.D().d(instant);
        Objects.requireNonNull(zoneOffsetD, "offset");
        return new i(zoneId, zoneOffsetD, (e) jVar.P(LocalDateTime.K(instant.getEpochSecond(), instant.getNano(), zoneOffsetD)));
    }

    public static i y(j jVar, Temporal temporal) {
        i iVar = (i) temporal;
        if (jVar.equals(iVar.g())) {
            return iVar;
        }
        throw new ClassCastException("Chronology mismatch, required: " + jVar.r() + ", actual: " + iVar.g().r());
    }

    public i(ZoneId zoneId, ZoneOffset zoneOffset, e eVar) {
        Objects.requireNonNull(eVar, "dateTime");
        this.f40545a = eVar;
        Objects.requireNonNull(zoneOffset, "offset");
        this.f40546b = zoneOffset;
        Objects.requireNonNull(zoneId, "zone");
        this.f40547c = zoneId;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneOffset o() {
        return this.f40546b;
    }

    public final int hashCode() {
        return (this.f40545a.hashCode() ^ this.f40546b.f40516b) ^ Integer.rotateLeft(this.f40547c.hashCode(), 3);
    }

    public final String toString() {
        String str = this.f40545a.toString() + this.f40546b.f40517c;
        ZoneOffset zoneOffset = this.f40546b;
        ZoneId zoneId = this.f40547c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoLocalDateTime z() {
        return this.f40545a;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneId L() {
        return this.f40547c;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoZonedDateTime G(ZoneId zoneId) {
        return D(zoneId, this.f40546b, this.f40545a);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoZonedDateTime p(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        if (this.f40547c.equals(zoneId)) {
            return this;
        }
        return I(g(), Instant.ofEpochSecond(this.f40545a.x(this.f40546b), r0.k().f40704d), zoneId);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return true;
        }
        return oVar != null && oVar.y(this);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime, j$.time.temporal.Temporal
    public final ChronoZonedDateTime a(long j11, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
            int i11 = h.f40543a[aVar.ordinal()];
            if (i11 == 1) {
                return b(j11 - b0(), (TemporalUnit) ChronoUnit.SECONDS);
            }
            if (i11 == 2) {
                ZoneOffset zoneOffsetF0 = ZoneOffset.f0(aVar.f40727b.a(j11, aVar));
                return I(g(), Instant.ofEpochSecond(this.f40545a.x(zoneOffsetF0), r5.k().f40704d), this.f40547c);
            }
            return D(this.f40547c, this.f40546b, this.f40545a.a(j11, oVar));
        }
        return y(g(), oVar.Z(this, j11));
    }

    @Override // j$.time.chrono.ChronoZonedDateTime, j$.time.temporal.Temporal
    public final ChronoZonedDateTime b(long j11, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            return m(this.f40545a.b(j11, temporalUnit));
        }
        return y(g(), temporalUnit.y(this, j11));
    }

    @Override // j$.time.temporal.Temporal
    public final long until(Temporal temporal, TemporalUnit temporalUnit) {
        Objects.requireNonNull(temporal, "endExclusive");
        ChronoZonedDateTime chronoZonedDateTimeV = g().v(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            return this.f40545a.until(chronoZonedDateTimeV.p(this.f40546b).z(), temporalUnit);
        }
        Objects.requireNonNull(temporalUnit, "unit");
        return temporalUnit.between(this, chronoZonedDateTimeV);
    }

    private Object writeReplace() {
        return new c0((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoZonedDateTime) && compareTo((ChronoZonedDateTime) obj) == 0;
    }
}
