package v40;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: compiled from: ReflectJavaValueParameter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends u implements k50.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f80071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Annotation[] f80072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f80073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f80074d;

    public g0(e0 type, Annotation[] reflectAnnotations, String str, boolean z11) {
        kotlin.jvm.internal.s.i(type, "type");
        kotlin.jvm.internal.s.i(reflectAnnotations, "reflectAnnotations");
        this.f80071a = type;
        this.f80072b = reflectAnnotations;
        this.f80073c = str;
        this.f80074d = z11;
    }

    @Override // k50.d
    public boolean C() {
        return false;
    }

    @Override // k50.b0
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public e0 getType() {
        return this.f80071a;
    }

    @Override // k50.b0
    public boolean b() {
        return this.f80074d;
    }

    @Override // k50.b0
    public t50.f getName() {
        String str = this.f80073c;
        if (str != null) {
            return t50.f.h(str);
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(g0.class.getName());
        sb2.append(": ");
        sb2.append(b() ? "vararg " : "");
        sb2.append(getName());
        sb2.append(": ");
        sb2.append(getType());
        return sb2.toString();
    }

    @Override // k50.d
    public List<g> getAnnotations() {
        return k.b(this.f80072b);
    }

    @Override // k50.d
    public g k(t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        return k.a(this.f80072b, fqName);
    }
}
