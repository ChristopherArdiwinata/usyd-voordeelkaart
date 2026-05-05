package j$.time.format;

import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.Period;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.ChronoLocalDate;
import j$.time.temporal.TemporalAccessor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements TemporalAccessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ZoneId f40613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j$.time.chrono.j f40614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f40615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ResolverStyle f40616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ChronoLocalDate f40617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j$.time.j f40618g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f40612a = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Period f40619h = Period.f40507d;

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.o oVar) {
        if (((HashMap) this.f40612a).containsKey(oVar)) {
            return true;
        }
        ChronoLocalDate chronoLocalDate = this.f40617f;
        if (chronoLocalDate != null && chronoLocalDate.i(oVar)) {
            return true;
        }
        j$.time.j jVar = this.f40618g;
        if (jVar == null || !jVar.i(oVar)) {
            return (oVar == null || (oVar instanceof j$.time.temporal.a) || !oVar.y(this)) ? false : true;
        }
        return true;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        Objects.requireNonNull(oVar, "field");
        Long l11 = (Long) ((HashMap) this.f40612a).get(oVar);
        if (l11 != null) {
            return l11.longValue();
        }
        ChronoLocalDate chronoLocalDate = this.f40617f;
        if (chronoLocalDate != null && chronoLocalDate.i(oVar)) {
            return this.f40617f.j(oVar);
        }
        j$.time.j jVar = this.f40618g;
        if (jVar != null && jVar.i(oVar)) {
            return this.f40618g.j(oVar);
        }
        if (oVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.q(j$.time.c.a("Unsupported field: ", oVar));
        }
        return oVar.S(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object e(j$.time.f fVar) {
        if (fVar == j$.time.temporal.p.f40744a) {
            return this.f40613b;
        }
        if (fVar == j$.time.temporal.p.f40745b) {
            return this.f40614c;
        }
        if (fVar == j$.time.temporal.p.f40749f) {
            ChronoLocalDate chronoLocalDate = this.f40617f;
            if (chronoLocalDate != null) {
                return LocalDate.from(chronoLocalDate);
            }
            return null;
        }
        if (fVar == j$.time.temporal.p.f40750g) {
            return this.f40618g;
        }
        if (fVar == j$.time.temporal.p.f40747d) {
            Long l11 = (Long) ((HashMap) this.f40612a).get(j$.time.temporal.a.OFFSET_SECONDS);
            if (l11 != null) {
                return ZoneOffset.f0(l11.intValue());
            }
            ZoneId zoneId = this.f40613b;
            return zoneId instanceof ZoneOffset ? zoneId : fVar.l(this);
        }
        if (fVar == j$.time.temporal.p.f40748e) {
            return fVar.l(this);
        }
        if (fVar == j$.time.temporal.p.f40746c) {
            return null;
        }
        return fVar.l(this);
    }

    public final void B(j$.time.temporal.o oVar, j$.time.temporal.a aVar, Long l11) {
        Long l12 = (Long) ((HashMap) this.f40612a).put(aVar, l11);
        if (l12 == null || l12.longValue() == l11.longValue()) {
            return;
        }
        throw new DateTimeException("Conflict found: " + aVar + " " + l12 + " differs from " + aVar + " " + l11 + " while resolving  " + oVar);
    }

    public final void r() {
        if (((HashMap) this.f40612a).containsKey(j$.time.temporal.a.INSTANT_SECONDS)) {
            ZoneId zoneId = this.f40613b;
            if (zoneId != null) {
                s(zoneId);
                return;
            }
            Long l11 = (Long) ((HashMap) this.f40612a).get(j$.time.temporal.a.OFFSET_SECONDS);
            if (l11 != null) {
                s(ZoneOffset.f0(l11.intValue()));
            }
        }
    }

    public final void s(ZoneId zoneId) {
        Map map = this.f40612a;
        j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
        y(this.f40614c.W(Instant.y(((Long) ((HashMap) map).remove(aVar)).longValue(), 0), zoneId).n());
        B(aVar, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(r5.k().j0()));
    }

    public final void y(ChronoLocalDate chronoLocalDate) {
        ChronoLocalDate chronoLocalDate2 = this.f40617f;
        if (chronoLocalDate2 != null) {
            if (chronoLocalDate == null || chronoLocalDate2.equals(chronoLocalDate)) {
                return;
            }
            throw new DateTimeException("Conflict found: Fields resolved to two different dates: " + this.f40617f + " " + chronoLocalDate);
        }
        if (chronoLocalDate != null) {
            if (!this.f40614c.equals(chronoLocalDate.g())) {
                throw new DateTimeException("ChronoLocalDate must use the effective parsed chronology: " + this.f40614c);
            }
            this.f40617f = chronoLocalDate;
        }
    }

    public final void v() {
        Map map = this.f40612a;
        j$.time.temporal.a aVar = j$.time.temporal.a.CLOCK_HOUR_OF_DAY;
        if (((HashMap) map).containsKey(aVar)) {
            long jLongValue = ((Long) ((HashMap) this.f40612a).remove(aVar)).longValue();
            ResolverStyle resolverStyle = this.f40616e;
            if (resolverStyle == ResolverStyle.STRICT || (resolverStyle == ResolverStyle.SMART && jLongValue != 0)) {
                aVar.c0(jLongValue);
            }
            j$.time.temporal.a aVar2 = j$.time.temporal.a.HOUR_OF_DAY;
            if (jLongValue == 24) {
                jLongValue = 0;
            }
            B(aVar, aVar2, Long.valueOf(jLongValue));
        }
        Map map2 = this.f40612a;
        j$.time.temporal.a aVar3 = j$.time.temporal.a.CLOCK_HOUR_OF_AMPM;
        if (((HashMap) map2).containsKey(aVar3)) {
            long jLongValue2 = ((Long) ((HashMap) this.f40612a).remove(aVar3)).longValue();
            ResolverStyle resolverStyle2 = this.f40616e;
            if (resolverStyle2 == ResolverStyle.STRICT || (resolverStyle2 == ResolverStyle.SMART && jLongValue2 != 0)) {
                aVar3.c0(jLongValue2);
            }
            B(aVar3, j$.time.temporal.a.HOUR_OF_AMPM, Long.valueOf(jLongValue2 != 12 ? jLongValue2 : 0L));
        }
        Map map3 = this.f40612a;
        j$.time.temporal.a aVar4 = j$.time.temporal.a.AMPM_OF_DAY;
        if (((HashMap) map3).containsKey(aVar4)) {
            Map map4 = this.f40612a;
            j$.time.temporal.a aVar5 = j$.time.temporal.a.HOUR_OF_AMPM;
            if (((HashMap) map4).containsKey(aVar5)) {
                long jLongValue3 = ((Long) ((HashMap) this.f40612a).remove(aVar4)).longValue();
                long jLongValue4 = ((Long) ((HashMap) this.f40612a).remove(aVar5)).longValue();
                if (this.f40616e == ResolverStyle.LENIENT) {
                    B(aVar4, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(Math.addExact(Math.multiplyExact(jLongValue3, 12), jLongValue4)));
                } else {
                    aVar4.c0(jLongValue3);
                    aVar5.c0(jLongValue3);
                    B(aVar4, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf((jLongValue3 * 12) + jLongValue4));
                }
            }
        }
        Map map5 = this.f40612a;
        j$.time.temporal.a aVar6 = j$.time.temporal.a.NANO_OF_DAY;
        if (((HashMap) map5).containsKey(aVar6)) {
            long jLongValue5 = ((Long) ((HashMap) this.f40612a).remove(aVar6)).longValue();
            if (this.f40616e != ResolverStyle.LENIENT) {
                aVar6.c0(jLongValue5);
            }
            B(aVar6, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(jLongValue5 / 3600000000000L));
            B(aVar6, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf((jLongValue5 / 60000000000L) % 60));
            B(aVar6, j$.time.temporal.a.SECOND_OF_MINUTE, Long.valueOf((jLongValue5 / 1000000000) % 60));
            B(aVar6, j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(jLongValue5 % 1000000000));
        }
        Map map6 = this.f40612a;
        j$.time.temporal.a aVar7 = j$.time.temporal.a.MICRO_OF_DAY;
        if (((HashMap) map6).containsKey(aVar7)) {
            long jLongValue6 = ((Long) ((HashMap) this.f40612a).remove(aVar7)).longValue();
            if (this.f40616e != ResolverStyle.LENIENT) {
                aVar7.c0(jLongValue6);
            }
            B(aVar7, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(jLongValue6 / 1000000));
            B(aVar7, j$.time.temporal.a.MICRO_OF_SECOND, Long.valueOf(jLongValue6 % 1000000));
        }
        Map map7 = this.f40612a;
        j$.time.temporal.a aVar8 = j$.time.temporal.a.MILLI_OF_DAY;
        if (((HashMap) map7).containsKey(aVar8)) {
            long jLongValue7 = ((Long) ((HashMap) this.f40612a).remove(aVar8)).longValue();
            if (this.f40616e != ResolverStyle.LENIENT) {
                aVar8.c0(jLongValue7);
            }
            B(aVar8, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(jLongValue7 / 1000));
            B(aVar8, j$.time.temporal.a.MILLI_OF_SECOND, Long.valueOf(jLongValue7 % 1000));
        }
        Map map8 = this.f40612a;
        j$.time.temporal.a aVar9 = j$.time.temporal.a.SECOND_OF_DAY;
        if (((HashMap) map8).containsKey(aVar9)) {
            long jLongValue8 = ((Long) ((HashMap) this.f40612a).remove(aVar9)).longValue();
            if (this.f40616e != ResolverStyle.LENIENT) {
                aVar9.c0(jLongValue8);
            }
            B(aVar9, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(jLongValue8 / 3600));
            B(aVar9, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf((jLongValue8 / 60) % 60));
            B(aVar9, j$.time.temporal.a.SECOND_OF_MINUTE, Long.valueOf(jLongValue8 % 60));
        }
        Map map9 = this.f40612a;
        j$.time.temporal.a aVar10 = j$.time.temporal.a.MINUTE_OF_DAY;
        if (((HashMap) map9).containsKey(aVar10)) {
            long jLongValue9 = ((Long) ((HashMap) this.f40612a).remove(aVar10)).longValue();
            if (this.f40616e != ResolverStyle.LENIENT) {
                aVar10.c0(jLongValue9);
            }
            B(aVar10, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(jLongValue9 / 60));
            B(aVar10, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf(jLongValue9 % 60));
        }
        Map map10 = this.f40612a;
        j$.time.temporal.a aVar11 = j$.time.temporal.a.NANO_OF_SECOND;
        if (((HashMap) map10).containsKey(aVar11)) {
            long jLongValue10 = ((Long) ((HashMap) this.f40612a).get(aVar11)).longValue();
            ResolverStyle resolverStyle3 = this.f40616e;
            ResolverStyle resolverStyle4 = ResolverStyle.LENIENT;
            if (resolverStyle3 != resolverStyle4) {
                aVar11.c0(jLongValue10);
            }
            Map map11 = this.f40612a;
            j$.time.temporal.a aVar12 = j$.time.temporal.a.MICRO_OF_SECOND;
            if (((HashMap) map11).containsKey(aVar12)) {
                long jLongValue11 = ((Long) ((HashMap) this.f40612a).remove(aVar12)).longValue();
                if (this.f40616e != resolverStyle4) {
                    aVar12.c0(jLongValue11);
                }
                jLongValue10 = (jLongValue10 % 1000) + (jLongValue11 * 1000);
                B(aVar12, aVar11, Long.valueOf(jLongValue10));
            }
            Map map12 = this.f40612a;
            j$.time.temporal.a aVar13 = j$.time.temporal.a.MILLI_OF_SECOND;
            if (((HashMap) map12).containsKey(aVar13)) {
                long jLongValue12 = ((Long) ((HashMap) this.f40612a).remove(aVar13)).longValue();
                if (this.f40616e != resolverStyle4) {
                    aVar13.c0(jLongValue12);
                }
                B(aVar13, aVar11, Long.valueOf((jLongValue10 % 1000000) + (jLongValue12 * 1000000)));
            }
        }
        Map map13 = this.f40612a;
        j$.time.temporal.a aVar14 = j$.time.temporal.a.HOUR_OF_DAY;
        if (((HashMap) map13).containsKey(aVar14)) {
            Map map14 = this.f40612a;
            j$.time.temporal.a aVar15 = j$.time.temporal.a.MINUTE_OF_HOUR;
            if (((HashMap) map14).containsKey(aVar15)) {
                Map map15 = this.f40612a;
                j$.time.temporal.a aVar16 = j$.time.temporal.a.SECOND_OF_MINUTE;
                if (((HashMap) map15).containsKey(aVar16) && ((HashMap) this.f40612a).containsKey(aVar11)) {
                    u(((Long) ((HashMap) this.f40612a).remove(aVar14)).longValue(), ((Long) ((HashMap) this.f40612a).remove(aVar15)).longValue(), ((Long) ((HashMap) this.f40612a).remove(aVar16)).longValue(), ((Long) ((HashMap) this.f40612a).remove(aVar11)).longValue());
                }
            }
        }
    }

    public final void u(long j11, long j12, long j13, long j14) {
        if (this.f40616e == ResolverStyle.LENIENT) {
            long jAddExact = Math.addExact(Math.addExact(Math.addExact(Math.multiplyExact(j11, 3600000000000L), Math.multiplyExact(j12, 60000000000L)), Math.multiplyExact(j13, 1000000000L)), j14);
            w(j$.time.j.Z(Math.floorMod(jAddExact, 86400000000000L)), Period.a(0, 0, (int) Math.floorDiv(jAddExact, 86400000000000L)));
            return;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.MINUTE_OF_HOUR;
        int iA = aVar.f40727b.a(j12, aVar);
        j$.time.temporal.a aVar2 = j$.time.temporal.a.NANO_OF_SECOND;
        int iA2 = aVar2.f40727b.a(j14, aVar2);
        if (this.f40616e == ResolverStyle.SMART && j11 == 24 && iA == 0 && j13 == 0 && iA2 == 0) {
            w(j$.time.j.f40699g, Period.a(0, 0, 1));
            return;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.HOUR_OF_DAY;
        int iA3 = aVar3.f40727b.a(j11, aVar3);
        j$.time.temporal.a aVar4 = j$.time.temporal.a.SECOND_OF_MINUTE;
        w(j$.time.j.S(iA3, iA, aVar4.f40727b.a(j13, aVar4), iA2), Period.f40507d);
    }

    public final void w(j$.time.j jVar, Period period) {
        j$.time.j jVar2 = this.f40618g;
        if (jVar2 != null) {
            if (!jVar2.equals(jVar)) {
                throw new DateTimeException("Conflict found: Fields resolved to different times: " + this.f40618g + " " + jVar);
            }
            Period period2 = this.f40619h;
            period2.getClass();
            Period period3 = Period.f40507d;
            if (period2 != period3 && period != period3 && !this.f40619h.equals(period)) {
                throw new DateTimeException("Conflict found: Fields resolved to different excess periods: " + this.f40619h + " " + period);
            }
            this.f40619h = period;
            return;
        }
        this.f40618g = jVar;
        this.f40619h = period;
    }

    public final void q(TemporalAccessor temporalAccessor) {
        Iterator it = ((HashMap) this.f40612a).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            j$.time.temporal.o oVar = (j$.time.temporal.o) entry.getKey();
            if (temporalAccessor.i(oVar)) {
                try {
                    long j11 = temporalAccessor.j(oVar);
                    long jLongValue = ((Long) entry.getValue()).longValue();
                    if (j11 != jLongValue) {
                        throw new DateTimeException("Conflict found: Field " + oVar + " " + j11 + " differs from " + oVar + " " + jLongValue + " derived from " + temporalAccessor);
                    }
                    it.remove();
                } catch (RuntimeException unused) {
                    continue;
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(this.f40612a);
        sb2.append(',');
        sb2.append(this.f40614c);
        if (this.f40613b != null) {
            sb2.append(',');
            sb2.append(this.f40613b);
        }
        if (this.f40617f != null || this.f40618g != null) {
            sb2.append(" resolved to ");
            ChronoLocalDate chronoLocalDate = this.f40617f;
            if (chronoLocalDate != null) {
                sb2.append(chronoLocalDate);
                if (this.f40618g != null) {
                    sb2.append('T');
                    sb2.append(this.f40618g);
                }
            } else {
                sb2.append(this.f40618g);
            }
        }
        return sb2.toString();
    }
}
