package v40;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: ReflectJavaTypeParameter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 extends u implements j, k50.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TypeVariable<?> f80069a;

    public f0(TypeVariable<?> typeVariable) {
        kotlin.jvm.internal.s.i(typeVariable, "typeVariable");
        this.f80069a = typeVariable;
    }

    @Override // k50.d
    public boolean C() {
        return false;
    }

    @Override // k50.y
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public List<s> getUpperBounds() {
        Type[] bounds = this.f80069a.getBounds();
        kotlin.jvm.internal.s.h(bounds, "getBounds(...)");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new s(type));
        }
        s sVar = (s) kotlin.collections.u.V0(arrayList);
        return kotlin.jvm.internal.s.e(sVar != null ? sVar.O() : null, Object.class) ? kotlin.collections.u.n() : arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof f0) && kotlin.jvm.internal.s.e(this.f80069a, ((f0) obj).f80069a);
    }

    @Override // k50.d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // k50.t
    public t50.f getName() {
        t50.f fVarI = t50.f.i(this.f80069a.getName());
        kotlin.jvm.internal.s.h(fVarI, "identifier(...)");
        return fVarI;
    }

    public int hashCode() {
        return this.f80069a.hashCode();
    }

    @Override // k50.d
    public /* bridge */ /* synthetic */ k50.a k(t50.c cVar) {
        return k(cVar);
    }

    @Override // v40.j
    public AnnotatedElement s() {
        TypeVariable<?> typeVariable = this.f80069a;
        if (typeVariable instanceof AnnotatedElement) {
            return (AnnotatedElement) typeVariable;
        }
        return null;
    }

    public String toString() {
        return f0.class.getName() + ": " + this.f80069a;
    }

    @Override // v40.j, k50.d
    public List<g> getAnnotations() {
        Annotation[] declaredAnnotations;
        List<g> listB;
        AnnotatedElement annotatedElementS = s();
        return (annotatedElementS == null || (declaredAnnotations = annotatedElementS.getDeclaredAnnotations()) == null || (listB = k.b(declaredAnnotations)) == null) ? kotlin.collections.u.n() : listB;
    }

    @Override // v40.j, k50.d
    public g k(t50.c fqName) {
        Annotation[] declaredAnnotations;
        kotlin.jvm.internal.s.i(fqName, "fqName");
        AnnotatedElement annotatedElementS = s();
        if (annotatedElementS == null || (declaredAnnotations = annotatedElementS.getDeclaredAnnotations()) == null) {
            return null;
        }
        return k.a(declaredAnnotations, fqName);
    }
}
