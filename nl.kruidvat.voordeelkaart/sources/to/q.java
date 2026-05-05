package to;

import io.b0;
import io.k;
import io.r;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Locale;
import java.util.TimeZone;
import ro.x;
import to.q;
import yo.a;
import yo.d0;
import yo.l0;
import yo.v;

/* JADX INFO: compiled from: MapperConfig.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q<T extends q<T>> implements v.a, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final r.b f74032c = r.b.c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final k.d f74033d = k.d.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final long f74034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final a f74035b;

    protected q(a aVar, long j11) {
        this.f74035b = aVar;
        this.f74034a = j11;
    }

    public static <F extends Enum<F> & f> int c(Class<F> cls) {
        int iB = 0;
        for (Object obj : (Enum[]) cls.getEnumConstants()) {
            f fVar = (f) obj;
            if (fVar.a()) {
                iB |= fVar.b();
            }
        }
        return iB;
    }

    public final hp.p A() {
        return this.f74035b.k();
    }

    public ro.c B(Class<?> cls) {
        return C(e(cls));
    }

    public ro.c C(ro.k kVar) {
        return i().a(this, kVar, this);
    }

    public final boolean D() {
        return E(ro.q.USE_ANNOTATIONS);
    }

    public final boolean E(ro.q qVar) {
        return qVar.d(this.f74034a);
    }

    public abstract boolean F(k kVar);

    public final boolean G() {
        return E(ro.q.SORT_PROPERTIES_ALPHABETICALLY);
    }

    public bp.f H(yo.b bVar, Class<? extends bp.f> cls) {
        u();
        return (bp.f) ip.h.l(cls, b());
    }

    public bp.g<?> I(yo.b bVar, Class<? extends bp.g<?>> cls) {
        u();
        return (bp.g) ip.h.l(cls, b());
    }

    public final boolean b() {
        return E(ro.q.CAN_OVERRIDE_ACCESS_MODIFIERS);
    }

    public com.fasterxml.jackson.core.l d(String str) {
        return new ko.k(str);
    }

    public final ro.k e(Class<?> cls) {
        return A().I(cls);
    }

    public final a.AbstractC1331a f() {
        return this.f74035b.a();
    }

    public ro.b g() {
        return E(ro.q.USE_ANNOTATIONS) ? this.f74035b.b() : d0.f90932a;
    }

    public com.fasterxml.jackson.core.a h() {
        return this.f74035b.c();
    }

    public v i() {
        return this.f74035b.d();
    }

    public abstract g j(Class<?> cls);

    public final DateFormat k() {
        return this.f74035b.e();
    }

    public abstract r.b l(Class<?> cls, Class<?> cls2);

    public r.b m(Class<?> cls, Class<?> cls2, r.b bVar) {
        return r.b.j(bVar, j(cls).d(), j(cls2).e());
    }

    public abstract Boolean n();

    public abstract k.d o(Class<?> cls);

    public abstract r.b p(Class<?> cls);

    public r.b q(Class<?> cls, r.b bVar) {
        r.b bVarD = j(cls).d();
        return bVarD != null ? bVarD : bVar;
    }

    public abstract b0.a r();

    public final bp.g<?> s(ro.k kVar) {
        return this.f74035b.l();
    }

    public abstract l0<?> t(Class<?> cls, yo.d dVar);

    public final o u() {
        this.f74035b.f();
        return null;
    }

    public final Locale v() {
        return this.f74035b.g();
    }

    public bp.c x() {
        bp.c cVarH = this.f74035b.h();
        return (cVarH == cp.m.f21794a && E(ro.q.BLOCK_UNSAFE_POLYMORPHIC_BASE_TYPES)) ? new bp.a() : cVarH;
    }

    public final x y() {
        return this.f74035b.i();
    }

    public final TimeZone z() {
        return this.f74035b.j();
    }

    protected q(q<T> qVar, long j11) {
        this.f74035b = qVar.f74035b;
        this.f74034a = j11;
    }
}
