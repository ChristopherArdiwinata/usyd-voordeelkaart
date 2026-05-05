package yo;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;
import yo.v;

/* JADX INFO: compiled from: AnnotatedClass.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends b implements j0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final a f90914o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ro.k f90915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Class<?> f90916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final hp.o f90917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final List<ro.k> f90918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.b f90919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final hp.p f90920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final v.a f90921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final Class<?> f90922h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final boolean f90923i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final ip.b f90924j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected a f90925k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected n f90926l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected List<i> f90927m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected transient Boolean f90928n;

    /* JADX INFO: compiled from: AnnotatedClass.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f90929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<f> f90930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<l> f90931c;

        public a(f fVar, List<f> list, List<l> list2) {
            this.f90929a = fVar;
            this.f90930b = list;
            this.f90931c = list2;
        }
    }

    static {
        List list = Collections.EMPTY_LIST;
        f90914o = new a(null, list, list);
    }

    d(ro.k kVar, Class<?> cls, List<ro.k> list, Class<?> cls2, ip.b bVar, hp.o oVar, ro.b bVar2, v.a aVar, hp.p pVar, boolean z11) {
        this.f90915a = kVar;
        this.f90916b = cls;
        this.f90918d = list;
        this.f90922h = cls2;
        this.f90924j = bVar;
        this.f90917c = oVar;
        this.f90919e = bVar2;
        this.f90921g = aVar;
        this.f90920f = pVar;
        this.f90923i = z11;
    }

    private final a i() {
        d dVar;
        a aVarP;
        a aVar = this.f90925k;
        if (aVar != null) {
            return aVar;
        }
        ro.k kVar = this.f90915a;
        if (kVar == null) {
            aVarP = f90914o;
            dVar = this;
        } else {
            dVar = this;
            aVarP = h.p(this.f90919e, this.f90920f, dVar, kVar, this.f90922h, this.f90923i);
        }
        dVar.f90925k = aVarP;
        return aVarP;
    }

    private final List<i> j() {
        d dVar;
        List<i> listM;
        List<i> list = this.f90927m;
        if (list != null) {
            return list;
        }
        ro.k kVar = this.f90915a;
        if (kVar == null) {
            listM = Collections.EMPTY_LIST;
            dVar = this;
        } else {
            dVar = this;
            listM = j.m(this.f90919e, dVar, this.f90921g, this.f90920f, kVar, this.f90923i);
        }
        dVar.f90927m = listM;
        return listM;
    }

    private final n k() {
        d dVar;
        n nVarM;
        n nVar = this.f90926l;
        if (nVar != null) {
            return nVar;
        }
        ro.k kVar = this.f90915a;
        if (kVar == null) {
            nVarM = new n();
            dVar = this;
        } else {
            dVar = this;
            nVarM = m.m(this.f90919e, dVar, this.f90921g, this.f90920f, kVar, this.f90918d, this.f90922h, this.f90923i);
        }
        dVar.f90926l = nVarM;
        return nVarM;
    }

    @Override // yo.j0
    public ro.k a(Type type) {
        return this.f90920f.N(type, this.f90917c);
    }

    @Override // yo.b
    public <A extends Annotation> A c(Class<A> cls) {
        return (A) this.f90924j.a(cls);
    }

    @Override // yo.b
    public String d() {
        return this.f90916b.getName();
    }

    @Override // yo.b
    public Class<?> e() {
        return this.f90916b;
    }

    @Override // yo.b
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return ip.h.H(obj, d.class) && ((d) obj).f90916b == this.f90916b;
    }

    @Override // yo.b
    public ro.k f() {
        return this.f90915a;
    }

    @Override // yo.b
    public boolean g(Class<?> cls) {
        return this.f90924j.b(cls);
    }

    @Override // yo.b
    public boolean h(Class<? extends Annotation>[] clsArr) {
        return this.f90924j.c(clsArr);
    }

    @Override // yo.b
    public int hashCode() {
        return this.f90916b.getName().hashCode();
    }

    public Iterable<i> l() {
        return j();
    }

    public l m(String str, Class<?>[] clsArr) {
        return k().a(str, clsArr);
    }

    public Class<?> n() {
        return this.f90916b;
    }

    public ip.b o() {
        return this.f90924j;
    }

    public List<f> p() {
        return i().f90930b;
    }

    public f q() {
        return i().f90929a;
    }

    public List<l> r() {
        return i().f90931c;
    }

    public boolean s() {
        return this.f90924j.size() > 0;
    }

    public boolean t() {
        Boolean boolValueOf = this.f90928n;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(ip.h.R(this.f90916b));
            this.f90928n = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    @Override // yo.b
    public String toString() {
        return "[AnnotedClass " + this.f90916b.getName() + "]";
    }

    public Iterable<l> u() {
        return k();
    }

    d(Class<?> cls) {
        this.f90915a = null;
        this.f90916b = cls;
        this.f90918d = Collections.EMPTY_LIST;
        this.f90922h = null;
        this.f90924j = q.d();
        this.f90917c = hp.o.i();
        this.f90919e = null;
        this.f90921g = null;
        this.f90920f = null;
        this.f90923i = false;
    }
}
