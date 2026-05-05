package j$.time.format;

import j$.time.DateTimeException;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class DateTimeFormatter {
    public static final DateTimeFormatter ISO_DATE;
    public static final DateTimeFormatter ISO_DATE_TIME;
    public static final DateTimeFormatter ISO_LOCAL_DATE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DateTimeFormatter f40587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final DateTimeFormatter f40588h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f40589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Locale f40590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f40591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ResolverStyle f40592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j$.time.chrono.j f40593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ZoneId f40594f;

    public static DateTimeFormatter ofPattern(String str, Locale locale) {
        return new DateTimeFormatterBuilder().appendPattern(str).toFormatter(locale);
    }

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        d0 d0Var = d0.EXCEEDS_PAD;
        dateTimeFormatterBuilder.m(aVar, 4, 10, d0Var);
        dateTimeFormatterBuilder.d('-');
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        dateTimeFormatterBuilder.l(aVar2, 2);
        dateTimeFormatterBuilder.d('-');
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        dateTimeFormatterBuilder.l(aVar3, 2);
        ResolverStyle resolverStyle = ResolverStyle.STRICT;
        j$.time.chrono.q qVar = j$.time.chrono.q.f40565c;
        DateTimeFormatter dateTimeFormatterP = dateTimeFormatterBuilder.p(resolverStyle, qVar);
        ISO_LOCAL_DATE = dateTimeFormatterP;
        DateTimeFormatterBuilder dateTimeFormatterBuilder2 = new DateTimeFormatterBuilder();
        p pVar = p.INSENSITIVE;
        dateTimeFormatterBuilder2.c(pVar);
        dateTimeFormatterBuilder2.a(dateTimeFormatterP);
        j jVar = j.f40642e;
        dateTimeFormatterBuilder2.c(jVar);
        dateTimeFormatterBuilder2.p(resolverStyle, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder3 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder3.c(pVar);
        dateTimeFormatterBuilder3.a(dateTimeFormatterP);
        dateTimeFormatterBuilder3.o();
        dateTimeFormatterBuilder3.c(jVar);
        ISO_DATE = dateTimeFormatterBuilder3.p(resolverStyle, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder4 = new DateTimeFormatterBuilder();
        j$.time.temporal.a aVar4 = j$.time.temporal.a.HOUR_OF_DAY;
        dateTimeFormatterBuilder4.l(aVar4, 2);
        dateTimeFormatterBuilder4.d(':');
        j$.time.temporal.a aVar5 = j$.time.temporal.a.MINUTE_OF_HOUR;
        dateTimeFormatterBuilder4.l(aVar5, 2);
        dateTimeFormatterBuilder4.o();
        dateTimeFormatterBuilder4.d(':');
        j$.time.temporal.a aVar6 = j$.time.temporal.a.SECOND_OF_MINUTE;
        dateTimeFormatterBuilder4.l(aVar6, 2);
        dateTimeFormatterBuilder4.o();
        dateTimeFormatterBuilder4.b(j$.time.temporal.a.NANO_OF_SECOND, 0, 9, true);
        DateTimeFormatter dateTimeFormatterP2 = dateTimeFormatterBuilder4.p(resolverStyle, null);
        DateTimeFormatterBuilder dateTimeFormatterBuilder5 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder5.c(pVar);
        dateTimeFormatterBuilder5.a(dateTimeFormatterP2);
        dateTimeFormatterBuilder5.c(jVar);
        dateTimeFormatterBuilder5.p(resolverStyle, null);
        DateTimeFormatterBuilder dateTimeFormatterBuilder6 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder6.c(pVar);
        dateTimeFormatterBuilder6.a(dateTimeFormatterP2);
        dateTimeFormatterBuilder6.o();
        dateTimeFormatterBuilder6.c(jVar);
        dateTimeFormatterBuilder6.p(resolverStyle, null);
        DateTimeFormatterBuilder dateTimeFormatterBuilder7 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder7.c(pVar);
        dateTimeFormatterBuilder7.a(dateTimeFormatterP);
        dateTimeFormatterBuilder7.d('T');
        dateTimeFormatterBuilder7.a(dateTimeFormatterP2);
        DateTimeFormatter dateTimeFormatterP3 = dateTimeFormatterBuilder7.p(resolverStyle, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder8 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder8.c(pVar);
        dateTimeFormatterBuilder8.a(dateTimeFormatterP3);
        p pVar2 = p.LENIENT;
        dateTimeFormatterBuilder8.c(pVar2);
        dateTimeFormatterBuilder8.c(jVar);
        p pVar3 = p.STRICT;
        dateTimeFormatterBuilder8.c(pVar3);
        DateTimeFormatter dateTimeFormatterP4 = dateTimeFormatterBuilder8.p(resolverStyle, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder9 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder9.a(dateTimeFormatterP4);
        dateTimeFormatterBuilder9.o();
        dateTimeFormatterBuilder9.d('[');
        p pVar4 = p.SENSITIVE;
        dateTimeFormatterBuilder9.c(pVar4);
        j$.time.f fVar = DateTimeFormatterBuilder.f40595h;
        dateTimeFormatterBuilder9.c(new s(fVar, "ZoneRegionId()"));
        dateTimeFormatterBuilder9.d(']');
        f40587g = dateTimeFormatterBuilder9.p(resolverStyle, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder10 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder10.a(dateTimeFormatterP3);
        dateTimeFormatterBuilder10.o();
        dateTimeFormatterBuilder10.c(jVar);
        dateTimeFormatterBuilder10.o();
        dateTimeFormatterBuilder10.d('[');
        dateTimeFormatterBuilder10.c(pVar4);
        dateTimeFormatterBuilder10.c(new s(fVar, "ZoneRegionId()"));
        dateTimeFormatterBuilder10.d(']');
        ISO_DATE_TIME = dateTimeFormatterBuilder10.p(resolverStyle, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder11 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder11.c(pVar);
        dateTimeFormatterBuilder11.m(aVar, 4, 10, d0Var);
        dateTimeFormatterBuilder11.d('-');
        dateTimeFormatterBuilder11.l(j$.time.temporal.a.DAY_OF_YEAR, 3);
        dateTimeFormatterBuilder11.o();
        dateTimeFormatterBuilder11.c(jVar);
        dateTimeFormatterBuilder11.p(resolverStyle, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder12 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder12.c(pVar);
        dateTimeFormatterBuilder12.m(j$.time.temporal.i.f40735c, 4, 10, d0Var);
        dateTimeFormatterBuilder12.e("-W");
        dateTimeFormatterBuilder12.l(j$.time.temporal.i.f40734b, 2);
        dateTimeFormatterBuilder12.d('-');
        j$.time.temporal.a aVar7 = j$.time.temporal.a.DAY_OF_WEEK;
        dateTimeFormatterBuilder12.l(aVar7, 1);
        dateTimeFormatterBuilder12.o();
        dateTimeFormatterBuilder12.c(jVar);
        dateTimeFormatterBuilder12.p(resolverStyle, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder13 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder13.c(pVar);
        dateTimeFormatterBuilder13.c(new g());
        f40588h = dateTimeFormatterBuilder13.p(resolverStyle, null);
        DateTimeFormatterBuilder dateTimeFormatterBuilder14 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder14.c(pVar);
        dateTimeFormatterBuilder14.l(aVar, 4);
        dateTimeFormatterBuilder14.l(aVar2, 2);
        dateTimeFormatterBuilder14.l(aVar3, 2);
        dateTimeFormatterBuilder14.o();
        dateTimeFormatterBuilder14.c(pVar2);
        dateTimeFormatterBuilder14.g("+HHMMss", "Z");
        dateTimeFormatterBuilder14.c(pVar3);
        dateTimeFormatterBuilder14.p(resolverStyle, qVar);
        HashMap map = new HashMap();
        map.put(1L, "Mon");
        map.put(2L, "Tue");
        map.put(3L, "Wed");
        map.put(4L, "Thu");
        map.put(5L, "Fri");
        map.put(6L, "Sat");
        map.put(7L, "Sun");
        HashMap map2 = new HashMap();
        map2.put(1L, "Jan");
        map2.put(2L, "Feb");
        map2.put(3L, "Mar");
        map2.put(4L, "Apr");
        map2.put(5L, "May");
        map2.put(6L, "Jun");
        map2.put(7L, "Jul");
        map2.put(8L, "Aug");
        map2.put(9L, "Sep");
        map2.put(10L, "Oct");
        map2.put(11L, "Nov");
        map2.put(12L, "Dec");
        DateTimeFormatterBuilder dateTimeFormatterBuilder15 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder15.c(pVar);
        dateTimeFormatterBuilder15.c(pVar2);
        dateTimeFormatterBuilder15.o();
        dateTimeFormatterBuilder15.h(aVar7, map);
        dateTimeFormatterBuilder15.e(", ");
        dateTimeFormatterBuilder15.n();
        dateTimeFormatterBuilder15.m(aVar3, 1, 2, d0.NOT_NEGATIVE);
        dateTimeFormatterBuilder15.d(' ');
        dateTimeFormatterBuilder15.h(aVar2, map2);
        dateTimeFormatterBuilder15.d(' ');
        dateTimeFormatterBuilder15.l(aVar, 4);
        dateTimeFormatterBuilder15.d(' ');
        dateTimeFormatterBuilder15.l(aVar4, 2);
        dateTimeFormatterBuilder15.d(':');
        dateTimeFormatterBuilder15.l(aVar5, 2);
        dateTimeFormatterBuilder15.o();
        dateTimeFormatterBuilder15.d(':');
        dateTimeFormatterBuilder15.l(aVar6, 2);
        dateTimeFormatterBuilder15.n();
        dateTimeFormatterBuilder15.d(' ');
        dateTimeFormatterBuilder15.g("+HHMM", "GMT");
        dateTimeFormatterBuilder15.p(ResolverStyle.SMART, qVar);
    }

    public DateTimeFormatter(d dVar, Locale locale, b0 b0Var, ResolverStyle resolverStyle, j$.time.chrono.j jVar, ZoneId zoneId) {
        Objects.requireNonNull(dVar, "printerParser");
        this.f40589a = dVar;
        Objects.requireNonNull(locale, "locale");
        this.f40590b = locale;
        Objects.requireNonNull(b0Var, "decimalStyle");
        this.f40591c = b0Var;
        Objects.requireNonNull(resolverStyle, "resolverStyle");
        this.f40592d = resolverStyle;
        this.f40593e = jVar;
        this.f40594f = zoneId;
    }

    public DateTimeFormatter withZone(ZoneId zoneId) {
        if (Objects.equals(this.f40594f, zoneId)) {
            return this;
        }
        return new DateTimeFormatter(this.f40589a, this.f40590b, this.f40591c, this.f40592d, this.f40593e, zoneId);
    }

    public DateTimeFormatter withResolverStyle(ResolverStyle resolverStyle) {
        Objects.requireNonNull(resolverStyle, "resolverStyle");
        if (Objects.equals(this.f40592d, resolverStyle)) {
            return this;
        }
        return new DateTimeFormatter(this.f40589a, this.f40590b, this.f40591c, resolverStyle, this.f40593e, this.f40594f);
    }

    public String format(TemporalAccessor temporalAccessor) {
        StringBuilder sb2 = new StringBuilder(32);
        d dVar = this.f40589a;
        Objects.requireNonNull(temporalAccessor, "temporal");
        try {
            dVar.y(new x(temporalAccessor, this), sb2);
            return sb2.toString();
        } catch (IOException e11) {
            throw new DateTimeException(e11.getMessage(), e11);
        }
    }

    public TemporalAccessor parse(CharSequence charSequence) {
        Objects.requireNonNull(charSequence, "text");
        try {
            return c(charSequence);
        } catch (v e11) {
            throw e11;
        } catch (RuntimeException e12) {
            throw a(charSequence, e12);
        }
    }

    public final Object b(CharSequence charSequence, j$.time.f fVar) {
        Objects.requireNonNull(charSequence, "text");
        try {
            return c(charSequence).e(fVar);
        } catch (v e11) {
            throw e11;
        } catch (RuntimeException e12) {
            throw a(charSequence, e12);
        }
    }

    public static v a(CharSequence charSequence, RuntimeException runtimeException) {
        String string;
        if (charSequence.length() > 64) {
            string = charSequence.subSequence(0, 64).toString() + "...";
        } else {
            string = charSequence.toString();
        }
        v vVar = new v("Text '" + string + "' could not be parsed: " + runtimeException.getMessage(), runtimeException);
        charSequence.toString();
        return vVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0270  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final j$.time.format.c0 c(java.lang.CharSequence r27) {
        /*
            Method dump skipped, instruction units count: 1103
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.DateTimeFormatter.c(java.lang.CharSequence):j$.time.format.c0");
    }

    public final String toString() {
        String string = this.f40589a.toString();
        return string.startsWith("[") ? string : string.substring(1, string.length() - 1);
    }
}
