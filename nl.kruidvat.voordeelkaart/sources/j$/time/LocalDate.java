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
public final class LocalDate implements Temporal, j$.time.temporal.l, ChronoLocalDate, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LocalDate f40495d = g0(-999999999, 1, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LocalDate f40496e = g0(999999999, 12, 31);
    private static final long serialVersionUID = 2942565459149668126L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f40497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final short f40498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short f40499c;

    static {
        g0(1970, 1, 1);
    }

    public static LocalDate now() {
        return f0(b.e());
    }

    public static LocalDate now(ZoneId zoneId) {
        return f0(b.d(zoneId));
    }

    public static LocalDate f0(a aVar) {
        Objects.requireNonNull(aVar, "clock");
        Instant instantOfEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
        ZoneId zoneId = aVar.f40522a;
        Objects.requireNonNull(instantOfEpochMilli, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return h0(Math.floorDiv(instantOfEpochMilli.getEpochSecond() + ((long) zoneId.D().d(instantOfEpochMilli).f40516b), 86400));
    }

    public static LocalDate g0(int i11, int i12, int i13) {
        j$.time.temporal.a.YEAR.c0(i11);
        j$.time.temporal.a.MONTH_OF_YEAR.c0(i12);
        j$.time.temporal.a.DAY_OF_MONTH.c0(i13);
        return D(i11, i12, i13);
    }

    public static LocalDate i0(int i11, int i12) {
        long j11 = i11;
        j$.time.temporal.a.YEAR.c0(j11);
        j$.time.temporal.a.DAY_OF_YEAR.c0(i12);
        boolean zA0 = j$.time.chrono.q.f40565c.a0(j11);
        if (i12 == 366 && !zA0) {
            throw new DateTimeException("Invalid date 'DayOfYear 366' as '" + i11 + "' is not a leap year");
        }
        l lVarK = l.K(((i12 - 1) / 31) + 1);
        if (i12 > (lVarK.D(zA0) + lVarK.y(zA0)) - 1) {
            lVarK = l.f40706a[((((int) 1) + 12) + lVarK.ordinal()) % 12];
        }
        return new LocalDate(i11, lVarK.getValue(), (i12 - lVarK.y(zA0)) + 1);
    }

    public static LocalDate h0(long j11) {
        long j12;
        j$.time.temporal.a.EPOCH_DAY.c0(j11);
        long j13 = 719468 + j11;
        if (j13 < 0) {
            long j14 = ((j11 + 719469) / 146097) - 1;
            j12 = j14 * 400;
            j13 += (-j14) * 146097;
        } else {
            j12 = 0;
        }
        long j15 = ((j13 * 400) + 591) / 146097;
        long j16 = j13 - ((j15 / 400) + (((j15 / 4) + (j15 * 365)) - (j15 / 100)));
        if (j16 < 0) {
            j15--;
            j16 = j13 - ((j15 / 400) + (((j15 / 4) + (365 * j15)) - (j15 / 100)));
        }
        int i11 = (int) j16;
        int i12 = ((i11 * 5) + 2) / 153;
        int i13 = ((i12 + 2) % 12) + 1;
        int i14 = (i11 - (((i12 * 306) + 5) / 10)) + 1;
        long j17 = j15 + j12 + ((long) (i12 / 10));
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return new LocalDate(aVar.f40727b.a(j17, aVar), i13, i14);
    }

    public static LocalDate from(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        LocalDate localDate = (LocalDate) temporalAccessor.e(j$.time.temporal.p.f40749f);
        if (localDate != null) {
            return localDate;
        }
        throw new DateTimeException("Unable to obtain LocalDate from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    public static LocalDate parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalDate) dateTimeFormatter.b(charSequence, new f(0));
    }

    public static LocalDate D(int i11, int i12, int i13) {
        int i14 = 28;
        if (i13 > 28) {
            if (i12 != 2) {
                i14 = (i12 == 4 || i12 == 6 || i12 == 9 || i12 == 11) ? 30 : 31;
            } else if (j$.time.chrono.q.f40565c.a0(i11)) {
                i14 = 29;
            }
            if (i13 > i14) {
                if (i13 == 29) {
                    throw new DateTimeException("Invalid date 'February 29' as '" + i11 + "' is not a leap year");
                }
                throw new DateTimeException("Invalid date '" + l.K(i12).name() + " " + i13 + "'");
            }
        }
        return new LocalDate(i11, i12, i13);
    }

    public static LocalDate n0(int i11, int i12, int i13) {
        if (i12 == 2) {
            i13 = Math.min(i13, j$.time.chrono.q.f40565c.a0((long) i11) ? 29 : 28);
        } else if (i12 == 4 || i12 == 6 || i12 == 9 || i12 == 11) {
            i13 = Math.min(i13, 30);
        }
        return new LocalDate(i11, i12, i13);
    }

    public LocalDate(int i11, int i12, int i13) {
        this.f40497a = i11;
        this.f40498b = (short) i12;
        this.f40499c = (short) i13;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r l(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.D(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        if (!aVar.isDateBased()) {
            throw new j$.time.temporal.q(c.a("Unsupported field: ", oVar));
        }
        int i11 = g.f40692a[aVar.ordinal()];
        if (i11 == 1) {
            return j$.time.temporal.r.f(1L, c0());
        }
        if (i11 == 2) {
            return j$.time.temporal.r.f(1L, X());
        }
        if (i11 != 3) {
            return i11 != 4 ? aVar.f40727b : getYear() <= 0 ? j$.time.temporal.r.f(1L, 1000000000L) : j$.time.temporal.r.f(1L, 999999999L);
        }
        return j$.time.temporal.r.f(1L, (l.K(this.f40498b) != l.FEBRUARY || A()) ? 5L : 4L);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return I(oVar);
        }
        return super.h(oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (oVar == j$.time.temporal.a.EPOCH_DAY) {
                return M();
            }
            if (oVar == j$.time.temporal.a.PROLEPTIC_MONTH) {
                return Z();
            }
            return I(oVar);
        }
        return oVar.S(this);
    }

    public final int I(j$.time.temporal.o oVar) {
        switch (g.f40692a[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return this.f40499c;
            case 2:
                return S();
            case 3:
                return ((this.f40499c - 1) / 7) + 1;
            case 4:
                int i11 = this.f40497a;
                return i11 >= 1 ? i11 : 1 - i11;
            case 5:
                return K().getValue();
            case 6:
                return ((this.f40499c - 1) % 7) + 1;
            case 7:
                return ((S() - 1) % 7) + 1;
            case 8:
                throw new j$.time.temporal.q("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case 9:
                return ((S() - 1) / 7) + 1;
            case 10:
                return this.f40498b;
            case 11:
                throw new j$.time.temporal.q("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case 12:
                return this.f40497a;
            case 13:
                return this.f40497a >= 1 ? 1 : 0;
            default:
                throw new j$.time.temporal.q(c.a("Unsupported field: ", oVar));
        }
    }

    public final long Z() {
        return ((((long) this.f40497a) * 12) + ((long) this.f40498b)) - 1;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final j$.time.chrono.j g() {
        return j$.time.chrono.q.f40565c;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final j$.time.chrono.k Q() {
        return getYear() >= 1 ? j$.time.chrono.r.CE : j$.time.chrono.r.BCE;
    }

    public int getYear() {
        return this.f40497a;
    }

    public int getMonthValue() {
        return this.f40498b;
    }

    public final int S() {
        return (l.K(this.f40498b).y(A()) + this.f40499c) - 1;
    }

    public int getDayOfMonth() {
        return this.f40499c;
    }

    public final d K() {
        return d.y(((int) Math.floorMod(M() + 3, 7)) + 1);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final boolean A() {
        return j$.time.chrono.q.f40565c.a0(this.f40497a);
    }

    public final int c0() {
        short s11 = this.f40498b;
        return s11 != 2 ? (s11 == 4 || s11 == 6 || s11 == 9 || s11 == 11) ? 30 : 31 : A() ? 29 : 28;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final int X() {
        return A() ? 366 : 365;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final LocalDate m(j$.time.temporal.l lVar) {
        if (lVar instanceof LocalDate) {
            return (LocalDate) lVar;
        }
        return (LocalDate) lVar.f(this);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public final LocalDate a(long j11, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (LocalDate) oVar.Z(this, j11);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        aVar.c0(j11);
        switch (g.f40692a[aVar.ordinal()]) {
            case 1:
                int i11 = (int) j11;
                if (this.f40499c != i11) {
                    return g0(this.f40497a, this.f40498b, i11);
                }
                return this;
            case 2:
                int i12 = (int) j11;
                if (S() != i12) {
                    return i0(this.f40497a, i12);
                }
                return this;
            case 3:
                return l0(j11 - j(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH));
            case 4:
                if (this.f40497a < 1) {
                    j11 = 1 - j11;
                }
                return q0((int) j11);
            case 5:
                return k0(j11 - ((long) K().getValue()));
            case 6:
                return k0(j11 - j(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 7:
                return k0(j11 - j(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 8:
                return h0(j11);
            case 9:
                return l0(j11 - j(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR));
            case 10:
                int i13 = (int) j11;
                if (this.f40498b != i13) {
                    j$.time.temporal.a.MONTH_OF_YEAR.c0(i13);
                    return n0(this.f40497a, i13, this.f40499c);
                }
                return this;
            case 11:
                return plusMonths(j11 - Z());
            case 12:
                return q0((int) j11);
            case 13:
                if (j(j$.time.temporal.a.ERA) != j11) {
                    return q0(1 - this.f40497a);
                }
                return this;
            default:
                throw new j$.time.temporal.q(c.a("Unsupported field: ", oVar));
        }
    }

    public final LocalDate q0(int i11) {
        if (this.f40497a == i11) {
            return this;
        }
        j$.time.temporal.a.YEAR.c0(i11);
        return n0(i11, this.f40498b, this.f40499c);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate U(j$.time.temporal.n nVar) {
        if (nVar != null) {
            Period period = (Period) nVar;
            return plusMonths((((long) period.f40508a) * 12) + ((long) period.f40509b)).k0(period.f40510c);
        }
        Objects.requireNonNull(nVar, "amountToAdd");
        return (LocalDate) ((Period) nVar).y(this);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final LocalDate b(long j11, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (LocalDate) temporalUnit.y(this, j11);
        }
        switch (g.f40693b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return k0(j11);
            case 2:
                return l0(j11);
            case 3:
                return plusMonths(j11);
            case 4:
                return m0(j11);
            case 5:
                return m0(Math.multiplyExact(j11, 10));
            case 6:
                return m0(Math.multiplyExact(j11, 100));
            case 7:
                return m0(Math.multiplyExact(j11, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return a(Math.addExact(j(aVar), j11), aVar);
            default:
                throw new j$.time.temporal.q("Unsupported unit: " + temporalUnit);
        }
    }

    public final LocalDate m0(long j11) {
        if (j11 == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return n0(aVar.f40727b.a(((long) this.f40497a) + j11, aVar), this.f40498b, this.f40499c);
    }

    public LocalDate plusMonths(long j11) {
        if (j11 == 0) {
            return this;
        }
        long j12 = (((long) this.f40497a) * 12) + ((long) (this.f40498b - 1)) + j11;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        long j13 = 12;
        return n0(aVar.f40727b.a(Math.floorDiv(j12, j13), aVar), ((int) Math.floorMod(j12, j13)) + 1, this.f40499c);
    }

    public final LocalDate l0(long j11) {
        return k0(Math.multiplyExact(j11, 7));
    }

    public final LocalDate k0(long j11) {
        if (j11 == 0) {
            return this;
        }
        long j12 = ((long) this.f40499c) + j11;
        if (j12 > 0) {
            if (j12 <= 28) {
                return new LocalDate(this.f40497a, this.f40498b, (int) j12);
            }
            if (j12 <= 59) {
                long jC0 = c0();
                if (j12 <= jC0) {
                    return new LocalDate(this.f40497a, this.f40498b, (int) j12);
                }
                short s11 = this.f40498b;
                if (s11 < 12) {
                    return new LocalDate(this.f40497a, s11 + 1, (int) (j12 - jC0));
                }
                j$.time.temporal.a.YEAR.c0(this.f40497a + 1);
                return new LocalDate(this.f40497a + 1, 1, (int) (j12 - jC0));
            }
        }
        return h0(Math.addExact(M(), j11));
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final LocalDate c(long j11, TemporalUnit temporalUnit) {
        return j11 == Long.MIN_VALUE ? b(Long.MAX_VALUE, temporalUnit).b(1L, temporalUnit) : b(-j11, temporalUnit);
    }

    public LocalDate minusYears(long j11) {
        return j11 == Long.MIN_VALUE ? m0(Long.MAX_VALUE).m0(1L) : m0(-j11);
    }

    public LocalDate minusDays(long j11) {
        return j11 == Long.MIN_VALUE ? k0(Long.MAX_VALUE).k0(1L) : k0(-j11);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object e(f fVar) {
        return fVar == j$.time.temporal.p.f40749f ? this : super.e(fVar);
    }

    @Override // j$.time.temporal.Temporal
    public final long until(Temporal temporal, TemporalUnit temporalUnit) {
        LocalDate localDateFrom = from(temporal);
        if (!(temporalUnit instanceof ChronoUnit)) {
            return temporalUnit.between(this, localDateFrom);
        }
        switch (g.f40693b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return localDateFrom.M() - M();
            case 2:
                return (localDateFrom.M() - M()) / 7;
            case 3:
                return e0(localDateFrom);
            case 4:
                return e0(localDateFrom) / 12;
            case 5:
                return e0(localDateFrom) / 120;
            case 6:
                return e0(localDateFrom) / 1200;
            case 7:
                return e0(localDateFrom) / 12000;
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return localDateFrom.j(aVar) - j(aVar);
            default:
                throw new j$.time.temporal.q("Unsupported unit: " + temporalUnit);
        }
    }

    public final long e0(LocalDate localDate) {
        return (((localDate.Z() * 32) + ((long) localDate.getDayOfMonth())) - ((Z() * 32) + ((long) getDayOfMonth()))) / 32;
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.format(this);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDateTime N(j jVar) {
        return LocalDateTime.I(this, jVar);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final long M() {
        long j11 = this.f40497a;
        long j12 = this.f40498b;
        long j13 = 365 * j11;
        long j14 = (((367 * j12) - 362) / 12) + (j11 >= 0 ? ((j11 + 399) / 400) + (((3 + j11) / 4) - ((99 + j11) / 100)) + j13 : j13 - ((j11 / (-400)) + ((j11 / (-4)) - (j11 / (-100))))) + ((long) (this.f40499c - 1));
        if (j12 > 2) {
            j14 = !A() ? j14 - 2 : j14 - 1;
        }
        return j14 - 719528;
    }

    @Override // j$.time.chrono.ChronoLocalDate, java.lang.Comparable
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ChronoLocalDate chronoLocalDate) {
        if (chronoLocalDate instanceof LocalDate) {
            return y((LocalDate) chronoLocalDate);
        }
        return super.compareTo(chronoLocalDate);
    }

    public final int y(LocalDate localDate) {
        int i11 = this.f40497a - localDate.f40497a;
        if (i11 != 0) {
            return i11;
        }
        int i12 = this.f40498b - localDate.f40498b;
        return i12 == 0 ? this.f40499c - localDate.f40499c : i12;
    }

    public boolean isAfter(ChronoLocalDate chronoLocalDate) {
        return chronoLocalDate instanceof LocalDate ? y((LocalDate) chronoLocalDate) > 0 : M() > chronoLocalDate.M();
    }

    public boolean isBefore(ChronoLocalDate chronoLocalDate) {
        return chronoLocalDate instanceof LocalDate ? y((LocalDate) chronoLocalDate) < 0 : M() < chronoLocalDate.M();
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LocalDate) && y((LocalDate) obj) == 0;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public int hashCode() {
        int i11 = this.f40497a;
        return (((i11 << 11) + (this.f40498b << 6)) + this.f40499c) ^ (i11 & (-2048));
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public String toString() {
        int i11 = this.f40497a;
        short s11 = this.f40498b;
        short s12 = this.f40499c;
        int iAbs = Math.abs(i11);
        StringBuilder sb2 = new StringBuilder(10);
        if (iAbs >= 1000) {
            if (i11 > 9999) {
                sb2.append('+');
            }
            sb2.append(i11);
        } else if (i11 < 0) {
            sb2.append(i11 - 10000);
            sb2.deleteCharAt(1);
        } else {
            sb2.append(i11 + 10000);
            sb2.deleteCharAt(0);
        }
        sb2.append(s11 < 10 ? "-0" : "-");
        sb2.append((int) s11);
        sb2.append(s12 < 10 ? "-0" : "-");
        sb2.append((int) s12);
        return sb2.toString();
    }

    private Object writeReplace() {
        return new r((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
