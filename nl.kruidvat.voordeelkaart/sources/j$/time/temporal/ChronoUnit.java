package j$.time.temporal;

import j$.time.Duration;

/* JADX INFO: loaded from: classes2.dex */
public enum ChronoUnit implements TemporalUnit {
    NANOS("Nanos"),
    MICROS("Micros"),
    MILLIS("Millis"),
    SECONDS("Seconds"),
    MINUTES("Minutes"),
    HOURS("Hours"),
    HALF_DAYS("HalfDays"),
    DAYS("Days"),
    WEEKS("Weeks"),
    MONTHS("Months"),
    YEARS("Years"),
    DECADES("Decades"),
    CENTURIES("Centuries"),
    MILLENNIA("Millennia"),
    ERAS("Eras"),
    FOREVER("Forever");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40724a;

    static {
        Duration.I(1L);
        Duration.I(1000L);
        Duration.I(1000000L);
        Duration.D(1L, 0);
        Duration.D(60L, 0);
        Duration.D(3600L, 0);
        Duration.D(43200L, 0);
        Duration.D(86400L, 0);
        Duration.D(604800L, 0);
        Duration.D(2629746L, 0);
        Duration.D(31556952L, 0);
        Duration.D(315569520L, 0);
        Duration.D(3155695200L, 0);
        Duration.D(31556952000L, 0);
        Duration.D(31556952000000000L, 0);
        Duration.D(Math.addExact(Long.MAX_VALUE, Math.floorDiv(999999999L, 1000000000L)), (int) Math.floorMod(999999999L, 1000000000L));
    }

    ChronoUnit(String str) {
        this.f40724a = str;
    }

    @Override // j$.time.temporal.TemporalUnit
    public final Temporal y(Temporal temporal, long j11) {
        return temporal.b(j11, this);
    }

    @Override // j$.time.temporal.TemporalUnit
    public long between(Temporal temporal, Temporal temporal2) {
        return temporal.until(temporal2, this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f40724a;
    }
}
