package to;

import j$.util.DesugarTimeZone;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Locale;
import java.util.TimeZone;
import ro.x;
import yo.a;
import yo.v;

/* JADX INFO: compiled from: BaseSettings.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final TimeZone f73971l = DesugarTimeZone.getTimeZone("UTC");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final hp.p f73972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final v f73973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ro.b f73974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final x f73975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final a.AbstractC1331a f73976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final bp.g<?> f73977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final bp.c f73978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final DateFormat f73979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final Locale f73980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final TimeZone f73981j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final com.fasterxml.jackson.core.a f73982k;

    public a(v vVar, ro.b bVar, x xVar, hp.p pVar, bp.g<?> gVar, DateFormat dateFormat, o oVar, Locale locale, TimeZone timeZone, com.fasterxml.jackson.core.a aVar, bp.c cVar, a.AbstractC1331a abstractC1331a) {
        this.f73973b = vVar;
        this.f73974c = bVar;
        this.f73975d = xVar;
        this.f73972a = pVar;
        this.f73977f = gVar;
        this.f73979h = dateFormat;
        this.f73980i = locale;
        this.f73981j = timeZone;
        this.f73982k = aVar;
        this.f73978g = cVar;
        this.f73976e = abstractC1331a;
    }

    public a.AbstractC1331a a() {
        return this.f73976e;
    }

    public ro.b b() {
        return this.f73974c;
    }

    public com.fasterxml.jackson.core.a c() {
        return this.f73982k;
    }

    public v d() {
        return this.f73973b;
    }

    public DateFormat e() {
        return this.f73979h;
    }

    public o f() {
        return null;
    }

    public Locale g() {
        return this.f73980i;
    }

    public bp.c h() {
        return this.f73978g;
    }

    public x i() {
        return this.f73975d;
    }

    public TimeZone j() {
        TimeZone timeZone = this.f73981j;
        return timeZone == null ? f73971l : timeZone;
    }

    public hp.p k() {
        return this.f73972a;
    }

    public bp.g<?> l() {
        return this.f73977f;
    }

    public a m(v vVar) {
        return this.f73973b == vVar ? this : new a(vVar, this.f73974c, this.f73975d, this.f73972a, this.f73977f, this.f73979h, null, this.f73980i, this.f73981j, this.f73982k, this.f73978g, this.f73976e);
    }
}
