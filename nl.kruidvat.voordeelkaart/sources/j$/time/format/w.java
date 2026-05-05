package j$.time.format;

import j$.time.ZoneId;
import j$.time.chrono.ChronoLocalDate;
import j$.time.temporal.TemporalAccessor;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements TemporalAccessor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChronoLocalDate f40683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TemporalAccessor f40684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j$.time.chrono.j f40685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ZoneId f40686d;

    public w(ChronoLocalDate chronoLocalDate, TemporalAccessor temporalAccessor, j$.time.chrono.j jVar, ZoneId zoneId) {
        this.f40683a = chronoLocalDate;
        this.f40684b = temporalAccessor;
        this.f40685c = jVar;
        this.f40686d = zoneId;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.o oVar) {
        ChronoLocalDate chronoLocalDate = this.f40683a;
        if (chronoLocalDate != null && oVar.isDateBased()) {
            return chronoLocalDate.i(oVar);
        }
        return this.f40684b.i(oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r l(j$.time.temporal.o oVar) {
        ChronoLocalDate chronoLocalDate = this.f40683a;
        if (chronoLocalDate != null && oVar.isDateBased()) {
            return chronoLocalDate.l(oVar);
        }
        return this.f40684b.l(oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        ChronoLocalDate chronoLocalDate = this.f40683a;
        if (chronoLocalDate != null && oVar.isDateBased()) {
            return chronoLocalDate.j(oVar);
        }
        return this.f40684b.j(oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object e(j$.time.f fVar) {
        if (fVar == j$.time.temporal.p.f40745b) {
            return this.f40685c;
        }
        if (fVar == j$.time.temporal.p.f40744a) {
            return this.f40686d;
        }
        if (fVar == j$.time.temporal.p.f40746c) {
            return this.f40684b.e(fVar);
        }
        return fVar.l(this);
    }

    public final String toString() {
        String str;
        String str2 = "";
        j$.time.chrono.j jVar = this.f40685c;
        if (jVar != null) {
            str = " with chronology " + jVar;
        } else {
            str = "";
        }
        ZoneId zoneId = this.f40686d;
        if (zoneId != null) {
            str2 = " with zone " + zoneId;
        }
        return this.f40684b + str + str2;
    }
}
