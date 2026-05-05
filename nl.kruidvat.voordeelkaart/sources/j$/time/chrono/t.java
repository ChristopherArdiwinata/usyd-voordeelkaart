package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.format.ResolverStyle;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends a implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f40568c = new t();
    private static final long serialVersionUID = 459996390165777884L;

    @Override // j$.time.chrono.j
    public final String r() {
        return "Japanese";
    }

    @Override // j$.time.chrono.j
    public final String u() {
        return "japanese";
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate T(int i11, int i12, int i13) {
        return new v(LocalDate.g0(i11, i12, i13));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate w(int i11, int i12) {
        return new v(LocalDate.i0(i11, i12));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate q(long j11) {
        return new v(LocalDate.h0(j11));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate O() {
        return new v(LocalDate.from(LocalDate.f0(j$.time.b.e())));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate J(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof v) {
            return (v) temporalAccessor;
        }
        return new v(LocalDate.from(temporalAccessor));
    }

    @Override // j$.time.chrono.j
    public final List C() {
        w[] wVarArr = w.f40575e;
        return j$.time.b.c((w[]) Arrays.copyOf(wVarArr, wVarArr.length));
    }

    @Override // j$.time.chrono.j
    public final boolean a0(long j11) {
        return q.f40565c.a0(j11);
    }

    private t() {
    }

    @Override // j$.time.chrono.j
    public final int F(k kVar, int i11) {
        if (!(kVar instanceof w)) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        w wVar = (w) kVar;
        int year = (wVar.f40577b.getYear() + i11) - 1;
        if (i11 != 1 && (year < -999999999 || year > 999999999 || year < wVar.f40577b.getYear() || kVar != w.q(LocalDate.g0(year, 1, 1)))) {
            throw new DateTimeException("Invalid yearOfEra value");
        }
        return year;
    }

    @Override // j$.time.chrono.j
    public final k E(int i11) {
        return w.s(i11);
    }

    @Override // j$.time.chrono.j
    public final j$.time.temporal.r B(j$.time.temporal.a aVar) {
        switch (s.f40567a[aVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                throw new j$.time.temporal.q("Unsupported field: " + aVar);
            case 5:
                w[] wVarArr = w.f40575e;
                int year = wVarArr[wVarArr.length - 1].f40577b.getYear();
                int year2 = 1000000000 - wVarArr[wVarArr.length - 1].f40577b.getYear();
                int year3 = wVarArr[0].f40577b.getYear();
                int i11 = 1;
                while (true) {
                    w[] wVarArr2 = w.f40575e;
                    if (i11 >= wVarArr2.length) {
                        return j$.time.temporal.r.g(1L, year2, 999999999 - year);
                    }
                    w wVar = wVarArr2[i11];
                    year2 = Math.min(year2, (wVar.f40577b.getYear() - year3) + 1);
                    year3 = wVar.f40577b.getYear();
                    i11++;
                }
                break;
            case 6:
                w wVar2 = w.f40574d;
                long j11 = j$.time.temporal.a.DAY_OF_YEAR.f40727b.f40753c;
                long jMin = j11;
                for (w wVar3 : w.f40575e) {
                    long jMin2 = Math.min(jMin, (wVar3.f40577b.X() - wVar3.f40577b.S()) + 1);
                    jMin = wVar3.r() != null ? Math.min(jMin2, wVar3.r().f40577b.S() - 1) : jMin2;
                }
                return j$.time.temporal.r.g(1L, jMin, j$.time.temporal.a.DAY_OF_YEAR.f40727b.f40754d);
            case 7:
                return j$.time.temporal.r.f(v.f40570d.getYear(), 999999999L);
            case 8:
                long j12 = w.f40574d.f40576a;
                w[] wVarArr3 = w.f40575e;
                return j$.time.temporal.r.f(j12, wVarArr3[wVarArr3.length - 1].f40576a);
            default:
                return aVar.f40727b;
        }
    }

    @Override // j$.time.chrono.a, j$.time.chrono.j
    public final ChronoLocalDate V(Map map, ResolverStyle resolverStyle) {
        return (v) super.V(map, resolverStyle);
    }

    @Override // j$.time.chrono.a
    public final ChronoLocalDate Z(Map map, ResolverStyle resolverStyle) {
        v vVarD0;
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        Long l11 = (Long) map.get(aVar);
        w wVarS = l11 != null ? w.s(B(aVar).a(l11.longValue(), aVar)) : null;
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR_OF_ERA;
        Long l12 = (Long) map.get(aVar2);
        int iA = l12 != null ? B(aVar2).a(l12.longValue(), aVar2) : 0;
        if (wVarS == null && l12 != null && !map.containsKey(j$.time.temporal.a.YEAR) && resolverStyle != ResolverStyle.STRICT) {
            w[] wVarArr = w.f40575e;
            wVarS = ((w[]) Arrays.copyOf(wVarArr, wVarArr.length))[((w[]) Arrays.copyOf(wVarArr, wVarArr.length)).length - 1];
        }
        if (l12 != null && wVarS != null) {
            j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
            if (map.containsKey(aVar3)) {
                j$.time.temporal.a aVar4 = j$.time.temporal.a.DAY_OF_MONTH;
                if (map.containsKey(aVar4)) {
                    map.remove(aVar);
                    map.remove(aVar2);
                    if (resolverStyle == ResolverStyle.LENIENT) {
                        return new v(LocalDate.g0((wVarS.f40577b.getYear() + iA) - 1, 1, 1)).Z(Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L), ChronoUnit.MONTHS).Z(Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), ChronoUnit.DAYS);
                    }
                    int iA2 = B(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    int iA3 = B(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4);
                    if (resolverStyle != ResolverStyle.SMART) {
                        LocalDate localDate = v.f40570d;
                        LocalDate localDateG0 = LocalDate.g0((wVarS.f40577b.getYear() + iA) - 1, iA2, iA3);
                        if (localDateG0.isBefore(wVarS.f40577b) || wVarS != w.q(localDateG0)) {
                            throw new DateTimeException("year, month, and day not valid for Era");
                        }
                        return new v(wVarS, iA, localDateG0);
                    }
                    if (iA < 1) {
                        throw new DateTimeException("Invalid YearOfEra: " + iA);
                    }
                    int year = (wVarS.f40577b.getYear() + iA) - 1;
                    try {
                        vVarD0 = new v(LocalDate.g0(year, iA2, iA3));
                    } catch (DateTimeException unused) {
                        vVarD0 = new v(LocalDate.g0(year, iA2, 1)).d0(new j$.time.f(4));
                    }
                    if (vVarD0.f40572b == wVarS || vVarD0.h(j$.time.temporal.a.YEAR_OF_ERA) <= 1 || iA <= 1) {
                        return vVarD0;
                    }
                    throw new DateTimeException("Invalid YearOfEra for Era: " + wVarS + " " + iA);
                }
            }
            j$.time.temporal.a aVar5 = j$.time.temporal.a.DAY_OF_YEAR;
            if (map.containsKey(aVar5)) {
                map.remove(aVar);
                map.remove(aVar2);
                if (resolverStyle == ResolverStyle.LENIENT) {
                    return new v(LocalDate.i0((wVarS.f40577b.getYear() + iA) - 1, 1)).Z(Math.subtractExact(((Long) map.remove(aVar5)).longValue(), 1L), ChronoUnit.DAYS);
                }
                int iA4 = B(aVar5).a(((Long) map.remove(aVar5)).longValue(), aVar5);
                LocalDate localDate2 = v.f40570d;
                LocalDate localDateI0 = iA == 1 ? LocalDate.i0(wVarS.f40577b.getYear(), (wVarS.f40577b.S() + iA4) - 1) : LocalDate.i0((wVarS.f40577b.getYear() + iA) - 1, iA4);
                if (localDateI0.isBefore(wVarS.f40577b) || wVarS != w.q(localDateI0)) {
                    throw new DateTimeException("Invalid parameters");
                }
                return new v(wVarS, iA, localDateI0);
            }
        }
        return null;
    }

    @Override // j$.time.chrono.j
    public final ChronoZonedDateTime W(Instant instant, ZoneId zoneId) {
        return i.I(this, instant, zoneId);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Object writeReplace() {
        return new c0((byte) 1, this);
    }
}
