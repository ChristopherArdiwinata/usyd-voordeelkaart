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
public final class v implements Temporal, j$.time.temporal.l, Comparable, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f40774c = 0;
    private static final long serialVersionUID = 4183400860270640070L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f40775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40776b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        v vVar = (v) obj;
        int i11 = this.f40775a - vVar.f40775a;
        return i11 == 0 ? this.f40776b - vVar.f40776b : i11;
    }

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.m(j$.time.temporal.a.YEAR, 4, 10, d0.EXCEEDS_PAD);
        dateTimeFormatterBuilder.d('-');
        dateTimeFormatterBuilder.l(j$.time.temporal.a.MONTH_OF_YEAR, 2);
        dateTimeFormatterBuilder.toFormatter();
    }

    @Override // j$.time.temporal.Temporal
    public final long until(Temporal temporal, TemporalUnit temporalUnit) {
        v vVar;
        if (temporal instanceof v) {
            vVar = (v) temporal;
        } else {
            Objects.requireNonNull(temporal, "temporal");
            try {
                if (!j$.time.chrono.q.f40565c.equals(j$.time.chrono.j.s(temporal))) {
                    temporal = LocalDate.from(temporal);
                }
                j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
                int iH = temporal.h(aVar);
                j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
                int iH2 = temporal.h(aVar2);
                aVar.c0(iH);
                aVar2.c0(iH2);
                vVar = new v(iH, iH2);
            } catch (DateTimeException e11) {
                throw new DateTimeException("Unable to obtain YearMonth from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName(), e11);
            }
        }
        if (temporalUnit instanceof ChronoUnit) {
            long jY = vVar.y() - y();
            switch (u.f40773b[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return jY;
                case 2:
                    return jY / 12;
                case 3:
                    return jY / 120;
                case 4:
                    return jY / 1200;
                case 5:
                    return jY / 12000;
                case 6:
                    j$.time.temporal.a aVar3 = j$.time.temporal.a.ERA;
                    return vVar.j(aVar3) - j(aVar3);
                default:
                    throw new j$.time.temporal.q("Unsupported unit: " + temporalUnit);
            }
        }
        return temporalUnit.between(this, vVar);
    }

    public v(int i11, int i12) {
        this.f40775a = i11;
        this.f40776b = i12;
    }

    public final v S(int i11, int i12) {
        return (this.f40775a == i11 && this.f40776b == i12) ? this : new v(i11, i12);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.o oVar) {
        return oVar instanceof j$.time.temporal.a ? oVar == j$.time.temporal.a.YEAR || oVar == j$.time.temporal.a.MONTH_OF_YEAR || oVar == j$.time.temporal.a.PROLEPTIC_MONTH || oVar == j$.time.temporal.a.YEAR_OF_ERA || oVar == j$.time.temporal.a.ERA : oVar != null && oVar.y(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r l(j$.time.temporal.o oVar) {
        if (oVar == j$.time.temporal.a.YEAR_OF_ERA) {
            return j$.time.temporal.r.f(1L, this.f40775a <= 0 ? 1000000000L : 999999999L);
        }
        return super.l(oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.o oVar) {
        return l(oVar).a(j(oVar), oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        int i11;
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.S(this);
        }
        int i12 = u.f40772a[((j$.time.temporal.a) oVar).ordinal()];
        if (i12 == 1) {
            i11 = this.f40776b;
        } else {
            if (i12 == 2) {
                return y();
            }
            if (i12 == 3) {
                int i13 = this.f40775a;
                if (i13 < 1) {
                    i13 = 1 - i13;
                }
                return i13;
            }
            if (i12 != 4) {
                if (i12 == 5) {
                    return this.f40775a < 1 ? 0 : 1;
                }
                throw new j$.time.temporal.q(c.a("Unsupported field: ", oVar));
            }
            i11 = this.f40775a;
        }
        return i11;
    }

    public final long y() {
        return ((((long) this.f40775a) * 12) + ((long) this.f40776b)) - 1;
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: d */
    public final Temporal m(LocalDate localDate) {
        return (v) localDate.f(this);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final v a(long j11, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (v) oVar.Z(this, j11);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        aVar.c0(j11);
        int i11 = u.f40772a[aVar.ordinal()];
        if (i11 == 1) {
            int i12 = (int) j11;
            j$.time.temporal.a.MONTH_OF_YEAR.c0(i12);
            return S(this.f40775a, i12);
        }
        if (i11 == 2) {
            return I(j11 - y());
        }
        if (i11 == 3) {
            if (this.f40775a < 1) {
                j11 = 1 - j11;
            }
            int i13 = (int) j11;
            j$.time.temporal.a.YEAR.c0(i13);
            return S(i13, this.f40776b);
        }
        if (i11 == 4) {
            int i14 = (int) j11;
            j$.time.temporal.a.YEAR.c0(i14);
            return S(i14, this.f40776b);
        }
        if (i11 != 5) {
            throw new j$.time.temporal.q(c.a("Unsupported field: ", oVar));
        }
        if (j(j$.time.temporal.a.ERA) == j11) {
            return this;
        }
        int i15 = 1 - this.f40775a;
        j$.time.temporal.a.YEAR.c0(i15);
        return S(i15, this.f40776b);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final v b(long j11, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (v) temporalUnit.y(this, j11);
        }
        switch (u.f40773b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return I(j11);
            case 2:
                return K(j11);
            case 3:
                return K(Math.multiplyExact(j11, 10));
            case 4:
                return K(Math.multiplyExact(j11, 100));
            case 5:
                return K(Math.multiplyExact(j11, 1000));
            case 6:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return a(Math.addExact(j(aVar), j11), aVar);
            default:
                throw new j$.time.temporal.q("Unsupported unit: " + temporalUnit);
        }
    }

    public final v K(long j11) {
        if (j11 == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return S(aVar.f40727b.a(((long) this.f40775a) + j11, aVar), this.f40776b);
    }

    public final v I(long j11) {
        if (j11 == 0) {
            return this;
        }
        long j12 = (((long) this.f40775a) * 12) + ((long) (this.f40776b - 1)) + j11;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        long j13 = 12;
        return S(aVar.f40727b.a(Math.floorDiv(j12, j13), aVar), ((int) Math.floorMod(j12, j13)) + 1);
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
            return ChronoUnit.MONTHS;
        }
        return super.e(fVar);
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        if (!j$.time.chrono.j.s(temporal).equals(j$.time.chrono.q.f40565c)) {
            throw new DateTimeException("Adjustment only supported on ISO date-time");
        }
        return temporal.a(y(), j$.time.temporal.a.PROLEPTIC_MONTH);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v) {
            v vVar = (v) obj;
            if (this.f40775a == vVar.f40775a && this.f40776b == vVar.f40776b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f40775a ^ (this.f40776b << 27);
    }

    public final String toString() {
        int iAbs = Math.abs(this.f40775a);
        StringBuilder sb2 = new StringBuilder(9);
        if (iAbs < 1000) {
            int i11 = this.f40775a;
            if (i11 < 0) {
                sb2.append(i11 - 10000);
                sb2.deleteCharAt(1);
            } else {
                sb2.append(i11 + 10000);
                sb2.deleteCharAt(0);
            }
        } else {
            sb2.append(this.f40775a);
        }
        sb2.append(this.f40776b < 10 ? "-0" : "-");
        sb2.append(this.f40776b);
        return sb2.toString();
    }

    private Object writeReplace() {
        return new r((byte) 12, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
