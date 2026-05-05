package androidx.view;

import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: renamed from: androidx.lifecycle.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Lifecycling.jvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\b2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\u00112\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u001e\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0004\u0012\u00020\u00110\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR2\u0010 \u001a \u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\b0\u001f0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001d¨\u0006!"}, d2 = {"Landroidx/lifecycle/e0;", "", "<init>", "()V", "object", "Landroidx/lifecycle/v;", "f", "(Ljava/lang/Object;)Landroidx/lifecycle/v;", "Ljava/lang/reflect/Constructor;", "Landroidx/lifecycle/p;", "constructor", "a", "(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)Landroidx/lifecycle/p;", "Ljava/lang/Class;", "klass", "b", "(Ljava/lang/Class;)Ljava/lang/reflect/Constructor;", "", "d", "(Ljava/lang/Class;)I", "g", "", "e", "(Ljava/lang/Class;)Z", "", "className", "c", "(Ljava/lang/String;)Ljava/lang/String;", "", "Ljava/util/Map;", "callbackCache", "", "classToAdapters", "lifecycle-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1394e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1394e0 f7633a = new C1394e0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final Map<Class<?>, Integer> callbackCache = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final Map<Class<?>, List<Constructor<? extends InterfaceC1409p>>> classToAdapters = new HashMap();

    private C1394e0() {
    }

    private final InterfaceC1409p a(Constructor<? extends InterfaceC1409p> constructor, Object object) {
        try {
            InterfaceC1409p interfaceC1409pNewInstance = constructor.newInstance(object);
            s.f(interfaceC1409pNewInstance);
            return interfaceC1409pNewInstance;
        } catch (IllegalAccessException e11) {
            throw new RuntimeException(e11);
        } catch (InstantiationException e12) {
            throw new RuntimeException(e12);
        } catch (InvocationTargetException e13) {
            throw new RuntimeException(e13);
        }
    }

    private final Constructor<? extends InterfaceC1409p> b(Class<?> klass) {
        try {
            Package r02 = klass.getPackage();
            String canonicalName = klass.getCanonicalName();
            String name = r02 != null ? r02.getName() : "";
            s.f(name);
            if (name.length() != 0) {
                s.f(canonicalName);
                canonicalName = canonicalName.substring(name.length() + 1);
                s.h(canonicalName, "substring(...)");
            }
            s.f(canonicalName);
            String strC = c(canonicalName);
            if (name.length() != 0) {
                strC = name + h.f20778d + strC;
            }
            Class<?> cls = Class.forName(strC);
            s.g(cls, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor declaredConstructor = cls.getDeclaredConstructor(klass);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e11) {
            throw new RuntimeException(e11);
        }
    }

    public static final String c(String className) {
        s.i(className, "className");
        return r.P(className, ".", "_", false, 4, null) + "_LifecycleAdapter";
    }

    private final int d(Class<?> klass) {
        Map<Class<?>, Integer> map = callbackCache;
        Integer num = map.get(klass);
        if (num != null) {
            return num.intValue();
        }
        int iG = g(klass);
        map.put(klass, Integer.valueOf(iG));
        return iG;
    }

    private final boolean e(Class<?> klass) {
        return klass != null && InterfaceC1417x.class.isAssignableFrom(klass);
    }

    public static final InterfaceC1415v f(Object object) {
        s.i(object, "object");
        boolean z11 = object instanceof InterfaceC1415v;
        boolean z12 = object instanceof InterfaceC1403j;
        if (z11 && z12) {
            return new C1404k((InterfaceC1403j) object, (InterfaceC1415v) object);
        }
        if (z12) {
            return new C1404k((InterfaceC1403j) object, null);
        }
        if (z11) {
            return (InterfaceC1415v) object;
        }
        Class<?> cls = object.getClass();
        C1394e0 c1394e0 = f7633a;
        if (c1394e0.d(cls) != 2) {
            return new p0(object);
        }
        List<Constructor<? extends InterfaceC1409p>> list = classToAdapters.get(cls);
        s.f(list);
        List<Constructor<? extends InterfaceC1409p>> list2 = list;
        if (list2.size() == 1) {
            return new c1(c1394e0.a(list2.get(0), object));
        }
        int size = list2.size();
        InterfaceC1409p[] interfaceC1409pArr = new InterfaceC1409p[size];
        for (int i11 = 0; i11 < size; i11++) {
            interfaceC1409pArr[i11] = f7633a.a(list2.get(i11), object);
        }
        return new C1395f(interfaceC1409pArr);
    }

    private final int g(Class<?> klass) {
        ArrayList arrayList;
        if (klass.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends InterfaceC1409p> constructorB = b(klass);
        if (constructorB != null) {
            classToAdapters.put(klass, u.e(constructorB));
            return 2;
        }
        if (C1393e.f7626c.d(klass)) {
            return 1;
        }
        Class<? super Object> superclass = klass.getSuperclass();
        if (e(superclass)) {
            s.f(superclass);
            if (d(superclass) == 1) {
                return 1;
            }
            List<Constructor<? extends InterfaceC1409p>> list = classToAdapters.get(superclass);
            s.f(list);
            arrayList = new ArrayList(list);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = klass.getInterfaces();
        s.h(interfaces, "getInterfaces(...)");
        for (Class<?> cls : interfaces) {
            if (e(cls)) {
                s.f(cls);
                if (d(cls) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                List<Constructor<? extends InterfaceC1409p>> list2 = classToAdapters.get(cls);
                s.f(list2);
                arrayList.addAll(list2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        classToAdapters.put(klass, arrayList);
        return 2;
    }
}
