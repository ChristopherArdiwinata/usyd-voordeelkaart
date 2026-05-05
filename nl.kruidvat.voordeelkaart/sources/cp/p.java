package cp;

import bp.c;
import io.e0;
import java.util.Collection;
import ro.y;

/* JADX INFO: compiled from: StdTypeResolverBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
public class p implements bp.g<p> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e0.b f21798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e0.a f21799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f21800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f21801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Class<?> f21802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected bp.f f21803f;

    /* JADX INFO: compiled from: StdTypeResolverBuilder.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f21805b;

        static {
            int[] iArr = new int[e0.b.values().length];
            f21805b = iArr;
            try {
                iArr[e0.b.DEDUCTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21805b[e0.b.CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21805b[e0.b.MINIMAL_CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21805b[e0.b.NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21805b[e0.b.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21805b[e0.b.CUSTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[e0.a.values().length];
            f21804a = iArr2;
            try {
                iArr2[e0.a.WRAPPER_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21804a[e0.a.PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21804a[e0.a.WRAPPER_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21804a[e0.a.EXTERNAL_PROPERTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21804a[e0.a.EXISTING_PROPERTY.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public p() {
        this.f21801d = false;
    }

    public static p r() {
        return new p().b(e0.b.NONE, null);
    }

    @Override // bp.g
    public bp.e e(ro.f fVar, ro.k kVar, Collection<bp.b> collection) {
        if (this.f21798a == e0.b.NONE) {
            return null;
        }
        if (kVar.L() && !l(fVar, kVar)) {
            return null;
        }
        bp.f fVarO = o(fVar, kVar, w(fVar, kVar), collection, false, true);
        ro.k kVarN = n(fVar, kVar);
        if (this.f21798a == e0.b.DEDUCTION) {
            return new c(kVar, fVarO, kVarN, fVar, collection);
        }
        int i11 = a.f21804a[this.f21799b.ordinal()];
        if (i11 == 1) {
            return new cp.a(kVar, fVarO, this.f21800c, this.f21801d, kVarN);
        }
        if (i11 != 2) {
            if (i11 == 3) {
                return new j(kVar, fVarO, this.f21800c, this.f21801d, kVarN);
            }
            if (i11 == 4) {
                return new f(kVar, fVarO, this.f21800c, this.f21801d, kVarN);
            }
            if (i11 != 5) {
                throw new IllegalStateException("Do not know how to construct standard type serializer for inclusion type: " + this.f21799b);
            }
        }
        return new h(kVar, fVarO, this.f21800c, this.f21801d, kVarN, this.f21799b, k(fVar, kVar));
    }

    @Override // bp.g
    public bp.h f(y yVar, ro.k kVar, Collection<bp.b> collection) {
        if (this.f21798a == e0.b.NONE) {
            return null;
        }
        if (kVar.L() && !l(yVar, kVar)) {
            return null;
        }
        if (this.f21798a == e0.b.DEDUCTION) {
            return d.n();
        }
        bp.f fVarO = o(yVar, kVar, t(yVar), collection, true, false);
        int i11 = a.f21804a[this.f21799b.ordinal()];
        if (i11 == 1) {
            return new b(fVarO, null);
        }
        if (i11 == 2) {
            return new i(fVarO, null, this.f21800c);
        }
        if (i11 == 3) {
            return new k(fVarO, null);
        }
        if (i11 == 4) {
            return new g(fVarO, null, this.f21800c);
        }
        if (i11 == 5) {
            return new e(fVarO, null, this.f21800c);
        }
        throw new IllegalStateException("Do not know how to construct standard type serializer for inclusion type: " + this.f21799b);
    }

    @Override // bp.g
    public Class<?> i() {
        return this.f21802e;
    }

    protected boolean j(ro.f fVar, ro.k kVar) {
        return fVar.g().e0(fVar, yo.e.m(fVar, kVar.q()), kVar) != null;
    }

    protected boolean k(ro.f fVar, ro.k kVar) {
        if (fVar.E(ro.q.REQUIRE_TYPE_ID_FOR_SUBTYPES)) {
            return true;
        }
        return j(fVar, kVar);
    }

    protected boolean l(to.q<?> qVar, ro.k kVar) {
        return false;
    }

    @Override // bp.g
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public p d(Class<?> cls) {
        this.f21802e = cls;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        if (r4.z(r2.f21802e) != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected ro.k n(ro.f r3, ro.k r4) {
        /*
            r2 = this;
            java.lang.Class<?> r0 = r2.f21802e
            if (r0 == 0) goto L3b
            java.lang.Class<java.lang.Void> r1 = java.lang.Void.class
            if (r0 == r1) goto L30
            java.lang.Class<so.k> r1 = so.k.class
            if (r0 != r1) goto Ld
            goto L30
        Ld:
            boolean r0 = r4.z(r0)
            if (r0 == 0) goto L14
            goto L2f
        L14:
            java.lang.Class<?> r0 = r2.f21802e
            boolean r0 = r4.P(r0)
            if (r0 == 0) goto L27
            hp.p r3 = r3.A()
            java.lang.Class<?> r0 = r2.f21802e
            ro.k r3 = r3.G(r4, r0)
            return r3
        L27:
            java.lang.Class<?> r0 = r2.f21802e
            boolean r0 = r4.z(r0)
            if (r0 == 0) goto L3b
        L2f:
            return r4
        L30:
            hp.p r3 = r3.A()
            java.lang.Class<?> r4 = r2.f21802e
            ro.k r3 = r3.I(r4)
            return r3
        L3b:
            ro.q r0 = ro.q.USE_BASE_TYPE_AS_DEFAULT_IMPL
            boolean r3 = r3.E(r0)
            if (r3 == 0) goto L4a
            boolean r3 = r4.A()
            if (r3 != 0) goto L4a
            return r4
        L4a:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cp.p.n(ro.f, ro.k):ro.k");
    }

    protected bp.f o(to.q<?> qVar, ro.k kVar, bp.c cVar, Collection<bp.b> collection, boolean z11, boolean z12) {
        bp.f fVar = this.f21803f;
        if (fVar != null) {
            return fVar;
        }
        e0.b bVar = this.f21798a;
        if (bVar == null) {
            throw new IllegalStateException("Cannot build, 'init()' not yet called");
        }
        int i11 = a.f21805b[bVar.ordinal()];
        if (i11 == 1 || i11 == 2) {
            return l.i(kVar, qVar, cVar);
        }
        if (i11 == 3) {
            return n.j(kVar, qVar, cVar);
        }
        if (i11 == 4) {
            return t.i(qVar, kVar, collection, z11, z12);
        }
        if (i11 == 5) {
            return null;
        }
        throw new IllegalStateException("Do not know how to construct standard type id resolver for idType: " + this.f21798a);
    }

    @Override // bp.g
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public p h(e0.a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("includeAs cannot be null");
        }
        this.f21799b = aVar;
        return this;
    }

    @Override // bp.g
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public p b(e0.b bVar, bp.f fVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("idType cannot be null");
        }
        this.f21798a = bVar;
        this.f21803f = fVar;
        this.f21800c = bVar.a();
        return this;
    }

    protected bp.c s(to.q<?> qVar, ro.k kVar, bp.c cVar) {
        throw new IllegalArgumentException(String.format("Configured `PolymorphicTypeValidator` (of type %s) denied resolution of all subtypes of base type %s", ip.h.h(cVar), ip.h.h(kVar.q())));
    }

    public bp.c t(to.q<?> qVar) {
        return qVar.x();
    }

    @Override // bp.g
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public p a(boolean z11) {
        this.f21801d = z11;
        return this;
    }

    @Override // bp.g
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public p c(String str) {
        if (str == null || str.isEmpty()) {
            str = this.f21798a.a();
        }
        this.f21800c = str;
        return this;
    }

    protected bp.c w(to.q<?> qVar, ro.k kVar) {
        bp.c cVarT = t(qVar);
        e0.b bVar = this.f21798a;
        if (bVar == e0.b.CLASS || bVar == e0.b.MINIMAL_CLASS) {
            c.b bVarA = cVarT.a(qVar, kVar);
            if (bVarA == c.b.DENIED) {
                return s(qVar, kVar, cVarT);
            }
            if (bVarA == c.b.ALLOWED) {
                return m.f21794a;
            }
        }
        return cVarT;
    }

    @Override // bp.g
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public p g(Class<?> cls) {
        if (this.f21802e == cls) {
            return this;
        }
        ip.h.o0(p.class, this, "withDefaultImpl");
        return new p(this, cls);
    }

    protected p(p pVar, Class<?> cls) {
        this.f21801d = false;
        this.f21798a = pVar.f21798a;
        this.f21799b = pVar.f21799b;
        this.f21800c = pVar.f21800c;
        this.f21801d = pVar.f21801d;
        this.f21803f = pVar.f21803f;
        this.f21802e = cls;
    }
}
