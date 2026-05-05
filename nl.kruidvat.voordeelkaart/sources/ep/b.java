package ep;

import com.fasterxml.jackson.databind.JsonMappingException;
import gp.d0;
import gp.e0;
import gp.f0;
import gp.k0;
import gp.l0;
import gp.m0;
import gp.n0;
import gp.p0;
import gp.u;
import gp.w;
import gp.x;
import io.k;
import io.p;
import io.r;
import io.s;
import ip.b0;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import ro.a0;
import ro.y;
import ro.z;
import so.g;
import to.t;

/* JADX INFO: compiled from: BasicSerializerFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends q implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final HashMap<String, ro.o<?>> f26651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final HashMap<String, Class<? extends ro.o<?>>> f26652c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final t f26653a;

    /* JADX INFO: compiled from: BasicSerializerFactory.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f26654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f26655b;

        static {
            int[] iArr = new int[r.a.values().length];
            f26655b = iArr;
            try {
                iArr[r.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26655b[r.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26655b[r.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26655b[r.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26655b[r.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26655b[r.a.USE_DEFAULTS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[k.c.values().length];
            f26654a = iArr2;
            try {
                iArr2[k.c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26654a[k.c.OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26654a[k.c.ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        HashMap<String, Class<? extends ro.o<?>>> map = new HashMap<>();
        HashMap<String, ro.o<?>> map2 = new HashMap<>();
        map2.put(String.class.getName(), new k0());
        n0 n0Var = n0.f32867c;
        map2.put(StringBuffer.class.getName(), n0Var);
        map2.put(StringBuilder.class.getName(), n0Var);
        map2.put(Character.class.getName(), n0Var);
        map2.put(Character.TYPE.getName(), n0Var);
        x.a(map2);
        map2.put(Boolean.TYPE.getName(), new gp.e(true));
        map2.put(Boolean.class.getName(), new gp.e(false));
        map2.put(BigInteger.class.getName(), new w(BigInteger.class));
        map2.put(BigDecimal.class.getName(), new w(BigDecimal.class));
        map2.put(Calendar.class.getName(), gp.h.f32851f);
        map2.put(Date.class.getName(), gp.k.f32860f);
        for (Map.Entry<Class<?>, Object> entry : f0.a()) {
            Object value = entry.getValue();
            if (value instanceof ro.o) {
                map2.put(entry.getKey().getName(), (ro.o) value);
            } else {
                map.put(entry.getKey().getName(), (Class) value);
            }
        }
        map.put(b0.class.getName(), p0.class);
        f26651b = map2;
        f26652c = map;
    }

    protected b(t tVar) {
        this.f26653a = tVar == null ? new t() : tVar;
    }

    protected final ro.o<?> A(y yVar, ro.k kVar, ro.c cVar, boolean z11) throws JsonMappingException {
        Class<?> clsQ = kVar.q();
        if (Iterator.class.isAssignableFrom(clsQ)) {
            ro.k[] kVarArrL = yVar.A().L(kVar, Iterator.class);
            return q(yVar, kVar, cVar, z11, (kVarArrL == null || kVarArrL.length != 1) ? hp.p.P() : kVarArrL[0]);
        }
        if (Iterable.class.isAssignableFrom(clsQ)) {
            ro.k[] kVarArrL2 = yVar.A().L(kVar, Iterable.class);
            return p(yVar, kVar, cVar, z11, (kVarArrL2 == null || kVarArrL2.length != 1) ? hp.p.P() : kVarArrL2[0]);
        }
        if (CharSequence.class.isAssignableFrom(clsQ)) {
            return n0.f32867c;
        }
        return null;
    }

    protected final ro.o<?> B(a0 a0Var, ro.k kVar, ro.c cVar) throws JsonMappingException {
        if (ro.n.class.isAssignableFrom(kVar.q())) {
            return gp.b0.f32826c;
        }
        yo.k kVarJ = cVar.j();
        if (kVarJ == null) {
            return null;
        }
        if (a0Var.A()) {
            ip.h.g(kVarJ.m(), a0Var.m0(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        ro.k kVarF = kVarJ.f();
        ro.o<Object> oVarE = E(a0Var, kVarJ);
        if (oVarE == null) {
            oVarE = (ro.o) kVarF.u();
        }
        bp.h hVarC = (bp.h) kVarF.t();
        if (hVarC == null) {
            hVarC = c(a0Var.k(), kVarF);
        }
        return new gp.s(kVarJ, hVarC, oVarE);
    }

    protected final ro.o<?> C(ro.k kVar, y yVar, ro.c cVar, boolean z11) {
        Class<? extends ro.o<?>> cls;
        String name = kVar.q().getName();
        ro.o<?> oVar = f26651b.get(name);
        return (oVar != null || (cls = f26652c.get(name)) == null) ? oVar : (ro.o) ip.h.l(cls, false);
    }

    protected final ro.o<?> D(a0 a0Var, ro.k kVar, ro.c cVar, boolean z11) throws JsonMappingException {
        if (kVar.G()) {
            return m(a0Var.k(), kVar, cVar);
        }
        Class<?> clsQ = kVar.q();
        ro.o<?> oVarY = y(a0Var, kVar, cVar, z11);
        if (oVarY != null) {
            return oVarY;
        }
        if (Calendar.class.isAssignableFrom(clsQ)) {
            return gp.h.f32851f;
        }
        if (Date.class.isAssignableFrom(clsQ)) {
            return gp.k.f32860f;
        }
        if (Map.Entry.class.isAssignableFrom(clsQ)) {
            ro.k kVarI = kVar.i(Map.Entry.class);
            return r(a0Var, kVar, cVar, z11, kVarI.h(0), kVarI.h(1));
        }
        if (ByteBuffer.class.isAssignableFrom(clsQ)) {
            return new gp.g();
        }
        if (InetAddress.class.isAssignableFrom(clsQ)) {
            return new gp.p();
        }
        if (InetSocketAddress.class.isAssignableFrom(clsQ)) {
            return new gp.q();
        }
        if (TimeZone.class.isAssignableFrom(clsQ)) {
            return new l0();
        }
        if (Charset.class.isAssignableFrom(clsQ)) {
            return n0.f32867c;
        }
        if (!Number.class.isAssignableFrom(clsQ)) {
            if (ClassLoader.class.isAssignableFrom(clsQ)) {
                return new m0(kVar);
            }
            return null;
        }
        int i11 = a.f26654a[cVar.g(null).i().ordinal()];
        if (i11 == 1) {
            return n0.f32867c;
        }
        if (i11 == 2 || i11 == 3) {
            return null;
        }
        return w.f32906d;
    }

    protected ro.o<Object> E(a0 a0Var, yo.b bVar) throws JsonMappingException {
        Object objA0 = a0Var.X().a0(bVar);
        if (objA0 == null) {
            return null;
        }
        return v(a0Var, bVar, a0Var.v0(bVar, objA0));
    }

    protected boolean F(Class<?> cls) {
        return RandomAccess.class.isAssignableFrom(cls);
    }

    protected boolean G(y yVar, ro.c cVar, bp.h hVar) {
        if (hVar != null) {
            return false;
        }
        g.b bVarZ = yVar.g().Z(cVar.s());
        return (bVarZ == null || bVarZ == g.b.DEFAULT_TYPING) ? yVar.E(ro.q.USE_STATIC_TYPING) : bVarZ == g.b.STATIC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083 A[PHI: r2
      0x0083: PHI (r2v7 ro.o<java.lang.Object>) = (r2v6 ro.o<java.lang.Object>), (r2v9 ro.o<java.lang.Object>) binds: [B:13:0x003a, B:16:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // ep.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ro.o<java.lang.Object> a(ro.a0 r7, ro.k r8, ro.o<java.lang.Object> r9) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r6 = this;
            ro.y r0 = r7.k()
            ro.c r1 = r0.e0(r8)
            to.t r2 = r6.f26653a
            boolean r2 = r2.a()
            r3 = 0
            if (r2 == 0) goto L2f
            to.t r2 = r6.f26653a
            java.lang.Iterable r2 = r2.c()
            java.util.Iterator r2 = r2.iterator()
            r4 = r3
        L1c:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L30
            java.lang.Object r4 = r2.next()
            ep.r r4 = (ep.r) r4
            ro.o r4 = r4.g(r0, r8, r1)
            if (r4 == 0) goto L1c
            goto L30
        L2f:
            r4 = r3
        L30:
            if (r4 != 0) goto L85
            yo.d r2 = r1.s()
            ro.o r2 = r6.g(r7, r2)
            if (r2 != 0) goto L83
            if (r9 != 0) goto L86
            java.lang.Class r2 = r8.q()
            r4 = 0
            ro.o r2 = gp.h0.b(r0, r2, r4)
            if (r2 != 0) goto L83
            yo.k r2 = r1.i()
            if (r2 != 0) goto L53
            yo.k r2 = r1.j()
        L53:
            if (r2 == 0) goto L76
            ro.k r4 = r2.f()
            ro.o r7 = r6.a(r7, r4, r9)
            boolean r9 = r0.b()
            if (r9 == 0) goto L70
            java.lang.reflect.Member r9 = r2.m()
            ro.q r4 = ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS
            boolean r4 = r0.E(r4)
            ip.h.g(r9, r4)
        L70:
            gp.s r9 = new gp.s
            r9.<init>(r2, r3, r7)
            goto L86
        L76:
            java.lang.Class r7 = r8.q()
            yo.d r9 = r1.s()
            ro.o r9 = gp.h0.a(r0, r7, r9)
            goto L86
        L83:
            r9 = r2
            goto L86
        L85:
            r9 = r4
        L86:
            to.t r7 = r6.f26653a
            boolean r7 = r7.b()
            if (r7 == 0) goto La9
            to.t r7 = r6.f26653a
            java.lang.Iterable r7 = r7.d()
            java.util.Iterator r7 = r7.iterator()
        L98:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto La9
            java.lang.Object r2 = r7.next()
            ep.g r2 = (ep.g) r2
            ro.o r9 = r2.f(r0, r8, r1, r9)
            goto L98
        La9:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ep.b.a(ro.a0, ro.k, ro.o):ro.o");
    }

    @Override // ep.q
    public bp.h c(y yVar, ro.k kVar) {
        Collection<bp.b> collectionA;
        yo.d dVarS = yVar.B(kVar.q()).s();
        bp.g<?> gVarE0 = yVar.g().e0(yVar, dVarS, kVar);
        if (gVarE0 == null) {
            gVarE0 = yVar.s(kVar);
            collectionA = null;
        } else {
            collectionA = yVar.W().a(yVar, dVarS);
        }
        if (gVarE0 == null) {
            return null;
        }
        return gVarE0.f(yVar, kVar, collectionA);
    }

    protected u d(a0 a0Var, ro.c cVar, u uVar) throws JsonMappingException {
        ro.k kVarI = uVar.I();
        r.b bVarF = f(a0Var, cVar, kVarI, Map.class);
        r.a aVarF = bVarF == null ? r.a.USE_DEFAULTS : bVarF.f();
        Object objB = null;
        boolean zL0 = true;
        if (aVarF == r.a.USE_DEFAULTS || aVarF == r.a.ALWAYS) {
            return !a0Var.n0(z.WRITE_NULL_MAP_VALUES) ? uVar.T(null, true) : uVar;
        }
        int i11 = a.f26655b[aVarF.ordinal()];
        if (i11 == 1) {
            objB = ip.e.b(kVarI);
            if (objB != null && objB.getClass().isArray()) {
                objB = ip.c.a(objB);
            }
        } else if (i11 != 2) {
            if (i11 == 3) {
                objB = u.f32888x;
            } else if (i11 == 4 && (objB = a0Var.k0(null, bVarF.e())) != null) {
                zL0 = a0Var.l0(objB);
            }
        } else if (kVarI.d()) {
            objB = u.f32888x;
        }
        return uVar.T(objB, zL0);
    }

    protected ro.o<Object> e(a0 a0Var, yo.b bVar) throws JsonMappingException {
        Object objG = a0Var.X().g(bVar);
        if (objG != null) {
            return a0Var.v0(bVar, objG);
        }
        return null;
    }

    protected r.b f(a0 a0Var, ro.c cVar, ro.k kVar, Class<?> cls) throws JsonMappingException {
        y yVarK = a0Var.k();
        r.b bVarQ = yVarK.q(cls, cVar.o(yVarK.S()));
        r.b bVarQ2 = yVarK.q(kVar.q(), null);
        if (bVarQ2 != null) {
            int i11 = a.f26655b[bVarQ2.h().ordinal()];
            if (i11 == 4) {
                return bVarQ.k(bVarQ2.e());
            }
            if (i11 != 6) {
                return bVarQ.l(bVarQ2.h());
            }
        }
        return bVarQ;
    }

    protected ro.o<Object> g(a0 a0Var, yo.b bVar) throws JsonMappingException {
        Object objX = a0Var.X().x(bVar);
        if (objX != null) {
            return a0Var.v0(bVar, objX);
        }
        return null;
    }

    protected ro.o<?> h(a0 a0Var, hp.a aVar, ro.c cVar, boolean z11, bp.h hVar, ro.o<Object> oVar) throws JsonMappingException {
        hp.a aVar2;
        ro.c cVar2;
        bp.h hVar2;
        ro.o<Object> oVar2;
        y yVarK = a0Var.k();
        Iterator<r> it = t().iterator();
        ro.o<?> oVarB = null;
        while (true) {
            if (!it.hasNext()) {
                aVar2 = aVar;
                cVar2 = cVar;
                hVar2 = hVar;
                oVar2 = oVar;
                break;
            }
            aVar2 = aVar;
            cVar2 = cVar;
            hVar2 = hVar;
            oVar2 = oVar;
            oVarB = it.next().c(yVarK, aVar2, cVar2, hVar2, oVar2);
            if (oVarB != null) {
                break;
            }
            aVar = aVar2;
            cVar = cVar2;
            hVar = hVar2;
            oVar = oVar2;
        }
        if (oVarB == null) {
            Class<?> clsQ = aVar2.q();
            if (oVar2 == null || ip.h.P(oVar2)) {
                oVarB = String[].class == clsQ ? fp.n.f30612g : d0.a(clsQ);
            }
            if (oVarB == null) {
                oVarB = new gp.y(aVar2.k(), z11, hVar2, oVar2);
            }
        }
        if (this.f26653a.b()) {
            Iterator<g> it2 = this.f26653a.d().iterator();
            while (it2.hasNext()) {
                oVarB = it2.next().b(yVarK, aVar2, cVar2, oVarB);
            }
        }
        return oVarB;
    }

    protected ro.o<?> i(a0 a0Var, hp.k kVar, ro.c cVar, boolean z11, bp.h hVar, ro.o<Object> oVar) throws JsonMappingException {
        boolean zL0;
        ro.k kVarC = kVar.c();
        r.b bVarF = f(a0Var, cVar, kVarC, AtomicReference.class);
        r.a aVarF = bVarF == null ? r.a.USE_DEFAULTS : bVarF.f();
        Object objB = null;
        if (aVarF == r.a.USE_DEFAULTS || aVarF == r.a.ALWAYS) {
            zL0 = false;
        } else {
            int i11 = a.f26655b[aVarF.ordinal()];
            zL0 = true;
            if (i11 == 1) {
                objB = ip.e.b(kVarC);
                if (objB != null && objB.getClass().isArray()) {
                    objB = ip.c.a(objB);
                }
            } else if (i11 != 2) {
                if (i11 == 3) {
                    objB = u.f32888x;
                } else if (i11 == 4 && (objB = a0Var.k0(null, bVarF.e())) != null) {
                    zL0 = a0Var.l0(objB);
                }
            } else if (kVarC.d()) {
                objB = u.f32888x;
            }
        }
        return new gp.c(kVar, z11, hVar, oVar).C(objB, zL0);
    }

    public h<?> j(ro.k kVar, boolean z11, bp.h hVar, ro.o<Object> oVar) {
        return new gp.j(kVar, z11, hVar, oVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected ro.o<?> k(ro.a0 r9, hp.e r10, ro.c r11, boolean r12, bp.h r13, ro.o<java.lang.Object> r14) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r8 = this;
            ro.y r1 = r9.k()
            java.lang.Iterable r0 = r8.t()
            java.util.Iterator r6 = r0.iterator()
            r7 = 0
            r0 = r7
        Le:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L2a
            java.lang.Object r0 = r6.next()
            ep.r r0 = (ep.r) r0
            r2 = r10
            r3 = r11
            r4 = r13
            r5 = r14
            ro.o r0 = r0.e(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L25
            goto L2e
        L25:
            r10 = r2
            r11 = r3
            r13 = r4
            r14 = r5
            goto Le
        L2a:
            r2 = r10
            r3 = r11
            r4 = r13
            r5 = r14
        L2e:
            if (r0 != 0) goto L9a
            ro.o r0 = r8.B(r9, r2, r3)
            if (r0 != 0) goto L9a
            io.k$d r9 = r3.g(r7)
            io.k$c r9 = r9.i()
            io.k$c r10 = io.k.c.OBJECT
            if (r9 != r10) goto L43
            return r7
        L43:
            java.lang.Class r9 = r2.q()
            java.lang.Class<java.util.EnumSet> r10 = java.util.EnumSet.class
            boolean r10 = r10.isAssignableFrom(r9)
            if (r10 == 0) goto L60
            ro.k r9 = r2.k()
            boolean r10 = r9.F()
            if (r10 != 0) goto L5a
            goto L5b
        L5a:
            r7 = r9
        L5b:
            ro.o r0 = r8.n(r7)
            goto L9a
        L60:
            ro.k r10 = r2.k()
            java.lang.Class r10 = r10.q()
            boolean r9 = r8.F(r9)
            java.lang.Class<java.lang.String> r11 = java.lang.String.class
            if (r9 == 0) goto L85
            if (r10 != r11) goto L7c
            boolean r9 = ip.h.P(r5)
            if (r9 == 0) goto L90
            fp.f r9 = fp.f.f30567d
        L7a:
            r0 = r9
            goto L90
        L7c:
            ro.k r9 = r2.k()
            ep.h r9 = r8.o(r9, r12, r4, r5)
            goto L7a
        L85:
            if (r10 != r11) goto L90
            boolean r9 = ip.h.P(r5)
            if (r9 == 0) goto L90
            fp.o r9 = fp.o.f30614d
            goto L7a
        L90:
            if (r0 != 0) goto L9a
            ro.k r9 = r2.k()
            ep.h r0 = r8.j(r9, r12, r4, r5)
        L9a:
            to.t r9 = r8.f26653a
            boolean r9 = r9.b()
            if (r9 == 0) goto Lbd
            to.t r9 = r8.f26653a
            java.lang.Iterable r9 = r9.d()
            java.util.Iterator r9 = r9.iterator()
        Lac:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto Lbd
            java.lang.Object r10 = r9.next()
            ep.g r10 = (ep.g) r10
            ro.o r0 = r10.d(r1, r2, r3, r0)
            goto Lac
        Lbd:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ep.b.k(ro.a0, hp.e, ro.c, boolean, bp.h, ro.o):ro.o");
    }

    protected ro.o<?> l(a0 a0Var, ro.k kVar, ro.c cVar, boolean z11) throws JsonMappingException {
        y yVarK = a0Var.k();
        if (!z11 && kVar.R() && (!kVar.E() || !kVar.k().J())) {
            z11 = true;
        }
        bp.h hVarC = c(yVarK, kVar.k());
        if (hVarC != null) {
            z11 = false;
        }
        boolean z12 = z11;
        ro.o<Object> oVarE = e(a0Var, cVar.s());
        ro.o<?> oVarC = null;
        if (kVar.K()) {
            hp.h hVar = (hp.h) kVar;
            ro.o<Object> oVarG = g(a0Var, cVar.s());
            if (hVar instanceof hp.i) {
                return s(a0Var, (hp.i) hVar, cVar, z12, oVarG, hVarC, oVarE);
            }
            ro.c cVar2 = cVar;
            Iterator<r> it = t().iterator();
            while (it.hasNext()) {
                ro.c cVar3 = cVar2;
                oVarC = it.next().a(yVarK, hVar, cVar3, oVarG, hVarC, oVarE);
                cVar2 = cVar3;
                if (oVarC != null) {
                    break;
                }
            }
            if (oVarC == null) {
                oVarC = B(a0Var, kVar, cVar2);
            }
            if (oVarC != null && this.f26653a.b()) {
                Iterator<g> it2 = this.f26653a.d().iterator();
                while (it2.hasNext()) {
                    oVarC = it2.next().g(yVarK, hVar, cVar2, oVarC);
                }
            }
            return oVarC;
        }
        ro.c cVar4 = cVar;
        if (!kVar.C()) {
            if (kVar.B()) {
                return h(a0Var, (hp.a) kVar, cVar4, z12, hVarC, oVarE);
            }
            return null;
        }
        hp.d dVar = (hp.d) kVar;
        if (dVar instanceof hp.e) {
            return k(a0Var, (hp.e) dVar, cVar4, z12, hVarC, oVarE);
        }
        Iterator<r> it3 = t().iterator();
        while (it3.hasNext()) {
            ro.c cVar5 = cVar4;
            oVarC = it3.next().f(yVarK, dVar, cVar5, hVarC, oVarE);
            cVar4 = cVar5;
            if (oVarC != null) {
                break;
            }
        }
        if (oVarC == null) {
            oVarC = B(a0Var, kVar, cVar4);
        }
        if (oVarC != null && this.f26653a.b()) {
            Iterator<g> it4 = this.f26653a.d().iterator();
            while (it4.hasNext()) {
                oVarC = it4.next().c(yVarK, dVar, cVar4, oVarC);
            }
        }
        return oVarC;
    }

    protected ro.o<?> m(y yVar, ro.k kVar, ro.c cVar) throws JsonMappingException {
        k.d dVarG = cVar.g(null);
        if (dVarG.i() == k.c.OBJECT) {
            ((yo.s) cVar).O("declaringClass");
            return null;
        }
        ro.o<?> oVarY = gp.m.y(kVar.q(), yVar, cVar, dVarG);
        if (this.f26653a.b()) {
            Iterator<g> it = this.f26653a.d().iterator();
            while (it.hasNext()) {
                oVarY = it.next().e(yVar, kVar, cVar, oVarY);
            }
        }
        return oVarY;
    }

    public ro.o<?> n(ro.k kVar) {
        return new gp.n(kVar);
    }

    public h<?> o(ro.k kVar, boolean z11, bp.h hVar, ro.o<Object> oVar) {
        return new fp.e(kVar, z11, hVar, oVar);
    }

    protected ro.o<?> p(y yVar, ro.k kVar, ro.c cVar, boolean z11, ro.k kVar2) throws JsonMappingException {
        return new gp.r(kVar2, z11, c(yVar, kVar2));
    }

    protected ro.o<?> q(y yVar, ro.k kVar, ro.c cVar, boolean z11, ro.k kVar2) throws JsonMappingException {
        return new fp.g(kVar2, z11, c(yVar, kVar2));
    }

    protected ro.o<?> r(a0 a0Var, ro.k kVar, ro.c cVar, boolean z11, ro.k kVar2, ro.k kVar3) throws JsonMappingException {
        Object objB = null;
        if (k.d.p(cVar.g(null), a0Var.b0(Map.Entry.class)).i() == k.c.OBJECT) {
            return null;
        }
        fp.h hVar = new fp.h(kVar3, kVar2, kVar3, z11, c(a0Var.k(), kVar3), null);
        ro.k kVarA = hVar.A();
        r.b bVarF = f(a0Var, cVar, kVarA, Map.Entry.class);
        r.a aVarF = bVarF == null ? r.a.USE_DEFAULTS : bVarF.f();
        if (aVarF == r.a.USE_DEFAULTS || aVarF == r.a.ALWAYS) {
            return hVar;
        }
        int i11 = a.f26655b[aVarF.ordinal()];
        boolean zL0 = true;
        if (i11 == 1) {
            objB = ip.e.b(kVarA);
            if (objB != null && objB.getClass().isArray()) {
                objB = ip.c.a(objB);
            }
        } else if (i11 != 2) {
            if (i11 == 3) {
                objB = u.f32888x;
            } else if (i11 == 4 && (objB = a0Var.k0(null, bVarF.e())) != null) {
                zL0 = a0Var.l0(objB);
            }
        } else if (kVarA.d()) {
            objB = u.f32888x;
        }
        return hVar.F(objB, zL0);
    }

    protected ro.o<?> s(a0 a0Var, hp.i iVar, ro.c cVar, boolean z11, ro.o<Object> oVar, bp.h hVar, ro.o<Object> oVar2) throws JsonMappingException {
        if (cVar.g(null).i() == k.c.OBJECT) {
            return null;
        }
        y yVarK = a0Var.k();
        Iterator<r> it = t().iterator();
        ro.o<?> oVarH = null;
        while (it.hasNext() && (oVarH = it.next().b(yVarK, iVar, cVar, oVar, hVar, oVar2)) == null) {
        }
        if (oVarH == null && (oVarH = B(a0Var, iVar, cVar)) == null) {
            Object objX = x(yVarK, cVar);
            p.a aVarR = yVarK.R(Map.class, cVar.s());
            Set<String> setH = aVarR == null ? null : aVarR.h();
            s.a aVarT = yVarK.T(Map.class, cVar.s());
            oVarH = d(a0Var, cVar, u.G(setH, aVarT != null ? aVarT.e() : null, iVar, z11, hVar, oVar, oVar2, objX));
        }
        if (this.f26653a.b()) {
            Iterator<g> it2 = this.f26653a.d().iterator();
            while (it2.hasNext()) {
                oVarH = it2.next().h(yVarK, iVar, cVar, oVarH);
            }
        }
        return oVarH;
    }

    protected abstract Iterable<r> t();

    protected ip.j<Object, Object> u(a0 a0Var, yo.b bVar) throws JsonMappingException {
        Object objW = a0Var.X().W(bVar);
        if (objW == null) {
            return null;
        }
        return a0Var.j(bVar, objW);
    }

    protected ro.o<?> v(a0 a0Var, yo.b bVar, ro.o<?> oVar) throws JsonMappingException {
        ip.j<Object, Object> jVarU = u(a0Var, bVar);
        return jVarU == null ? oVar : new e0(jVarU, jVarU.a(a0Var.l()), oVar);
    }

    protected Object x(y yVar, ro.c cVar) {
        return yVar.g().q(cVar.s());
    }

    protected ro.o<?> y(a0 a0Var, ro.k kVar, ro.c cVar, boolean z11) throws JsonMappingException {
        return xo.k.f87710f.c(a0Var.k(), kVar, cVar);
    }

    public ro.o<?> z(a0 a0Var, hp.k kVar, ro.c cVar, boolean z11) throws JsonMappingException {
        ro.k kVarK = kVar.k();
        bp.h hVarC = (bp.h) kVarK.t();
        y yVarK = a0Var.k();
        if (hVarC == null) {
            hVarC = c(yVarK, kVarK);
        }
        bp.h hVar = hVarC;
        ro.o<Object> oVar = (ro.o) kVarK.u();
        Iterator<r> it = t().iterator();
        while (it.hasNext()) {
            hp.k kVar2 = kVar;
            ro.c cVar2 = cVar;
            ro.o<?> oVarD = it.next().d(yVarK, kVar2, cVar2, hVar, oVar);
            if (oVarD != null) {
                return oVarD;
            }
            kVar = kVar2;
            cVar = cVar2;
        }
        hp.k kVar3 = kVar;
        ro.c cVar3 = cVar;
        if (kVar3.O(AtomicReference.class)) {
            return i(a0Var, kVar3, cVar3, z11, hVar, oVar);
        }
        return null;
    }
}
