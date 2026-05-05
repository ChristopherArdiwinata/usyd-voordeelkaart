package kotlin.jvm.internal;

import a40.e;
import com.adyen.checkout.components.core.Address;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: TypeIntrinsics.java */
/* JADX INFO: loaded from: classes5.dex */
public class u0 {
    public static Collection a(Object obj) {
        if ((obj instanceof a40.a) && !(obj instanceof a40.b)) {
            t(obj, "kotlin.collections.MutableCollection");
        }
        return g(obj);
    }

    public static Iterable b(Object obj) {
        if ((obj instanceof a40.a) && !(obj instanceof a40.c)) {
            t(obj, "kotlin.collections.MutableIterable");
        }
        return h(obj);
    }

    public static List c(Object obj) {
        if ((obj instanceof a40.a) && !(obj instanceof a40.d)) {
            t(obj, "kotlin.collections.MutableList");
        }
        return i(obj);
    }

    public static Map d(Object obj) {
        if ((obj instanceof a40.a) && !(obj instanceof a40.e)) {
            t(obj, "kotlin.collections.MutableMap");
        }
        return j(obj);
    }

    public static Set e(Object obj) {
        if ((obj instanceof a40.a) && !(obj instanceof a40.f)) {
            t(obj, "kotlin.collections.MutableSet");
        }
        return k(obj);
    }

    public static Object f(Object obj, int i11) {
        if (obj != null && !m(obj, i11)) {
            t(obj, "kotlin.jvm.functions.Function" + i11);
        }
        return obj;
    }

    public static Collection g(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e11) {
            throw s(e11);
        }
    }

    public static Iterable h(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e11) {
            throw s(e11);
        }
    }

    public static List i(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e11) {
            throw s(e11);
        }
    }

    public static Map j(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e11) {
            throw s(e11);
        }
    }

    public static Set k(Object obj) {
        try {
            return (Set) obj;
        } catch (ClassCastException e11) {
            throw s(e11);
        }
    }

    public static int l(Object obj) {
        if (obj instanceof n) {
            return ((n) obj).getArity();
        }
        if (obj instanceof z30.a) {
            return 0;
        }
        if (obj instanceof z30.l) {
            return 1;
        }
        if (obj instanceof z30.p) {
            return 2;
        }
        if (obj instanceof z30.q) {
            return 3;
        }
        if (obj instanceof z30.r) {
            return 4;
        }
        if (obj instanceof z30.s) {
            return 5;
        }
        if (obj instanceof z30.t) {
            return 6;
        }
        if (obj instanceof z30.u) {
            return 7;
        }
        if (obj instanceof z30.v) {
            return 8;
        }
        if (obj instanceof z30.w) {
            return 9;
        }
        if (obj instanceof z30.b) {
            return 10;
        }
        if (obj instanceof z30.c) {
            return 11;
        }
        if (obj instanceof z30.d) {
            return 12;
        }
        if (obj instanceof z30.e) {
            return 13;
        }
        if (obj instanceof z30.f) {
            return 14;
        }
        if (obj instanceof z30.g) {
            return 15;
        }
        if (obj instanceof z30.h) {
            return 16;
        }
        if (obj instanceof z30.i) {
            return 17;
        }
        if (obj instanceof z30.j) {
            return 18;
        }
        if (obj instanceof z30.k) {
            return 19;
        }
        if (obj instanceof z30.m) {
            return 20;
        }
        if (obj instanceof z30.n) {
            return 21;
        }
        return obj instanceof z30.o ? 22 : -1;
    }

    public static boolean m(Object obj, int i11) {
        return (obj instanceof l30.i) && l(obj) == i11;
    }

    public static boolean n(Object obj) {
        if (obj instanceof List) {
            return !(obj instanceof a40.a) || (obj instanceof a40.d);
        }
        return false;
    }

    public static boolean o(Object obj) {
        if (obj instanceof Map) {
            return !(obj instanceof a40.a) || (obj instanceof a40.e);
        }
        return false;
    }

    public static boolean p(Object obj) {
        if (obj instanceof Map.Entry) {
            return !(obj instanceof a40.a) || (obj instanceof e.a);
        }
        return false;
    }

    public static boolean q(Object obj) {
        if (obj instanceof Set) {
            return !(obj instanceof a40.a) || (obj instanceof a40.f);
        }
        return false;
    }

    private static <T extends Throwable> T r(T t11) {
        return (T) s.p(t11, u0.class.getName());
    }

    public static ClassCastException s(ClassCastException classCastException) {
        throw ((ClassCastException) r(classCastException));
    }

    public static void t(Object obj, String str) {
        u((obj == null ? Address.ADDRESS_NULL_PLACEHOLDER : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void u(String str) {
        throw s(new ClassCastException(str));
    }
}
