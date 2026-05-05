package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.format.ResolverStyle;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalUnit;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f40523a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f40524b = new ConcurrentHashMap();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return r().compareTo(((j) obj).r());
    }

    static {
        new Locale("ja", "JP", "JP");
    }

    public static j D(j jVar, String str) {
        String strU;
        j jVar2 = (j) f40523a.putIfAbsent(str, jVar);
        if (jVar2 == null && (strU = jVar.u()) != null) {
            f40524b.putIfAbsent(strU, jVar);
        }
        return jVar2;
    }

    @Override // j$.time.chrono.j
    public ChronoLocalDate V(Map map, ResolverStyle resolverStyle) {
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        if (map.containsKey(aVar)) {
            return q(((Long) map.remove(aVar)).longValue());
        }
        K(map, resolverStyle);
        ChronoLocalDate chronoLocalDateZ = Z(map, resolverStyle);
        if (chronoLocalDateZ != null) {
            return chronoLocalDateZ;
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
        if (!map.containsKey(aVar2)) {
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
        if (map.containsKey(aVar3)) {
            if (map.containsKey(j$.time.temporal.a.DAY_OF_MONTH)) {
                return S(map, resolverStyle);
            }
            j$.time.temporal.a aVar4 = j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH;
            if (map.containsKey(aVar4)) {
                j$.time.temporal.a aVar5 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                if (map.containsKey(aVar5)) {
                    int iA = B(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                    if (resolverStyle == ResolverStyle.LENIENT) {
                        long jSubtractExact = Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L);
                        return T(iA, 1, 1).b(jSubtractExact, (TemporalUnit) ChronoUnit.MONTHS).b(Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), (TemporalUnit) ChronoUnit.WEEKS).b(Math.subtractExact(((Long) map.remove(aVar5)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
                    }
                    int iA2 = B(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    int iA3 = B(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4);
                    ChronoLocalDate chronoLocalDateB = T(iA, iA2, 1).b((B(aVar5).a(((Long) map.remove(aVar5)).longValue(), aVar5) - 1) + ((iA3 - 1) * 7), (TemporalUnit) ChronoUnit.DAYS);
                    if (resolverStyle != ResolverStyle.STRICT || chronoLocalDateB.h(aVar3) == iA2) {
                        return chronoLocalDateB;
                    }
                    throw new DateTimeException("Strict mode rejected resolved date as it is in a different month");
                }
                j$.time.temporal.a aVar6 = j$.time.temporal.a.DAY_OF_WEEK;
                if (map.containsKey(aVar6)) {
                    int iA4 = B(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                    if (resolverStyle == ResolverStyle.LENIENT) {
                        return I(T(iA4, 1, 1), Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar6)).longValue(), 1L));
                    }
                    int iA5 = B(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    ChronoLocalDate chronoLocalDateM = T(iA4, iA5, 1).b((B(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4) - 1) * 7, (TemporalUnit) ChronoUnit.DAYS).m(new j$.time.temporal.m(j$.time.d.y(B(aVar6).a(((Long) map.remove(aVar6)).longValue(), aVar6)).getValue(), 0));
                    if (resolverStyle != ResolverStyle.STRICT || chronoLocalDateM.h(aVar3) == iA5) {
                        return chronoLocalDateM;
                    }
                    throw new DateTimeException("Strict mode rejected resolved date as it is in a different month");
                }
            }
        }
        j$.time.temporal.a aVar7 = j$.time.temporal.a.DAY_OF_YEAR;
        if (map.containsKey(aVar7)) {
            int iA6 = B(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
            if (resolverStyle != ResolverStyle.LENIENT) {
                return w(iA6, B(aVar7).a(((Long) map.remove(aVar7)).longValue(), aVar7));
            }
            return w(iA6, 1).b(Math.subtractExact(((Long) map.remove(aVar7)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
        }
        j$.time.temporal.a aVar8 = j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR;
        if (!map.containsKey(aVar8)) {
            return null;
        }
        j$.time.temporal.a aVar9 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR;
        if (map.containsKey(aVar9)) {
            int iA7 = B(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
            if (resolverStyle == ResolverStyle.LENIENT) {
                return w(iA7, 1).b(Math.subtractExact(((Long) map.remove(aVar8)).longValue(), 1L), (TemporalUnit) ChronoUnit.WEEKS).b(Math.subtractExact(((Long) map.remove(aVar9)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
            }
            int iA8 = B(aVar8).a(((Long) map.remove(aVar8)).longValue(), aVar8);
            ChronoLocalDate chronoLocalDateB2 = w(iA7, 1).b((B(aVar9).a(((Long) map.remove(aVar9)).longValue(), aVar9) - 1) + ((iA8 - 1) * 7), (TemporalUnit) ChronoUnit.DAYS);
            if (resolverStyle != ResolverStyle.STRICT || chronoLocalDateB2.h(aVar2) == iA7) {
                return chronoLocalDateB2;
            }
            throw new DateTimeException("Strict mode rejected resolved date as it is in a different year");
        }
        j$.time.temporal.a aVar10 = j$.time.temporal.a.DAY_OF_WEEK;
        if (!map.containsKey(aVar10)) {
            return null;
        }
        int iA9 = B(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
        if (resolverStyle == ResolverStyle.LENIENT) {
            return I(w(iA9, 1), 0L, Math.subtractExact(((Long) map.remove(aVar8)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar10)).longValue(), 1L));
        }
        ChronoLocalDate chronoLocalDateM2 = w(iA9, 1).b((B(aVar8).a(((Long) map.remove(aVar8)).longValue(), aVar8) - 1) * 7, (TemporalUnit) ChronoUnit.DAYS).m(new j$.time.temporal.m(j$.time.d.y(B(aVar10).a(((Long) map.remove(aVar10)).longValue(), aVar10)).getValue(), 0));
        if (resolverStyle != ResolverStyle.STRICT || chronoLocalDateM2.h(aVar2) == iA9) {
            return chronoLocalDateM2;
        }
        throw new DateTimeException("Strict mode rejected resolved date as it is in a different year");
    }

    public void K(Map map, ResolverStyle resolverStyle) {
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        Long l11 = (Long) map.remove(aVar);
        if (l11 != null) {
            if (resolverStyle != ResolverStyle.LENIENT) {
                aVar.c0(l11.longValue());
            }
            ChronoLocalDate chronoLocalDateA = O().a(1L, (j$.time.temporal.o) j$.time.temporal.a.DAY_OF_MONTH).a(l11.longValue(), (j$.time.temporal.o) aVar);
            y(map, j$.time.temporal.a.MONTH_OF_YEAR, chronoLocalDateA.h(r0));
            y(map, j$.time.temporal.a.YEAR, chronoLocalDateA.h(r0));
        }
    }

    public ChronoLocalDate Z(Map map, ResolverStyle resolverStyle) {
        int intExact;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR_OF_ERA;
        Long l11 = (Long) map.remove(aVar);
        if (l11 != null) {
            Long l12 = (Long) map.remove(j$.time.temporal.a.ERA);
            if (resolverStyle != ResolverStyle.LENIENT) {
                intExact = B(aVar).a(l11.longValue(), aVar);
            } else {
                intExact = Math.toIntExact(l11.longValue());
            }
            if (l12 != null) {
                y(map, j$.time.temporal.a.YEAR, F(E(B(r2).a(l12.longValue(), r2)), intExact));
                return null;
            }
            j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
            if (map.containsKey(aVar2)) {
                y(map, aVar2, F(w(B(aVar2).a(((Long) map.get(aVar2)).longValue(), aVar2), 1).Q(), intExact));
                return null;
            }
            if (resolverStyle == ResolverStyle.STRICT) {
                map.put(aVar, l11);
                return null;
            }
            if (C().isEmpty()) {
                y(map, aVar2, intExact);
                return null;
            }
            y(map, aVar2, F((k) r9.get(r9.size() - 1), intExact));
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.ERA;
        if (!map.containsKey(aVar3)) {
            return null;
        }
        B(aVar3).b(((Long) map.get(aVar3)).longValue(), aVar3);
        return null;
    }

    public ChronoLocalDate S(Map map, ResolverStyle resolverStyle) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        int iA = B(aVar).a(((Long) map.remove(aVar)).longValue(), aVar);
        if (resolverStyle == ResolverStyle.LENIENT) {
            long jSubtractExact = Math.subtractExact(((Long) map.remove(j$.time.temporal.a.MONTH_OF_YEAR)).longValue(), 1L);
            return T(iA, 1, 1).b(jSubtractExact, (TemporalUnit) ChronoUnit.MONTHS).b(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.DAY_OF_MONTH)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        int iA2 = B(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        int iA3 = B(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
        if (resolverStyle != ResolverStyle.SMART) {
            return T(iA, iA2, iA3);
        }
        try {
            return T(iA, iA2, iA3);
        } catch (DateTimeException unused) {
            return T(iA, iA2, 1).m(new j$.time.f(4));
        }
    }

    public static ChronoLocalDate I(ChronoLocalDate chronoLocalDate, long j11, long j12, long j13) {
        long j14;
        ChronoLocalDate chronoLocalDateB = chronoLocalDate.b(j11, (TemporalUnit) ChronoUnit.MONTHS);
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        ChronoLocalDate chronoLocalDateB2 = chronoLocalDateB.b(j12, (TemporalUnit) chronoUnit);
        if (j13 > 7) {
            long j15 = j13 - 1;
            chronoLocalDateB2 = chronoLocalDateB2.b(j15 / 7, (TemporalUnit) chronoUnit);
            j14 = j15 % 7;
        } else {
            if (j13 < 1) {
                chronoLocalDateB2 = chronoLocalDateB2.b(Math.subtractExact(j13, 7L) / 7, (TemporalUnit) chronoUnit);
                j14 = (j13 + 6) % 7;
            }
            return chronoLocalDateB2.m(new j$.time.temporal.m(j$.time.d.y((int) j13).getValue(), 0));
        }
        j13 = j14 + 1;
        return chronoLocalDateB2.m(new j$.time.temporal.m(j$.time.d.y((int) j13).getValue(), 0));
    }

    public static void y(Map map, j$.time.temporal.a aVar, long j11) {
        Long l11 = (Long) map.get(aVar);
        if (l11 != null && l11.longValue() != j11) {
            throw new DateTimeException("Conflict found: " + aVar + " " + l11 + " differs from " + aVar + " " + j11);
        }
        map.put(aVar, Long.valueOf(j11));
    }

    @Override // j$.time.chrono.j
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && r().compareTo(((a) obj).r()) == 0;
    }

    @Override // j$.time.chrono.j
    public final int hashCode() {
        return getClass().hashCode() ^ r().hashCode();
    }

    @Override // j$.time.chrono.j
    public final String toString() {
        return r();
    }
}
