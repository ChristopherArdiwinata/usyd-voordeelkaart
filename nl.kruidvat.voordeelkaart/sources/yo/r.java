package yo;

import java.lang.annotation.Annotation;
import java.util.HashMap;

/* JADX INFO: compiled from: AnnotationMap.java */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements ip.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected HashMap<Class<?>, Annotation> f91051a;

    public r() {
    }

    public static r f(r rVar, r rVar2) {
        HashMap<Class<?>, Annotation> map;
        HashMap<Class<?>, Annotation> map2;
        if (rVar == null || (map = rVar.f91051a) == null || map.isEmpty()) {
            return rVar2;
        }
        if (rVar2 == null || (map2 = rVar2.f91051a) == null || map2.isEmpty()) {
            return rVar;
        }
        HashMap map3 = new HashMap();
        for (Annotation annotation : rVar2.f91051a.values()) {
            map3.put(annotation.annotationType(), annotation);
        }
        for (Annotation annotation2 : rVar.f91051a.values()) {
            map3.put(annotation2.annotationType(), annotation2);
        }
        return new r(map3);
    }

    public static r g(Class<?> cls, Annotation annotation) {
        HashMap map = new HashMap(4);
        map.put(cls, annotation);
        return new r(map);
    }

    @Override // ip.b
    public <A extends Annotation> A a(Class<A> cls) {
        HashMap<Class<?>, Annotation> map = this.f91051a;
        if (map == null) {
            return null;
        }
        return (A) map.get(cls);
    }

    @Override // ip.b
    public boolean b(Class<?> cls) {
        HashMap<Class<?>, Annotation> map = this.f91051a;
        if (map == null) {
            return false;
        }
        return map.containsKey(cls);
    }

    @Override // ip.b
    public boolean c(Class<? extends Annotation>[] clsArr) {
        if (this.f91051a != null) {
            for (Class<? extends Annotation> cls : clsArr) {
                if (this.f91051a.containsKey(cls)) {
                    return true;
                }
            }
        }
        return false;
    }

    protected final boolean d(Annotation annotation) {
        if (this.f91051a == null) {
            this.f91051a = new HashMap<>();
        }
        Annotation annotationPut = this.f91051a.put(annotation.annotationType(), annotation);
        return annotationPut == null || !annotationPut.equals(annotation);
    }

    public boolean e(Annotation annotation) {
        return d(annotation);
    }

    @Override // ip.b
    public int size() {
        HashMap<Class<?>, Annotation> map = this.f91051a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public String toString() {
        HashMap<Class<?>, Annotation> map = this.f91051a;
        return map == null ? "[null]" : map.toString();
    }

    r(HashMap<Class<?>, Annotation> map) {
        this.f91051a = map;
    }
}
