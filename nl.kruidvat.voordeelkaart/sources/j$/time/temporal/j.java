package j$.time.temporal;

import j$.time.DateTimeException;
import j$.time.format.ResolverStyle;
import j$.time.format.c0;
import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'JULIAN_DAY' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements o {
    public static final j JULIAN_DAY;
    public static final j MODIFIED_JULIAN_DAY;
    public static final j RATA_DIE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ j[] f40737d;
    private static final long serialVersionUID = -7501623920830201812L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient String f40738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient r f40739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient long f40740c;

    @Override // j$.time.temporal.o
    public final boolean isDateBased() {
        return true;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f40737d.clone();
    }

    static {
        ChronoUnit chronoUnit = ChronoUnit.DAYS;
        ChronoUnit chronoUnit2 = ChronoUnit.FOREVER;
        j jVar = new j("JULIAN_DAY", 0, "JulianDay", chronoUnit, chronoUnit2, 2440588L);
        JULIAN_DAY = jVar;
        j jVar2 = new j("MODIFIED_JULIAN_DAY", 1, "ModifiedJulianDay", chronoUnit, chronoUnit2, 40587L);
        MODIFIED_JULIAN_DAY = jVar2;
        j jVar3 = new j("RATA_DIE", 2, "RataDie", chronoUnit, chronoUnit2, 719163L);
        RATA_DIE = jVar3;
        f40737d = new j[]{jVar, jVar2, jVar3};
    }

    public j(String str, int i11, String str2, ChronoUnit chronoUnit, ChronoUnit chronoUnit2, long j11) {
        this.f40738a = str2;
        this.f40739b = r.f((-365243219162L) + j11, 365241780471L + j11);
        this.f40740c = j11;
    }

    @Override // j$.time.temporal.o
    public final r K() {
        return this.f40739b;
    }

    @Override // j$.time.temporal.o
    public final Temporal Z(Temporal temporal, long j11) {
        if (!this.f40739b.e(j11)) {
            throw new DateTimeException("Invalid value: " + this.f40738a + " " + j11);
        }
        return temporal.a(Math.subtractExact(j11, this.f40740c), a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.o
    public final r D(TemporalAccessor temporalAccessor) {
        if (temporalAccessor.i(a.EPOCH_DAY)) {
            return this.f40739b;
        }
        throw new DateTimeException("Unsupported field: " + this);
    }

    @Override // j$.time.temporal.o
    public final boolean y(TemporalAccessor temporalAccessor) {
        return temporalAccessor.i(a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.o
    public final long S(TemporalAccessor temporalAccessor) {
        return temporalAccessor.j(a.EPOCH_DAY) + this.f40740c;
    }

    @Override // j$.time.temporal.o
    public final TemporalAccessor I(Map map, c0 c0Var, ResolverStyle resolverStyle) {
        long jLongValue = ((Long) map.remove(this)).longValue();
        j$.time.chrono.j jVarS = j$.time.chrono.j.s(c0Var);
        ResolverStyle resolverStyle2 = ResolverStyle.LENIENT;
        long j11 = this.f40740c;
        if (resolverStyle == resolverStyle2) {
            return jVarS.q(Math.subtractExact(jLongValue, j11));
        }
        this.f40739b.b(jLongValue, this);
        return jVarS.q(jLongValue - j11);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f40738a;
    }
}
