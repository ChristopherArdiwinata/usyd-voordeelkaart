package j$.time;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalUnit;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements Temporal, j$.time.temporal.l, Comparable, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f40697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j f40698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j f40699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j[] f40700h = new j[24];
    private static final long serialVersionUID = 6414437269572265201L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f40701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f40702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte f40703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f40704d;

    static {
        int i11 = 0;
        while (true) {
            j[] jVarArr = f40700h;
            if (i11 < jVarArr.length) {
                jVarArr[i11] = new j(i11, 0, 0, 0);
                i11++;
            } else {
                j jVar = jVarArr[0];
                f40699g = jVar;
                j jVar2 = jVarArr[12];
                f40697e = jVar;
                f40698f = new j(23, 59, 59, 999999999);
                return;
            }
        }
    }

    public static j S(int i11, int i12, int i13, int i14) {
        j$.time.temporal.a.HOUR_OF_DAY.c0(i11);
        j$.time.temporal.a.MINUTE_OF_HOUR.c0(i12);
        j$.time.temporal.a.SECOND_OF_MINUTE.c0(i13);
        j$.time.temporal.a.NANO_OF_SECOND.c0(i14);
        return D(i11, i12, i13, i14);
    }

    public static j Z(long j11) {
        j$.time.temporal.a.NANO_OF_DAY.c0(j11);
        int i11 = (int) (j11 / 3600000000000L);
        long j12 = j11 - (((long) i11) * 3600000000000L);
        int i12 = (int) (j12 / 60000000000L);
        long j13 = j12 - (((long) i12) * 60000000000L);
        int i13 = (int) (j13 / 1000000000);
        return D(i11, i12, i13, (int) (j13 - (((long) i13) * 1000000000)));
    }

    public static j I(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        j jVar = (j) temporalAccessor.e(j$.time.temporal.p.f40750g);
        if (jVar != null) {
            return jVar;
        }
        throw new DateTimeException("Unable to obtain LocalTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    public static j D(int i11, int i12, int i13, int i14) {
        if ((i12 | i13 | i14) == 0) {
            return f40700h[i11];
        }
        return new j(i11, i12, i13, i14);
    }

    public j(int i11, int i12, int i13, int i14) {
        this.f40701a = (byte) i11;
        this.f40702b = (byte) i12;
        this.f40703c = (byte) i13;
        this.f40704d = i14;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).d0();
        }
        return oVar != null && oVar.y(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return K(oVar);
        }
        return super.h(oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (oVar == j$.time.temporal.a.NANO_OF_DAY) {
                return i0();
            }
            if (oVar == j$.time.temporal.a.MICRO_OF_DAY) {
                return i0() / 1000;
            }
            return K(oVar);
        }
        return oVar.S(this);
    }

    public final int K(j$.time.temporal.o oVar) {
        switch (i.f40695a[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return this.f40704d;
            case 2:
                throw new j$.time.temporal.q("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return this.f40704d / 1000;
            case 4:
                throw new j$.time.temporal.q("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case 5:
                return this.f40704d / 1000000;
            case 6:
                return (int) (i0() / 1000000);
            case 7:
                return this.f40703c;
            case 8:
                return j0();
            case 9:
                return this.f40702b;
            case 10:
                return (this.f40701a * 60) + this.f40702b;
            case 11:
                return this.f40701a % 12;
            case 12:
                int i11 = this.f40701a % 12;
                if (i11 % 12 == 0) {
                    return 12;
                }
                return i11;
            case 13:
                return this.f40701a;
            case 14:
                byte b11 = this.f40701a;
                if (b11 == 0) {
                    return 24;
                }
                return b11;
            case 15:
                return this.f40701a / 12;
            default:
                throw new j$.time.temporal.q(c.a("Unsupported field: ", oVar));
        }
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: d */
    public final Temporal m(LocalDate localDate) {
        return (j) localDate.f(this);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public final j a(long j11, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (j) oVar.Z(this, j11);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        aVar.c0(j11);
        switch (i.f40695a[aVar.ordinal()]) {
            case 1:
                return l0((int) j11);
            case 2:
                return Z(j11);
            case 3:
                return l0(((int) j11) * 1000);
            case 4:
                return Z(j11 * 1000);
            case 5:
                return l0(((int) j11) * 1000000);
            case 6:
                return Z(j11 * 1000000);
            case 7:
                int i11 = (int) j11;
                if (this.f40703c != i11) {
                    j$.time.temporal.a.SECOND_OF_MINUTE.c0(i11);
                    return D(this.f40701a, this.f40702b, i11, this.f40704d);
                }
                return this;
            case 8:
                return g0(j11 - ((long) j0()));
            case 9:
                int i12 = (int) j11;
                if (this.f40702b != i12) {
                    j$.time.temporal.a.MINUTE_OF_HOUR.c0(i12);
                    return D(this.f40701a, i12, this.f40703c, this.f40704d);
                }
                return this;
            case 10:
                return e0(j11 - ((long) ((this.f40701a * 60) + this.f40702b)));
            case 11:
                return d0(j11 - ((long) (this.f40701a % 12)));
            case 12:
                if (j11 == 12) {
                    j11 = 0;
                }
                return d0(j11 - ((long) (this.f40701a % 12)));
            case 13:
                int i13 = (int) j11;
                if (this.f40701a != i13) {
                    j$.time.temporal.a.HOUR_OF_DAY.c0(i13);
                    return D(i13, this.f40702b, this.f40703c, this.f40704d);
                }
                return this;
            case 14:
                if (j11 == 24) {
                    j11 = 0;
                }
                int i14 = (int) j11;
                if (this.f40701a != i14) {
                    j$.time.temporal.a.HOUR_OF_DAY.c0(i14);
                    return D(i14, this.f40702b, this.f40703c, this.f40704d);
                }
                return this;
            case 15:
                return d0((j11 - ((long) (this.f40701a / 12))) * 12);
            default:
                throw new j$.time.temporal.q(c.a("Unsupported field: ", oVar));
        }
    }

    public final j l0(int i11) {
        if (this.f40704d == i11) {
            return this;
        }
        j$.time.temporal.a.NANO_OF_SECOND.c0(i11);
        return D(this.f40701a, this.f40702b, this.f40703c, i11);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final j b(long j11, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            switch (i.f40696b[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return f0(j11);
                case 2:
                    return f0((j11 % 86400000000L) * 1000);
                case 3:
                    return f0((j11 % 86400000) * 1000000);
                case 4:
                    return g0(j11);
                case 5:
                    return e0(j11);
                case 6:
                    return d0(j11);
                case 7:
                    return d0((j11 % 2) * 12);
                default:
                    throw new j$.time.temporal.q("Unsupported unit: " + temporalUnit);
            }
        }
        return (j) temporalUnit.y(this, j11);
    }

    public final j d0(long j11) {
        return j11 == 0 ? this : D(((((int) (j11 % 24)) + this.f40701a) + 24) % 24, this.f40702b, this.f40703c, this.f40704d);
    }

    public final j e0(long j11) {
        if (j11 != 0) {
            int i11 = (this.f40701a * 60) + this.f40702b;
            int i12 = ((((int) (j11 % 1440)) + i11) + 1440) % 1440;
            if (i11 != i12) {
                return D(i12 / 60, i12 % 60, this.f40703c, this.f40704d);
            }
        }
        return this;
    }

    public final j g0(long j11) {
        if (j11 != 0) {
            int i11 = (this.f40702b * 60) + (this.f40701a * 3600) + this.f40703c;
            int i12 = ((((int) (j11 % 86400)) + i11) + 86400) % 86400;
            if (i11 != i12) {
                return D(i12 / 3600, (i12 / 60) % 60, i12 % 60, this.f40704d);
            }
        }
        return this;
    }

    public final j f0(long j11) {
        if (j11 != 0) {
            long jI0 = i0();
            long j12 = (((j11 % 86400000000000L) + jI0) + 86400000000000L) % 86400000000000L;
            if (jI0 != j12) {
                return D((int) (j12 / 3600000000000L), (int) ((j12 / 60000000000L) % 60), (int) ((j12 / 1000000000) % 60), (int) (j12 % 1000000000));
            }
        }
        return this;
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal c(long j11, TemporalUnit temporalUnit) {
        return j11 == Long.MIN_VALUE ? b(Long.MAX_VALUE, temporalUnit).b(1L, temporalUnit) : b(-j11, temporalUnit);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object e(f fVar) {
        if (fVar == j$.time.temporal.p.f40745b || fVar == j$.time.temporal.p.f40744a || fVar == j$.time.temporal.p.f40748e || fVar == j$.time.temporal.p.f40747d) {
            return null;
        }
        if (fVar == j$.time.temporal.p.f40750g) {
            return this;
        }
        if (fVar == j$.time.temporal.p.f40749f) {
            return null;
        }
        if (fVar == j$.time.temporal.p.f40746c) {
            return ChronoUnit.NANOS;
        }
        return fVar.l(this);
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        return temporal.a(i0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    @Override // j$.time.temporal.Temporal
    public final long until(Temporal temporal, TemporalUnit temporalUnit) {
        j jVarI = I(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            long jI0 = jVarI.i0() - i0();
            switch (i.f40696b[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return jI0;
                case 2:
                    return jI0 / 1000;
                case 3:
                    return jI0 / 1000000;
                case 4:
                    return jI0 / 1000000000;
                case 5:
                    return jI0 / 60000000000L;
                case 6:
                    return jI0 / 3600000000000L;
                case 7:
                    return jI0 / 43200000000000L;
                default:
                    throw new j$.time.temporal.q("Unsupported unit: " + temporalUnit);
            }
        }
        return temporalUnit.between(this, jVarI);
    }

    public final int j0() {
        return (this.f40702b * 60) + (this.f40701a * 3600) + this.f40703c;
    }

    public final long i0() {
        return (((long) this.f40703c) * 1000000000) + (((long) this.f40702b) * 60000000000L) + (((long) this.f40701a) * 3600000000000L) + ((long) this.f40704d);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final int compareTo(j jVar) {
        int iCompare = Integer.compare(this.f40701a, jVar.f40701a);
        return (iCompare == 0 && (iCompare = Integer.compare(this.f40702b, jVar.f40702b)) == 0 && (iCompare = Integer.compare(this.f40703c, jVar.f40703c)) == 0) ? Integer.compare(this.f40704d, jVar.f40704d) : iCompare;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f40701a == jVar.f40701a && this.f40702b == jVar.f40702b && this.f40703c == jVar.f40703c && this.f40704d == jVar.f40704d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long jI0 = i0();
        return (int) (jI0 ^ (jI0 >>> 32));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(18);
        byte b11 = this.f40701a;
        byte b12 = this.f40702b;
        byte b13 = this.f40703c;
        int i11 = this.f40704d;
        sb2.append(b11 < 10 ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 : "");
        sb2.append((int) b11);
        sb2.append(b12 < 10 ? ":0" : ":");
        sb2.append((int) b12);
        if (b13 > 0 || i11 > 0) {
            sb2.append(b13 < 10 ? ":0" : ":");
            sb2.append((int) b13);
            if (i11 > 0) {
                sb2.append(com.modiface.mfecommon.utils.h.f20778d);
                if (i11 % 1000000 == 0) {
                    sb2.append(Integer.toString((i11 / 1000000) + 1000).substring(1));
                } else if (i11 % 1000 == 0) {
                    sb2.append(Integer.toString((i11 / 1000) + 1000000).substring(1));
                } else {
                    sb2.append(Integer.toString(i11 + 1000000000).substring(1));
                }
            }
        }
        return sb2.toString();
    }

    private Object writeReplace() {
        return new r((byte) 4, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final void m0(DataOutput dataOutput) throws IOException {
        if (this.f40704d == 0) {
            if (this.f40703c == 0) {
                if (this.f40702b == 0) {
                    dataOutput.writeByte(~this.f40701a);
                    return;
                } else {
                    dataOutput.writeByte(this.f40701a);
                    dataOutput.writeByte(~this.f40702b);
                    return;
                }
            }
            dataOutput.writeByte(this.f40701a);
            dataOutput.writeByte(this.f40702b);
            dataOutput.writeByte(~this.f40703c);
            return;
        }
        dataOutput.writeByte(this.f40701a);
        dataOutput.writeByte(this.f40702b);
        dataOutput.writeByte(this.f40703c);
        dataOutput.writeInt(this.f40704d);
    }

    public static j h0(DataInput dataInput) throws IOException {
        int i11;
        int i12;
        int i13 = dataInput.readByte();
        int i14 = 0;
        if (i13 < 0) {
            i13 = ~i13;
            i12 = 0;
            i11 = 0;
        } else {
            byte b11 = dataInput.readByte();
            if (b11 < 0) {
                int i15 = ~b11;
                i11 = 0;
                i14 = i15;
                i12 = 0;
            } else {
                byte b12 = dataInput.readByte();
                if (b12 < 0) {
                    i12 = ~b12;
                    i11 = 0;
                    i14 = b11;
                } else {
                    i11 = dataInput.readInt();
                    i14 = b11;
                    i12 = b12;
                }
            }
        }
        return S(i13, i14, i12, i11);
    }
}
