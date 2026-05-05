package ip;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.Closeable;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ClassUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f39918a = Object.class;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Annotation[] f39919b = new Annotation[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a[] f39920c = new a[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Iterator<?> f39921d = Collections.emptyIterator();

    /* JADX INFO: compiled from: ClassUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Constructor<?> f39922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private transient Annotation[] f39923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private transient Annotation[][] f39924c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f39925d = -1;

        public a(Constructor<?> constructor) {
            this.f39922a = constructor;
        }

        public Constructor<?> a() {
            return this.f39922a;
        }

        public Annotation[] b() {
            Annotation[] annotationArr = this.f39923b;
            if (annotationArr != null) {
                return annotationArr;
            }
            Annotation[] declaredAnnotations = this.f39922a.getDeclaredAnnotations();
            this.f39923b = declaredAnnotations;
            return declaredAnnotations;
        }

        public Class<?> c() {
            return this.f39922a.getDeclaringClass();
        }

        public int d() {
            int i11 = this.f39925d;
            if (i11 >= 0) {
                return i11;
            }
            int parameterCount = this.f39922a.getParameterCount();
            this.f39925d = parameterCount;
            return parameterCount;
        }

        public Annotation[][] e() {
            Annotation[][] annotationArr = this.f39924c;
            if (annotationArr != null) {
                return annotationArr;
            }
            Annotation[][] parameterAnnotations = this.f39922a.getParameterAnnotations();
            this.f39924c = parameterAnnotations;
            return parameterAnnotations;
        }
    }

    /* JADX INFO: compiled from: ClassUtil.java */
    private static class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final b f39926e = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Field f39927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Field f39928b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f39929c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f39930d;

        private b() throws Exception {
            String string;
            Field fieldD;
            String string2;
            Field fieldD2 = null;
            try {
                fieldD = d(EnumSet.class, "elementType", Class.class);
                string = null;
            } catch (Exception e11) {
                string = e11.toString();
                fieldD = null;
            }
            this.f39927a = fieldD;
            this.f39929c = string;
            try {
                fieldD2 = d(EnumMap.class, "keyType", Class.class);
                string2 = null;
            } catch (Exception e12) {
                string2 = e12.toString();
            }
            this.f39928b = fieldD2;
            this.f39930d = string2;
        }

        private Object c(Object obj, Field field) {
            try {
                return field.get(obj);
            } catch (Exception e11) {
                throw new IllegalArgumentException(e11);
            }
        }

        private static Field d(Class<?> cls, String str, Class<?> cls2) throws Exception {
            for (Field field : cls.getDeclaredFields()) {
                if (str.equals(field.getName()) && field.getType() == cls2) {
                    field.setAccessible(true);
                    return field;
                }
            }
            throw new IllegalStateException(String.format("No field named '%s' in class '%s'", str, cls.getName()));
        }

        public Class<? extends Enum<?>> a(EnumMap<?, ?> enumMap) {
            Field field = this.f39928b;
            if (field != null) {
                return (Class) c(enumMap, field);
            }
            throw new IllegalStateException("Cannot figure out type parameter for `EnumMap` (odd JDK platform?), problem: " + this.f39930d);
        }

        public Class<? extends Enum<?>> b(EnumSet<?> enumSet) {
            Field field = this.f39927a;
            if (field != null) {
                return (Class) c(enumSet, field);
            }
            throw new IllegalStateException("Cannot figure out type parameter for `EnumSet` (odd JDK platform?), problem: " + this.f39929c);
        }
    }

    public static a[] A(Class<?> cls) {
        if (cls.isInterface() || S(cls)) {
            return f39920c;
        }
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        int length = declaredConstructors.length;
        a[] aVarArr = new a[length];
        for (int i11 = 0; i11 < length; i11++) {
            aVarArr[i11] = new a(declaredConstructors[i11]);
        }
        return aVarArr;
    }

    public static Class<?> B(Class<?> cls) {
        if (S(cls)) {
            return null;
        }
        return cls.getEnclosingClass();
    }

    public static Type[] C(Class<?> cls) {
        return cls.getGenericInterfaces();
    }

    public static Type D(Class<?> cls) {
        return cls.getGenericSuperclass();
    }

    public static Class<?> E(Class<?> cls) {
        if (!Modifier.isStatic(cls.getModifiers())) {
            try {
                if (I(cls)) {
                    return null;
                }
                return B(cls);
            } catch (SecurityException unused) {
            }
        }
        return null;
    }

    public static Throwable F(Throwable th2) {
        while (th2.getCause() != null) {
            th2 = th2.getCause();
        }
        return th2;
    }

    public static String G(ro.k kVar) {
        if (kVar == null) {
            return "[null]";
        }
        StringBuilder sb2 = new StringBuilder(80);
        sb2.append('`');
        sb2.append(kVar.e());
        sb2.append('`');
        return sb2.toString();
    }

    public static boolean H(Object obj, Class<?> cls) {
        return obj != null && obj.getClass() == cls;
    }

    public static boolean I(Class<?> cls) {
        return (S(cls) || cls.getEnclosingMethod() == null) ? false : true;
    }

    public static boolean J(Class<?> cls) {
        return cls == Void.class || cls == Void.TYPE || cls == so.k.class;
    }

    public static boolean K(Class<?> cls) {
        return cls.isArray() || Collection.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls);
    }

    public static boolean L(Class<?> cls) {
        return (cls.getModifiers() & 1536) == 0;
    }

    public static boolean M(Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }

    public static boolean N(Class<?> cls) {
        String name = cls.getName();
        return name.startsWith("java.") || name.startsWith("javax.");
    }

    public static boolean O(Class<?> cls) {
        return cls.getAnnotation(so.b.class) != null;
    }

    public static boolean P(Object obj) {
        return obj == null || O(obj.getClass());
    }

    public static String Q(Class<?> cls, boolean z11) {
        try {
            boolean zIsStatic = Modifier.isStatic(cls.getModifiers());
            if (!zIsStatic && I(cls)) {
                return "local/anonymous";
            }
            if (z11 || zIsStatic) {
                return null;
            }
            if (B(cls) != null) {
                return "non-static member class";
            }
            return null;
        } catch (NullPointerException | SecurityException unused) {
            return null;
        }
    }

    public static boolean R(Class<?> cls) {
        return (Modifier.isStatic(cls.getModifiers()) || B(cls) == null) ? false : true;
    }

    public static boolean S(Class<?> cls) {
        return cls == f39918a || cls.isPrimitive();
    }

    public static boolean T(Class<?> cls) {
        String name = cls.getName();
        return name.startsWith("net.sf.cglib.proxy.") || name.startsWith("org.hibernate.proxy.");
    }

    public static boolean U(Class<?> cls) {
        Class<? super Object> superclass = cls.getSuperclass();
        return superclass != null && "com.android.tools.r8.RecordTag".equals(superclass.getName());
    }

    public static String V(String str) {
        return str == null ? "[null]" : d(str);
    }

    public static String W(ro.w wVar) {
        return wVar == null ? "[null]" : d(wVar.c());
    }

    public static String X(t tVar) {
        return tVar == null ? "[null]" : d(tVar.getName());
    }

    public static String Y(Class<?> cls) {
        if (cls == null) {
            return "[null]";
        }
        int i11 = 0;
        while (cls.isArray()) {
            i11++;
            cls = cls.getComponentType();
        }
        String simpleName = cls.isPrimitive() ? cls.getSimpleName() : cls.getName();
        if (i11 > 0) {
            StringBuilder sb2 = new StringBuilder(simpleName);
            do {
                sb2.append("[]");
                i11--;
            } while (i11 > 0);
            simpleName = sb2.toString();
        }
        return e(simpleName);
    }

    public static <T> T Z(T t11, T t12) {
        return t11 == null ? t12 : t11;
    }

    private static void a(Class<?> cls, Class<?> cls2, Collection<Class<?>> collection, boolean z11) {
        if (cls == cls2 || cls == null || cls == Object.class) {
            return;
        }
        if (z11) {
            if (collection.contains(cls)) {
                return;
            } else {
                collection.add(cls);
            }
        }
        for (Class<?> cls3 : c(cls)) {
            a(cls3, cls2, collection, true);
        }
        a(cls.getSuperclass(), cls2, collection, true);
    }

    public static String a0(String str) {
        return str == null ? "" : str;
    }

    private static Method[] b(Class<?> cls, Throwable th2) throws IllegalArgumentException {
        throw new IllegalArgumentException(String.format("Failed on call to `getDeclaredMethods()` on class `%s`, problem: (%s) %s", cls.getName(), th2.getClass().getName(), th2.getMessage()), th2);
    }

    public static String b0(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    private static Class<?>[] c(Class<?> cls) {
        return cls.getInterfaces();
    }

    public static Class<?> c0(Class<?> cls) {
        if (cls.isPrimitive()) {
            return cls;
        }
        if (cls == Integer.class) {
            return Integer.TYPE;
        }
        if (cls == Long.class) {
            return Long.TYPE;
        }
        if (cls == Boolean.class) {
            return Boolean.TYPE;
        }
        if (cls == Double.class) {
            return Double.TYPE;
        }
        if (cls == Float.class) {
            return Float.TYPE;
        }
        if (cls == Byte.class) {
            return Byte.TYPE;
        }
        if (cls == Short.class) {
            return Short.TYPE;
        }
        if (cls == Character.class) {
            return Character.TYPE;
        }
        return null;
    }

    public static String d(String str) {
        if (str == null) {
            return "[null]";
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 2);
        sb2.append('\'');
        sb2.append(str);
        sb2.append('\'');
        return sb2.toString();
    }

    public static String d0(Object obj, String str) {
        return obj == null ? str : String.format("\"%s\"", obj);
    }

    public static String e(String str) {
        if (str == null) {
            return "[null]";
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 2);
        sb2.append('`');
        sb2.append(str);
        sb2.append('`');
        return sb2.toString();
    }

    public static Class<?> e0(ro.k kVar) {
        if (kVar == null) {
            return null;
        }
        return kVar.q();
    }

    public static String f(Class<?> cls) {
        if (cls.isAnnotation()) {
            return "annotation";
        }
        if (cls.isArray()) {
            return "array";
        }
        if (Enum.class.isAssignableFrom(cls)) {
            return "enum";
        }
        if (cls.isPrimitive()) {
            return "primitive";
        }
        return null;
    }

    public static void f0(Throwable th2) {
        g0(th2, th2.getMessage());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void g(Member member, boolean z11) {
        AccessibleObject accessibleObject = (AccessibleObject) member;
        try {
            Class<?> declaringClass = member.getDeclaringClass();
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(declaringClass.getModifiers()) && (!z11 || N(declaringClass))) {
                return;
            }
            accessibleObject.setAccessible(true);
        } catch (SecurityException e11) {
            if (accessibleObject.isAccessible()) {
                return;
            }
            throw new IllegalArgumentException("Cannot access " + member + " (from class " + member.getDeclaringClass().getName() + "; failed to set access: " + e11.getMessage());
        } catch (RuntimeException e12) {
            if (!"InaccessibleObjectException".equals(e12.getClass().getSimpleName())) {
                throw e12;
            }
            throw new IllegalArgumentException(String.format("Failed to call `setAccess()` on %s '%s' (of class %s) due to `%s`, problem: %s", member.getClass().getSimpleName(), member.getName(), Y(member.getDeclaringClass()), e12.getClass().getName(), e12.getMessage()), e12);
        }
    }

    public static void g0(Throwable th2, String str) {
        k0(th2);
        i0(th2);
        throw new IllegalArgumentException(str, th2);
    }

    public static String h(Object obj) {
        if (obj == null) {
            return "[null]";
        }
        return Y(obj instanceof Class ? (Class) obj : obj.getClass());
    }

    public static <T> T h0(ro.g gVar, IOException iOException) throws JsonMappingException {
        if (iOException instanceof JsonMappingException) {
            throw ((JsonMappingException) iOException);
        }
        throw JsonMappingException.m(gVar, iOException.getMessage()).q(iOException);
    }

    public static Class<?> i(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.getClass();
    }

    public static Throwable i0(Throwable th2) {
        if (th2 instanceof Error) {
            throw ((Error) th2);
        }
        return th2;
    }

    public static void j(com.fasterxml.jackson.core.e eVar, Closeable closeable, Exception exc) throws IOException {
        if (eVar != null) {
            eVar.E(e.b.AUTO_CLOSE_JSON_CONTENT);
            try {
                eVar.close();
            } catch (Exception e11) {
                exc.addSuppressed(e11);
            }
        }
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e12) {
                exc.addSuppressed(e12);
            }
        }
        j0(exc);
        k0(exc);
        throw new RuntimeException(exc);
    }

    public static Throwable j0(Throwable th2) throws IOException {
        if (th2 instanceof IOException) {
            throw ((IOException) th2);
        }
        return th2;
    }

    public static void k(com.fasterxml.jackson.core.e eVar, Exception exc) throws IOException {
        eVar.E(e.b.AUTO_CLOSE_JSON_CONTENT);
        try {
            eVar.close();
        } catch (Exception e11) {
            exc.addSuppressed(e11);
        }
        j0(exc);
        k0(exc);
        throw new RuntimeException(exc);
    }

    public static Throwable k0(Throwable th2) {
        if (th2 instanceof RuntimeException) {
            throw ((RuntimeException) th2);
        }
        return th2;
    }

    public static <T> T l(Class<T> cls, boolean z11) throws IllegalArgumentException {
        Constructor constructorQ = q(cls, z11);
        if (constructorQ == null) {
            throw new IllegalArgumentException("Class " + cls.getName() + " has no default (no arg) constructor");
        }
        try {
            return (T) constructorQ.newInstance(null);
        } catch (Exception e11) {
            n0(e11, "Failed to instantiate class " + cls.getName() + ", problem: " + e11.getMessage());
            return null;
        }
    }

    public static Throwable l0(Throwable th2) throws IOException {
        return j0(F(th2));
    }

    public static Object m(Class<?> cls) {
        if (cls == Integer.TYPE) {
            return 0;
        }
        if (cls == Long.TYPE) {
            return 0L;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (cls == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (cls == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (cls == Byte.TYPE) {
            return (byte) 0;
        }
        if (cls == Short.TYPE) {
            return (short) 0;
        }
        if (cls == Character.TYPE) {
            return (char) 0;
        }
        throw new IllegalArgumentException("Class " + cls.getName() + " is not a primitive type");
    }

    public static void m0(Throwable th2) {
        f0(F(th2));
    }

    public static <T> Iterator<T> n() {
        return (Iterator<T>) f39921d;
    }

    public static void n0(Throwable th2, String str) {
        g0(F(th2), str);
    }

    public static String o(Throwable th2) {
        return th2 instanceof JacksonException ? ((JacksonException) th2).b() : (!(th2 instanceof InvocationTargetException) || th2.getCause() == null) ? th2.getMessage() : th2.getCause().getMessage();
    }

    public static void o0(Class<?> cls, Object obj, String str) {
        if (obj.getClass() != cls) {
            throw new IllegalStateException(String.format("Sub-class %s (of class %s) must override method '%s'", obj.getClass().getName(), cls.getName(), str));
        }
    }

    public static Annotation[] p(Class<?> cls) {
        return S(cls) ? f39919b : cls.getDeclaredAnnotations();
    }

    public static Class<?> p0(Class<?> cls) {
        if (cls == Integer.TYPE) {
            return Integer.class;
        }
        if (cls == Long.TYPE) {
            return Long.class;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.class;
        }
        if (cls == Double.TYPE) {
            return Double.class;
        }
        if (cls == Float.TYPE) {
            return Float.class;
        }
        if (cls == Byte.TYPE) {
            return Byte.class;
        }
        if (cls == Short.TYPE) {
            return Short.class;
        }
        if (cls == Character.TYPE) {
            return Character.class;
        }
        throw new IllegalArgumentException("Class " + cls.getName() + " is not a primitive type");
    }

    public static <T> Constructor<T> q(Class<T> cls, boolean z11) throws IllegalArgumentException {
        try {
            Constructor<T> declaredConstructor = cls.getDeclaredConstructor(null);
            if (z11) {
                g(declaredConstructor, z11);
                return declaredConstructor;
            }
            if (Modifier.isPublic(declaredConstructor.getModifiers())) {
                return declaredConstructor;
            }
            throw new IllegalArgumentException("Default constructor for " + cls.getName() + " is not accessible (non-public?): not allowed to try modify access via Reflection: cannot instantiate type");
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (Exception e11) {
            n0(e11, "Failed to find default constructor of class " + cls.getName() + ", problem: " + e11.getMessage());
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Class<? extends Enum<?>> r(Class<?> cls) {
        return cls.getSuperclass() != Enum.class ? cls.getSuperclass() : cls;
    }

    public static Class<? extends Enum<?>> s(Enum<?> r02) {
        return r02.getDeclaringClass();
    }

    public static Class<? extends Enum<?>> t(EnumMap<?, ?> enumMap) {
        return !enumMap.isEmpty() ? s((Enum) enumMap.keySet().iterator().next()) : b.f39926e.a(enumMap);
    }

    public static Class<? extends Enum<?>> u(EnumSet<?> enumSet) {
        return !enumSet.isEmpty() ? s((Enum) enumSet.iterator().next()) : b.f39926e.b(enumSet);
    }

    public static <T extends Annotation> Enum<?> v(Class<Enum<?>> cls, Class<T> cls2) {
        for (Field field : cls.getDeclaredFields()) {
            if (field.isEnumConstant() && field.getAnnotation(cls2) != null) {
                String name = field.getName();
                for (Enum<?> r82 : cls.getEnumConstants()) {
                    if (name.equals(r82.name())) {
                        return r82;
                    }
                }
            }
        }
        return null;
    }

    public static List<Class<?>> w(Class<?> cls, Class<?> cls2, boolean z11) {
        if (cls == null || cls == cls2 || cls == Object.class) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(8);
        a(cls, cls2, arrayList, z11);
        return arrayList;
    }

    public static List<Class<?>> x(Class<?> cls, Class<?> cls2, boolean z11) {
        ArrayList arrayList = new ArrayList(8);
        if (cls != null && cls != cls2) {
            if (z11) {
                arrayList.add(cls);
            }
            while (true) {
                cls = cls.getSuperclass();
                if (cls == null || cls == cls2) {
                    break;
                }
                arrayList.add(cls);
            }
        }
        return arrayList;
    }

    public static String y(Object obj) {
        if (obj == null) {
            return "unknown";
        }
        return Y(obj instanceof Class ? (Class) obj : obj.getClass());
    }

    public static Method[] z(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (Exception e11) {
            return b(cls, e11);
        } catch (NoClassDefFoundError e12) {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader == null) {
                return b(cls, e12);
            }
            try {
                try {
                    return contextClassLoader.loadClass(cls.getName()).getDeclaredMethods();
                } catch (Exception e13) {
                    return b(cls, e13);
                }
            } catch (ClassNotFoundException e14) {
                e12.addSuppressed(e14);
                return b(cls, e12);
            }
        }
    }
}
