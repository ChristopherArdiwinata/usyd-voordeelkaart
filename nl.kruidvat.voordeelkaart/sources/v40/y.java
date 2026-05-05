package v40;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p40.v1;
import p40.w1;

/* JADX INFO: compiled from: ReflectJavaMember.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class y extends u implements j, a0, k50.q {
    @Override // k50.d
    public boolean C() {
        return false;
    }

    @Override // k50.q
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public q N() {
        Class<?> declaringClass = P().getDeclaringClass();
        kotlin.jvm.internal.s.h(declaringClass, "getDeclaringClass(...)");
        return new q(declaringClass);
    }

    public abstract Member P();

    protected final List<k50.b0> Q(Type[] parameterTypes, Annotation[][] parameterAnnotations, boolean z11) throws IllegalAccessException, InvocationTargetException {
        String str;
        kotlin.jvm.internal.s.i(parameterTypes, "parameterTypes");
        kotlin.jvm.internal.s.i(parameterAnnotations, "parameterAnnotations");
        ArrayList arrayList = new ArrayList(parameterTypes.length);
        List<String> listB = c.f80054a.b(P());
        int size = listB != null ? listB.size() - parameterTypes.length : 0;
        int length = parameterTypes.length;
        int i11 = 0;
        while (i11 < length) {
            e0 e0VarA = e0.f80064a.a(parameterTypes[i11]);
            if (listB != null) {
                str = (String) kotlin.collections.u.v0(listB, i11 + size);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i11 + '+' + size + " (name=" + getName() + " type=" + e0VarA + ") in " + this).toString());
                }
            } else {
                str = null;
            }
            arrayList.add(new g0(e0VarA, parameterAnnotations[i11], str, z11 && i11 == kotlin.collections.n.r0(parameterTypes)));
            i11++;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof y) && kotlin.jvm.internal.s.e(P(), ((y) obj).P());
    }

    @Override // k50.s
    public boolean g() {
        return Modifier.isStatic(getModifiers());
    }

    @Override // k50.d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // v40.a0
    public int getModifiers() {
        return P().getModifiers();
    }

    @Override // k50.t
    public t50.f getName() {
        t50.f fVarI;
        String name = P().getName();
        return (name == null || (fVarI = t50.f.i(name)) == null) ? t50.h.f71110b : fVarI;
    }

    @Override // k50.s
    public w1 getVisibility() {
        int modifiers = getModifiers();
        return Modifier.isPublic(modifiers) ? v1.h.f60967c : Modifier.isPrivate(modifiers) ? v1.e.f60964c : Modifier.isProtected(modifiers) ? Modifier.isStatic(modifiers) ? t40.c.f71036c : t40.b.f71035c : t40.a.f71034c;
    }

    public int hashCode() {
        return P().hashCode();
    }

    @Override // k50.s
    public boolean isAbstract() {
        return Modifier.isAbstract(getModifiers());
    }

    @Override // k50.s
    public boolean isFinal() {
        return Modifier.isFinal(getModifiers());
    }

    @Override // k50.d
    public /* bridge */ /* synthetic */ k50.a k(t50.c cVar) {
        return k(cVar);
    }

    @Override // v40.j
    public AnnotatedElement s() {
        Member memberP = P();
        kotlin.jvm.internal.s.g(memberP, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        return (AnnotatedElement) memberP;
    }

    public String toString() {
        return getClass().getName() + ": " + P();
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
