package hp;

import com.adjust.sdk.Constants;
import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: TypeFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class p implements Serializable {
    protected static final m A;
    protected static final m B;
    protected static final m C;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ro.k[] f35608e = new ro.k[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final p f35609f = new p();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static final o f35610g = o.i();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Class<?> f35611h = String.class;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Class<?> f35612i = Object.class;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Class<?> f35613j = Comparable.class;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Class<?> f35614k = Enum.class;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Class<?> f35615l = ro.m.class;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Class<?> f35616m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Class<?> f35617n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Class<?> f35618o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected static final m f35619p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected static final m f35620q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected static final m f35621r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected static final m f35622x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected static final m f35623y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ip.r<Object, ro.k> f35624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final q[] f35625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final r f35626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ClassLoader f35627d;

    static {
        Class<?> cls = Boolean.TYPE;
        f35616m = cls;
        Class<?> cls2 = Integer.TYPE;
        f35617n = cls2;
        Class<?> cls3 = Long.TYPE;
        f35618o = cls3;
        f35619p = new m(cls);
        f35620q = new m(cls2);
        f35621r = new m(cls3);
        f35622x = new m(String.class);
        f35623y = new m(Object.class);
        A = new m(Comparable.class);
        B = new m(Enum.class);
        C = new m(ro.m.class);
    }

    private p() {
        this(null);
    }

    public static p J() {
        return f35609f;
    }

    public static ro.k P() {
        return J().u();
    }

    private o b(ro.k kVar, int i11, Class<?> cls, boolean z11) {
        j[] jVarArr = new j[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            jVarArr[i12] = new j(i12);
        }
        ro.k kVarI = i(null, cls, o.e(cls, jVarArr)).i(kVar.q());
        if (kVarI == null) {
            throw new IllegalArgumentException(String.format("Internal error: unable to locate supertype (%s) from resolved subtype %s", kVar.q().getName(), cls.getName()));
        }
        String strT = t(kVar, kVarI);
        if (strT == null || z11) {
            ro.k[] kVarArr = new ro.k[i11];
            for (int i13 = 0; i13 < i11; i13++) {
                ro.k kVarD0 = jVarArr[i13].d0();
                if (kVarD0 == null) {
                    kVarD0 = P();
                }
                kVarArr[i13] = kVarD0;
            }
            return o.e(cls, kVarArr);
        }
        throw new IllegalArgumentException("Failed to specialize base type " + kVar.e() + " as " + cls.getName() + ", problem: " + strT);
    }

    private ro.k c(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr) {
        ro.k kVarU;
        List<ro.k> listL = oVar.l();
        if (listL.isEmpty()) {
            kVarU = u();
        } else {
            if (listL.size() != 1) {
                throw new IllegalArgumentException("Strange Collection type " + cls.getName() + ": cannot determine type parameters");
            }
            kVarU = listL.get(0);
        }
        return e.h0(cls, oVar, kVar, kVarArr, kVarU);
    }

    private ro.k o(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr) {
        ro.k kVarU;
        o oVar2;
        ro.k kVar2;
        ro.k[] kVarArr2;
        ro.k kVar3;
        ro.k kVar4;
        Class<?> cls2;
        if (cls == Properties.class) {
            kVarU = f35622x;
        } else {
            List<ro.k> listL = oVar.l();
            int size = listL.size();
            if (size != 0) {
                if (size != 2) {
                    throw new IllegalArgumentException(String.format("Strange Map type %s with %d type parameter%s (%s), can not resolve", ip.h.Y(cls), Integer.valueOf(size), size == 1 ? "" : "s", oVar));
                }
                ro.k kVar5 = listL.get(0);
                oVar2 = oVar;
                kVar2 = kVar;
                kVarArr2 = kVarArr;
                kVar3 = listL.get(1);
                kVar4 = kVar5;
                cls2 = cls;
                return i.j0(cls2, oVar2, kVar2, kVarArr2, kVar4, kVar3);
            }
            kVarU = u();
        }
        cls2 = cls;
        oVar2 = oVar;
        kVar2 = kVar;
        kVarArr2 = kVarArr;
        kVar4 = kVarU;
        kVar3 = kVar4;
        return i.j0(cls2, oVar2, kVar2, kVarArr2, kVar4, kVar3);
    }

    private ro.k q(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr) {
        ro.k kVarU;
        List<ro.k> listL = oVar.l();
        if (listL.isEmpty()) {
            kVarU = u();
        } else {
            if (listL.size() != 1) {
                throw new IllegalArgumentException("Strange Reference type " + cls.getName() + ": cannot determine type parameters");
            }
            kVarU = listL.get(0);
        }
        return k.h0(cls, oVar, kVar, kVarArr, kVarU);
    }

    private String t(ro.k kVar, ro.k kVar2) throws IllegalArgumentException {
        List<ro.k> listL = kVar.j().l();
        List<ro.k> listL2 = kVar2.j().l();
        int size = listL2.size();
        int size2 = listL.size();
        int i11 = 0;
        while (i11 < size2) {
            ro.k kVar3 = listL.get(i11);
            ro.k kVarP = i11 < size ? listL2.get(i11) : P();
            if (!v(kVar3, kVarP) && !kVar3.z(Object.class) && ((i11 != 0 || !kVar.K() || !kVarP.z(Object.class)) && (!kVar3.I() || !kVar3.P(kVarP.q())))) {
                return String.format("Type parameter #%d/%d differs; can not specialize %s with %s", Integer.valueOf(i11 + 1), Integer.valueOf(size2), kVar3.e(), kVarP.e());
            }
            i11++;
        }
        return null;
    }

    private boolean v(ro.k kVar, ro.k kVar2) {
        if (kVar2 instanceof j) {
            ((j) kVar2).e0(kVar);
            return true;
        }
        if (kVar.q() != kVar2.q()) {
            return false;
        }
        List<ro.k> listL = kVar.j().l();
        List<ro.k> listL2 = kVar2.j().l();
        int size = listL.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!v(listL.get(i11), listL2.get(i11))) {
                return false;
            }
        }
        return true;
    }

    public e A(Class<? extends Collection> cls, ro.k kVar) {
        o oVarG = o.g(cls, kVar);
        e eVar = (e) i(null, cls, oVarG);
        if (oVarG.o() && kVar != null) {
            ro.k kVarK = eVar.i(Collection.class).k();
            if (!kVarK.equals(kVar)) {
                throw new IllegalArgumentException(String.format("Non-generic Collection class %s did not resolve to something with element type %s but %s ", ip.h.Y(cls), kVar, kVarK));
            }
        }
        return eVar;
    }

    public ro.k B(String str) throws IllegalArgumentException {
        return this.f35626c.c(str);
    }

    public ro.k C(ro.k kVar, Class<?> cls) {
        Class<?> clsQ = kVar.q();
        if (clsQ == cls) {
            return kVar;
        }
        ro.k kVarI = kVar.i(cls);
        if (kVarI != null) {
            return kVarI;
        }
        if (cls.isAssignableFrom(clsQ)) {
            throw new IllegalArgumentException(String.format("Internal error: class %s not included as super-type for %s", cls.getName(), kVar));
        }
        throw new IllegalArgumentException(String.format("Class %s not a super-type of %s", cls.getName(), kVar));
    }

    public i D(Class<? extends Map> cls, Class<?> cls2, Class<?> cls3) {
        ro.k kVarI;
        ro.k kVarI2;
        if (cls == Properties.class) {
            kVarI = f35622x;
            kVarI2 = kVarI;
        } else {
            o oVar = f35610g;
            kVarI = i(null, cls2, oVar);
            kVarI2 = i(null, cls3, oVar);
        }
        return E(cls, kVarI, kVarI2);
    }

    public i E(Class<? extends Map> cls, ro.k kVar, ro.k kVar2) {
        o oVarH = o.h(cls, new ro.k[]{kVar, kVar2});
        i iVar = (i) i(null, cls, oVarH);
        if (oVarH.o()) {
            ro.k kVarI = iVar.i(Map.class);
            ro.k kVarP = kVarI.p();
            if (!kVarP.equals(kVar)) {
                throw new IllegalArgumentException(String.format("Non-generic Map class %s did not resolve to something with key type %s but %s ", ip.h.Y(cls), kVar, kVarP));
            }
            ro.k kVarK = kVarI.k();
            if (!kVarK.equals(kVar2)) {
                throw new IllegalArgumentException(String.format("Non-generic Map class %s did not resolve to something with value type %s but %s ", ip.h.Y(cls), kVar2, kVarK));
            }
        }
        return iVar;
    }

    public ro.k F(Class<?> cls, o oVar) {
        return a(cls, i(null, cls, oVar));
    }

    public ro.k G(ro.k kVar, Class<?> cls) throws IllegalArgumentException {
        return H(kVar, cls, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0060, code lost:
    
        if (r0 == java.util.EnumSet.class) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ro.k H(ro.k r4, java.lang.Class<?> r5, boolean r6) throws java.lang.IllegalArgumentException {
        /*
            r3 = this;
            java.lang.Class r0 = r4.q()
            if (r0 != r5) goto L7
            goto L62
        L7:
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            r2 = 0
            if (r0 != r1) goto L14
            hp.o r6 = hp.p.f35610g
            ro.k r5 = r3.i(r2, r5, r6)
            goto L97
        L14:
            boolean r1 = r0.isAssignableFrom(r5)
            if (r1 == 0) goto L9c
            boolean r1 = r4.E()
            if (r1 == 0) goto L70
            boolean r1 = r4.K()
            if (r1 == 0) goto L47
            java.lang.Class<java.util.HashMap> r0 = java.util.HashMap.class
            if (r5 == r0) goto L36
            java.lang.Class<java.util.LinkedHashMap> r0 = java.util.LinkedHashMap.class
            if (r5 == r0) goto L36
            java.lang.Class<java.util.EnumMap> r0 = java.util.EnumMap.class
            if (r5 == r0) goto L36
            java.lang.Class<java.util.TreeMap> r0 = java.util.TreeMap.class
            if (r5 != r0) goto L70
        L36:
            ro.k r6 = r4.p()
            ro.k r0 = r4.k()
            hp.o r6 = hp.o.d(r5, r6, r0)
            ro.k r5 = r3.i(r2, r5, r6)
            goto L97
        L47:
            boolean r1 = r4.C()
            if (r1 == 0) goto L70
            java.lang.Class<java.util.ArrayList> r1 = java.util.ArrayList.class
            if (r5 == r1) goto L63
            java.lang.Class<java.util.LinkedList> r1 = java.util.LinkedList.class
            if (r5 == r1) goto L63
            java.lang.Class<java.util.HashSet> r1 = java.util.HashSet.class
            if (r5 == r1) goto L63
            java.lang.Class<java.util.TreeSet> r1 = java.util.TreeSet.class
            if (r5 != r1) goto L5e
            goto L63
        L5e:
            java.lang.Class<java.util.EnumSet> r1 = java.util.EnumSet.class
            if (r0 != r1) goto L70
        L62:
            return r4
        L63:
            ro.k r6 = r4.k()
            hp.o r6 = hp.o.c(r5, r6)
            ro.k r5 = r3.i(r2, r5, r6)
            goto L97
        L70:
            hp.o r0 = r4.j()
            boolean r0 = r0.o()
            if (r0 == 0) goto L81
            hp.o r6 = hp.p.f35610g
            ro.k r5 = r3.i(r2, r5, r6)
            goto L97
        L81:
            java.lang.reflect.TypeVariable[] r0 = r5.getTypeParameters()
            int r0 = r0.length
            if (r0 != 0) goto L8f
            hp.o r6 = hp.p.f35610g
            ro.k r5 = r3.i(r2, r5, r6)
            goto L97
        L8f:
            hp.o r6 = r3.b(r4, r0, r5, r6)
            ro.k r5 = r3.i(r2, r5, r6)
        L97:
            ro.k r4 = r5.V(r4)
            return r4
        L9c:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = ip.h.Y(r5)
            java.lang.String r4 = ip.h.G(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r5, r4}
            java.lang.String r5 = "Class %s not subtype of %s"
            java.lang.String r4 = java.lang.String.format(r5, r4)
            r6.<init>(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: hp.p.H(ro.k, java.lang.Class, boolean):ro.k");
    }

    public ro.k I(Type type) {
        return g(null, type, f35610g);
    }

    public Class<?> K(String str) throws ClassNotFoundException {
        Throwable thF;
        Class<?> clsE;
        if (str.indexOf(46) < 0 && (clsE = e(str)) != null) {
            return clsE;
        }
        ClassLoader classLoaderM = M();
        if (classLoaderM == null) {
            classLoaderM = Thread.currentThread().getContextClassLoader();
        }
        if (classLoaderM != null) {
            try {
                return y(str, true, classLoaderM);
            } catch (Exception e11) {
                thF = ip.h.F(e11);
            }
        } else {
            thF = null;
        }
        try {
            return x(str);
        } catch (Exception e12) {
            if (thF == null) {
                thF = ip.h.F(e12);
            }
            ip.h.k0(thF);
            throw new ClassNotFoundException(thF.getMessage(), thF);
        }
    }

    public ro.k[] L(ro.k kVar, Class<?> cls) {
        ro.k kVarI = kVar.i(cls);
        return kVarI == null ? f35608e : kVarI.j().q();
    }

    public ClassLoader M() {
        return this.f35627d;
    }

    public ro.k N(Type type, o oVar) {
        return g(null, type, oVar);
    }

    @Deprecated
    public ro.k O(Class<?> cls) {
        return d(cls, f35610g, null, null);
    }

    protected ro.k a(Type type, ro.k kVar) {
        if (this.f35625b == null) {
            return kVar;
        }
        kVar.j();
        q[] qVarArr = this.f35625b;
        if (qVarArr.length <= 0) {
            return kVar;
        }
        q qVar = qVarArr[0];
        throw null;
    }

    protected ro.k d(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr) {
        ro.k kVarF;
        return (!oVar.o() || (kVarF = f(cls)) == null) ? p(cls, oVar, kVar, kVarArr) : kVarF;
    }

    protected Class<?> e(String str) {
        if ("int".equals(str)) {
            return Integer.TYPE;
        }
        if (Constants.LONG.equals(str)) {
            return Long.TYPE;
        }
        if ("float".equals(str)) {
            return Float.TYPE;
        }
        if ("double".equals(str)) {
            return Double.TYPE;
        }
        if ("boolean".equals(str)) {
            return Boolean.TYPE;
        }
        if ("byte".equals(str)) {
            return Byte.TYPE;
        }
        if ("char".equals(str)) {
            return Character.TYPE;
        }
        if ("short".equals(str)) {
            return Short.TYPE;
        }
        if ("void".equals(str)) {
            return Void.TYPE;
        }
        return null;
    }

    protected ro.k f(Class<?> cls) {
        if (cls.isPrimitive()) {
            if (cls == f35616m) {
                return f35619p;
            }
            if (cls == f35617n) {
                return f35620q;
            }
            if (cls == f35618o) {
                return f35621r;
            }
            return null;
        }
        if (cls == f35611h) {
            return f35622x;
        }
        if (cls == f35612i) {
            return f35623y;
        }
        if (cls == f35615l) {
            return C;
        }
        return null;
    }

    protected ro.k g(c cVar, Type type, o oVar) {
        ro.k kVarN;
        if (type instanceof Class) {
            kVarN = i(cVar, (Class) type, f35610g);
        } else if (type instanceof ParameterizedType) {
            kVarN = j(cVar, (ParameterizedType) type, oVar);
        } else {
            if (type instanceof ro.k) {
                return (ro.k) type;
            }
            if (type instanceof GenericArrayType) {
                kVarN = h(cVar, (GenericArrayType) type, oVar);
            } else if (type instanceof TypeVariable) {
                kVarN = k(cVar, (TypeVariable) type, oVar);
            } else {
                if (!(type instanceof WildcardType)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Unrecognized Type: ");
                    sb2.append(type == null ? "[null]" : type.toString());
                    throw new IllegalArgumentException(sb2.toString());
                }
                kVarN = n(cVar, (WildcardType) type, oVar);
            }
        }
        return a(type, kVarN);
    }

    protected ro.k h(c cVar, GenericArrayType genericArrayType, o oVar) {
        return a.c0(g(cVar, genericArrayType.getGenericComponentType(), oVar), oVar);
    }

    protected ro.k i(c cVar, Class<?> cls, o oVar) {
        c cVarB;
        ro.k[] kVarArrS;
        Class<?> cls2;
        o oVar2;
        p pVar;
        ro.k kVarL;
        ro.k kVarF = f(cls);
        if (kVarF != null) {
            return kVarF;
        }
        Object objA = (oVar == null || oVar.o()) ? cls : oVar.a(cls);
        ro.k kVarR = null;
        ro.k kVarQ = objA == null ? null : this.f35624a.get(objA);
        if (kVarQ != null) {
            return kVarQ;
        }
        if (cVar == null) {
            cVarB = new c(cls);
        } else {
            c cVarC = cVar.c(cls);
            if (cVarC != null) {
                l lVar = new l(cls, f35610g);
                cVarC.a(lVar);
                return lVar;
            }
            cVarB = cVar.b(cls);
        }
        c cVar2 = cVarB;
        if (cls.isArray()) {
            kVarL = a.c0(g(cVar2, cls.getComponentType(), oVar), oVar);
            pVar = this;
        } else {
            if (cls.isInterface()) {
                kVarArrS = s(cVar2, cls, oVar);
            } else {
                kVarR = r(cVar2, cls, oVar);
                kVarArrS = s(cVar2, cls, oVar);
            }
            ro.k[] kVarArr = kVarArrS;
            ro.k kVar = kVarR;
            if (cls == Properties.class) {
                m mVar = f35622x;
                cls2 = cls;
                oVar2 = oVar;
                kVarQ = i.j0(cls2, oVar2, kVar, kVarArr, mVar, mVar);
            } else {
                cls2 = cls;
                oVar2 = oVar;
                if (kVar != null) {
                    kVarQ = kVar.Q(cls2, oVar2, kVar, kVarArr);
                }
            }
            pVar = this;
            if (kVarQ == null) {
                kVarL = pVar.l(cVar2, cls2, oVar2, kVar, kVarArr);
                pVar = this;
                if (kVarL == null && (kVarL = pVar.m(cVar2, cls2, oVar2, kVar, kVarArr)) == null) {
                    kVarL = p(cls2, oVar2, kVar, kVarArr);
                }
            } else {
                kVarL = kVarQ;
            }
        }
        cVar2.d(kVarL);
        if (objA != null && !kVarL.y()) {
            pVar.f35624a.putIfAbsent(objA, kVarL);
        }
        return kVarL;
    }

    protected ro.k j(c cVar, ParameterizedType parameterizedType, o oVar) {
        o oVarE;
        Class<?> cls = (Class) parameterizedType.getRawType();
        if (cls == f35614k) {
            return B;
        }
        if (cls == f35613j) {
            return A;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        int length = actualTypeArguments == null ? 0 : actualTypeArguments.length;
        if (length == 0) {
            oVarE = f35610g;
        } else {
            ro.k[] kVarArr = new ro.k[length];
            for (int i11 = 0; i11 < length; i11++) {
                kVarArr[i11] = g(cVar, actualTypeArguments[i11], oVar);
            }
            oVarE = o.e(cls, kVarArr);
        }
        return i(cVar, cls, oVarE);
    }

    protected ro.k k(c cVar, TypeVariable<?> typeVariable, o oVar) {
        Type[] bounds;
        String name = typeVariable.getName();
        if (oVar == null) {
            throw new IllegalArgumentException("Null `bindings` passed (type variable \"" + name + "\")");
        }
        ro.k kVarJ = oVar.j(name);
        if (kVarJ != null) {
            return kVarJ;
        }
        if (oVar.m(name)) {
            return f35623y;
        }
        o oVarR = oVar.r(name);
        synchronized (typeVariable) {
            bounds = typeVariable.getBounds();
        }
        return g(cVar, bounds[0], oVarR);
    }

    protected ro.k l(c cVar, Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr) {
        if (oVar == null) {
            oVar = f35610g;
        }
        if (cls == Map.class) {
            return o(cls, oVar, kVar, kVarArr);
        }
        if (cls == Collection.class) {
            return c(cls, oVar, kVar, kVarArr);
        }
        if (cls == AtomicReference.class) {
            return q(cls, oVar, kVar, kVarArr);
        }
        return null;
    }

    protected ro.k m(c cVar, Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr) {
        for (ro.k kVar2 : kVarArr) {
            ro.k kVarQ = kVar2.Q(cls, oVar, kVar, kVarArr);
            if (kVarQ != null) {
                return kVarQ;
            }
        }
        return null;
    }

    protected ro.k n(c cVar, WildcardType wildcardType, o oVar) {
        return g(cVar, wildcardType.getUpperBounds()[0], oVar);
    }

    protected ro.k p(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr) {
        return new m(cls, oVar, kVar, kVarArr);
    }

    protected ro.k r(c cVar, Class<?> cls, o oVar) {
        Type typeD = ip.h.D(cls);
        if (typeD == null) {
            return null;
        }
        return g(cVar, typeD, oVar);
    }

    protected ro.k[] s(c cVar, Class<?> cls, o oVar) {
        Type[] typeArrC = ip.h.C(cls);
        if (typeArrC == null || typeArrC.length == 0) {
            return f35608e;
        }
        int length = typeArrC.length;
        ro.k[] kVarArr = new ro.k[length];
        for (int i11 = 0; i11 < length; i11++) {
            kVarArr[i11] = g(cVar, typeArrC[i11], oVar);
        }
        return kVarArr;
    }

    protected ro.k u() {
        return f35623y;
    }

    protected Class<?> x(String str) throws ClassNotFoundException {
        return Class.forName(str);
    }

    protected Class<?> y(String str, boolean z11, ClassLoader classLoader) throws ClassNotFoundException {
        return Class.forName(str, true, classLoader);
    }

    public e z(Class<? extends Collection> cls, Class<?> cls2) {
        return A(cls, i(null, cls2, f35610g));
    }

    protected p(ip.r<Object, ro.k> rVar) {
        this.f35624a = rVar == null ? new ip.p<>(16, 200) : rVar;
        this.f35626c = new r(this);
        this.f35625b = null;
        this.f35627d = null;
    }
}
