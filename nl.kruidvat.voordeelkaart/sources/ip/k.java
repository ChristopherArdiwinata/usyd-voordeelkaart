package ip;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: EnumResolver.java */
/* JADX INFO: loaded from: classes4.dex */
public class k implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Class<Enum<?>> f39935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Enum<?>[] f39936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashMap<String, Enum<?>> f39937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Enum<?> f39938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final boolean f39939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final boolean f39940f;

    protected k(Class<Enum<?>> cls, Enum<?>[] enumArr, HashMap<String, Enum<?>> map, Enum<?> r42, boolean z11, boolean z12) {
        this.f39935a = cls;
        this.f39936b = enumArr;
        this.f39937c = map;
        this.f39938d = r42;
        this.f39939e = z11;
        this.f39940f = z12;
    }

    protected static k a(ro.f fVar, Class<?> cls) {
        ro.b bVarG = fVar.g();
        boolean zE = fVar.E(ro.q.ACCEPT_CASE_INSENSITIVE_ENUMS);
        Class<Enum<?>> clsF = f(cls);
        Enum<?>[] enumArrG = g(cls);
        String[] strArrP = bVarG.p(clsF, enumArrG, new String[enumArrG.length]);
        String[][] strArr = new String[strArrP.length][];
        bVarG.n(clsF, enumArrG, strArr);
        HashMap map = new HashMap();
        int length = enumArrG.length;
        for (int i11 = 0; i11 < length; i11++) {
            Enum<?> r82 = enumArrG[i11];
            String strName = strArrP[i11];
            if (strName == null) {
                strName = r82.name();
            }
            map.put(strName, r82);
            String[] strArr2 = strArr[i11];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    map.putIfAbsent(str, r82);
                }
            }
        }
        return new k(clsF, enumArrG, map, h(bVarG, clsF), zE, false);
    }

    private static k b(ro.f fVar, Class<?> cls, ro.i iVar) {
        ro.b bVarG = fVar.g();
        boolean zE = fVar.E(ro.q.ACCEPT_CASE_INSENSITIVE_ENUMS);
        Class<Enum<?>> clsF = f(cls);
        Enum<?>[] enumArrG = g(cls);
        HashMap map = new HashMap();
        int length = enumArrG.length;
        while (true) {
            length--;
            if (length < 0) {
                return new k(clsF, enumArrG, map, h(bVarG, clsF), zE, false);
            }
            Enum<?> r102 = enumArrG[length];
            map.put(iVar.a(r102.name()), r102);
        }
    }

    private static k c(ro.f fVar, Class<Enum<?>> cls) {
        ro.b bVarG = fVar.g();
        boolean zE = fVar.E(ro.q.ACCEPT_CASE_INSENSITIVE_ENUMS);
        Class<Enum<?>> clsF = f(cls);
        Enum<?>[] enumArrG = g(cls);
        HashMap map = new HashMap();
        int length = enumArrG.length;
        while (true) {
            length--;
            if (length < 0) {
                return new k(clsF, enumArrG, map, h(bVarG, clsF), zE, false);
            }
            map.put(String.valueOf(length), enumArrG[length]);
        }
    }

    protected static k d(ro.f fVar, Class<?> cls, yo.k kVar) {
        ro.b bVarG = fVar.g();
        boolean zE = fVar.E(ro.q.ACCEPT_CASE_INSENSITIVE_ENUMS);
        Class<Enum<?>> clsF = f(cls);
        Enum<?>[] enumArrG = g(cls);
        HashMap map = new HashMap();
        int length = enumArrG.length;
        while (true) {
            length--;
            if (length < 0) {
                return new k(clsF, enumArrG, map, h(bVarG, clsF), zE, j(kVar.e()));
            }
            Enum<?> r102 = enumArrG[length];
            try {
                Object objN = kVar.n(r102);
                if (objN != null) {
                    map.put(objN.toString(), r102);
                }
            } catch (Exception e11) {
                throw new IllegalArgumentException("Failed to access @JsonValue of Enum value " + r102 + ": " + e11.getMessage());
            }
        }
    }

    protected static k e(ro.f fVar, Class<?> cls) {
        ro.b bVarG = fVar.g();
        boolean zE = fVar.E(ro.q.ACCEPT_CASE_INSENSITIVE_ENUMS);
        Class<Enum<?>> clsF = f(cls);
        Enum<?>[] enumArrG = g(cls);
        HashMap map = new HashMap();
        String[][] strArr = new String[enumArrG.length][];
        if (bVarG != null) {
            bVarG.n(clsF, enumArrG, strArr);
        }
        int length = enumArrG.length;
        while (true) {
            length--;
            if (length < 0) {
                return new k(clsF, enumArrG, map, h(bVarG, clsF), zE, false);
            }
            Enum<?> r12 = enumArrG[length];
            map.put(r12.toString(), r12);
            String[] strArr2 = strArr[length];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    map.putIfAbsent(str, r12);
                }
            }
        }
    }

    protected static Enum<?>[] g(Class<?> cls) {
        Enum<?>[] enumConstants = f(cls).getEnumConstants();
        if (enumConstants != null) {
            return enumConstants;
        }
        throw new IllegalArgumentException("No enum constants for class " + cls.getName());
    }

    protected static Enum<?> h(ro.b bVar, Class<?> cls) {
        if (bVar != null) {
            return bVar.j(f(cls));
        }
        return null;
    }

    protected static boolean j(Class<?> cls) {
        if (cls.isPrimitive()) {
            cls = h.p0(cls);
        }
        return cls == Long.class || cls == Integer.class || cls == Short.class || cls == Byte.class;
    }

    public static k k(ro.f fVar, Class<?> cls) {
        return a(fVar, cls);
    }

    public static k m(ro.f fVar, Class<?> cls, ro.i iVar) {
        return b(fVar, cls, iVar);
    }

    public static k n(ro.f fVar, Class<Enum<?>> cls) {
        return c(fVar, cls);
    }

    public static k o(ro.f fVar, Class<?> cls, yo.k kVar) {
        return d(fVar, cls, kVar);
    }

    public static k p(ro.f fVar, Class<?> cls) {
        return e(fVar, cls);
    }

    protected Enum<?> i(String str) {
        for (Map.Entry<String, Enum<?>> entry : this.f39937c.entrySet()) {
            if (str.equalsIgnoreCase(entry.getKey())) {
                return entry.getValue();
            }
        }
        return null;
    }

    public i l() {
        return i.b(this.f39937c);
    }

    public Enum<?> q(String str) {
        Enum<?> r02 = this.f39937c.get(str);
        return (r02 == null && this.f39939e) ? i(str) : r02;
    }

    public Enum<?> r() {
        return this.f39938d;
    }

    public Class<Enum<?>> s() {
        return this.f39935a;
    }

    public Collection<String> t() {
        return this.f39937c.keySet();
    }

    public Enum<?>[] u() {
        return this.f39936b;
    }

    public boolean v() {
        return this.f39940f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected static Class<Enum<?>> f(Class<?> cls) {
        return cls;
    }
}
