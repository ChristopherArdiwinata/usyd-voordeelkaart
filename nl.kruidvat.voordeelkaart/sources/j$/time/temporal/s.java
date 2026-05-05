package j$.time.temporal;

import j$.time.DateTimeException;
import j$.time.chrono.ChronoLocalDate;
import j$.time.format.ResolverStyle;
import j$.time.format.c0;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r f40755f = r.f(1, 7);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final r f40756g = r.g(0, 4, 6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final r f40757h = r.g(0, 52, 54);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final r f40758i = r.g(1, 52, 53);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f40760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TemporalUnit f40761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TemporalUnit f40762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f40763e;

    @Override // j$.time.temporal.o
    public final boolean isDateBased() {
        return true;
    }

    public final ChronoLocalDate e(j$.time.chrono.j jVar, int i11, int i12, int i13) {
        ChronoLocalDate chronoLocalDateT = jVar.T(i11, 1, 1);
        int iH = h(1, b(chronoLocalDateT));
        int i14 = i13 - 1;
        return chronoLocalDateT.b(((Math.min(i12, a(iH, chronoLocalDateT.X() + this.f40760b.f40767b) - 1) - 1) * 7) + i14 + (-iH), (TemporalUnit) ChronoUnit.DAYS);
    }

    public s(String str, t tVar, TemporalUnit temporalUnit, TemporalUnit temporalUnit2, r rVar) {
        this.f40759a = str;
        this.f40760b = tVar;
        this.f40761c = temporalUnit;
        this.f40762d = temporalUnit2;
        this.f40763e = rVar;
    }

    @Override // j$.time.temporal.o
    public final long S(TemporalAccessor temporalAccessor) {
        int iC;
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        TemporalUnit temporalUnit = this.f40762d;
        if (temporalUnit == chronoUnit) {
            iC = b(temporalAccessor);
        } else if (temporalUnit != ChronoUnit.MONTHS) {
            if (temporalUnit != ChronoUnit.YEARS) {
                if (temporalUnit == t.f40765h) {
                    iC = d(temporalAccessor);
                } else if (temporalUnit == ChronoUnit.FOREVER) {
                    iC = c(temporalAccessor);
                } else {
                    throw new IllegalStateException("unreachable, rangeUnit: " + temporalUnit + ", this: " + this);
                }
            } else {
                int iB = b(temporalAccessor);
                int iH = temporalAccessor.h(a.DAY_OF_YEAR);
                iC = a(h(iH, iB), iH);
            }
        } else {
            int iB2 = b(temporalAccessor);
            int iH2 = temporalAccessor.h(a.DAY_OF_MONTH);
            iC = a(h(iH2, iB2), iH2);
        }
        return iC;
    }

    public final int b(TemporalAccessor temporalAccessor) {
        return Math.floorMod(temporalAccessor.h(a.DAY_OF_WEEK) - this.f40760b.f40766a.getValue(), 7) + 1;
    }

    public final int c(TemporalAccessor temporalAccessor) {
        int iB = b(temporalAccessor);
        int iH = temporalAccessor.h(a.YEAR);
        a aVar = a.DAY_OF_YEAR;
        int iH2 = temporalAccessor.h(aVar);
        int iH3 = h(iH2, iB);
        int iA = a(iH3, iH2);
        return iA == 0 ? iH - 1 : iA >= a(iH3, ((int) temporalAccessor.l(aVar).f40754d) + this.f40760b.f40767b) ? iH + 1 : iH;
    }

    public final int d(TemporalAccessor temporalAccessor) {
        int iA;
        int iB = b(temporalAccessor);
        a aVar = a.DAY_OF_YEAR;
        int iH = temporalAccessor.h(aVar);
        int iH2 = h(iH, iB);
        int iA2 = a(iH2, iH);
        if (iA2 == 0) {
            return d(j$.time.chrono.j.s(temporalAccessor).J(temporalAccessor).c(iH, (TemporalUnit) ChronoUnit.DAYS));
        }
        return (iA2 <= 50 || iA2 < (iA = a(iH2, ((int) temporalAccessor.l(aVar).f40754d) + this.f40760b.f40767b))) ? iA2 : (iA2 - iA) + 1;
    }

    public final int h(int i11, int i12) {
        int iFloorMod = Math.floorMod(i11 - i12, 7);
        return iFloorMod + 1 > this.f40760b.f40767b ? 7 - iFloorMod : -iFloorMod;
    }

    public static int a(int i11, int i12) {
        return ((i12 - 1) + (i11 + 7)) / 7;
    }

    @Override // j$.time.temporal.o
    public final Temporal Z(Temporal temporal, long j11) {
        if (this.f40763e.a(j11, this) == temporal.h(this)) {
            return temporal;
        }
        if (this.f40762d != ChronoUnit.FOREVER) {
            return temporal.b(r0 - r1, this.f40761c);
        }
        t tVar = this.f40760b;
        return e(j$.time.chrono.j.s(temporal), (int) j11, temporal.h(tVar.f40770e), temporal.h(tVar.f40768c));
    }

    @Override // j$.time.temporal.o
    public final TemporalAccessor I(Map map, c0 c0Var, ResolverStyle resolverStyle) {
        ChronoLocalDate chronoLocalDateB;
        ChronoLocalDate chronoLocalDateB2;
        ChronoLocalDate chronoLocalDateB3;
        long jLongValue = ((Long) map.get(this)).longValue();
        int intExact = Math.toIntExact(jLongValue);
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        r rVar = this.f40763e;
        t tVar = this.f40760b;
        TemporalUnit temporalUnit = this.f40762d;
        if (temporalUnit == chronoUnit) {
            long jFloorMod = Math.floorMod((rVar.a(jLongValue, this) - 1) + (tVar.f40766a.getValue() - 1), 7) + 1;
            map.remove(this);
            map.put(a.DAY_OF_WEEK, Long.valueOf(jFloorMod));
            return null;
        }
        a aVar = a.DAY_OF_WEEK;
        if (!map.containsKey(aVar)) {
            return null;
        }
        int iFloorMod = Math.floorMod(aVar.f40727b.a(((Long) map.get(aVar)).longValue(), aVar) - tVar.f40766a.getValue(), 7) + 1;
        j$.time.chrono.j jVarS = j$.time.chrono.j.s(c0Var);
        a aVar2 = a.YEAR;
        if (!map.containsKey(aVar2)) {
            if ((temporalUnit != t.f40765h && temporalUnit != ChronoUnit.FOREVER) || !map.containsKey(tVar.f40771f) || !map.containsKey(tVar.f40770e)) {
                return null;
            }
            s sVar = tVar.f40771f;
            int iA = sVar.f40763e.a(((Long) map.get(sVar)).longValue(), tVar.f40771f);
            if (resolverStyle == ResolverStyle.LENIENT) {
                chronoLocalDateB = e(jVarS, iA, 1, iFloorMod).b(Math.subtractExact(((Long) map.get(tVar.f40770e)).longValue(), 1L), (TemporalUnit) chronoUnit);
            } else {
                s sVar2 = tVar.f40770e;
                ChronoLocalDate chronoLocalDateE = e(jVarS, iA, sVar2.f40763e.a(((Long) map.get(sVar2)).longValue(), tVar.f40770e), iFloorMod);
                if (resolverStyle == ResolverStyle.STRICT && c(chronoLocalDateE) != iA) {
                    throw new DateTimeException("Strict mode rejected resolved date as it is in a different week-based-year");
                }
                chronoLocalDateB = chronoLocalDateE;
            }
            map.remove(this);
            map.remove(tVar.f40771f);
            map.remove(tVar.f40770e);
            map.remove(aVar);
            return chronoLocalDateB;
        }
        int iA2 = aVar2.f40727b.a(((Long) map.get(aVar2)).longValue(), aVar2);
        ChronoUnit chronoUnit2 = ChronoUnit.MONTHS;
        if (temporalUnit == chronoUnit2) {
            a aVar3 = a.MONTH_OF_YEAR;
            if (map.containsKey(aVar3)) {
                long jLongValue2 = ((Long) map.get(aVar3)).longValue();
                long j11 = intExact;
                if (resolverStyle == ResolverStyle.LENIENT) {
                    ChronoLocalDate chronoLocalDateB4 = jVarS.T(iA2, 1, 1).b(Math.subtractExact(jLongValue2, 1L), (TemporalUnit) chronoUnit2);
                    int iB = b(chronoLocalDateB4);
                    int iH = chronoLocalDateB4.h(a.DAY_OF_MONTH);
                    chronoLocalDateB3 = chronoLocalDateB4.b(Math.addExact(Math.multiplyExact(Math.subtractExact(j11, a(h(iH, iB), iH)), 7), iFloorMod - b(chronoLocalDateB4)), (TemporalUnit) ChronoUnit.DAYS);
                } else {
                    ChronoLocalDate chronoLocalDateT = jVarS.T(iA2, aVar3.f40727b.a(jLongValue2, aVar3), 1);
                    long jA = rVar.a(j11, this);
                    int iB2 = b(chronoLocalDateT);
                    int iH2 = chronoLocalDateT.h(a.DAY_OF_MONTH);
                    ChronoLocalDate chronoLocalDateB5 = chronoLocalDateT.b((((int) (jA - ((long) a(h(iH2, iB2), iH2)))) * 7) + (iFloorMod - b(chronoLocalDateT)), (TemporalUnit) ChronoUnit.DAYS);
                    if (resolverStyle == ResolverStyle.STRICT && chronoLocalDateB5.j(aVar3) != jLongValue2) {
                        throw new DateTimeException("Strict mode rejected resolved date as it is in a different month");
                    }
                    chronoLocalDateB3 = chronoLocalDateB5;
                }
                map.remove(this);
                map.remove(aVar2);
                map.remove(aVar3);
                map.remove(aVar);
                return chronoLocalDateB3;
            }
        }
        if (temporalUnit != ChronoUnit.YEARS) {
            return null;
        }
        long j12 = intExact;
        ChronoLocalDate chronoLocalDateT2 = jVarS.T(iA2, 1, 1);
        if (resolverStyle == ResolverStyle.LENIENT) {
            int iB3 = b(chronoLocalDateT2);
            int iH3 = chronoLocalDateT2.h(a.DAY_OF_YEAR);
            chronoLocalDateB2 = chronoLocalDateT2.b(Math.addExact(Math.multiplyExact(Math.subtractExact(j12, a(h(iH3, iB3), iH3)), 7), iFloorMod - b(chronoLocalDateT2)), (TemporalUnit) ChronoUnit.DAYS);
        } else {
            long jA2 = rVar.a(j12, this);
            int iB4 = b(chronoLocalDateT2);
            int iH4 = chronoLocalDateT2.h(a.DAY_OF_YEAR);
            ChronoLocalDate chronoLocalDateB6 = chronoLocalDateT2.b((((int) (jA2 - ((long) a(h(iH4, iB4), iH4)))) * 7) + (iFloorMod - b(chronoLocalDateT2)), (TemporalUnit) ChronoUnit.DAYS);
            if (resolverStyle == ResolverStyle.STRICT && chronoLocalDateB6.j(aVar2) != iA2) {
                throw new DateTimeException("Strict mode rejected resolved date as it is in a different year");
            }
            chronoLocalDateB2 = chronoLocalDateB6;
        }
        map.remove(this);
        map.remove(aVar2);
        map.remove(aVar);
        return chronoLocalDateB2;
    }

    @Override // j$.time.temporal.o
    public final r K() {
        return this.f40763e;
    }

    @Override // j$.time.temporal.o
    public final boolean y(TemporalAccessor temporalAccessor) {
        if (!temporalAccessor.i(a.DAY_OF_WEEK)) {
            return false;
        }
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        TemporalUnit temporalUnit = this.f40762d;
        if (temporalUnit == chronoUnit) {
            return true;
        }
        if (temporalUnit == ChronoUnit.MONTHS) {
            return temporalAccessor.i(a.DAY_OF_MONTH);
        }
        if (temporalUnit == ChronoUnit.YEARS) {
            return temporalAccessor.i(a.DAY_OF_YEAR);
        }
        if (temporalUnit == t.f40765h) {
            return temporalAccessor.i(a.DAY_OF_YEAR);
        }
        if (temporalUnit == ChronoUnit.FOREVER) {
            return temporalAccessor.i(a.YEAR);
        }
        return false;
    }

    @Override // j$.time.temporal.o
    public final r D(TemporalAccessor temporalAccessor) {
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        TemporalUnit temporalUnit = this.f40762d;
        if (temporalUnit == chronoUnit) {
            return this.f40763e;
        }
        if (temporalUnit == ChronoUnit.MONTHS) {
            return f(temporalAccessor, a.DAY_OF_MONTH);
        }
        if (temporalUnit == ChronoUnit.YEARS) {
            return f(temporalAccessor, a.DAY_OF_YEAR);
        }
        if (temporalUnit == t.f40765h) {
            return g(temporalAccessor);
        }
        if (temporalUnit == ChronoUnit.FOREVER) {
            return a.YEAR.f40727b;
        }
        throw new IllegalStateException("unreachable, rangeUnit: " + temporalUnit + ", this: " + this);
    }

    public final r f(TemporalAccessor temporalAccessor, a aVar) {
        int iH = h(temporalAccessor.h(aVar), b(temporalAccessor));
        r rVarL = temporalAccessor.l(aVar);
        return r.f(a(iH, (int) rVarL.f40751a), a(iH, (int) rVarL.f40754d));
    }

    public final r g(TemporalAccessor temporalAccessor) {
        a aVar = a.DAY_OF_YEAR;
        if (!temporalAccessor.i(aVar)) {
            return f40757h;
        }
        int iB = b(temporalAccessor);
        int iH = temporalAccessor.h(aVar);
        int iH2 = h(iH, iB);
        int iA = a(iH2, iH);
        if (iA != 0) {
            if (iA >= a(iH2, this.f40760b.f40767b + ((int) temporalAccessor.l(aVar).f40754d))) {
                return g(j$.time.chrono.j.s(temporalAccessor).J(temporalAccessor).b((r0 - iH) + 8, (TemporalUnit) ChronoUnit.DAYS));
            }
            return r.f(1L, r1 - 1);
        }
        return g(j$.time.chrono.j.s(temporalAccessor).J(temporalAccessor).c(iH + 7, (TemporalUnit) ChronoUnit.DAYS));
    }

    public final String toString() {
        return this.f40759a + "[" + this.f40760b.toString() + "]";
    }
}
