package p10;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ClassFactory.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class b<T> {

    /* JADX INFO: compiled from: ClassFactory.java */
    class a extends b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Constructor f59246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f59247b;

        a(Constructor constructor, Class cls) {
            this.f59246a = constructor;
            this.f59247b = cls;
        }

        @Override // p10.b
        public T b() throws IllegalAccessException, InstantiationException, InvocationTargetException {
            return (T) this.f59246a.newInstance(null);
        }

        public String toString() {
            return this.f59247b.getName();
        }
    }

    /* JADX INFO: renamed from: p10.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClassFactory.java */
    class C0917b extends b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f59248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f59249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Class f59250c;

        C0917b(Method method, Object obj, Class cls) {
            this.f59248a = method;
            this.f59249b = obj;
            this.f59250c = cls;
        }

        @Override // p10.b
        public T b() throws IllegalAccessException, InvocationTargetException {
            return (T) this.f59248a.invoke(this.f59249b, this.f59250c);
        }

        public String toString() {
            return this.f59250c.getName();
        }
    }

    /* JADX INFO: compiled from: ClassFactory.java */
    class c extends b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f59251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f59252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f59253c;

        c(Method method, Class cls, int i11) {
            this.f59251a = method;
            this.f59252b = cls;
            this.f59253c = i11;
        }

        @Override // p10.b
        public T b() throws IllegalAccessException, InvocationTargetException {
            return (T) this.f59251a.invoke(null, this.f59252b, Integer.valueOf(this.f59253c));
        }

        public String toString() {
            return this.f59252b.getName();
        }
    }

    /* JADX INFO: compiled from: ClassFactory.java */
    class d extends b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f59254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f59255b;

        d(Method method, Class cls) {
            this.f59254a = method;
            this.f59255b = cls;
        }

        @Override // p10.b
        public T b() throws IllegalAccessException, InvocationTargetException {
            return (T) this.f59254a.invoke(null, this.f59255b, Object.class);
        }

        public String toString() {
            return this.f59255b.getName();
        }
    }

    b() {
    }

    public static <T> b<T> a(Class<?> cls) {
        try {
            try {
                try {
                    try {
                        Constructor<?> declaredConstructor = cls.getDeclaredConstructor(null);
                        declaredConstructor.setAccessible(true);
                        return new a(declaredConstructor, cls);
                    } catch (Exception unused) {
                        throw new IllegalArgumentException("cannot construct instances of " + cls.getName());
                    }
                } catch (NoSuchMethodException unused2) {
                    Class<?> cls2 = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls2.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    return new C0917b(cls2.getMethod("allocateInstance", Class.class), declaredField.get(null), cls);
                }
            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused3) {
                Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                declaredMethod.setAccessible(true);
                int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                declaredMethod2.setAccessible(true);
                return new c(declaredMethod2, cls, iIntValue);
            } catch (IllegalAccessException unused4) {
                throw new AssertionError();
            }
        } catch (IllegalAccessException unused5) {
            throw new AssertionError();
        } catch (NoSuchMethodException unused6) {
            Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
            declaredMethod3.setAccessible(true);
            return new d(declaredMethod3, cls);
        } catch (InvocationTargetException e11) {
            throw q10.c.s(e11);
        }
    }

    abstract T b() throws IllegalAccessException, InstantiationException, InvocationTargetException;
}
