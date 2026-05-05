package j$.time.format;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class DateTimeFormatterBuilder {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j$.time.f f40595h = new j$.time.f(3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Map f40596i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DateTimeFormatterBuilder f40597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DateTimeFormatterBuilder f40598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f40599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f40600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f40601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public char f40602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f40603g;

    static {
        HashMap map = new HashMap();
        f40596i = map;
        map.put('G', j$.time.temporal.a.ERA);
        map.put('y', j$.time.temporal.a.YEAR_OF_ERA);
        map.put('u', j$.time.temporal.a.YEAR);
        j$.time.temporal.g gVar = j$.time.temporal.i.f40733a;
        map.put('Q', gVar);
        map.put('q', gVar);
        j$.time.temporal.a aVar = j$.time.temporal.a.MONTH_OF_YEAR;
        map.put('M', aVar);
        map.put('L', aVar);
        map.put('D', j$.time.temporal.a.DAY_OF_YEAR);
        map.put('d', j$.time.temporal.a.DAY_OF_MONTH);
        map.put('F', j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        j$.time.temporal.a aVar2 = j$.time.temporal.a.DAY_OF_WEEK;
        map.put('E', aVar2);
        map.put('c', aVar2);
        map.put('e', aVar2);
        map.put('a', j$.time.temporal.a.AMPM_OF_DAY);
        map.put('H', j$.time.temporal.a.HOUR_OF_DAY);
        map.put('k', j$.time.temporal.a.CLOCK_HOUR_OF_DAY);
        map.put('K', j$.time.temporal.a.HOUR_OF_AMPM);
        map.put('h', j$.time.temporal.a.CLOCK_HOUR_OF_AMPM);
        map.put('m', j$.time.temporal.a.MINUTE_OF_HOUR);
        map.put('s', j$.time.temporal.a.SECOND_OF_MINUTE);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.NANO_OF_SECOND;
        map.put('S', aVar3);
        map.put('A', j$.time.temporal.a.MILLI_OF_DAY);
        map.put('n', aVar3);
        map.put('N', j$.time.temporal.a.NANO_OF_DAY);
        map.put('g', j$.time.temporal.k.f40741a);
    }

    public DateTimeFormatterBuilder() {
        this.f40597a = this;
        this.f40599c = new ArrayList();
        this.f40603g = -1;
        this.f40598b = null;
        this.f40600d = false;
    }

    public DateTimeFormatterBuilder(DateTimeFormatterBuilder dateTimeFormatterBuilder) {
        this.f40597a = this;
        this.f40599c = new ArrayList();
        this.f40603g = -1;
        this.f40598b = dateTimeFormatterBuilder;
        this.f40600d = true;
    }

    public final void k(j$.time.temporal.o oVar) {
        j(new i(oVar, 1, 19, d0.NORMAL));
    }

    public final void l(j$.time.temporal.o oVar, int i11) {
        Objects.requireNonNull(oVar, "field");
        if (i11 < 1 || i11 > 19) {
            throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + i11);
        }
        j(new i(oVar, i11, i11, d0.NOT_NEGATIVE));
    }

    public final void m(j$.time.temporal.o oVar, int i11, int i12, d0 d0Var) {
        if (i11 == i12 && d0Var == d0.NOT_NEGATIVE) {
            l(oVar, i12);
            return;
        }
        Objects.requireNonNull(oVar, "field");
        Objects.requireNonNull(d0Var, "signStyle");
        if (i11 < 1 || i11 > 19) {
            throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + i11);
        }
        if (i12 < 1 || i12 > 19) {
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + i12);
        }
        if (i12 < i11) {
            throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i12 + " < " + i11);
        }
        j(new i(oVar, i11, i12, d0Var));
    }

    public final void j(i iVar) {
        i iVarD;
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f40597a;
        int i11 = dateTimeFormatterBuilder.f40603g;
        if (i11 < 0) {
            dateTimeFormatterBuilder.f40603g = c(iVar);
            return;
        }
        i iVar2 = (i) ((ArrayList) dateTimeFormatterBuilder.f40599c).get(i11);
        int i12 = iVar.f40637b;
        int i13 = iVar.f40638c;
        if (i12 == i13 && iVar.f40639d == d0.NOT_NEGATIVE) {
            iVarD = iVar2.e(i13);
            c(iVar.d());
            this.f40597a.f40603g = i11;
        } else {
            iVarD = iVar2.d();
            this.f40597a.f40603g = c(iVar);
        }
        ((ArrayList) this.f40597a.f40599c).set(i11, iVarD);
    }

    public final void b(j$.time.temporal.a aVar, int i11, int i12, boolean z11) {
        if (i11 == i12 && !z11) {
            j(new f(aVar, i11, i12, z11));
        } else {
            c(new f(aVar, i11, i12, z11));
        }
    }

    public final void i(j$.time.temporal.o oVar, e0 e0Var) {
        Objects.requireNonNull(e0Var, "textStyle");
        c(new q(oVar, e0Var, a0.f40608c));
    }

    public final void h(j$.time.temporal.a aVar, Map map) {
        Objects.requireNonNull(aVar, "field");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        e0 e0Var = e0.FULL;
        c(new q(aVar, e0Var, new a(new z(Collections.singletonMap(e0Var, linkedHashMap)))));
    }

    public final void g(String str, String str2) {
        c(new j(str, str2));
    }

    public final void f(e0 e0Var) {
        Objects.requireNonNull(e0Var, "style");
        if (e0Var != e0.FULL && e0Var != e0.SHORT) {
            throw new IllegalArgumentException("Style must be either full or short");
        }
        c(new h(e0Var, 0));
    }

    public final void d(char c11) {
        c(new c(c11));
    }

    public final void e(String str) {
        Objects.requireNonNull(str, "literal");
        if (str.isEmpty()) {
            return;
        }
        if (str.length() == 1) {
            c(new c(str.charAt(0)));
        } else {
            c(new h(str, 1));
        }
    }

    public final void a(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        d dVar = dateTimeFormatter.f40589a;
        if (dVar.f40621b) {
            dVar = new d(dVar.f40620a, false);
        }
        c(dVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b6 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0471 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public j$.time.format.DateTimeFormatterBuilder appendPattern(java.lang.String r21) {
        /*
            Method dump skipped, instruction units count: 1258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.DateTimeFormatterBuilder.appendPattern(java.lang.String):j$.time.format.DateTimeFormatterBuilder");
    }

    public final void o() {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f40597a;
        dateTimeFormatterBuilder.f40603g = -1;
        this.f40597a = new DateTimeFormatterBuilder(dateTimeFormatterBuilder);
    }

    public final void n() {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f40597a;
        if (dateTimeFormatterBuilder.f40598b == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        if (((ArrayList) dateTimeFormatterBuilder.f40599c).size() > 0) {
            DateTimeFormatterBuilder dateTimeFormatterBuilder2 = this.f40597a;
            d dVar = new d(dateTimeFormatterBuilder2.f40599c, dateTimeFormatterBuilder2.f40600d);
            this.f40597a = this.f40597a.f40598b;
            c(dVar);
            return;
        }
        this.f40597a = this.f40597a.f40598b;
    }

    public final int c(e eVar) {
        Objects.requireNonNull(eVar, "pp");
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f40597a;
        int i11 = dateTimeFormatterBuilder.f40601e;
        if (i11 > 0) {
            k kVar = new k(eVar, i11, dateTimeFormatterBuilder.f40602f);
            dateTimeFormatterBuilder.f40601e = 0;
            dateTimeFormatterBuilder.f40602f = (char) 0;
            eVar = kVar;
        }
        ((ArrayList) dateTimeFormatterBuilder.f40599c).add(eVar);
        this.f40597a.f40603g = -1;
        return ((ArrayList) r5.f40599c).size() - 1;
    }

    public DateTimeFormatter toFormatter() {
        return toFormatter(Locale.getDefault());
    }

    public DateTimeFormatter toFormatter(Locale locale) {
        return q(locale, ResolverStyle.SMART, null);
    }

    public final DateTimeFormatter p(ResolverStyle resolverStyle, j$.time.chrono.j jVar) {
        return q(Locale.getDefault(), resolverStyle, jVar);
    }

    public final DateTimeFormatter q(Locale locale, ResolverStyle resolverStyle, j$.time.chrono.j jVar) {
        Objects.requireNonNull(locale, "locale");
        while (this.f40597a.f40598b != null) {
            n();
        }
        return new DateTimeFormatter(new d(this.f40599c, false), locale, b0.f40610a, resolverStyle, jVar, null);
    }
}
