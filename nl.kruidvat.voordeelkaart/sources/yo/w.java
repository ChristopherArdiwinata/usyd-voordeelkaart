package yo;

import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: CollectorBase.java */
/* JADX INFO: loaded from: classes4.dex */
class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final r[] f91070b = new r[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final Annotation[] f91071c = new Annotation[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ro.b f91072a;

    protected w(ro.b bVar) {
        this.f91072a = bVar;
    }

    static r a() {
        return new r();
    }

    static r[] b(int i11) {
        if (i11 == 0) {
            return f91070b;
        }
        r[] rVarArr = new r[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            rVarArr[i12] = a();
        }
        return rVarArr;
    }

    protected static final boolean c(Annotation annotation) {
        return (annotation instanceof Target) || (annotation instanceof Retention);
    }

    protected final q d(q qVar, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            qVar = qVar.a(annotation);
            if (this.f91072a.s0(annotation)) {
                qVar = h(qVar, annotation);
            }
        }
        return qVar;
    }

    protected final q e(Annotation[] annotationArr) {
        q qVarE = q.e();
        for (Annotation annotation : annotationArr) {
            qVarE = qVarE.a(annotation);
            if (this.f91072a.s0(annotation)) {
                qVarE = h(qVarE, annotation);
            }
        }
        return qVarE;
    }

    protected final q f(q qVar, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            if (!qVar.f(annotation)) {
                qVar = qVar.a(annotation);
                if (this.f91072a.s0(annotation)) {
                    qVar = g(qVar, annotation);
                }
            }
        }
        return qVar;
    }

    protected final q g(q qVar, Annotation annotation) {
        for (Annotation annotation2 : ip.h.p(annotation.annotationType())) {
            if (!c(annotation2) && !qVar.f(annotation2)) {
                qVar = qVar.a(annotation2);
                if (this.f91072a.s0(annotation2)) {
                    qVar = h(qVar, annotation2);
                }
            }
        }
        return qVar;
    }

    protected final q h(q qVar, Annotation annotation) {
        for (Annotation annotation2 : ip.h.p(annotation.annotationType())) {
            if (!c(annotation2)) {
                if (!this.f91072a.s0(annotation2)) {
                    qVar = qVar.a(annotation2);
                } else if (!qVar.f(annotation2)) {
                    qVar = h(qVar.a(annotation2), annotation2);
                }
            }
        }
        return qVar;
    }
}
