package j$.time;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements Temporal, j$.time.temporal.l, Comparable, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f40714c = 0;
    private static final long serialVersionUID = 7264499704384272492L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f40715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ZoneOffset f40716b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        q qVar = (q) obj;
        if (this.f40716b.equals(qVar.f40716b)) {
            return this.f40715a.compareTo(qVar.f40715a);
        }
        int iCompare = Long.compare(D(), qVar.D());
        return iCompare == 0 ? this.f40715a.compareTo(qVar.f40715a) : iCompare;
    }

    static {
        j jVar = j.f40697e;
        ZoneOffset zoneOffset = ZoneOffset.f40515g;
        jVar.getClass();
        new q(jVar, zoneOffset);
        j jVar2 = j.f40698f;
        ZoneOffset zoneOffset2 = ZoneOffset.f40514f;
        jVar2.getClass();
        new q(jVar2, zoneOffset2);
    }

    @Override // j$.time.temporal.Temporal
    public final long until(Temporal temporal, TemporalUnit temporalUnit) {
        q qVar;
        if (temporal instanceof q) {
            qVar = (q) temporal;
        } else {
            try {
                qVar = new q(j.I(temporal), ZoneOffset.c0(temporal));
            } catch (DateTimeException e11) {
                throw new DateTimeException("Unable to obtain OffsetTime from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName(), e11);
            }
        }
        if (temporalUnit instanceof ChronoUnit) {
            long jD = qVar.D() - D();
            switch (p.f40713a[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return jD;
                case 2:
                    return jD / 1000;
                case 3:
                    return jD / 1000000;
                case 4:
                    return jD / 1000000000;
                case 5:
                    return jD / 60000000000L;
                case 6:
                    return jD / 3600000000000L;
                case 7:
                    return jD / 43200000000000L;
                default:
                    throw new j$.time.temporal.q("Unsupported unit: " + temporalUnit);
            }
        }
        return temporalUnit.between(this, qVar);
    }

    public q(j jVar, ZoneOffset zoneOffset) {
        Objects.requireNonNull(jVar, "time");
        this.f40715a = jVar;
        Objects.requireNonNull(zoneOffset, "offset");
        this.f40716b = zoneOffset;
    }

    public final q I(j jVar, ZoneOffset zoneOffset) {
        return (this.f40715a == jVar && this.f40716b.equals(zoneOffset)) ? this : new q(jVar, zoneOffset);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.o oVar) {
        return oVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) oVar).d0() || oVar == j$.time.temporal.a.OFFSET_SECONDS : oVar != null && oVar.y(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r l(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (oVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return this.f40715a.l(oVar);
            }
            return ((j$.time.temporal.a) oVar).f40727b;
        }
        return oVar.D(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (oVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return this.f40716b.f40516b;
            }
            return this.f40715a.j(oVar);
        }
        return oVar.S(this);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: d */
    public final Temporal m(LocalDate localDate) {
        return (q) localDate.f(this);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal a(long j11, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (oVar == j$.time.temporal.a.OFFSET_SECONDS) {
                j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
                return I(this.f40715a, ZoneOffset.f0(aVar.f40727b.a(j11, aVar)));
            }
            return I(this.f40715a.a(j11, oVar), this.f40716b);
        }
        return (q) oVar.Z(this, j11);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final q b(long j11, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            return I(this.f40715a.b(j11, temporalUnit), this.f40716b);
        }
        return (q) temporalUnit.y(this, j11);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal c(long j11, TemporalUnit temporalUnit) {
        return j11 == Long.MIN_VALUE ? b(Long.MAX_VALUE, temporalUnit).b(1L, temporalUnit) : b(-j11, temporalUnit);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object e(f fVar) {
        if (fVar == j$.time.temporal.p.f40747d || fVar == j$.time.temporal.p.f40748e) {
            return this.f40716b;
        }
        if (((fVar == j$.time.temporal.p.f40744a) || (fVar == j$.time.temporal.p.f40745b)) || fVar == j$.time.temporal.p.f40749f) {
            return null;
        }
        if (fVar == j$.time.temporal.p.f40750g) {
            return this.f40715a;
        }
        if (fVar == j$.time.temporal.p.f40746c) {
            return ChronoUnit.NANOS;
        }
        return fVar.l(this);
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        return temporal.a(this.f40715a.i0(), j$.time.temporal.a.NANO_OF_DAY).a(this.f40716b.f40516b, j$.time.temporal.a.OFFSET_SECONDS);
    }

    public final long D() {
        return this.f40715a.i0() - (((long) this.f40716b.f40516b) * 1000000000);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f40715a.equals(qVar.f40715a) && this.f40716b.equals(qVar.f40716b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f40715a.hashCode() ^ this.f40716b.f40516b;
    }

    public final String toString() {
        return this.f40715a.toString() + this.f40716b.f40517c;
    }

    private Object writeReplace() {
        return new r((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
