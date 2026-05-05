package e50;

import d50.j0;
import java.util.Map;
import kotlin.collections.r0;
import kotlin.jvm.internal.s;
import l30.z;
import m40.p;
import t50.b;

/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f24955a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t50.f f24956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t50.f f24957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final t50.f f24958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<t50.c, t50.c> f24959e;

    static {
        t50.f fVarI = t50.f.i("message");
        s.h(fVarI, "identifier(...)");
        f24956b = fVarI;
        t50.f fVarI2 = t50.f.i("allowedTargets");
        s.h(fVarI2, "identifier(...)");
        f24957c = fVarI2;
        t50.f fVarI3 = t50.f.i("value");
        s.h(fVarI3, "identifier(...)");
        f24958d = fVarI3;
        f24959e = r0.l(z.a(p.a.H, j0.f23133d), z.a(p.a.L, j0.f23135f), z.a(p.a.P, j0.f23138i));
    }

    private d() {
    }

    public static /* synthetic */ q40.c f(d dVar, k50.a aVar, g50.k kVar, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return dVar.e(aVar, kVar, z11);
    }

    public final q40.c a(t50.c kotlinName, k50.d annotationOwner, g50.k c11) {
        k50.a aVarK;
        s.i(kotlinName, "kotlinName");
        s.i(annotationOwner, "annotationOwner");
        s.i(c11, "c");
        if (s.e(kotlinName, p.a.f49307y)) {
            t50.c DEPRECATED_ANNOTATION = j0.f23137h;
            s.h(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            k50.a aVarK2 = annotationOwner.k(DEPRECATED_ANNOTATION);
            if (aVarK2 != null || annotationOwner.C()) {
                return new h(aVarK2, c11);
            }
        }
        t50.c cVar = f24959e.get(kotlinName);
        if (cVar == null || (aVarK = annotationOwner.k(cVar)) == null) {
            return null;
        }
        return f(f24955a, aVarK, c11, false, 4, null);
    }

    public final t50.f b() {
        return f24956b;
    }

    public final t50.f c() {
        return f24958d;
    }

    public final t50.f d() {
        return f24957c;
    }

    public final q40.c e(k50.a annotation, g50.k c11, boolean z11) {
        s.i(annotation, "annotation");
        s.i(c11, "c");
        t50.b bVarA = annotation.a();
        b.a aVar = t50.b.f71088d;
        t50.c TARGET_ANNOTATION = j0.f23133d;
        s.h(TARGET_ANNOTATION, "TARGET_ANNOTATION");
        if (s.e(bVarA, aVar.c(TARGET_ANNOTATION))) {
            return new n(annotation, c11);
        }
        t50.c RETENTION_ANNOTATION = j0.f23135f;
        s.h(RETENTION_ANNOTATION, "RETENTION_ANNOTATION");
        if (s.e(bVarA, aVar.c(RETENTION_ANNOTATION))) {
            return new l(annotation, c11);
        }
        t50.c DOCUMENTED_ANNOTATION = j0.f23138i;
        s.h(DOCUMENTED_ANNOTATION, "DOCUMENTED_ANNOTATION");
        if (s.e(bVarA, aVar.c(DOCUMENTED_ANNOTATION))) {
            return new c(c11, annotation, p.a.P);
        }
        t50.c DEPRECATED_ANNOTATION = j0.f23137h;
        s.h(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
        if (s.e(bVarA, aVar.c(DEPRECATED_ANNOTATION))) {
            return null;
        }
        return new h50.j(c11, annotation, z11);
    }
}
