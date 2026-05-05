package u40;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.collections.n;
import kotlin.jvm.internal.s;
import m40.p;
import m50.x;

/* JADX INFO: compiled from: ReflectKotlinClass.kt */
/* JADX INFO: loaded from: classes5.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f75085a = new c();

    private c() {
    }

    private final y50.f a(Class<?> cls) {
        int i11 = 0;
        while (cls.isArray()) {
            i11++;
            cls = cls.getComponentType();
            s.h(cls, "getComponentType(...)");
        }
        if (cls.isPrimitive()) {
            if (s.e(cls, Void.TYPE)) {
                return new y50.f(t50.b.f71088d.c(p.a.f49269f.m()), i11);
            }
            m40.m mVarI = b60.e.b(cls.getName()).i();
            s.h(mVarI, "getPrimitiveType(...)");
            return i11 > 0 ? new y50.f(t50.b.f71088d.c(mVarI.h()), i11 - 1) : new y50.f(t50.b.f71088d.c(mVarI.j()), i11);
        }
        t50.b bVarE = v40.f.e(cls);
        t50.b bVarM = o40.c.f56150a.m(bVarE.a());
        if (bVarM != null) {
            bVarE = bVarM;
        }
        return new y50.f(bVarE, i11);
    }

    private final void c(Class<?> cls, x.d dVar) throws InvocationTargetException {
        Constructor<?>[] constructorArr;
        int i11;
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        s.h(declaredConstructors, "getDeclaredConstructors(...)");
        int length = declaredConstructors.length;
        int i12 = 0;
        while (i12 < length) {
            Constructor<?> constructor = declaredConstructors[i12];
            t50.f fVar = t50.h.f71118j;
            m mVar = m.f75099a;
            s.f(constructor);
            x.e eVarB = dVar.b(fVar, mVar.a(constructor));
            if (eVarB == null) {
                constructorArr = declaredConstructors;
                i11 = length;
            } else {
                Annotation[] declaredAnnotations = constructor.getDeclaredAnnotations();
                s.h(declaredAnnotations, "getDeclaredAnnotations(...)");
                for (Annotation annotation : declaredAnnotations) {
                    s.f(annotation);
                    f(eVarB, annotation);
                }
                Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                s.f(parameterAnnotations);
                if (!(parameterAnnotations.length == 0)) {
                    int length2 = constructor.getParameterTypes().length - parameterAnnotations.length;
                    int length3 = parameterAnnotations.length;
                    for (int i13 = 0; i13 < length3; i13++) {
                        Annotation[] annotationArr = parameterAnnotations[i13];
                        s.f(annotationArr);
                        int length4 = annotationArr.length;
                        int i14 = 0;
                        while (i14 < length4) {
                            Annotation annotation2 = annotationArr[i14];
                            Class<?> clsB = y30.a.b(y30.a.a(annotation2));
                            Constructor<?>[] constructorArr2 = declaredConstructors;
                            t50.b bVarE = v40.f.e(clsB);
                            int i15 = length;
                            s.f(annotation2);
                            x.a aVarB = eVarB.b(i13 + length2, bVarE, new b(annotation2));
                            if (aVarB != null) {
                                f75085a.h(aVarB, annotation2, clsB);
                            }
                            i14++;
                            declaredConstructors = constructorArr2;
                            length = i15;
                        }
                    }
                }
                constructorArr = declaredConstructors;
                i11 = length;
                eVarB.a();
            }
            i12++;
            declaredConstructors = constructorArr;
            length = i11;
        }
    }

    private final void d(Class<?> cls, x.d dVar) throws InvocationTargetException {
        Field[] declaredFields = cls.getDeclaredFields();
        s.h(declaredFields, "getDeclaredFields(...)");
        for (Field field : declaredFields) {
            t50.f fVarI = t50.f.i(field.getName());
            s.h(fVarI, "identifier(...)");
            m mVar = m.f75099a;
            s.f(field);
            x.c cVarA = dVar.a(fVarI, mVar.b(field), null);
            if (cVarA != null) {
                Annotation[] declaredAnnotations = field.getDeclaredAnnotations();
                s.h(declaredAnnotations, "getDeclaredAnnotations(...)");
                for (Annotation annotation : declaredAnnotations) {
                    s.f(annotation);
                    f(cVarA, annotation);
                }
                cVarA.a();
            }
        }
    }

    private final void e(Class<?> cls, x.d dVar) throws InvocationTargetException {
        Method[] declaredMethods = cls.getDeclaredMethods();
        s.h(declaredMethods, "getDeclaredMethods(...)");
        for (Method method : declaredMethods) {
            t50.f fVarI = t50.f.i(method.getName());
            s.h(fVarI, "identifier(...)");
            m mVar = m.f75099a;
            s.f(method);
            x.e eVarB = dVar.b(fVarI, mVar.c(method));
            if (eVarB != null) {
                Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                s.h(declaredAnnotations, "getDeclaredAnnotations(...)");
                for (Annotation annotation : declaredAnnotations) {
                    s.f(annotation);
                    f(eVarB, annotation);
                }
                Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                s.h(parameterAnnotations, "getParameterAnnotations(...)");
                Annotation[][] annotationArr = parameterAnnotations;
                int length = annotationArr.length;
                for (int i11 = 0; i11 < length; i11++) {
                    Annotation[] annotationArr2 = annotationArr[i11];
                    s.f(annotationArr2);
                    for (Annotation annotation2 : annotationArr2) {
                        Class<?> clsB = y30.a.b(y30.a.a(annotation2));
                        t50.b bVarE = v40.f.e(clsB);
                        s.f(annotation2);
                        x.a aVarB = eVarB.b(i11, bVarE, new b(annotation2));
                        if (aVarB != null) {
                            f75085a.h(aVarB, annotation2, clsB);
                        }
                    }
                }
                eVarB.a();
            }
        }
    }

    private final void f(x.c cVar, Annotation annotation) throws InvocationTargetException {
        Class<?> clsB = y30.a.b(y30.a.a(annotation));
        x.a aVarC = cVar.c(v40.f.e(clsB), new b(annotation));
        if (aVarC != null) {
            f75085a.h(aVarC, annotation, clsB);
        }
    }

    private final void g(x.a aVar, t50.f fVar, Object obj) throws InvocationTargetException {
        Class<?> enclosingClass = obj.getClass();
        if (s.e(enclosingClass, Class.class)) {
            s.g(obj, "null cannot be cast to non-null type java.lang.Class<*>");
            aVar.e(fVar, a((Class) obj));
            return;
        }
        if (i.f75092a.contains(enclosingClass)) {
            aVar.b(fVar, obj);
            return;
        }
        if (v40.f.l(enclosingClass)) {
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            s.f(enclosingClass);
            t50.b bVarE = v40.f.e(enclosingClass);
            s.g(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
            t50.f fVarI = t50.f.i(((Enum) obj).name());
            s.h(fVarI, "identifier(...)");
            aVar.d(fVar, bVarE, fVarI);
            return;
        }
        if (Annotation.class.isAssignableFrom(enclosingClass)) {
            Class<?>[] interfaces = enclosingClass.getInterfaces();
            s.h(interfaces, "getInterfaces(...)");
            Class<?> cls = (Class) n.T0(interfaces);
            s.f(cls);
            x.a aVarC = aVar.c(fVar, v40.f.e(cls));
            if (aVarC == null) {
                return;
            }
            s.g(obj, "null cannot be cast to non-null type kotlin.Annotation");
            h(aVarC, (Annotation) obj, cls);
            return;
        }
        if (!enclosingClass.isArray()) {
            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + obj);
        }
        x.b bVarF = aVar.f(fVar);
        if (bVarF == null) {
            return;
        }
        Class<?> componentType = enclosingClass.getComponentType();
        int i11 = 0;
        if (componentType.isEnum()) {
            s.f(componentType);
            t50.b bVarE2 = v40.f.e(componentType);
            s.g(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            while (i11 < length) {
                Object obj2 = objArr[i11];
                s.g(obj2, "null cannot be cast to non-null type kotlin.Enum<*>");
                t50.f fVarI2 = t50.f.i(((Enum) obj2).name());
                s.h(fVarI2, "identifier(...)");
                bVarF.c(bVarE2, fVarI2);
                i11++;
            }
        } else if (s.e(componentType, Class.class)) {
            s.g(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr2 = (Object[]) obj;
            int length2 = objArr2.length;
            while (i11 < length2) {
                Object obj3 = objArr2[i11];
                s.g(obj3, "null cannot be cast to non-null type java.lang.Class<*>");
                bVarF.b(a((Class) obj3));
                i11++;
            }
        } else if (Annotation.class.isAssignableFrom(componentType)) {
            s.g(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr3 = (Object[]) obj;
            int length3 = objArr3.length;
            while (i11 < length3) {
                Object obj4 = objArr3[i11];
                s.f(componentType);
                x.a aVarE = bVarF.e(v40.f.e(componentType));
                if (aVarE != null) {
                    s.g(obj4, "null cannot be cast to non-null type kotlin.Annotation");
                    h(aVarE, (Annotation) obj4, componentType);
                }
                i11++;
            }
        } else {
            s.g(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr4 = (Object[]) obj;
            int length4 = objArr4.length;
            while (i11 < length4) {
                bVarF.d(objArr4[i11]);
                i11++;
            }
        }
        bVarF.a();
    }

    private final void h(x.a aVar, Annotation annotation, Class<?> cls) throws InvocationTargetException {
        Method[] declaredMethods = cls.getDeclaredMethods();
        s.h(declaredMethods, "getDeclaredMethods(...)");
        for (Method method : declaredMethods) {
            try {
                Object objInvoke = method.invoke(annotation, null);
                s.f(objInvoke);
                t50.f fVarI = t50.f.i(method.getName());
                s.h(fVarI, "identifier(...)");
                g(aVar, fVarI, objInvoke);
            } catch (IllegalAccessException unused) {
            }
        }
        aVar.a();
    }

    public final void b(Class<?> klass, x.c visitor) {
        s.i(klass, "klass");
        s.i(visitor, "visitor");
        Annotation[] declaredAnnotations = klass.getDeclaredAnnotations();
        s.h(declaredAnnotations, "getDeclaredAnnotations(...)");
        for (Annotation annotation : declaredAnnotations) {
            s.f(annotation);
            f(visitor, annotation);
        }
        visitor.a();
    }

    public final void i(Class<?> klass, x.d memberVisitor) {
        s.i(klass, "klass");
        s.i(memberVisitor, "memberVisitor");
        e(klass, memberVisitor);
        c(klass, memberVisitor);
        d(klass, memberVisitor);
    }
}
