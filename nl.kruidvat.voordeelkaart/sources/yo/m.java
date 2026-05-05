package yo;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import yo.j0;
import yo.v;

/* JADX INFO: compiled from: AnnotatedMethodCollector.java */
/* JADX INFO: loaded from: classes4.dex */
public class m extends w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v.a f91029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f91030e;

    /* JADX INFO: compiled from: AnnotatedMethodCollector.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public j0 f91031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Method f91032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public q f91033c;

        public a(j0 j0Var, Method method, q qVar) {
            this.f91031a = j0Var;
            this.f91032b = method;
            this.f91033c = qVar;
        }

        public l a() {
            Method method = this.f91032b;
            if (method == null) {
                return null;
            }
            return new l(this.f91031a, method, this.f91033c.b(), null);
        }
    }

    m(ro.b bVar, v.a aVar, boolean z11) {
        super(bVar);
        this.f91029d = bVar == null ? null : aVar;
        this.f91030e = z11;
    }

    private void i(j0 j0Var, Class<?> cls, Map<b0, a> map, Class<?> cls2) {
        if (cls2 != null) {
            j(j0Var, cls, map, cls2);
        }
        if (cls == null) {
            return;
        }
        for (Method method : ip.h.z(cls)) {
            if (k(method)) {
                b0 b0Var = new b0(method);
                a aVar = map.get(b0Var);
                if (aVar == null) {
                    map.put(b0Var, new a(j0Var, method, this.f91072a == null ? q.e() : e(method.getDeclaredAnnotations())));
                } else {
                    if (this.f91030e) {
                        aVar.f91033c = f(aVar.f91033c, method.getDeclaredAnnotations());
                    }
                    Method method2 = aVar.f91032b;
                    if (method2 == null) {
                        aVar.f91032b = method;
                    } else if (Modifier.isAbstract(method2.getModifiers()) && !Modifier.isAbstract(method.getModifiers())) {
                        aVar.f91032b = method;
                        aVar.f91031a = j0Var;
                    }
                }
            }
        }
    }

    private static boolean k(Method method) {
        return (Modifier.isStatic(method.getModifiers()) || method.isSynthetic() || method.isBridge() || g.a(method) > 2) ? false : true;
    }

    public static n m(ro.b bVar, j0 j0Var, v.a aVar, hp.p pVar, ro.k kVar, List<ro.k> list, Class<?> cls, boolean z11) {
        return new m(bVar, aVar, z11).l(pVar, j0Var, kVar, list, cls);
    }

    protected void j(j0 j0Var, Class<?> cls, Map<b0, a> map, Class<?> cls2) {
        if (this.f91072a == null) {
            return;
        }
        Iterator<Class<?>> it = ip.h.w(cls2, cls, true).iterator();
        while (it.hasNext()) {
            for (Method method : it.next().getDeclaredMethods()) {
                if (k(method)) {
                    b0 b0Var = new b0(method);
                    a aVar = map.get(b0Var);
                    Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                    if (aVar == null) {
                        map.put(b0Var, new a(j0Var, null, e(declaredAnnotations)));
                    } else {
                        aVar.f91033c = f(aVar.f91033c, declaredAnnotations);
                    }
                }
            }
        }
    }

    n l(hp.p pVar, j0 j0Var, ro.k kVar, List<ro.k> list, Class<?> cls) {
        Class<?> clsA;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        i(j0Var, kVar.q(), linkedHashMap, cls);
        Iterator<ro.k> it = list.iterator();
        while (true) {
            Class<?> clsA2 = null;
            if (!it.hasNext()) {
                break;
            }
            ro.k next = it.next();
            v.a aVar = this.f91029d;
            if (aVar != null) {
                clsA2 = aVar.a(next.q());
            }
            i(new j0.a(pVar, next.j()), next.q(), linkedHashMap, clsA2);
        }
        v.a aVar2 = this.f91029d;
        if (aVar2 != null && (clsA = aVar2.a(Object.class)) != null) {
            j(j0Var, kVar.q(), linkedHashMap, clsA);
            if (this.f91072a != null && !linkedHashMap.isEmpty()) {
                for (Map.Entry<b0, a> entry : linkedHashMap.entrySet()) {
                    b0 key = entry.getKey();
                    if ("hashCode".equals(key.b()) && key.a() == 0) {
                        try {
                            Method declaredMethod = Object.class.getDeclaredMethod(key.b(), null);
                            if (declaredMethod != null) {
                                a value = entry.getValue();
                                value.f91033c = f(value.f91033c, declaredMethod.getDeclaredAnnotations());
                                value.f91032b = declaredMethod;
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return new n();
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap.size());
        for (Map.Entry<b0, a> entry2 : linkedHashMap.entrySet()) {
            l lVarA = entry2.getValue().a();
            if (lVarA != null) {
                linkedHashMap2.put(entry2.getKey(), lVarA);
            }
        }
        return new n(linkedHashMap2);
    }
}
