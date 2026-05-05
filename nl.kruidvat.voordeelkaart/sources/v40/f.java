package v40;

import com.adjust.sdk.Constants;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r0;
import kotlin.jvm.internal.o0;
import t50.b;

/* JADX INFO: compiled from: reflectClassUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<g40.d<? extends Object>> f80065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Class<? extends Object>, Class<? extends Object>> f80066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<Class<? extends Object>, Class<? extends Object>> f80067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<Class<? extends l30.i<?>>, Integer> f80068d;

    static {
        int i11 = 0;
        List<g40.d<? extends Object>> listQ = kotlin.collections.u.q(o0.c(Boolean.TYPE), o0.c(Byte.TYPE), o0.c(Character.TYPE), o0.c(Double.TYPE), o0.c(Float.TYPE), o0.c(Integer.TYPE), o0.c(Long.TYPE), o0.c(Short.TYPE));
        f80065a = listQ;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listQ, 10));
        Iterator<T> it = listQ.iterator();
        while (it.hasNext()) {
            g40.d dVar = (g40.d) it.next();
            arrayList.add(l30.z.a(y30.a.c(dVar), y30.a.d(dVar)));
        }
        f80066b = r0.s(arrayList);
        List<g40.d<? extends Object>> list = f80065a;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            g40.d dVar2 = (g40.d) it2.next();
            arrayList2.add(l30.z.a(y30.a.d(dVar2), y30.a.c(dVar2)));
        }
        f80067c = r0.s(arrayList2);
        List listQ2 = kotlin.collections.u.q(z30.a.class, z30.l.class, z30.p.class, z30.q.class, z30.r.class, z30.s.class, z30.t.class, z30.u.class, z30.v.class, z30.w.class, z30.b.class, z30.c.class, z30.d.class, z30.e.class, z30.f.class, z30.g.class, z30.h.class, z30.i.class, z30.j.class, z30.k.class, z30.m.class, z30.n.class, z30.o.class);
        ArrayList arrayList3 = new ArrayList(kotlin.collections.u.y(listQ2, 10));
        for (Object obj : listQ2) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            arrayList3.add(l30.z.a((Class) obj, Integer.valueOf(i11)));
            i11 = i12;
        }
        f80068d = r0.s(arrayList3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParameterizedType a(ParameterizedType it) {
        kotlin.jvm.internal.s.i(it, "it");
        Type ownerType = it.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            return (ParameterizedType) ownerType;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w60.h b(ParameterizedType it) {
        kotlin.jvm.internal.s.i(it, "it");
        Type[] actualTypeArguments = it.getActualTypeArguments();
        kotlin.jvm.internal.s.h(actualTypeArguments, "getActualTypeArguments(...)");
        return kotlin.collections.n.Y(actualTypeArguments);
    }

    public static final t50.b e(Class<?> cls) {
        t50.b bVarE;
        kotlin.jvm.internal.s.i(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + cls);
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + cls);
        }
        if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null) {
            String simpleName = cls.getSimpleName();
            kotlin.jvm.internal.s.h(simpleName, "getSimpleName(...)");
            if (simpleName.length() != 0) {
                Class<?> declaringClass = cls.getDeclaringClass();
                if (declaringClass != null && (bVarE = e(declaringClass)) != null) {
                    t50.f fVarI = t50.f.i(cls.getSimpleName());
                    kotlin.jvm.internal.s.h(fVarI, "identifier(...)");
                    t50.b bVarD = bVarE.d(fVarI);
                    if (bVarD != null) {
                        return bVarD;
                    }
                }
                b.a aVar = t50.b.f71088d;
                String name = cls.getName();
                kotlin.jvm.internal.s.h(name, "getName(...)");
                return aVar.c(new t50.c(name));
            }
        }
        String name2 = cls.getName();
        kotlin.jvm.internal.s.h(name2, "getName(...)");
        t50.c cVar = new t50.c(name2);
        return new t50.b(cVar.d(), t50.c.f71092c.a(cVar.f()), true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String f(Class<?> cls) {
        kotlin.jvm.internal.s.i(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String name = cls.getName();
                kotlin.jvm.internal.s.h(name, "getName(...)");
                return x60.r.O(name, com.modiface.mfecommon.utils.h.f20778d, '/', false, 4, null);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append('L');
            String name2 = cls.getName();
            kotlin.jvm.internal.s.h(name2, "getName(...)");
            sb2.append(x60.r.O(name2, com.modiface.mfecommon.utils.h.f20778d, '/', false, 4, null));
            sb2.append(';');
            return sb2.toString();
        }
        String name3 = cls.getName();
        switch (name3.hashCode()) {
            case -1325958191:
                if (name3.equals("double")) {
                    return m20.a.f49006c;
                }
                break;
            case 104431:
                if (name3.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name3.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name3.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name3.equals(Constants.LONG)) {
                    return "J";
                }
                break;
            case 3625364:
                if (name3.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name3.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name3.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name3.equals("short")) {
                    return m20.a.f49005b;
                }
                break;
        }
        throw new IllegalArgumentException("Unsupported primitive type: " + cls);
    }

    public static final Integer g(Class<?> cls) {
        kotlin.jvm.internal.s.i(cls, "<this>");
        return f80068d.get(cls);
    }

    public static final List<Type> h(Type type) {
        kotlin.jvm.internal.s.i(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return kotlin.collections.u.n();
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return w60.k.Z(w60.k.L(w60.k.n(type, d.f80061a), e.f80063a));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        kotlin.jvm.internal.s.h(actualTypeArguments, "getActualTypeArguments(...)");
        return kotlin.collections.n.i1(actualTypeArguments);
    }

    public static final Class<?> i(Class<?> cls) {
        kotlin.jvm.internal.s.i(cls, "<this>");
        return f80066b.get(cls);
    }

    public static final ClassLoader j(Class<?> cls) {
        kotlin.jvm.internal.s.i(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        kotlin.jvm.internal.s.h(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }

    public static final Class<?> k(Class<?> cls) {
        kotlin.jvm.internal.s.i(cls, "<this>");
        return f80067c.get(cls);
    }

    public static final boolean l(Class<?> cls) {
        kotlin.jvm.internal.s.i(cls, "<this>");
        return Enum.class.isAssignableFrom(cls);
    }
}
