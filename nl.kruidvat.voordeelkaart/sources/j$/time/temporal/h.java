package j$.time.temporal;

import j$.time.Duration;

/* JADX INFO: loaded from: classes2.dex */
public enum h implements TemporalUnit {
    WEEK_BASED_YEARS("WeekBasedYears"),
    QUARTER_YEARS("QuarterYears");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40732a;

    static {
        Duration.D(31556952L, 0);
        Duration.D(7889238L, 0);
    }

    h(String str) {
        this.f40732a = str;
    }

    @Override // j$.time.temporal.TemporalUnit
    public final Temporal y(Temporal temporal, long j11) {
        int i11 = b.f40728a[ordinal()];
        if (i11 == 1) {
            return temporal.a(Math.addExact(temporal.h(r0), j11), i.f40735c);
        }
        if (i11 == 2) {
            return temporal.b(j11 / 4, ChronoUnit.YEARS).b((j11 % 4) * 3, ChronoUnit.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // j$.time.temporal.TemporalUnit
    public final long between(Temporal temporal, Temporal temporal2) {
        if (temporal.getClass() != temporal2.getClass()) {
            return temporal.until(temporal2, this);
        }
        int i11 = b.f40728a[ordinal()];
        if (i11 == 1) {
            g gVar = i.f40735c;
            return Math.subtractExact(temporal2.j(gVar), temporal.j(gVar));
        }
        if (i11 == 2) {
            return temporal.until(temporal2, ChronoUnit.MONTHS) / 3;
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f40732a;
    }
}
