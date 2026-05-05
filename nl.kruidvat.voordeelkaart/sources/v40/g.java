package v40;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import v40.h;

/* JADX INFO: compiled from: ReflectJavaAnnotation.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends u implements k50.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Annotation f80070a;

    public g(Annotation annotation) {
        kotlin.jvm.internal.s.i(annotation, "annotation");
        this.f80070a = annotation;
    }

    @Override // k50.a
    public boolean E() {
        return false;
    }

    public final Annotation O() {
        return this.f80070a;
    }

    @Override // k50.a
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public q u() {
        return new q(y30.a.b(y30.a.a(this.f80070a)));
    }

    @Override // k50.a
    public t50.b a() {
        return f.e(y30.a.b(y30.a.a(this.f80070a)));
    }

    @Override // k50.a
    public Collection<k50.b> c() throws IllegalAccessException, InvocationTargetException {
        Method[] declaredMethods = y30.a.b(y30.a.a(this.f80070a)).getDeclaredMethods();
        kotlin.jvm.internal.s.h(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            h.a aVar = h.f80075b;
            Object objInvoke = method.invoke(this.f80070a, null);
            kotlin.jvm.internal.s.h(objInvoke, "invoke(...)");
            arrayList.add(aVar.a(objInvoke, t50.f.i(method.getName())));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof g) && this.f80070a == ((g) obj).f80070a;
    }

    @Override // k50.a
    public boolean f() {
        return false;
    }

    public int hashCode() {
        return System.identityHashCode(this.f80070a);
    }

    public String toString() {
        return g.class.getName() + ": " + this.f80070a;
    }
}
