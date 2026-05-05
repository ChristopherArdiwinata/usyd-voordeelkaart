package j$.time;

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
public final class Instant implements Temporal, j$.time.temporal.l, Comparable<Instant>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Instant f40492c = new Instant(0, 0);
    private static final long serialVersionUID = -665713676816604388L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f40493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40494b;

    @Override // java.lang.Comparable
    public final int compareTo(Instant instant) {
        Instant instant2 = instant;
        int iCompare = Long.compare(this.f40493a, instant2.f40493a);
        return iCompare != 0 ? iCompare : this.f40494b - instant2.f40494b;
    }

    static {
        ofEpochSecond(-31557014167219200L, 0L);
        ofEpochSecond(31556889864403199L, 999999999L);
    }

    public static Instant ofEpochSecond(long j11, long j12) {
        return y(Math.addExact(j11, Math.floorDiv(j12, 1000000000L)), (int) Math.floorMod(j12, 1000000000L));
    }

    public static Instant ofEpochMilli(long j11) {
        long j12 = 1000;
        return y(Math.floorDiv(j11, j12), ((int) Math.floorMod(j11, j12)) * 1000000);
    }

    public static Instant D(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof Instant) {
            return (Instant) temporalAccessor;
        }
        Objects.requireNonNull(temporalAccessor, "temporal");
        try {
            return ofEpochSecond(temporalAccessor.j(j$.time.temporal.a.INSTANT_SECONDS), temporalAccessor.h(j$.time.temporal.a.NANO_OF_SECOND));
        } catch (DateTimeException e11) {
            throw new DateTimeException("Unable to obtain Instant from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e11);
        }
    }

    public static Instant y(long j11, int i11) {
        if ((((long) i11) | j11) == 0) {
            return f40492c;
        }
        if (j11 < -31557014167219200L || j11 > 31556889864403199L) {
            throw new DateTimeException("Instant exceeds minimum or maximum instant");
        }
        return new Instant(j11, i11);
    }

    public Instant(long j11, int i11) {
        this.f40493a = j11;
        this.f40494b = i11;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.o oVar) {
        return oVar instanceof j$.time.temporal.a ? oVar == j$.time.temporal.a.INSTANT_SECONDS || oVar == j$.time.temporal.a.NANO_OF_SECOND || oVar == j$.time.temporal.a.MICRO_OF_SECOND || oVar == j$.time.temporal.a.MILLI_OF_SECOND : oVar != null && oVar.y(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return super.l(oVar).a(oVar.S(this), oVar);
        }
        int i11 = e.f40584a[((j$.time.temporal.a) oVar).ordinal()];
        if (i11 == 1) {
            return this.f40494b;
        }
        if (i11 == 2) {
            return this.f40494b / 1000;
        }
        if (i11 == 3) {
            return this.f40494b / 1000000;
        }
        if (i11 == 4) {
            j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
            aVar.f40727b.a(this.f40493a, aVar);
        }
        throw new j$.time.temporal.q(c.a("Unsupported field: ", oVar));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        int i11;
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.S(this);
        }
        int i12 = e.f40584a[((j$.time.temporal.a) oVar).ordinal()];
        if (i12 == 1) {
            i11 = this.f40494b;
        } else if (i12 == 2) {
            i11 = this.f40494b / 1000;
        } else {
            if (i12 != 3) {
                if (i12 == 4) {
                    return this.f40493a;
                }
                throw new j$.time.temporal.q(c.a("Unsupported field: ", oVar));
            }
            i11 = this.f40494b / 1000000;
        }
        return i11;
    }

    public long getEpochSecond() {
        return this.f40493a;
    }

    public int getNano() {
        return this.f40494b;
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: d */
    public final Temporal m(LocalDate localDate) {
        return (Instant) localDate.f(this);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal a(long j11, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (Instant) oVar.Z(this, j11);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        aVar.c0(j11);
        int i11 = e.f40584a[aVar.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                int i12 = ((int) j11) * 1000;
                if (i12 != this.f40494b) {
                    return y(this.f40493a, i12);
                }
            } else if (i11 == 3) {
                int i13 = ((int) j11) * 1000000;
                if (i13 != this.f40494b) {
                    return y(this.f40493a, i13);
                }
            } else {
                if (i11 != 4) {
                    throw new j$.time.temporal.q(c.a("Unsupported field: ", oVar));
                }
                if (j11 != this.f40493a) {
                    return y(j11, this.f40494b);
                }
            }
        } else if (j11 != this.f40494b) {
            return y(this.f40493a, (int) j11);
        }
        return this;
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: plus, reason: merged with bridge method [inline-methods] */
    public Instant b(long j11, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (Instant) temporalUnit.y(this, j11);
        }
        switch (e.f40585b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return I(0L, j11);
            case 2:
                return I(j11 / 1000000, (j11 % 1000000) * 1000);
            case 3:
                return I(j11 / 1000, (j11 % 1000) * 1000000);
            case 4:
                return I(j11, 0L);
            case 5:
                return I(Math.multiplyExact(j11, 60), 0L);
            case 6:
                return I(Math.multiplyExact(j11, 3600), 0L);
            case 7:
                return I(Math.multiplyExact(j11, 43200), 0L);
            case 8:
                return I(Math.multiplyExact(j11, 86400), 0L);
            default:
                throw new j$.time.temporal.q("Unsupported unit: " + temporalUnit);
        }
    }

    public final Instant I(long j11, long j12) {
        if ((j11 | j12) == 0) {
            return this;
        }
        return ofEpochSecond(Math.addExact(Math.addExact(this.f40493a, j11), j12 / 1000000000), ((long) this.f40494b) + (j12 % 1000000000));
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: minus, reason: merged with bridge method [inline-methods] */
    public Instant c(long j11, TemporalUnit temporalUnit) {
        return j11 == Long.MIN_VALUE ? b(Long.MAX_VALUE, temporalUnit).b(1L, temporalUnit) : b(-j11, temporalUnit);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object e(f fVar) {
        if (fVar == j$.time.temporal.p.f40746c) {
            return ChronoUnit.NANOS;
        }
        if (fVar == j$.time.temporal.p.f40745b || fVar == j$.time.temporal.p.f40744a || fVar == j$.time.temporal.p.f40748e || fVar == j$.time.temporal.p.f40747d || fVar == j$.time.temporal.p.f40749f || fVar == j$.time.temporal.p.f40750g) {
            return null;
        }
        return fVar.l(this);
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        return temporal.a(this.f40493a, j$.time.temporal.a.INSTANT_SECONDS).a(this.f40494b, j$.time.temporal.a.NANO_OF_SECOND);
    }

    @Override // j$.time.temporal.Temporal
    public final long until(Temporal temporal, TemporalUnit temporalUnit) {
        Instant instantD = D(temporal);
        if (!(temporalUnit instanceof ChronoUnit)) {
            return temporalUnit.between(this, instantD);
        }
        switch (e.f40585b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return Math.addExact(Math.multiplyExact(Math.subtractExact(instantD.f40493a, this.f40493a), 1000000000L), instantD.f40494b - this.f40494b);
            case 2:
                return Math.addExact(Math.multiplyExact(Math.subtractExact(instantD.f40493a, this.f40493a), 1000000000L), instantD.f40494b - this.f40494b) / 1000;
            case 3:
                return Math.subtractExact(instantD.toEpochMilli(), toEpochMilli());
            case 4:
                return K(instantD);
            case 5:
                return K(instantD) / 60;
            case 6:
                return K(instantD) / 3600;
            case 7:
                return K(instantD) / 43200;
            case 8:
                return K(instantD) / 86400;
            default:
                throw new j$.time.temporal.q("Unsupported unit: " + temporalUnit);
        }
    }

    public final long K(Instant instant) {
        long jSubtractExact = Math.subtractExact(instant.f40493a, this.f40493a);
        long j11 = instant.f40494b - this.f40494b;
        return (jSubtractExact <= 0 || j11 >= 0) ? (jSubtractExact >= 0 || j11 <= 0) ? jSubtractExact : jSubtractExact + 1 : jSubtractExact - 1;
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.y(this, zoneOffset);
    }

    public ZonedDateTime atZone(ZoneId zoneId) {
        return ZonedDateTime.I(this, zoneId);
    }

    public long toEpochMilli() {
        long j11 = this.f40493a;
        return (j11 >= 0 || this.f40494b <= 0) ? Math.addExact(Math.multiplyExact(j11, 1000), this.f40494b / 1000000) : Math.addExact(Math.multiplyExact(j11 + 1, 1000), (this.f40494b / 1000000) - 1000);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Instant) {
            Instant instant = (Instant) obj;
            if (this.f40493a == instant.f40493a && this.f40494b == instant.f40494b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f40493a;
        return (this.f40494b * 51) + ((int) (j11 ^ (j11 >>> 32)));
    }

    public final String toString() {
        return DateTimeFormatter.f40588h.format(this);
    }

    private Object writeReplace() {
        return new r((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
