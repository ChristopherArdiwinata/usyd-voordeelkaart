package yo;

import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import yo.v;

/* JADX INFO: compiled from: AnnotatedClassResolver.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ip.b f90933i = q.d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Class<?> f90934j = Object.class;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Class<?> f90935k = Enum.class;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Class<?> f90936l = List.class;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Class<?> f90937m = Map.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final to.q<?> f90938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ro.b f90939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v.a f90940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final hp.o f90941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ro.k f90942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class<?> f90943f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class<?> f90944g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f90945h;

    e(to.q<?> qVar, ro.k kVar, v.a aVar) {
        this.f90938a = qVar;
        this.f90942e = kVar;
        Class<?> clsQ = kVar.q();
        this.f90943f = clsQ;
        this.f90940c = aVar;
        this.f90941d = kVar.j();
        ro.b bVarG = qVar.D() ? qVar.g() : null;
        this.f90939b = bVarG;
        this.f90944g = aVar != null ? aVar.a(clsQ) : null;
        this.f90945h = (bVarG == null || (ip.h.N(clsQ) && kVar.E())) ? false : true;
    }

    private q a(q qVar, Annotation[] annotationArr) {
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                if (!qVar.f(annotation)) {
                    qVar = qVar.a(annotation);
                    if (this.f90939b.s0(annotation)) {
                        qVar = c(qVar, annotation);
                    }
                }
            }
        }
        return qVar;
    }

    private q b(q qVar, Class<?> cls, Class<?> cls2) {
        if (cls2 != null) {
            qVar = a(qVar, ip.h.p(cls2));
            Iterator<Class<?>> it = ip.h.x(cls2, cls, false).iterator();
            while (it.hasNext()) {
                qVar = a(qVar, ip.h.p(it.next()));
            }
        }
        return qVar;
    }

    private q c(q qVar, Annotation annotation) {
        for (Annotation annotation2 : ip.h.p(annotation.annotationType())) {
            if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention) && !qVar.f(annotation2)) {
                qVar = qVar.a(annotation2);
                if (this.f90939b.s0(annotation2)) {
                    qVar = c(qVar, annotation2);
                }
            }
        }
        return qVar;
    }

    private static void d(ro.k kVar, List<ro.k> list, boolean z11) {
        Class<?> clsQ = kVar.q();
        if (z11) {
            if (f(list, clsQ)) {
                return;
            }
            list.add(kVar);
            if (clsQ == f90936l || clsQ == f90937m) {
                return;
            }
        }
        Iterator<ro.k> it = kVar.o().iterator();
        while (it.hasNext()) {
            d(it.next(), list, true);
        }
    }

    private static void e(ro.k kVar, List<ro.k> list, boolean z11) {
        Class<?> clsQ = kVar.q();
        if (clsQ == f90934j || clsQ == f90935k) {
            return;
        }
        if (z11) {
            if (f(list, clsQ)) {
                return;
            } else {
                list.add(kVar);
            }
        }
        Iterator<ro.k> it = kVar.o().iterator();
        while (it.hasNext()) {
            d(it.next(), list, true);
        }
        ro.k kVarS = kVar.s();
        if (kVarS != null) {
            e(kVarS, list, true);
        }
    }

    private static boolean f(List<ro.k> list, Class<?> cls) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (list.get(i11).q() == cls) {
                return true;
            }
        }
        return false;
    }

    static d g(to.q<?> qVar, Class<?> cls) {
        return new d(cls);
    }

    static d h(Class<?> cls) {
        return new d(cls);
    }

    public static d i(to.q<?> qVar, ro.k kVar, v.a aVar) {
        return (kVar.B() && o(qVar, kVar.q())) ? g(qVar, kVar.q()) : new e(qVar, kVar, aVar).k();
    }

    private ip.b j(List<ro.k> list) {
        if (this.f90939b == null) {
            return f90933i;
        }
        v.a aVar = this.f90940c;
        boolean z11 = aVar != null && (!(aVar instanceof i0) || ((i0) aVar).b());
        if (!z11 && !this.f90945h) {
            return f90933i;
        }
        q qVarE = q.e();
        Class<?> cls = this.f90944g;
        if (cls != null) {
            qVarE = b(qVarE, this.f90943f, cls);
        }
        if (this.f90945h) {
            qVarE = a(qVarE, ip.h.p(this.f90943f));
        }
        for (ro.k kVar : list) {
            if (z11) {
                Class<?> clsQ = kVar.q();
                qVarE = b(qVarE, clsQ, this.f90940c.a(clsQ));
            }
            if (this.f90945h) {
                qVarE = a(qVarE, ip.h.p(kVar.q()));
            }
        }
        if (z11) {
            qVarE = b(qVarE, Object.class, this.f90940c.a(Object.class));
        }
        return qVarE.c();
    }

    public static d m(to.q<?> qVar, Class<?> cls) {
        return n(qVar, cls, qVar);
    }

    public static d n(to.q<?> qVar, Class<?> cls, v.a aVar) {
        return (cls.isArray() && o(qVar, cls)) ? g(qVar, cls) : new e(qVar, cls, aVar).l();
    }

    private static boolean o(to.q<?> qVar, Class<?> cls) {
        return qVar == null || qVar.a(cls) == null;
    }

    d k() {
        ArrayList arrayList = new ArrayList(8);
        if (!this.f90942e.z(Object.class)) {
            if (this.f90942e.I()) {
                d(this.f90942e, arrayList, false);
            } else {
                e(this.f90942e, arrayList, false);
            }
        }
        return new d(this.f90942e, this.f90943f, arrayList, this.f90944g, j(arrayList), this.f90941d, this.f90939b, this.f90940c, this.f90938a.A(), this.f90945h);
    }

    d l() {
        List<ro.k> list = Collections.EMPTY_LIST;
        return new d(null, this.f90943f, list, this.f90944g, j(list), this.f90941d, this.f90939b, this.f90940c, this.f90938a.A(), this.f90945h);
    }

    e(to.q<?> qVar, Class<?> cls, v.a aVar) {
        this.f90938a = qVar;
        this.f90942e = null;
        this.f90943f = cls;
        this.f90940c = aVar;
        this.f90941d = hp.o.i();
        if (qVar == null) {
            this.f90939b = null;
            this.f90944g = null;
        } else {
            this.f90939b = qVar.D() ? qVar.g() : null;
            this.f90944g = aVar != null ? aVar.a(cls) : null;
        }
        this.f90945h = this.f90939b != null;
    }
}
