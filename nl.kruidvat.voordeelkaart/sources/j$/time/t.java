package j$.time;

import j$.time.format.DateTimeFormatterBuilder;
import j$.time.format.d0;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements Temporal, j$.time.temporal.l, Comparable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f40721b = 0;
    private static final long serialVersionUID = -23038383694477807L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f40722a;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f40722a - ((t) obj).f40722a;
    }

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.m(j$.time.temporal.a.YEAR, 4, 10, d0.EXCEEDS_PAD);
        dateTimeFormatterBuilder.toFormatter();
    }

    public static t y(int i11) {
        j$.time.temporal.a.YEAR.c0(i11);
        return new t(i11);
    }

    @Override // j$.time.temporal.Temporal
    public final long until(Temporal temporal, TemporalUnit temporalUnit) {
        t tVarY;
        if (temporal instanceof t) {
            tVarY = (t) temporal;
        } else {
            Objects.requireNonNull(temporal, "temporal");
            try {
                if (!j$.time.chrono.q.f40565c.equals(j$.time.chrono.j.s(temporal))) {
                    temporal = LocalDate.from(temporal);
                }
                tVarY = y(temporal.h(j$.time.temporal.a.YEAR));
            } catch (DateTimeException e11) {
                throw new DateTimeException("Unable to obtain Year from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName(), e11);
            }
        }
        if (temporalUnit instanceof ChronoUnit) {
            long j11 = ((long) tVarY.f40722a) - ((long) this.f40722a);
            int i11 = s.f40720b[((ChronoUnit) temporalUnit).ordinal()];
            if (i11 == 1) {
                return j11;
            }
            if (i11 == 2) {
                return j11 / 10;
            }
            if (i11 == 3) {
                return j11 / 100;
            }
            if (i11 == 4) {
                return j11 / 1000;
            }
            if (i11 == 5) {
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return tVarY.j(aVar) - j(aVar);
            }
            throw new j$.time.temporal.q("Unsupported unit: " + temporalUnit);
        }
        return temporalUnit.between(this, tVarY);
    }

    public t(int i11) {
        this.f40722a = i11;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.o oVar) {
        return oVar instanceof j$.time.temporal.a ? oVar == j$.time.temporal.a.YEAR || oVar == j$.time.temporal.a.YEAR_OF_ERA || oVar == j$.time.temporal.a.ERA : oVar != null && oVar.y(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r l(j$.time.temporal.o oVar) {
        if (oVar == j$.time.temporal.a.YEAR_OF_ERA) {
            return j$.time.temporal.r.f(1L, this.f40722a <= 0 ? 1000000000L : 999999999L);
        }
        return super.l(oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.o oVar) {
        return l(oVar).a(j(oVar), oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.S(this);
        }
        int i11 = s.f40719a[((j$.time.temporal.a) oVar).ordinal()];
        if (i11 == 1) {
            int i12 = this.f40722a;
            if (i12 < 1) {
                i12 = 1 - i12;
            }
            return i12;
        }
        if (i11 == 2) {
            return this.f40722a;
        }
        if (i11 == 3) {
            return this.f40722a < 1 ? 0 : 1;
        }
        throw new j$.time.temporal.q(c.a("Unsupported field: ", oVar));
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: d */
    public final Temporal m(LocalDate localDate) {
        return (t) localDate.f(this);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final t a(long j11, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (t) oVar.Z(this, j11);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        aVar.c0(j11);
        int i11 = s.f40719a[aVar.ordinal()];
        if (i11 == 1) {
            if (this.f40722a < 1) {
                j11 = 1 - j11;
            }
            return y((int) j11);
        }
        if (i11 == 2) {
            return y((int) j11);
        }
        if (i11 == 3) {
            return j(j$.time.temporal.a.ERA) == j11 ? this : y(1 - this.f40722a);
        }
        throw new j$.time.temporal.q(c.a("Unsupported field: ", oVar));
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final t b(long j11, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (t) temporalUnit.y(this, j11);
        }
        int i11 = s.f40720b[((ChronoUnit) temporalUnit).ordinal()];
        if (i11 == 1) {
            return I(j11);
        }
        if (i11 == 2) {
            return I(Math.multiplyExact(j11, 10));
        }
        if (i11 == 3) {
            return I(Math.multiplyExact(j11, 100));
        }
        if (i11 == 4) {
            return I(Math.multiplyExact(j11, 1000));
        }
        if (i11 == 5) {
            j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
            return a(Math.addExact(j(aVar), j11), aVar);
        }
        throw new j$.time.temporal.q("Unsupported unit: " + temporalUnit);
    }

    public final t I(long j11) {
        if (j11 == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return y(aVar.f40727b.a(((long) this.f40722a) + j11, aVar));
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal c(long j11, TemporalUnit temporalUnit) {
        return j11 == Long.MIN_VALUE ? b(Long.MAX_VALUE, temporalUnit).b(1L, temporalUnit) : b(-j11, temporalUnit);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object e(f fVar) {
        if (fVar == j$.time.temporal.p.f40745b) {
            return j$.time.chrono.q.f40565c;
        }
        if (fVar == j$.time.temporal.p.f40746c) {
            return ChronoUnit.YEARS;
        }
        return super.e(fVar);
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        if (!j$.time.chrono.j.s(temporal).equals(j$.time.chrono.q.f40565c)) {
            throw new DateTimeException("Adjustment only supported on ISO date-time");
        }
        return temporal.a(this.f40722a, j$.time.temporal.a.YEAR);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && this.f40722a == ((t) obj).f40722a;
    }

    public final int hashCode() {
        return this.f40722a;
    }

    public final String toString() {
        return Integer.toString(this.f40722a);
    }

    private Object writeReplace() {
        return new r((byte) 11, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
