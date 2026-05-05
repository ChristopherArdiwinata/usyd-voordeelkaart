package j$.time.temporal;

import j$.time.DateTimeException;
import j$.time.LocalDate;
import j$.time.format.ResolverStyle;
import j$.time.format.c0;
import java.util.Map;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g implements o {
    public static final g DAY_OF_QUARTER;
    public static final g QUARTER_OF_YEAR;
    public static final g WEEK_BASED_YEAR;
    public static final g WEEK_OF_WEEK_BASED_YEAR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f40729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ g[] f40730b;

    @Override // j$.time.temporal.o
    public final boolean isDateBased() {
        return true;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f40730b.clone();
    }

    static {
        g gVar = new g() { // from class: j$.time.temporal.c
            @Override // j$.time.temporal.o
            public final r K() {
                return r.g(1L, 90L, 92L);
            }

            @Override // j$.time.temporal.o
            public final boolean y(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.i(a.DAY_OF_YEAR) || !temporalAccessor.i(a.MONTH_OF_YEAR) || !temporalAccessor.i(a.YEAR)) {
                    return false;
                }
                g gVar2 = i.f40733a;
                return j$.time.chrono.j.s(temporalAccessor).equals(j$.time.chrono.q.f40565c);
            }

            @Override // j$.time.temporal.o
            public final r D(TemporalAccessor temporalAccessor) {
                if (!y(temporalAccessor)) {
                    throw new q("Unsupported field: DayOfQuarter");
                }
                long j11 = temporalAccessor.j(g.QUARTER_OF_YEAR);
                if (j11 == 1) {
                    return j$.time.chrono.q.f40565c.a0(temporalAccessor.j(a.YEAR)) ? r.f(1L, 91L) : r.f(1L, 90L);
                }
                if (j11 == 2) {
                    return r.f(1L, 91L);
                }
                if (j11 == 3 || j11 == 4) {
                    return r.f(1L, 92L);
                }
                return K();
            }

            @Override // j$.time.temporal.o
            public final long S(TemporalAccessor temporalAccessor) {
                if (!y(temporalAccessor)) {
                    throw new q("Unsupported field: DayOfQuarter");
                }
                return temporalAccessor.h(a.DAY_OF_YEAR) - g.f40729a[((temporalAccessor.h(a.MONTH_OF_YEAR) - 1) / 3) + (j$.time.chrono.q.f40565c.a0(temporalAccessor.j(a.YEAR)) ? 4 : 0)];
            }

            @Override // j$.time.temporal.o
            public final Temporal Z(Temporal temporal, long j11) {
                long jS = S(temporal);
                K().b(j11, this);
                a aVar = a.DAY_OF_YEAR;
                return temporal.a((j11 - jS) + temporal.j(aVar), aVar);
            }

            @Override // j$.time.temporal.o
            public final TemporalAccessor I(Map map, c0 c0Var, ResolverStyle resolverStyle) {
                long jSubtractExact;
                LocalDate localDatePlusMonths;
                a aVar = a.YEAR;
                Long l11 = (Long) map.get(aVar);
                o oVar = g.QUARTER_OF_YEAR;
                Long l12 = (Long) map.get(oVar);
                if (l11 == null || l12 == null) {
                    return null;
                }
                int iA = aVar.f40727b.a(l11.longValue(), aVar);
                long jLongValue = ((Long) map.get(g.DAY_OF_QUARTER)).longValue();
                g gVar2 = i.f40733a;
                if (!j$.time.chrono.j.s(c0Var).equals(j$.time.chrono.q.f40565c)) {
                    throw new DateTimeException("Resolve requires IsoChronology");
                }
                if (resolverStyle == ResolverStyle.LENIENT) {
                    localDatePlusMonths = LocalDate.g0(iA, 1, 1).plusMonths(Math.multiplyExact(Math.subtractExact(l12.longValue(), 1L), 3));
                    jSubtractExact = Math.subtractExact(jLongValue, 1L);
                } else {
                    LocalDate localDateG0 = LocalDate.g0(iA, ((oVar.K().a(l12.longValue(), oVar) - 1) * 3) + 1, 1);
                    if (jLongValue < 1 || jLongValue > 90) {
                        if (resolverStyle == ResolverStyle.STRICT) {
                            D(localDateG0).b(jLongValue, this);
                        } else {
                            K().b(jLongValue, this);
                        }
                    }
                    jSubtractExact = jLongValue - 1;
                    localDatePlusMonths = localDateG0;
                }
                map.remove(this);
                map.remove(aVar);
                map.remove(oVar);
                return localDatePlusMonths.k0(jSubtractExact);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        DAY_OF_QUARTER = gVar;
        g gVar2 = new g() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.o
            public final r K() {
                return r.f(1L, 4L);
            }

            @Override // j$.time.temporal.o
            public final boolean y(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.i(a.MONTH_OF_YEAR)) {
                    return false;
                }
                g gVar3 = i.f40733a;
                return j$.time.chrono.j.s(temporalAccessor).equals(j$.time.chrono.q.f40565c);
            }

            @Override // j$.time.temporal.o
            public final long S(TemporalAccessor temporalAccessor) {
                if (!y(temporalAccessor)) {
                    throw new q("Unsupported field: QuarterOfYear");
                }
                return (temporalAccessor.j(a.MONTH_OF_YEAR) + 2) / 3;
            }

            @Override // j$.time.temporal.o
            public final r D(TemporalAccessor temporalAccessor) {
                if (!y(temporalAccessor)) {
                    throw new q("Unsupported field: QuarterOfYear");
                }
                return K();
            }

            @Override // j$.time.temporal.o
            public final Temporal Z(Temporal temporal, long j11) {
                long jS = S(temporal);
                K().b(j11, this);
                a aVar = a.MONTH_OF_YEAR;
                return temporal.a(((j11 - jS) * 3) + temporal.j(aVar), aVar);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }
        };
        QUARTER_OF_YEAR = gVar2;
        g gVar3 = new g() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.o
            public final r K() {
                return r.g(1L, 52L, 53L);
            }

            @Override // j$.time.temporal.o
            public final boolean y(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.i(a.EPOCH_DAY)) {
                    return false;
                }
                g gVar4 = i.f40733a;
                return j$.time.chrono.j.s(temporalAccessor).equals(j$.time.chrono.q.f40565c);
            }

            @Override // j$.time.temporal.o
            public final r D(TemporalAccessor temporalAccessor) {
                if (y(temporalAccessor)) {
                    return g.f0(LocalDate.from(temporalAccessor));
                }
                throw new q("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // j$.time.temporal.o
            public final long S(TemporalAccessor temporalAccessor) {
                if (!y(temporalAccessor)) {
                    throw new q("Unsupported field: WeekOfWeekBasedYear");
                }
                return g.c0(LocalDate.from(temporalAccessor));
            }

            @Override // j$.time.temporal.o
            public final Temporal Z(Temporal temporal, long j11) {
                K().b(j11, this);
                return temporal.b(Math.subtractExact(j11, S(temporal)), ChronoUnit.WEEKS);
            }

            @Override // j$.time.temporal.o
            public final TemporalAccessor I(Map map, c0 c0Var, ResolverStyle resolverStyle) {
                LocalDate localDateA;
                long j11;
                long j12;
                o oVar = g.WEEK_BASED_YEAR;
                Long l11 = (Long) map.get(oVar);
                a aVar = a.DAY_OF_WEEK;
                Long l12 = (Long) map.get(aVar);
                if (l11 == null || l12 == null) {
                    return null;
                }
                int iA = oVar.K().a(l11.longValue(), oVar);
                long jLongValue = ((Long) map.get(g.WEEK_OF_WEEK_BASED_YEAR)).longValue();
                g gVar4 = i.f40733a;
                if (!j$.time.chrono.j.s(c0Var).equals(j$.time.chrono.q.f40565c)) {
                    throw new DateTimeException("Resolve requires IsoChronology");
                }
                LocalDate localDateG0 = LocalDate.g0(iA, 1, 4);
                if (resolverStyle == ResolverStyle.LENIENT) {
                    long jLongValue2 = l12.longValue();
                    if (jLongValue2 > 7) {
                        long j13 = jLongValue2 - 1;
                        j11 = 1;
                        localDateG0 = localDateG0.l0(j13 / 7);
                        j12 = j13 % 7;
                    } else {
                        j11 = 1;
                        if (jLongValue2 < 1) {
                            localDateG0 = localDateG0.l0(Math.subtractExact(jLongValue2, 7L) / 7);
                            j12 = (jLongValue2 + 6) % 7;
                        }
                        localDateA = localDateG0.l0(Math.subtractExact(jLongValue, j11)).a(jLongValue2, aVar);
                    }
                    jLongValue2 = j12 + j11;
                    localDateA = localDateG0.l0(Math.subtractExact(jLongValue, j11)).a(jLongValue2, aVar);
                } else {
                    int iA2 = aVar.f40727b.a(l12.longValue(), aVar);
                    if (jLongValue < 1 || jLongValue > 52) {
                        if (resolverStyle == ResolverStyle.STRICT) {
                            g.f0(localDateG0).b(jLongValue, this);
                        } else {
                            K().b(jLongValue, this);
                        }
                    }
                    localDateA = localDateG0.l0(jLongValue - 1).a(iA2, aVar);
                }
                map.remove(this);
                map.remove(oVar);
                map.remove(aVar);
                return localDateA;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = gVar3;
        g gVar4 = new g() { // from class: j$.time.temporal.f
            @Override // j$.time.temporal.o
            public final r K() {
                return a.YEAR.f40727b;
            }

            @Override // j$.time.temporal.o
            public final boolean y(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.i(a.EPOCH_DAY)) {
                    return false;
                }
                g gVar5 = i.f40733a;
                return j$.time.chrono.j.s(temporalAccessor).equals(j$.time.chrono.q.f40565c);
            }

            @Override // j$.time.temporal.o
            public final long S(TemporalAccessor temporalAccessor) {
                if (y(temporalAccessor)) {
                    return g.d0(LocalDate.from(temporalAccessor));
                }
                throw new q("Unsupported field: WeekBasedYear");
            }

            @Override // j$.time.temporal.o
            public final r D(TemporalAccessor temporalAccessor) {
                if (!y(temporalAccessor)) {
                    throw new q("Unsupported field: WeekBasedYear");
                }
                return K();
            }

            @Override // j$.time.temporal.o
            public final Temporal Z(Temporal temporal, long j11) {
                if (!y(temporal)) {
                    throw new q("Unsupported field: WeekBasedYear");
                }
                int iA = a.YEAR.f40727b.a(j11, g.WEEK_BASED_YEAR);
                LocalDate localDateFrom = LocalDate.from(temporal);
                int iH = localDateFrom.h(a.DAY_OF_WEEK);
                int iC0 = g.c0(localDateFrom);
                if (iC0 == 53 && g.e0(iA) == 52) {
                    iC0 = 52;
                }
                return temporal.m(LocalDate.g0(iA, 1, 4).k0(((iC0 - 1) * 7) + (iH - r6.h(r0))));
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }
        };
        WEEK_BASED_YEAR = gVar4;
        f40730b = new g[]{gVar, gVar2, gVar3, gVar4};
        f40729a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    public static r f0(LocalDate localDate) {
        return r.f(1L, e0(d0(localDate)));
    }

    public static int e0(int i11) {
        LocalDate localDateG0 = LocalDate.g0(i11, 1, 1);
        if (localDateG0.K() != j$.time.d.THURSDAY) {
            return (localDateG0.K() == j$.time.d.WEDNESDAY && localDateG0.A()) ? 53 : 52;
        }
        return 53;
    }

    public static int c0(LocalDate localDate) {
        int iOrdinal = localDate.K().ordinal();
        int iS = localDate.S() - 1;
        int i11 = (3 - iOrdinal) + iS;
        int i12 = i11 - ((i11 / 7) * 7);
        int i13 = i12 - 3;
        if (i13 < -3) {
            i13 = i12 + 4;
        }
        if (iS >= i13) {
            int i14 = ((iS - i13) / 7) + 1;
            if (i14 != 53 || i13 == -3 || (i13 == -2 && localDate.A())) {
                return i14;
            }
            return 1;
        }
        if (localDate.S() != 180) {
            localDate = LocalDate.i0(localDate.f40497a, 180);
        }
        return (int) f0(localDate.minusYears(1L)).f40754d;
    }

    public static int d0(LocalDate localDate) {
        int year = localDate.getYear();
        int iS = localDate.S();
        if (iS <= 3) {
            return iS - localDate.K().ordinal() < -2 ? year - 1 : year;
        }
        if (iS >= 363) {
            return ((iS - 363) - (localDate.A() ? 1 : 0)) - localDate.K().ordinal() >= 0 ? year + 1 : year;
        }
        return year;
    }
}
