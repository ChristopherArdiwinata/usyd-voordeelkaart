package gp;

import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonMappingException;
import fp.k;
import io.k;
import io.r;
import ip.o;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: MapSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class u extends ep.h<Map<?, ?>> implements ep.i {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected static final ro.k f32887r = hp.p.P();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Object f32888x = r.a.NON_EMPTY;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ro.d f32889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final boolean f32890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.k f32891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final ro.k f32892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected ro.o<Object> f32893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ro.o<Object> f32894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final bp.h f32895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected fp.k f32896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final Set<String> f32897k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final Set<String> f32898l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final Object f32899m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected final Object f32900n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final boolean f32901o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final o.a f32902p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final boolean f32903q;

    /* JADX INFO: compiled from: MapSerializer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f32904a;

        static {
            int[] iArr = new int[r.a.values().length];
            f32904a = iArr;
            try {
                iArr[r.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32904a[r.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32904a[r.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32904a[r.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32904a[r.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32904a[r.a.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    protected u(Set<String> set, Set<String> set2, ro.k kVar, ro.k kVar2, boolean z11, bp.h hVar, ro.o<?> oVar, ro.o<?> oVar2) {
        super(Map.class, false);
        set = (set == null || set.isEmpty()) ? null : set;
        this.f32897k = set;
        this.f32898l = set2;
        this.f32891e = kVar;
        this.f32892f = kVar2;
        this.f32890d = z11;
        this.f32895i = hVar;
        this.f32893g = oVar;
        this.f32894h = oVar2;
        this.f32896j = fp.k.c();
        this.f32889c = null;
        this.f32899m = null;
        this.f32903q = false;
        this.f32900n = null;
        this.f32901o = false;
        this.f32902p = ip.o.a(set, set2);
    }

    private final ro.o<Object> B(ro.a0 a0Var, Object obj) throws JsonMappingException {
        Class<?> cls = obj.getClass();
        ro.o<Object> oVarJ = this.f32896j.j(cls);
        return oVarJ != null ? oVarJ : this.f32892f.x() ? A(this.f32896j, a0Var.B(this.f32892f, cls), a0Var) : z(this.f32896j, cls, a0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static gp.u G(java.util.Set<java.lang.String> r11, java.util.Set<java.lang.String> r12, ro.k r13, boolean r14, bp.h r15, ro.o<java.lang.Object> r16, ro.o<java.lang.Object> r17, java.lang.Object r18) {
        /*
            r0 = r18
            if (r13 != 0) goto L9
            ro.k r13 = gp.u.f32887r
            r5 = r13
            r6 = r5
            goto L21
        L9:
            ro.k r1 = r13.p()
            java.lang.Class<java.util.Properties> r2 = java.util.Properties.class
            boolean r2 = r13.z(r2)
            if (r2 == 0) goto L1c
            ro.k r13 = hp.p.P()
        L19:
            r6 = r13
            r5 = r1
            goto L21
        L1c:
            ro.k r13 = r13.k()
            goto L19
        L21:
            r13 = 0
            if (r14 != 0) goto L30
            if (r6 == 0) goto L2d
            boolean r14 = r6.H()
            if (r14 == 0) goto L2d
            r13 = 1
        L2d:
            r14 = r13
        L2e:
            r7 = r14
            goto L39
        L30:
            java.lang.Class r1 = r6.q()
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            if (r1 != r2) goto L2e
            r7 = r13
        L39:
            gp.u r2 = new gp.u
            r3 = r11
            r4 = r12
            r8 = r15
            r9 = r16
            r10 = r17
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            if (r0 == 0) goto L4c
            gp.u r11 = r2.U(r0)
            return r11
        L4c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: gp.u.G(java.util.Set, java.util.Set, ro.k, boolean, bp.h, ro.o, ro.o, java.lang.Object):gp.u");
    }

    public static u H(Set<String> set, ro.k kVar, boolean z11, bp.h hVar, ro.o<Object> oVar, ro.o<Object> oVar2, Object obj) {
        return G(set, null, kVar, z11, hVar, oVar, oVar2, obj);
    }

    protected final ro.o<Object> A(fp.k kVar, ro.k kVar2, ro.a0 a0Var) throws JsonMappingException {
        k.d dVarH = kVar.h(kVar2, a0Var, this.f32889c);
        fp.k kVar3 = dVarH.f30596b;
        if (kVar != kVar3) {
            this.f32896j = kVar3;
        }
        return dVarH.f30595a;
    }

    protected boolean C(Map<?, ?> map) {
        return (map instanceof HashMap) && map.containsKey(null);
    }

    protected Map<?, ?> D(Map<?, ?> map, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        if (map instanceof SortedMap) {
            return map;
        }
        if (!C(map)) {
            return new TreeMap(map);
        }
        TreeMap treeMap = new TreeMap();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key == null) {
                F(eVar, a0Var, entry.getValue());
            } else {
                treeMap.put(key, entry.getValue());
            }
        }
        return treeMap;
    }

    @Override // ep.h
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public u v(bp.h hVar) {
        if (this.f32895i == hVar) {
            return this;
        }
        y("_withValueTypeSerializer");
        return new u(this, hVar, this.f32900n, this.f32901o);
    }

    protected void F(com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, Object obj) throws IOException {
        ro.o<Object> oVarB;
        ro.o<Object> oVarL = a0Var.L(this.f32891e, this.f32889c);
        if (obj != null) {
            oVarB = this.f32894h;
            if (oVarB == null) {
                oVarB = B(a0Var, obj);
            }
            Object obj2 = this.f32900n;
            if (obj2 == f32888x) {
                if (oVarB.d(a0Var, obj)) {
                    return;
                }
            } else if (obj2 != null && obj2.equals(obj)) {
                return;
            }
        } else if (this.f32901o) {
            return;
        } else {
            oVarB = a0Var.a0();
        }
        try {
            oVarL.f(null, eVar, a0Var);
            oVarB.f(obj, eVar, a0Var);
        } catch (Exception e11) {
            u(a0Var, e11, obj, "");
        }
    }

    public ro.k I() {
        return this.f32892f;
    }

    @Override // ro.o
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public boolean d(ro.a0 a0Var, Map<?, ?> map) {
        ro.o<Object> oVarB;
        if (map.isEmpty()) {
            return true;
        }
        Object obj = this.f32900n;
        if (obj == null && !this.f32901o) {
            return false;
        }
        ro.o<Object> oVar = this.f32894h;
        boolean z11 = f32888x == obj;
        if (oVar != null) {
            for (Object obj2 : map.values()) {
                if (obj2 == null) {
                    if (!this.f32901o) {
                        return false;
                    }
                } else if (z11) {
                    if (!oVar.d(a0Var, obj2)) {
                        return false;
                    }
                } else if (obj == null || !obj.equals(map)) {
                    return false;
                }
            }
            return true;
        }
        for (Object obj3 : map.values()) {
            if (obj3 != null) {
                try {
                    oVarB = B(a0Var, obj3);
                } catch (DatabindException unused) {
                }
                if (z11) {
                    if (!oVarB.d(a0Var, obj3)) {
                        return false;
                    }
                } else if (obj == null || !obj.equals(map)) {
                    return false;
                }
            } else if (!this.f32901o) {
                return false;
            }
        }
        return true;
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public void f(Map<?, ?> map, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        eVar.s2(map);
        S(map, eVar, a0Var);
        eVar.R1();
    }

    public void L(Map<?, ?> map, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        Object obj = null;
        if (this.f32895i != null) {
            Q(map, eVar, a0Var, null);
            return;
        }
        ro.o<Object> oVar = this.f32893g;
        try {
            Object key = null;
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                try {
                    Object value = entry.getValue();
                    key = entry.getKey();
                    if (key == null) {
                        a0Var.L(this.f32891e, this.f32889c).f(null, eVar, a0Var);
                    } else {
                        o.a aVar = this.f32902p;
                        if (aVar == null || !aVar.b(key)) {
                            oVar.f(key, eVar, a0Var);
                        }
                    }
                    if (value == null) {
                        a0Var.F(eVar);
                    } else {
                        ro.o<Object> oVarB = this.f32894h;
                        if (oVarB == null) {
                            oVarB = B(a0Var, value);
                        }
                        oVarB.f(value, eVar, a0Var);
                    }
                } catch (Exception e11) {
                    e = e11;
                    obj = key;
                    u(a0Var, e, map, String.valueOf(obj));
                    return;
                }
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    public void M(Map<?, ?> map, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, ro.o<Object> oVar) throws IOException {
        ro.o<Object> oVar2 = this.f32893g;
        bp.h hVar = this.f32895i;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            o.a aVar = this.f32902p;
            if (aVar == null || !aVar.b(key)) {
                if (key == null) {
                    a0Var.L(this.f32891e, this.f32889c).f(null, eVar, a0Var);
                } else {
                    oVar2.f(key, eVar, a0Var);
                }
                Object value = entry.getValue();
                if (value == null) {
                    a0Var.F(eVar);
                } else if (hVar == null) {
                    try {
                        oVar.f(value, eVar, a0Var);
                    } catch (Exception e11) {
                        u(a0Var, e11, map, String.valueOf(key));
                    }
                } else {
                    oVar.g(value, eVar, a0Var, hVar);
                }
            }
        }
    }

    public void N(ro.a0 a0Var, com.fasterxml.jackson.core.e eVar, Object obj, Map<?, ?> map, ep.m mVar, Object obj2) throws IOException {
        ro.o<Object> oVarA0;
        t tVar = new t(this.f32895i, this.f32889c);
        boolean z11 = f32888x == obj2;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            o.a aVar = this.f32902p;
            if (aVar == null || !aVar.b(key)) {
                ro.o<Object> oVarL = key == null ? a0Var.L(this.f32891e, this.f32889c) : this.f32893g;
                Object value = entry.getValue();
                if (value != null) {
                    oVarA0 = this.f32894h;
                    if (oVarA0 == null) {
                        oVarA0 = B(a0Var, value);
                    }
                    if (z11) {
                        if (!oVarA0.d(a0Var, value)) {
                            tVar.f(key, value, oVarL, oVarA0);
                            mVar.a(obj, eVar, a0Var, tVar);
                        }
                    } else if (obj2 == null || !obj2.equals(value)) {
                        tVar.f(key, value, oVarL, oVarA0);
                        mVar.a(obj, eVar, a0Var, tVar);
                    }
                } else if (!this.f32901o) {
                    oVarA0 = a0Var.a0();
                    tVar.f(key, value, oVarL, oVarA0);
                    try {
                        mVar.a(obj, eVar, a0Var, tVar);
                    } catch (Exception e11) {
                        u(a0Var, e11, map, String.valueOf(key));
                    }
                }
            }
        }
    }

    public void O(Map<?, ?> map, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, ep.m mVar, Object obj) throws IOException {
        ro.o<Object> oVarA0;
        t tVar = new t(this.f32895i, this.f32889c);
        boolean z11 = f32888x == obj;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            o.a aVar = this.f32902p;
            if (aVar == null || !aVar.b(key)) {
                ro.o<Object> oVarL = key == null ? a0Var.L(this.f32891e, this.f32889c) : this.f32893g;
                Object value = entry.getValue();
                if (value != null) {
                    oVarA0 = this.f32894h;
                    if (oVarA0 == null) {
                        oVarA0 = B(a0Var, value);
                    }
                    if (z11) {
                        if (!oVarA0.d(a0Var, value)) {
                            tVar.f(key, value, oVarL, oVarA0);
                            mVar.a(map, eVar, a0Var, tVar);
                        }
                    } else if (obj == null || !obj.equals(value)) {
                        tVar.f(key, value, oVarL, oVarA0);
                        mVar.a(map, eVar, a0Var, tVar);
                    }
                } else if (!this.f32901o) {
                    oVarA0 = a0Var.a0();
                    tVar.f(key, value, oVarL, oVarA0);
                    try {
                        mVar.a(map, eVar, a0Var, tVar);
                    } catch (Exception e11) {
                        u(a0Var, e11, map, String.valueOf(key));
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0069 A[EXC_TOP_SPLITTER, PHI: r5
      0x0069: PHI (r5v3 ro.o<java.lang.Object>) = 
      (r5v2 ro.o<java.lang.Object>)
      (r5v5 ro.o<java.lang.Object>)
      (r5v5 ro.o<java.lang.Object>)
      (r5v5 ro.o<java.lang.Object>)
     binds: [B:27:0x004a, B:33:0x005d, B:35:0x0060, B:37:0x0066] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void P(java.util.Map<?, ?> r8, com.fasterxml.jackson.core.e r9, ro.a0 r10, java.lang.Object r11) throws java.io.IOException {
        /*
            r7 = this;
            bp.h r0 = r7.f32895i
            if (r0 == 0) goto L8
            r7.Q(r8, r9, r10, r11)
            return
        L8:
            java.lang.Object r0 = gp.u.f32888x
            if (r0 != r11) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            java.util.Set r1 = r8.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L17:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L79
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            if (r3 != 0) goto L32
            ro.k r4 = r7.f32891e
            ro.d r5 = r7.f32889c
            ro.o r4 = r10.L(r4, r5)
            goto L3f
        L32:
            ip.o$a r4 = r7.f32902p
            if (r4 == 0) goto L3d
            boolean r4 = r4.b(r3)
            if (r4 == 0) goto L3d
            goto L17
        L3d:
            ro.o<java.lang.Object> r4 = r7.f32893g
        L3f:
            java.lang.Object r2 = r2.getValue()
            if (r2 != 0) goto L4f
            boolean r5 = r7.f32901o
            if (r5 == 0) goto L4a
            goto L17
        L4a:
            ro.o r5 = r10.a0()
            goto L69
        L4f:
            ro.o<java.lang.Object> r5 = r7.f32894h
            if (r5 != 0) goto L57
            ro.o r5 = r7.B(r10, r2)
        L57:
            if (r0 == 0) goto L60
            boolean r6 = r5.d(r10, r2)
            if (r6 == 0) goto L69
            goto L17
        L60:
            if (r11 == 0) goto L69
            boolean r6 = r11.equals(r2)
            if (r6 == 0) goto L69
            goto L17
        L69:
            r4.f(r3, r9, r10)     // Catch: java.lang.Exception -> L70
            r5.f(r2, r9, r10)     // Catch: java.lang.Exception -> L70
            goto L17
        L70:
            r2 = move-exception
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r7.u(r10, r2, r8, r3)
            goto L17
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gp.u.P(java.util.Map, com.fasterxml.jackson.core.e, ro.a0, java.lang.Object):void");
    }

    public void Q(Map<?, ?> map, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, Object obj) throws IOException {
        ro.o<Object> oVarL;
        ro.o<Object> oVarA0;
        boolean z11 = f32888x == obj;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key == null) {
                oVarL = a0Var.L(this.f32891e, this.f32889c);
            } else {
                o.a aVar = this.f32902p;
                if (aVar == null || !aVar.b(key)) {
                    oVarL = this.f32893g;
                }
            }
            Object value = entry.getValue();
            if (value != null) {
                oVarA0 = this.f32894h;
                if (oVarA0 == null) {
                    oVarA0 = B(a0Var, value);
                }
                if (z11) {
                    if (!oVarA0.d(a0Var, value)) {
                        oVarL.f(key, eVar, a0Var);
                        oVarA0.g(value, eVar, a0Var, this.f32895i);
                    }
                } else if (obj == null || !obj.equals(value)) {
                    oVarL.f(key, eVar, a0Var);
                    oVarA0.g(value, eVar, a0Var, this.f32895i);
                }
            } else if (!this.f32901o) {
                oVarA0 = a0Var.a0();
                oVarL.f(key, eVar, a0Var);
                try {
                    oVarA0.g(value, eVar, a0Var, this.f32895i);
                } catch (Exception e11) {
                    u(a0Var, e11, map, String.valueOf(key));
                }
            }
        }
    }

    @Override // ro.o
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public void g(Map<?, ?> map, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        eVar.i0(map);
        po.b bVarG = hVar.g(eVar, hVar.d(map, com.fasterxml.jackson.core.i.START_OBJECT));
        S(map, eVar, a0Var);
        hVar.h(eVar, bVarG);
    }

    public void S(Map<?, ?> map, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        ep.m mVarR;
        if (map.isEmpty()) {
            return;
        }
        if (this.f32903q || a0Var.n0(ro.z.ORDER_MAP_ENTRIES_BY_KEYS)) {
            map = D(map, eVar, a0Var);
        }
        Map<?, ?> map2 = map;
        Object obj = this.f32899m;
        if (obj != null && (mVarR = r(a0Var, obj, map2)) != null) {
            O(map2, eVar, a0Var, mVarR, this.f32900n);
            return;
        }
        Object obj2 = this.f32900n;
        if (obj2 != null || this.f32901o) {
            P(map2, eVar, a0Var, obj2);
            return;
        }
        ro.o<Object> oVar = this.f32894h;
        if (oVar != null) {
            M(map2, eVar, a0Var, oVar);
        } else {
            L(map2, eVar, a0Var);
        }
    }

    public u T(Object obj, boolean z11) {
        if (obj == this.f32900n && z11 == this.f32901o) {
            return this;
        }
        y("withContentInclusion");
        return new u(this, this.f32895i, obj, z11);
    }

    public u U(Object obj) {
        if (this.f32899m == obj) {
            return this;
        }
        y("withFilterId");
        return new u(this, obj, this.f32903q);
    }

    public u V(ro.d dVar, ro.o<?> oVar, ro.o<?> oVar2, Set<String> set, Set<String> set2, boolean z11) {
        y("withResolved");
        u uVar = new u(this, dVar, oVar, oVar2, set, set2);
        return z11 != uVar.f32903q ? new u(uVar, this.f32899m, z11) : uVar;
    }

    @Override // ep.i
    public ro.o<?> a(ro.a0 a0Var, ro.d dVar) throws JsonMappingException {
        ro.o<?> oVarV0;
        ro.o<Object> oVarV02;
        boolean zBooleanValue;
        r.a aVarF;
        Object objQ;
        Boolean boolE;
        ro.b bVarX = a0Var.X();
        Object objB = null;
        yo.k kVarA = dVar == null ? null : dVar.a();
        if (j0.j(kVarA, bVarX)) {
            Object objX = bVarX.x(kVarA);
            oVarV0 = objX != null ? a0Var.v0(kVarA, objX) : null;
            Object objG = bVarX.g(kVarA);
            oVarV02 = objG != null ? a0Var.v0(kVarA, objG) : null;
        } else {
            oVarV0 = null;
            oVarV02 = null;
        }
        if (oVarV02 == null) {
            oVarV02 = this.f32894h;
        }
        ro.o<?> oVarM = m(a0Var, dVar, oVarV02);
        if (oVarM == null && this.f32890d && !this.f32892f.J()) {
            oVarM = a0Var.I(this.f32892f, dVar);
        }
        ro.o<?> oVar = oVarM;
        if (oVarV0 == null) {
            oVarV0 = this.f32893g;
        }
        ro.o<?> oVarK = oVarV0 == null ? a0Var.K(this.f32891e, dVar) : a0Var.j0(oVarV0, dVar);
        Set<String> hashSet = this.f32897k;
        Set<String> hashSet2 = this.f32898l;
        boolean zL0 = false;
        if (j0.j(kVarA, bVarX)) {
            ro.y yVarK = a0Var.k();
            Set<String> setH = bVarX.M(yVarK, kVarA).h();
            if (j0.k(setH)) {
                hashSet = hashSet == null ? new HashSet<>() : new HashSet(hashSet);
                Iterator<String> it = setH.iterator();
                while (it.hasNext()) {
                    hashSet.add(it.next());
                }
            }
            Set<String> setE = bVarX.P(yVarK, kVarA).e();
            if (setE != null) {
                hashSet2 = hashSet2 == null ? new HashSet<>() : new HashSet(hashSet2);
                Iterator<String> it2 = setE.iterator();
                while (it2.hasNext()) {
                    hashSet2.add(it2.next());
                }
            }
            zBooleanValue = Boolean.TRUE.equals(bVarX.Y(kVarA));
        } else {
            zBooleanValue = false;
        }
        Set<String> set = hashSet;
        Set<String> set2 = hashSet2;
        k.d dVarP = p(a0Var, dVar, Map.class);
        if (dVarP != null && (boolE = dVarP.e(k.a.WRITE_SORTED_MAP_ENTRIES)) != null) {
            zBooleanValue = boolE.booleanValue();
        }
        u uVarV = V(dVar, oVarK, oVar, set, set2, zBooleanValue);
        if (kVarA != null && (objQ = bVarX.q(kVarA)) != null) {
            uVarV = uVarV.U(objQ);
        }
        r.b bVarQ = q(a0Var, dVar, Map.class);
        if (bVarQ == null || (aVarF = bVarQ.f()) == r.a.USE_DEFAULTS) {
            return uVarV;
        }
        int i11 = a.f32904a[aVarF.ordinal()];
        if (i11 == 1) {
            objB = ip.e.b(this.f32892f);
            if (objB != null && objB.getClass().isArray()) {
                objB = ip.c.a(objB);
            }
        } else if (i11 != 2) {
            if (i11 != 3) {
                if (i11 == 4) {
                    objB = a0Var.k0(null, bVarQ.e());
                    if (objB != null) {
                        zL0 = a0Var.l0(objB);
                    }
                } else if (i11 == 5) {
                }
                return uVarV.T(objB, zL0);
            }
            objB = f32888x;
        } else if (this.f32892f.d()) {
            objB = f32888x;
        }
        zL0 = true;
        return uVarV.T(objB, zL0);
    }

    protected void y(String str) {
        ip.h.o0(u.class, this, str);
    }

    protected final ro.o<Object> z(fp.k kVar, Class<?> cls, ro.a0 a0Var) throws JsonMappingException {
        k.d dVarG = kVar.g(cls, a0Var, this.f32889c);
        fp.k kVar2 = dVarG.f30596b;
        if (kVar != kVar2) {
            this.f32896j = kVar2;
        }
        return dVarG.f30595a;
    }

    protected u(u uVar, ro.d dVar, ro.o<?> oVar, ro.o<?> oVar2, Set<String> set, Set<String> set2) {
        super(Map.class, false);
        set = (set == null || set.isEmpty()) ? null : set;
        this.f32897k = set;
        this.f32898l = set2;
        this.f32891e = uVar.f32891e;
        this.f32892f = uVar.f32892f;
        this.f32890d = uVar.f32890d;
        this.f32895i = uVar.f32895i;
        this.f32893g = oVar;
        this.f32894h = oVar2;
        this.f32896j = fp.k.c();
        this.f32889c = dVar;
        this.f32899m = uVar.f32899m;
        this.f32903q = uVar.f32903q;
        this.f32900n = uVar.f32900n;
        this.f32901o = uVar.f32901o;
        this.f32902p = ip.o.a(set, set2);
    }

    protected u(u uVar, bp.h hVar, Object obj, boolean z11) {
        super(Map.class, false);
        this.f32897k = uVar.f32897k;
        this.f32898l = uVar.f32898l;
        this.f32891e = uVar.f32891e;
        this.f32892f = uVar.f32892f;
        this.f32890d = uVar.f32890d;
        this.f32895i = hVar;
        this.f32893g = uVar.f32893g;
        this.f32894h = uVar.f32894h;
        this.f32896j = uVar.f32896j;
        this.f32889c = uVar.f32889c;
        this.f32899m = uVar.f32899m;
        this.f32903q = uVar.f32903q;
        this.f32900n = obj;
        this.f32901o = z11;
        this.f32902p = uVar.f32902p;
    }

    protected u(u uVar, Object obj, boolean z11) {
        super(Map.class, false);
        this.f32897k = uVar.f32897k;
        this.f32898l = uVar.f32898l;
        this.f32891e = uVar.f32891e;
        this.f32892f = uVar.f32892f;
        this.f32890d = uVar.f32890d;
        this.f32895i = uVar.f32895i;
        this.f32893g = uVar.f32893g;
        this.f32894h = uVar.f32894h;
        this.f32896j = fp.k.c();
        this.f32889c = uVar.f32889c;
        this.f32899m = obj;
        this.f32903q = z11;
        this.f32900n = uVar.f32900n;
        this.f32901o = uVar.f32901o;
        this.f32902p = uVar.f32902p;
    }
}
