package q40;

import java.util.Map;
import k60.t0;
import p40.g1;
import q40.c;

/* JADX INFO: compiled from: AnnotationDescriptorImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t0 f62437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<t50.f, y50.g<?>> f62438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g1 f62439c;

    public d(t0 t0Var, Map<t50.f, y50.g<?>> map, g1 g1Var) {
        if (t0Var == null) {
            b(0);
        }
        if (map == null) {
            b(1);
        }
        if (g1Var == null) {
            b(2);
        }
        this.f62437a = t0Var;
        this.f62438b = map;
        this.f62439c = g1Var;
    }

    private static /* synthetic */ void b(int i11) {
        String str = (i11 == 3 || i11 == 4 || i11 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 3 || i11 == 4 || i11 == 5) ? 2 : 3];
        if (i11 == 1) {
            objArr[0] = "valueArguments";
        } else if (i11 == 2) {
            objArr[0] = "source";
        } else if (i11 == 3 || i11 == 4 || i11 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i11 == 3) {
            objArr[1] = "getType";
        } else if (i11 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i11 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i11 != 3 && i11 != 4 && i11 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 3 && i11 != 4 && i11 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // q40.c
    public Map<t50.f, y50.g<?>> a() {
        Map<t50.f, y50.g<?>> map = this.f62438b;
        if (map == null) {
            b(4);
        }
        return map;
    }

    @Override // q40.c
    public t50.c e() {
        return c.a.a(this);
    }

    @Override // q40.c
    public g1 g() {
        g1 g1Var = this.f62439c;
        if (g1Var == null) {
            b(5);
        }
        return g1Var;
    }

    @Override // q40.c
    public t0 getType() {
        t0 t0Var = this.f62437a;
        if (t0Var == null) {
            b(3);
        }
        return t0Var;
    }

    public String toString() {
        return v50.n.f80199h.N(this, null);
    }
}
