package d50;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m40.p;

/* JADX INFO: compiled from: AbstractAnnotationTypeQualifierResolver.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b<TAnnotation> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f23085c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, c> f23086d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f23087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<Object, TAnnotation> f23088b;

    /* JADX INFO: compiled from: AbstractAnnotationTypeQualifierResolver.kt */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (c cVar : c.values()) {
            String strB = cVar.b();
            if (linkedHashMap.get(strB) == null) {
                linkedHashMap.put(strB, cVar);
            }
        }
        f23086d = linkedHashMap;
    }

    public b(e0 javaTypeEnhancementState) {
        kotlin.jvm.internal.s.i(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.f23087a = javaTypeEnhancementState;
        this.f23088b = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Set<c> b(Set<? extends c> set) {
        return set.contains(c.TYPE_USE) ? a1.l(a1.k(kotlin.collections.n.u1(c.values()), c.TYPE_PARAMETER_BOUNDS), set) : set;
    }

    private final w e(TAnnotation tannotation) {
        l50.m mVarI;
        w wVarU = u(tannotation);
        if (wVarU != null) {
            return wVarU;
        }
        l30.s<TAnnotation, Set<c>> sVarW = w(tannotation);
        if (sVarW == null) {
            return null;
        }
        TAnnotation tannotationA = sVarW.a();
        Set<c> setB = sVarW.b();
        p0 p0VarT = t(tannotation);
        if (p0VarT == null) {
            p0VarT = s(tannotationA);
        }
        if (p0VarT.c() || (mVarI = i(tannotationA, d50.a.f23084a)) == null) {
            return null;
        }
        return new w(l50.m.b(mVarI, null, p0VarT.d(), 1, null), setB, false, false, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(Object extractNullability) {
        kotlin.jvm.internal.s.i(extractNullability, "$this$extractNullability");
        return false;
    }

    private final l50.m i(TAnnotation tannotation, z30.l<? super TAnnotation, Boolean> lVar) {
        l50.m mVarQ;
        l50.m mVarQ2 = q(tannotation, lVar.invoke(tannotation).booleanValue());
        if (mVarQ2 != null) {
            return mVarQ2;
        }
        TAnnotation tannotationV = v(tannotation);
        if (tannotationV == null) {
            return null;
        }
        p0 p0VarS = s(tannotation);
        if (p0VarS.c() || (mVarQ = q(tannotationV, lVar.invoke(tannotationV).booleanValue())) == null) {
            return null;
        }
        return l50.m.b(mVarQ, null, p0VarS.d(), 1, null);
    }

    private final TAnnotation j(TAnnotation tannotation, t50.c cVar) {
        for (TAnnotation tannotation2 : m(tannotation)) {
            if (kotlin.jvm.internal.s.e(k(tannotation2), cVar)) {
                return tannotation2;
            }
        }
        return null;
    }

    private final boolean n(TAnnotation tannotation, t50.c cVar) {
        Iterable<TAnnotation> iterableM = m(tannotation);
        if ((iterableM instanceof Collection) && ((Collection) iterableM).isEmpty()) {
            return false;
        }
        Iterator<TAnnotation> it = iterableM.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.s.e(k(it.next()), cVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        if (r6.equals("ALWAYS") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r6.equals("NEVER") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0085, code lost:
    
        if (r6.equals("MAYBE") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0088, code lost:
    
        r6 = l50.l.NULLABLE;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final l50.m q(TAnnotation r6, boolean r7) {
        /*
            r5 = this;
            t50.c r0 = r5.k(r6)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            d50.e0 r2 = r5.f23087a
            z30.l r2 = r2.b()
            java.lang.Object r2 = r2.invoke(r0)
            d50.p0 r2 = (d50.p0) r2
            boolean r3 = r2.c()
            if (r3 == 0) goto L1b
            return r1
        L1b:
            java.util.Set r3 = d50.k0.m()
            boolean r3 = r3.contains(r0)
            r4 = 0
            if (r3 == 0) goto L29
            l50.l r6 = l50.l.NOT_NULL
            goto L8d
        L29:
            java.util.Set r3 = d50.k0.n()
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L36
            l50.l r6 = l50.l.NULLABLE
            goto L8d
        L36:
            java.util.Set r3 = d50.k0.b()
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L43
            l50.l r6 = l50.l.FORCE_FLEXIBILITY
            goto L8d
        L43:
            t50.c r3 = d50.k0.c()
            boolean r0 = kotlin.jvm.internal.s.e(r0, r3)
            if (r0 == 0) goto L9c
            java.lang.Iterable r6 = r5.c(r6, r4)
            java.lang.Object r6 = kotlin.collections.u.t0(r6)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L8b
            int r0 = r6.hashCode()
            switch(r0) {
                case 73135176: goto L7f;
                case 74175084: goto L76;
                case 433141802: goto L6a;
                case 1933739535: goto L61;
                default: goto L60;
            }
        L60:
            goto L87
        L61:
            java.lang.String r0 = "ALWAYS"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L87
            goto L8b
        L6a:
            java.lang.String r0 = "UNKNOWN"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L73
            goto L87
        L73:
            l50.l r6 = l50.l.FORCE_FLEXIBILITY
            goto L8d
        L76:
            java.lang.String r0 = "NEVER"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L88
            goto L87
        L7f:
            java.lang.String r0 = "MAYBE"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L88
        L87:
            return r1
        L88:
            l50.l r6 = l50.l.NULLABLE
            goto L8d
        L8b:
            l50.l r6 = l50.l.NOT_NULL
        L8d:
            l50.m r0 = new l50.m
            boolean r1 = r2.d()
            if (r1 != 0) goto L97
            if (r7 == 0) goto L98
        L97:
            r4 = 1
        L98:
            r0.<init>(r6, r4)
            return r0
        L9c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d50.b.q(java.lang.Object, boolean):l50.m");
    }

    private final p0 r(TAnnotation tannotation) {
        t50.c cVarK = k(tannotation);
        return (cVarK == null || !x.b().containsKey(cVarK)) ? s(tannotation) : this.f23087a.b().invoke(cVarK);
    }

    private final p0 s(TAnnotation tannotation) {
        p0 p0VarT = t(tannotation);
        return p0VarT != null ? p0VarT : this.f23087a.c().c();
    }

    private final p0 t(TAnnotation tannotation) {
        Iterable<String> iterableC;
        String str;
        p0 p0Var = this.f23087a.c().e().get(k(tannotation));
        if (p0Var != null) {
            return p0Var;
        }
        TAnnotation tannotationJ = j(tannotation, k0.p());
        if (tannotationJ == null || (iterableC = c(tannotationJ, false)) == null || (str = (String) kotlin.collections.u.t0(iterableC)) == null) {
            return null;
        }
        p0 p0VarD = this.f23087a.c().d();
        if (p0VarD != null) {
            return p0VarD;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -2137067054) {
            if (iHashCode != -1838656823) {
                if (iHashCode == 2656902 && str.equals("WARN")) {
                    return p0.WARN;
                }
            } else if (str.equals("STRICT")) {
                return p0.STRICT;
            }
        } else if (str.equals("IGNORE")) {
            return p0.IGNORE;
        }
        return null;
    }

    private final w u(TAnnotation tannotation) {
        w wVar;
        if (this.f23087a.a() || (wVar = x.a().get(k(tannotation))) == null) {
            return null;
        }
        p0 p0VarR = r(tannotation);
        if (p0VarR == p0.IGNORE) {
            p0VarR = null;
        }
        if (p0VarR == null) {
            return null;
        }
        return w.b(wVar, l50.m.b(wVar.d(), null, p0VarR.d(), 1, null), null, false, false, 14, null);
    }

    private final l30.s<TAnnotation, Set<c>> w(TAnnotation tannotation) {
        TAnnotation tannotationJ;
        TAnnotation next;
        if (this.f23087a.c().f() || (tannotationJ = j(tannotation, k0.g())) == null) {
            return null;
        }
        Iterator<TAnnotation> it = m(tannotation).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (v(next) != null) {
                break;
            }
        }
        if (next == null) {
            return null;
        }
        Iterable<String> iterableC = c(tannotationJ, true);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<String> it2 = iterableC.iterator();
        while (it2.hasNext()) {
            c cVar = f23086d.get(it2.next());
            if (cVar != null) {
                linkedHashSet.add(cVar);
            }
        }
        return new l30.s<>(next, b(linkedHashSet));
    }

    protected abstract Iterable<String> c(TAnnotation tannotation, boolean z11);

    public final f0 d(f0 f0Var, Iterable<? extends TAnnotation> annotations) {
        EnumMap<c, w> enumMapB;
        kotlin.jvm.internal.s.i(annotations, "annotations");
        if (!this.f23087a.a()) {
            ArrayList<w> arrayList = new ArrayList();
            Iterator<? extends TAnnotation> it = annotations.iterator();
            while (it.hasNext()) {
                w wVarE = e(it.next());
                if (wVarE != null) {
                    arrayList.add(wVarE);
                }
            }
            if (!arrayList.isEmpty()) {
                EnumMap enumMap = new EnumMap(c.class);
                for (w wVar : arrayList) {
                    for (c cVar : wVar.e()) {
                        if (enumMap.containsKey(cVar) && o()) {
                            w wVar2 = (w) enumMap.get(cVar);
                            if (wVar2 != null) {
                                l50.m mVarD = wVar2.d();
                                l50.m mVarD2 = wVar.d();
                                if (!kotlin.jvm.internal.s.e(mVarD2, mVarD) && (!mVarD2.d() || mVarD.d())) {
                                    wVar2 = (mVarD2.d() || !mVarD.d()) ? null : wVar;
                                }
                                enumMap.put(cVar, wVar2);
                            }
                        } else {
                            enumMap.put(cVar, wVar);
                        }
                    }
                }
                EnumMap enumMap2 = (f0Var == null || (enumMapB = f0Var.b()) == null) ? new EnumMap(c.class) : new EnumMap((EnumMap) enumMapB);
                boolean z11 = false;
                for (Map.Entry entry : enumMap.entrySet()) {
                    c cVar2 = (c) entry.getKey();
                    w wVar3 = (w) entry.getValue();
                    if (wVar3 != null) {
                        enumMap2.put(cVar2, wVar3);
                        z11 = true;
                    }
                }
                if (z11) {
                    return new f0(enumMap2);
                }
            }
        }
        return f0Var;
    }

    public final l50.j g(Iterable<? extends TAnnotation> annotations) {
        l50.j jVar;
        kotlin.jvm.internal.s.i(annotations, "annotations");
        Iterator<? extends TAnnotation> it = annotations.iterator();
        l50.j jVar2 = null;
        while (it.hasNext()) {
            t50.c cVarK = k(it.next());
            if (kotlin.collections.u.h0(k0.o(), cVarK)) {
                jVar = l50.j.READ_ONLY;
            } else if (kotlin.collections.u.h0(k0.l(), cVarK)) {
                jVar = l50.j.MUTABLE;
            } else {
                continue;
            }
            if (jVar2 != null && jVar2 != jVar) {
                return null;
            }
            jVar2 = jVar;
        }
        return jVar2;
    }

    public final l50.m h(Iterable<? extends TAnnotation> annotations, z30.l<? super TAnnotation, Boolean> forceWarning) {
        kotlin.jvm.internal.s.i(annotations, "annotations");
        kotlin.jvm.internal.s.i(forceWarning, "forceWarning");
        Iterator<? extends TAnnotation> it = annotations.iterator();
        l50.m mVar = null;
        while (it.hasNext()) {
            l50.m mVarI = i(it.next(), forceWarning);
            if (mVar != null) {
                if (mVarI != null && !kotlin.jvm.internal.s.e(mVarI, mVar) && (!mVarI.d() || mVar.d())) {
                    if (mVarI.d() || !mVar.d()) {
                        return null;
                    }
                }
            }
            mVar = mVarI;
        }
        return mVar;
    }

    protected abstract t50.c k(TAnnotation tannotation);

    protected abstract Object l(TAnnotation tannotation);

    protected abstract Iterable<TAnnotation> m(TAnnotation tannotation);

    public abstract boolean o();

    public final boolean p(TAnnotation annotation) {
        kotlin.jvm.internal.s.i(annotation, "annotation");
        TAnnotation tannotationJ = j(annotation, p.a.H);
        if (tannotationJ == null) {
            return false;
        }
        Iterable<String> iterableC = c(tannotationJ, false);
        if ((iterableC instanceof Collection) && ((Collection) iterableC).isEmpty()) {
            return false;
        }
        Iterator<String> it = iterableC.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.s.e(it.next(), "TYPE")) {
                return true;
            }
        }
        return false;
    }

    public final TAnnotation v(TAnnotation annotation) {
        TAnnotation tannotationV;
        kotlin.jvm.internal.s.i(annotation, "annotation");
        if (this.f23087a.c().f()) {
            return null;
        }
        if (kotlin.collections.u.h0(k0.a(), k(annotation)) || n(annotation, k0.f())) {
            return annotation;
        }
        if (!n(annotation, k0.h())) {
            return null;
        }
        ConcurrentHashMap<Object, TAnnotation> concurrentHashMap = this.f23088b;
        Object objL = l(annotation);
        TAnnotation tannotation = concurrentHashMap.get(objL);
        if (tannotation != null) {
            return tannotation;
        }
        Iterator<TAnnotation> it = m(annotation).iterator();
        while (true) {
            if (!it.hasNext()) {
                tannotationV = null;
                break;
            }
            tannotationV = v(it.next());
            if (tannotationV != null) {
                break;
            }
        }
        if (tannotationV == null) {
            return null;
        }
        TAnnotation tannotationPutIfAbsent = concurrentHashMap.putIfAbsent(objL, tannotationV);
        return tannotationPutIfAbsent == null ? tannotationV : tannotationPutIfAbsent;
    }
}
