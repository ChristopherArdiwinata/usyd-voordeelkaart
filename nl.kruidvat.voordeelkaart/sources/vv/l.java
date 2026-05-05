package vv;

import android.net.Uri;
import android.os.Build;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.b0;
import com.google.firebase.firestore.d0;
import com.google.firebase.firestore.g0;
import j$.time.Instant;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: CustomClassMapper.java */
/* JADX INFO: loaded from: classes4.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentMap<Class<?>, a<?>> f82002a = new ConcurrentHashMap();

    /* JADX INFO: compiled from: CustomClassMapper.java */
    private static class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f82003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Constructor<T> f82004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f82005c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f82006d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Map<String, String> f82007e = new HashMap();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Map<String, Method> f82009g = new HashMap();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Map<String, Method> f82008f = new HashMap();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Map<String, Field> f82010h = new HashMap();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final HashSet<String> f82011i = new HashSet<>();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final HashSet<String> f82012j = new HashSet<>();

        a(Class<T> cls) {
            this.f82003a = cls;
            this.f82005c = cls.isAnnotationPresent(d0.class);
            this.f82006d = !cls.isAnnotationPresent(com.google.firebase.firestore.q.class);
            Constructor<T> constructor = null;
            try {
                Constructor<T> declaredConstructor = cls.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                constructor = declaredConstructor;
            } catch (NoSuchMethodException unused) {
            }
            this.f82004b = constructor;
            for (Method method : cls.getMethods()) {
                if (n(method)) {
                    String strJ = j(method);
                    b(strJ);
                    method.setAccessible(true);
                    if (this.f82008f.containsKey(strJ)) {
                        throw new RuntimeException("Found conflicting getters for name " + method.getName() + " on class " + cls.getName());
                    }
                    this.f82008f.put(strJ, method);
                    e(method);
                }
            }
            for (Field field : cls.getFields()) {
                if (m(field)) {
                    b(i(field));
                    d(field);
                }
            }
            HashMap map = new HashMap();
            Class<T> superclass = cls;
            do {
                for (Method method2 : superclass.getDeclaredMethods()) {
                    if (o(method2)) {
                        String strJ2 = j(method2);
                        String str = this.f82007e.get(strJ2.toLowerCase(Locale.US));
                        if (str == null) {
                            continue;
                        } else {
                            if (!str.equals(strJ2)) {
                                throw new RuntimeException("Found setter on " + superclass.getName() + " with invalid case-sensitive name: " + method2.getName());
                            }
                            if (method2.isBridge()) {
                                map.put(strJ2, method2);
                            } else {
                                Method method3 = this.f82009g.get(strJ2);
                                Method method4 = (Method) map.get(strJ2);
                                if (method3 == null) {
                                    method2.setAccessible(true);
                                    this.f82009g.put(strJ2, method2);
                                    f(method2);
                                } else if (!h(method2, method3) && (method4 == null || !h(method2, method4))) {
                                    if (superclass == cls) {
                                        throw new RuntimeException("Class " + cls.getName() + " has multiple setter overloads with name " + method2.getName());
                                    }
                                    throw new RuntimeException("Found conflicting setters with name: " + method2.getName() + " (conflicts with " + method3.getName() + " defined on " + method3.getDeclaringClass().getName() + ")");
                                }
                            }
                        }
                    }
                }
                for (Field field2 : superclass.getDeclaredFields()) {
                    String strI = i(field2);
                    if (this.f82007e.containsKey(strI.toLowerCase(Locale.US)) && !this.f82010h.containsKey(strI)) {
                        field2.setAccessible(true);
                        this.f82010h.put(strI, field2);
                        d(field2);
                    }
                }
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    break;
                }
            } while (!superclass.equals(Object.class));
            if (this.f82007e.isEmpty()) {
                throw new RuntimeException("No properties to serialize found on class " + cls.getName());
            }
            for (String str2 : this.f82012j) {
                if (!this.f82009g.containsKey(str2) && !this.f82010h.containsKey(str2)) {
                    throw new RuntimeException("@DocumentId is annotated on property " + str2 + " of class " + cls.getName() + " but no field or public setter was found");
                }
            }
        }

        private void b(String str) {
            Map<String, String> map = this.f82007e;
            Locale locale = Locale.US;
            String strPut = map.put(str.toLowerCase(locale), str);
            if (strPut == null || str.equals(strPut)) {
                return;
            }
            throw new RuntimeException("Found two getters or fields with conflicting case sensitivity for property: " + str.toLowerCase(locale));
        }

        private static String c(AccessibleObject accessibleObject) {
            if (accessibleObject.isAnnotationPresent(com.google.firebase.firestore.w.class)) {
                return ((com.google.firebase.firestore.w) accessibleObject.getAnnotation(com.google.firebase.firestore.w.class)).value();
            }
            return null;
        }

        private void d(Field field) {
            if (field.isAnnotationPresent(b0.class)) {
                Class<?> type = field.getType();
                if (type != Date.class && type != Timestamp.class && (Build.VERSION.SDK_INT < 26 || type != Instant.class)) {
                    throw new IllegalArgumentException("Field " + field.getName() + " is annotated with @ServerTimestamp but is " + type + " instead of Date, Timestamp, or Instant.");
                }
                this.f82011i.add(i(field));
            }
            if (field.isAnnotationPresent(com.google.firebase.firestore.c.class)) {
                g("Field", "is", field.getType());
                this.f82012j.add(i(field));
            }
        }

        private void e(Method method) {
            if (method.isAnnotationPresent(b0.class)) {
                Class<?> returnType = method.getReturnType();
                if (returnType != Date.class && returnType != Timestamp.class && (Build.VERSION.SDK_INT < 26 || returnType != Instant.class)) {
                    throw new IllegalArgumentException("Method " + method.getName() + " is annotated with @ServerTimestamp but returns " + returnType + " instead of Date, Timestamp, or Instant.");
                }
                this.f82011i.add(j(method));
            }
            if (method.isAnnotationPresent(com.google.firebase.firestore.c.class)) {
                g("Method", "returns", method.getReturnType());
                this.f82012j.add(j(method));
            }
        }

        private void f(Method method) {
            if (method.isAnnotationPresent(b0.class)) {
                throw new IllegalArgumentException("Method " + method.getName() + " is annotated with @ServerTimestamp but should not be. @ServerTimestamp can only be applied to fields and getters, not setters.");
            }
            if (method.isAnnotationPresent(com.google.firebase.firestore.c.class)) {
                g("Method", "accepts", method.getParameterTypes()[0]);
                this.f82012j.add(j(method));
            }
        }

        private void g(String str, String str2, Type type) {
            if (type == String.class || type == com.google.firebase.firestore.e.class) {
                return;
            }
            throw new IllegalArgumentException(str + " is annotated with @DocumentId but " + str2 + " " + type + " instead of String or DocumentReference.");
        }

        private static boolean h(Method method, Method method2) {
            l.d(method.getDeclaringClass().isAssignableFrom(method2.getDeclaringClass()), "Expected override from a base class");
            Class<?> returnType = method.getReturnType();
            Class cls = Void.TYPE;
            l.d(returnType.equals(cls), "Expected void return type");
            l.d(method2.getReturnType().equals(cls), "Expected void return type");
            Class<?>[] parameterTypes = method.getParameterTypes();
            Class<?>[] parameterTypes2 = method2.getParameterTypes();
            l.d(parameterTypes.length == 1, "Expected exactly one parameter");
            l.d(parameterTypes2.length == 1, "Expected exactly one parameter");
            return method.getName().equals(method2.getName()) && parameterTypes[0].equals(parameterTypes2[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String i(Field field) {
            String strC = c(field);
            return strC != null ? strC : field.getName();
        }

        private static String j(Method method) {
            String strC = c(method);
            return strC != null ? strC : l(method.getName());
        }

        private static String l(String str) {
            String[] strArr = {"get", "set", "is"};
            String str2 = null;
            for (int i11 = 0; i11 < 3; i11++) {
                String str3 = strArr[i11];
                if (str.startsWith(str3)) {
                    str2 = str3;
                }
            }
            if (str2 == null) {
                throw new IllegalArgumentException("Unknown Bean prefix for method: " + str);
            }
            char[] charArray = str.substring(str2.length()).toCharArray();
            for (int i12 = 0; i12 < charArray.length && Character.isUpperCase(charArray[i12]); i12++) {
                charArray[i12] = Character.toLowerCase(charArray[i12]);
            }
            return new String(charArray);
        }

        private static boolean m(Field field) {
            return (field.getDeclaringClass().equals(Object.class) || !Modifier.isPublic(field.getModifiers()) || Modifier.isStatic(field.getModifiers()) || Modifier.isTransient(field.getModifiers()) || field.isAnnotationPresent(com.google.firebase.firestore.h.class)) ? false : true;
        }

        private static boolean n(Method method) {
            return ((!method.getName().startsWith("get") && !method.getName().startsWith("is")) || method.getDeclaringClass().equals(Object.class) || !Modifier.isPublic(method.getModifiers()) || Modifier.isStatic(method.getModifiers()) || method.getReturnType().equals(Void.TYPE) || method.getParameterTypes().length != 0 || method.isBridge() || method.isAnnotationPresent(com.google.firebase.firestore.h.class)) ? false : true;
        }

        private static boolean o(Method method) {
            return method.getName().startsWith("set") && !method.getDeclaringClass().equals(Object.class) && !Modifier.isStatic(method.getModifiers()) && method.getReturnType().equals(Void.TYPE) && method.getParameterTypes().length == 1 && !method.isAnnotationPresent(com.google.firebase.firestore.h.class);
        }

        Map<String, Object> k(T t11, b bVar) {
            Object objA;
            if (!this.f82003a.isAssignableFrom(t11.getClass())) {
                throw new IllegalArgumentException("Can't serialize object of class " + t11.getClass() + " with BeanMapper for class " + this.f82003a);
            }
            HashMap map = new HashMap();
            for (String str : this.f82007e.values()) {
                if (!this.f82012j.contains(str)) {
                    if (this.f82008f.containsKey(str)) {
                        objA = vv.a.a(this.f82008f.get(str), t11, new Object[0]);
                    } else {
                        Field field = this.f82010h.get(str);
                        if (field == null) {
                            throw new IllegalStateException("Bean property without field or getter: " + str);
                        }
                        try {
                            objA = field.get(t11);
                        } catch (IllegalAccessException e11) {
                            throw new RuntimeException(e11);
                        }
                    }
                    map.put(str, (this.f82011i.contains(str) && objA == null) ? com.google.firebase.firestore.i.b() : l.g(objA, bVar.a(str)));
                }
            }
            return map;
        }
    }

    /* JADX INFO: compiled from: CustomClassMapper.java */
    static class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final b f82013d = new b(null, null, 0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f82014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f82015b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f82016c;

        b(b bVar, String str, int i11) {
            this.f82015b = bVar;
            this.f82016c = str;
            this.f82014a = i11;
        }

        b a(String str) {
            return new b(this, str, this.f82014a + 1);
        }

        int b() {
            return this.f82014a;
        }

        public String toString() {
            int i11 = this.f82014a;
            if (i11 == 0) {
                return "";
            }
            if (i11 == 1) {
                return this.f82016c;
            }
            return this.f82015b.toString() + "." + this.f82016c;
        }
    }

    public static Object c(Object obj) {
        return f(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(boolean z11, String str) {
        if (z11) {
            return;
        }
        throw new RuntimeException("Hard assert failed: " + str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> a<T> e(Class<T> cls) {
        ConcurrentMap<Class<?>, a<?>> concurrentMap = f82002a;
        a<T> aVar = (a) concurrentMap.get(cls);
        if (aVar != null) {
            return aVar;
        }
        a<T> aVar2 = (a<T>) new a(cls);
        concurrentMap.put((Class<?>) cls, (a<?>) aVar2);
        return aVar2;
    }

    private static <T> Object f(T t11) {
        return g(t11, b.f82013d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> Object g(T t11, b bVar) {
        if (bVar.b() > 500) {
            throw h(bVar, "Exceeded maximum depth of 500, which likely indicates there's an object cycle");
        }
        if (t11 == 0) {
            return null;
        }
        if (t11 instanceof Number) {
            if ((t11 instanceof Long) || (t11 instanceof Integer) || (t11 instanceof Double) || (t11 instanceof Float)) {
                return t11;
            }
            throw h(bVar, String.format("Numbers of type %s are not supported, please use an int, long, float or double", t11.getClass().getSimpleName()));
        }
        if ((t11 instanceof String) || (t11 instanceof Boolean)) {
            return t11;
        }
        if (t11 instanceof Character) {
            throw h(bVar, "Characters are not supported, please use Strings");
        }
        if (t11 instanceof Map) {
            HashMap map = new HashMap();
            for (Map.Entry entry : ((Map) t11).entrySet()) {
                Object key = entry.getKey();
                if (!(key instanceof String)) {
                    throw h(bVar, "Maps with non-string keys are not supported");
                }
                String str = (String) key;
                map.put(str, g(entry.getValue(), bVar.a(str)));
            }
            return map;
        }
        if (t11 instanceof Collection) {
            if (!(t11 instanceof List)) {
                throw h(bVar, "Serializing Collections is not supported, please use Lists instead");
            }
            List list = (List) t11;
            ArrayList arrayList = new ArrayList(list.size());
            for (int i11 = 0; i11 < list.size(); i11++) {
                arrayList.add(g(list.get(i11), bVar.a("[" + i11 + "]")));
            }
            return arrayList;
        }
        if (t11.getClass().isArray()) {
            throw h(bVar, "Serializing Arrays is not supported, please use Lists instead");
        }
        if (t11 instanceof Enum) {
            String strName = ((Enum) t11).name();
            try {
                return a.i(t11.getClass().getField(strName));
            } catch (NoSuchFieldException unused) {
                return strName;
            }
        }
        if ((t11 instanceof Date) || (t11 instanceof Timestamp) || (t11 instanceof com.google.firebase.firestore.p) || (t11 instanceof com.google.firebase.firestore.a) || (t11 instanceof com.google.firebase.firestore.e) || (t11 instanceof com.google.firebase.firestore.i) || (t11 instanceof g0)) {
            return t11;
        }
        if (Build.VERSION.SDK_INT < 26 || !(t11 instanceof Instant)) {
            return ((t11 instanceof Uri) || (t11 instanceof URI) || (t11 instanceof URL)) ? t11.toString() : e(t11.getClass()).k(t11, bVar);
        }
        Instant instant = (Instant) t11;
        return new Timestamp(instant.getEpochSecond(), instant.getNano());
    }

    private static IllegalArgumentException h(b bVar, String str) {
        String str2 = "Could not serialize object. " + str;
        if (bVar.b() > 0) {
            str2 = str2 + " (found in field '" + bVar.toString() + "')";
        }
        return new IllegalArgumentException(str2);
    }
}
