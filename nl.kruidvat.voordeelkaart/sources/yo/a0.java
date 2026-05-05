package yo;

import com.fasterxml.jackson.databind.JsonMappingException;
import io.b;
import io.b0;
import io.c0;
import io.e0;
import io.h;
import io.k;
import io.m0;
import io.p;
import io.r;
import io.s;
import io.w;
import ip.j;
import java.io.Closeable;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import ro.b;
import ro.l;
import ro.o;
import ro.p;
import so.c;
import so.f;
import so.g;

/* JADX INFO: compiled from: JacksonAnnotationIntrospector.java */
/* JADX INFO: loaded from: classes4.dex */
public class a0 extends ro.b implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class<? extends Annotation>[] f90903c = {so.g.class, io.i0.class, io.k.class, io.e0.class, io.z.class, io.g0.class, io.g.class, io.u.class};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Class<? extends Annotation>[] f90904d = {so.d.class, io.i0.class, io.k.class, io.e0.class, io.g0.class, io.g.class, io.u.class, io.v.class};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final xo.d f90905e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient ip.p<String, Boolean> f90906a = new ip.p<>(48, 48);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f90907b = true;

    /* JADX INFO: compiled from: JacksonAnnotationIntrospector.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f90908a;

        static {
            int[] iArr = new int[g.a.values().length];
            f90908a = iArr;
            try {
                iArr[g.a.ALWAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90908a[g.a.NON_NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f90908a[g.a.NON_DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f90908a[g.a.NON_EMPTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f90908a[g.a.DEFAULT_INCLUSION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        xo.d dVarD;
        try {
            dVarD = xo.d.d();
        } catch (Throwable th2) {
            ip.n.b(th2);
            dVarD = null;
        }
        f90905e = dVarD;
    }

    private JsonMappingException F0(String str) {
        return new JsonMappingException(null, str);
    }

    private JsonMappingException G0(Throwable th2, String str) {
        return new JsonMappingException((Closeable) null, str, th2);
    }

    private final Boolean I0(b bVar) {
        io.y yVar = (io.y) a(bVar, io.y.class);
        if (yVar == null || !yVar.alphabetic()) {
            return null;
        }
        return Boolean.TRUE;
    }

    private boolean L0(Class<?> cls, Class<?> cls2) {
        return cls.isPrimitive() ? cls == ip.h.c0(cls2) : cls2.isPrimitive() && cls2 == ip.h.c0(cls);
    }

    private boolean M0(ro.k kVar, Class<?> cls) {
        return kVar.L() ? kVar.z(ip.h.c0(cls)) : cls.isPrimitive() && cls == ip.h.c0(kVar.q());
    }

    private r.b O0(b bVar, r.b bVar2) {
        so.g gVar = (so.g) a(bVar, so.g.class);
        if (gVar != null) {
            int i11 = a.f90908a[gVar.include().ordinal()];
            if (i11 == 1) {
                return bVar2.n(r.a.ALWAYS);
            }
            if (i11 == 2) {
                return bVar2.n(r.a.NON_NULL);
            }
            if (i11 == 3) {
                return bVar2.n(r.a.NON_DEFAULT);
            }
            if (i11 == 4) {
                return bVar2.n(r.a.NON_EMPTY);
            }
        }
        return bVar2;
    }

    private List<bp.b> P0(String str, c0.a[] aVarArr) {
        ArrayList arrayList = new ArrayList(aVarArr.length);
        HashSet hashSet = new HashSet();
        for (c0.a aVar : aVarArr) {
            String strName = aVar.name();
            if (!strName.isEmpty() && hashSet.contains(strName)) {
                throw new IllegalArgumentException("Annotated type [" + str + "] got repeated subtype name [" + strName + "]");
            }
            hashSet.add(strName);
            arrayList.add(new bp.b(aVar.value(), strName));
            for (String str2 : aVar.names()) {
                if (!str2.isEmpty() && hashSet.contains(str2)) {
                    throw new IllegalArgumentException("Annotated type [" + str + "] got repeated subtype name [" + str2 + "]");
                }
                hashSet.add(str2);
                arrayList.add(new bp.b(aVar.value(), str2));
            }
        }
        return arrayList;
    }

    @Override // ro.b
    public ro.w A(b bVar) {
        boolean z11;
        io.l lVar = (io.l) a(bVar, io.l.class);
        if (lVar != null) {
            String strValue = lVar.value();
            if (!strValue.isEmpty()) {
                return ro.w.a(strValue);
            }
            z11 = true;
        } else {
            z11 = false;
        }
        io.w wVar = (io.w) a(bVar, io.w.class);
        if (wVar != null) {
            String strNamespace = wVar.namespace();
            return ro.w.b(wVar.value(), (strNamespace == null || !strNamespace.isEmpty()) ? strNamespace : null);
        }
        if (z11 || c(bVar, f90903c)) {
            return ro.w.f66183d;
        }
        return null;
    }

    protected Class<?> A0(Class<?> cls, Class<?> cls2) {
        Class<?> clsZ0 = z0(cls);
        if (clsZ0 == null || clsZ0 == cls2) {
            return null;
        }
        return clsZ0;
    }

    @Override // ro.b
    public Object B(d dVar) {
        so.e eVar = (so.e) a(dVar, so.e.class);
        if (eVar == null) {
            return null;
        }
        return eVar.value();
    }

    protected cp.p B0() {
        return cp.p.r();
    }

    @Override // ro.b
    public Object C(b bVar) {
        Class<? extends ro.o> clsNullsUsing;
        so.g gVar = (so.g) a(bVar, so.g.class);
        if (gVar == null || (clsNullsUsing = gVar.nullsUsing()) == o.a.class) {
            return null;
        }
        return clsNullsUsing;
    }

    protected cp.p C0() {
        return new cp.p();
    }

    @Override // ro.b
    public e0 D(b bVar) {
        io.m mVar = (io.m) a(bVar, io.m.class);
        if (mVar == null || mVar.generator() == m0.class) {
            return null;
        }
        return new e0(ro.w.a(mVar.property()), mVar.scope(), mVar.generator(), mVar.resolver());
    }

    protected ep.c D0(c.a aVar, to.q<?> qVar, d dVar, ro.k kVar) {
        ro.v vVar = aVar.required() ? ro.v.f66171h : ro.v.f66172i;
        String strValue = aVar.value();
        ro.w wVarN0 = N0(aVar.propName(), aVar.propNamespace());
        if (!wVarN0.e()) {
            wVarN0 = ro.w.a(strValue);
        }
        return fp.a.H(strValue, ip.z.K(qVar, new k0(dVar, dVar.e(), strValue, kVar), wVarN0, vVar, aVar.include()), dVar.o(), kVar);
    }

    @Override // ro.b
    public e0 E(b bVar, e0 e0Var) {
        io.n nVar = (io.n) a(bVar, io.n.class);
        if (nVar == null) {
            return e0Var;
        }
        if (e0Var == null) {
            e0Var = e0.a();
        }
        return e0Var.g(nVar.alwaysAsId());
    }

    protected ep.c E0(c.b bVar, to.q<?> qVar, d dVar) {
        ro.v vVar = bVar.required() ? ro.v.f66171h : ro.v.f66172i;
        ro.w wVarN0 = N0(bVar.name(), bVar.namespace());
        ro.k kVarE = qVar.e(bVar.type());
        ip.z zVarK = ip.z.K(qVar, new k0(dVar, dVar.e(), wVarN0.c(), kVarE), wVarN0, vVar, bVar.include());
        Class<? extends ep.s> clsValue = bVar.value();
        qVar.u();
        return ((ep.s) ip.h.l(clsValue, qVar.b())).G(qVar, dVar, zVarK, kVarE);
    }

    @Override // ro.b
    public Class<?> F(d dVar) {
        so.d dVar2 = (so.d) a(dVar, so.d.class);
        if (dVar2 == null) {
            return null;
        }
        return z0(dVar2.builder());
    }

    @Override // ro.b
    public f.a G(d dVar) {
        so.f fVar = (so.f) a(dVar, so.f.class);
        if (fVar == null) {
            return null;
        }
        return new f.a(fVar);
    }

    @Override // ro.b
    public w.a H(b bVar) {
        io.w wVar = (io.w) a(bVar, io.w.class);
        if (wVar != null) {
            return wVar.access();
        }
        return null;
    }

    protected ro.w H0(b bVar) {
        xo.d dVar;
        ro.w wVarA;
        if (!(bVar instanceof o)) {
            return null;
        }
        o oVar = (o) bVar;
        if (oVar.r() == null || (dVar = f90905e) == null || (wVarA = dVar.a(oVar)) == null) {
            return null;
        }
        return wVarA;
    }

    @Override // ro.b
    public List<ro.w> I(b bVar) {
        io.c cVar = (io.c) a(bVar, io.c.class);
        if (cVar == null) {
            return null;
        }
        String[] strArrValue = cVar.value();
        int length = strArrValue.length;
        if (length == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(length);
        for (String str : strArrValue) {
            arrayList.add(ro.w.a(str));
        }
        return arrayList;
    }

    @Override // ro.b
    public bp.g<?> J(to.q<?> qVar, k kVar, ro.k kVar2) {
        if (kVar2.k() != null) {
            return J0(qVar, kVar, kVar2);
        }
        throw new IllegalArgumentException("Must call method with a container or reference type (got " + kVar2 + ")");
    }

    protected bp.g<?> J0(to.q<?> qVar, b bVar, ro.k kVar) {
        bp.g<?> gVarC0;
        io.e0 e0Var = (io.e0) a(bVar, io.e0.class);
        so.i iVar = (so.i) a(bVar, so.i.class);
        if (iVar != null) {
            if (e0Var == null) {
                return null;
            }
            gVarC0 = qVar.I(bVar, iVar.value());
        } else {
            if (e0Var == null) {
                return null;
            }
            if (e0Var.use() == e0.b.NONE) {
                return B0();
            }
            gVarC0 = C0();
        }
        so.h hVar = (so.h) a(bVar, so.h.class);
        bp.f fVarH = hVar != null ? qVar.H(bVar, hVar.value()) : null;
        if (fVarH != null) {
            fVarH.c(kVar);
        }
        bp.g gVarB = gVarC0.b(e0Var.use(), fVarH);
        e0.a aVarInclude = e0Var.include();
        if (aVarInclude == e0.a.EXTERNAL_PROPERTY && (bVar instanceof d)) {
            aVarInclude = e0.a.PROPERTY;
        }
        bp.g gVarC = gVarB.h(aVarInclude).c(e0Var.property());
        Class<?> clsDefaultImpl = e0Var.defaultImpl();
        if (clsDefaultImpl != e0.c.class && !clsDefaultImpl.isAnnotation()) {
            gVarC = gVarC.d(clsDefaultImpl);
        }
        return gVarC.a(e0Var.visible());
    }

    @Override // ro.b
    public String K(b bVar) {
        io.w wVar = (io.w) a(bVar, io.w.class);
        if (wVar == null) {
            return null;
        }
        String strDefaultValue = wVar.defaultValue();
        if (strDefaultValue.isEmpty()) {
            return null;
        }
        return strDefaultValue;
    }

    protected boolean K0(b bVar) {
        Boolean boolB;
        io.o oVar = (io.o) a(bVar, io.o.class);
        if (oVar != null) {
            return oVar.value();
        }
        xo.d dVar = f90905e;
        if (dVar == null || (boolB = dVar.b(bVar)) == null) {
            return false;
        }
        return boolB.booleanValue();
    }

    @Override // ro.b
    public String L(b bVar) {
        io.x xVar = (io.x) a(bVar, io.x.class);
        if (xVar == null) {
            return null;
        }
        return xVar.value();
    }

    @Override // ro.b
    public p.a M(to.q<?> qVar, b bVar) {
        io.p pVar = (io.p) a(bVar, io.p.class);
        return pVar == null ? p.a.f() : p.a.i(pVar);
    }

    @Override // ro.b
    @Deprecated
    public p.a N(b bVar) {
        return M(null, bVar);
    }

    protected ro.w N0(String str, String str2) {
        return str.isEmpty() ? ro.w.f66183d : (str2 == null || str2.isEmpty()) ? ro.w.a(str) : ro.w.b(str, str2);
    }

    @Override // ro.b
    public r.b O(b bVar) {
        io.r rVar = (io.r) a(bVar, io.r.class);
        r.b bVarC = rVar == null ? r.b.c() : r.b.d(rVar);
        return bVarC.h() == r.a.USE_DEFAULTS ? O0(bVar, bVarC) : bVarC;
    }

    @Override // ro.b
    public s.a P(to.q<?> qVar, b bVar) {
        io.s sVar = (io.s) a(bVar, io.s.class);
        return sVar == null ? s.a.c() : s.a.d(sVar);
    }

    @Override // ro.b
    public Integer Q(b bVar) {
        int iIndex;
        io.w wVar = (io.w) a(bVar, io.w.class);
        if (wVar == null || (iIndex = wVar.index()) == -1) {
            return null;
        }
        return Integer.valueOf(iIndex);
    }

    @Override // ro.b
    public bp.g<?> R(to.q<?> qVar, k kVar, ro.k kVar2) {
        if (kVar2.E() || kVar2.d()) {
            return null;
        }
        return J0(qVar, kVar, kVar2);
    }

    @Override // ro.b
    public b.a S(k kVar) {
        io.u uVar = (io.u) a(kVar, io.u.class);
        if (uVar != null) {
            return b.a.e(uVar.value());
        }
        io.g gVar = (io.g) a(kVar, io.g.class);
        if (gVar != null) {
            return b.a.a(gVar.value());
        }
        return null;
    }

    @Override // ro.b
    public ro.w T(to.q<?> qVar, i iVar, ro.w wVar) {
        return null;
    }

    @Override // ro.b
    public ro.w U(d dVar) {
        io.a0 a0Var = (io.a0) a(dVar, io.a0.class);
        if (a0Var == null) {
            return null;
        }
        String strNamespace = a0Var.namespace();
        return ro.w.b(a0Var.value(), (strNamespace == null || !strNamespace.isEmpty()) ? strNamespace : null);
    }

    @Override // ro.b
    public Object V(k kVar) {
        so.g gVar = (so.g) a(kVar, so.g.class);
        if (gVar == null) {
            return null;
        }
        return A0(gVar.contentConverter(), j.a.class);
    }

    @Override // ro.b
    public Object W(b bVar) {
        so.g gVar = (so.g) a(bVar, so.g.class);
        if (gVar == null) {
            return null;
        }
        return A0(gVar.converter(), j.a.class);
    }

    @Override // ro.b
    public String[] X(d dVar) {
        io.y yVar = (io.y) a(dVar, io.y.class);
        if (yVar == null) {
            return null;
        }
        return yVar.value();
    }

    @Override // ro.b
    public Boolean Y(b bVar) {
        return I0(bVar);
    }

    @Override // ro.b
    public g.b Z(b bVar) {
        so.g gVar = (so.g) a(bVar, so.g.class);
        if (gVar == null) {
            return null;
        }
        return gVar.typing();
    }

    @Override // ro.b
    public Object a0(b bVar) {
        Class<? extends ro.o> clsUsing;
        so.g gVar = (so.g) a(bVar, so.g.class);
        if (gVar != null && (clsUsing = gVar.using()) != o.a.class) {
            return clsUsing;
        }
        io.z zVar = (io.z) a(bVar, io.z.class);
        if (zVar == null || !zVar.value()) {
            return null;
        }
        return new gp.z(bVar.e());
    }

    @Override // ro.b
    public b0.a b0(b bVar) {
        return b0.a.d((io.b0) a(bVar, io.b0.class));
    }

    @Override // ro.b
    public List<bp.b> c0(b bVar) {
        io.c0 c0Var = (io.c0) a(bVar, io.c0.class);
        if (c0Var == null) {
            return null;
        }
        c0.a[] aVarArrValue = c0Var.value();
        if (c0Var.failOnRepeatedNames()) {
            return P0(bVar.d(), aVarArrValue);
        }
        ArrayList arrayList = new ArrayList(aVarArrValue.length);
        for (c0.a aVar : aVarArrValue) {
            arrayList.add(new bp.b(aVar.value(), aVar.name()));
            for (String str : aVar.names()) {
                arrayList.add(new bp.b(aVar.value(), str));
            }
        }
        return arrayList;
    }

    @Override // ro.b
    public void d(to.q<?> qVar, d dVar, List<ep.c> list) {
        so.c cVar = (so.c) a(dVar, so.c.class);
        if (cVar == null) {
            return;
        }
        boolean zPrepend = cVar.prepend();
        c.a[] aVarArrAttrs = cVar.attrs();
        int length = aVarArrAttrs.length;
        ro.k kVarE = null;
        for (int i11 = 0; i11 < length; i11++) {
            if (kVarE == null) {
                kVarE = qVar.e(Object.class);
            }
            ep.c cVarD0 = D0(aVarArrAttrs[i11], qVar, dVar, kVarE);
            if (zPrepend) {
                list.add(i11, cVarD0);
            } else {
                list.add(cVarD0);
            }
        }
        c.b[] bVarArrProps = cVar.props();
        int length2 = bVarArrProps.length;
        for (int i12 = 0; i12 < length2; i12++) {
            ep.c cVarE0 = E0(bVarArrProps[i12], qVar, dVar);
            if (zPrepend) {
                list.add(i12, cVarE0);
            } else {
                list.add(cVarE0);
            }
        }
    }

    @Override // ro.b
    public String d0(d dVar) {
        io.f0 f0Var = (io.f0) a(dVar, io.f0.class);
        if (f0Var == null) {
            return null;
        }
        return f0Var.value();
    }

    @Override // ro.b
    public l0<?> e(d dVar, l0<?> l0Var) {
        io.f fVar = (io.f) a(dVar, io.f.class);
        return fVar == null ? l0Var : l0Var.a(fVar);
    }

    @Override // ro.b
    public bp.g<?> e0(to.q<?> qVar, d dVar, ro.k kVar) {
        return J0(qVar, dVar, kVar);
    }

    @Override // ro.b
    public Object f(b bVar) {
        Class<? extends ro.l> clsContentUsing;
        so.d dVar = (so.d) a(bVar, so.d.class);
        if (dVar == null || (clsContentUsing = dVar.contentUsing()) == l.a.class) {
            return null;
        }
        return clsContentUsing;
    }

    @Override // ro.b
    public ip.s f0(k kVar) {
        io.g0 g0Var = (io.g0) a(kVar, io.g0.class);
        if (g0Var == null || !g0Var.enabled()) {
            return null;
        }
        return ip.s.b(g0Var.prefix(), g0Var.suffix());
    }

    @Override // ro.b
    public Object g(b bVar) {
        Class<? extends ro.o> clsContentUsing;
        so.g gVar = (so.g) a(bVar, so.g.class);
        if (gVar == null || (clsContentUsing = gVar.contentUsing()) == o.a.class) {
            return null;
        }
        return clsContentUsing;
    }

    @Override // ro.b
    public Object g0(d dVar) {
        so.j jVar = (so.j) a(dVar, so.j.class);
        if (jVar == null) {
            return null;
        }
        return jVar.value();
    }

    @Override // ro.b
    public h.a h(to.q<?> qVar, b bVar) {
        xo.d dVar;
        Boolean boolC;
        io.h hVar = (io.h) a(bVar, io.h.class);
        if (hVar != null) {
            return hVar.mode();
        }
        if (this.f90907b && qVar.E(ro.q.INFER_CREATOR_FROM_CONSTRUCTOR_PROPERTIES) && (bVar instanceof f) && (dVar = f90905e) != null && (boolC = dVar.c(bVar)) != null && boolC.booleanValue()) {
            return h.a.PROPERTIES;
        }
        return null;
    }

    @Override // ro.b
    public Class<?>[] h0(b bVar) {
        io.i0 i0Var = (io.i0) a(bVar, io.i0.class);
        if (i0Var == null) {
            return null;
        }
        return i0Var.value();
    }

    @Override // ro.b
    @Deprecated
    public h.a i(b bVar) {
        io.h hVar = (io.h) a(bVar, io.h.class);
        if (hVar == null) {
            return null;
        }
        return hVar.mode();
    }

    @Override // ro.b
    public Enum<?> j(Class<Enum<?>> cls) {
        return ip.h.v(cls, io.i.class);
    }

    @Override // ro.b
    public Boolean j0(b bVar) {
        io.d dVar = (io.d) a(bVar, io.d.class);
        if (dVar == null) {
            return null;
        }
        return Boolean.valueOf(dVar.enabled());
    }

    @Override // ro.b
    public Object k(k kVar) {
        so.d dVar = (so.d) a(kVar, so.d.class);
        if (dVar == null) {
            return null;
        }
        return A0(dVar.contentConverter(), j.a.class);
    }

    @Override // ro.b
    @Deprecated
    public boolean k0(l lVar) {
        return b(lVar, io.d.class);
    }

    @Override // ro.b
    public Object l(b bVar) {
        so.d dVar = (so.d) a(bVar, so.d.class);
        if (dVar == null) {
            return null;
        }
        return A0(dVar.converter(), j.a.class);
    }

    @Override // ro.b
    public Boolean l0(b bVar) {
        io.e eVar = (io.e) a(bVar, io.e.class);
        if (eVar == null) {
            return null;
        }
        return Boolean.valueOf(eVar.enabled());
    }

    @Override // ro.b
    public Object m(b bVar) {
        Class<? extends ro.l> clsUsing;
        so.d dVar = (so.d) a(bVar, so.d.class);
        if (dVar == null || (clsUsing = dVar.using()) == l.a.class) {
            return null;
        }
        return clsUsing;
    }

    @Override // ro.b
    public Boolean m0(to.q<?> qVar, b bVar) {
        io.t tVar = (io.t) a(bVar, io.t.class);
        if (tVar == null) {
            return null;
        }
        return Boolean.valueOf(tVar.value());
    }

    @Override // ro.b
    public void n(Class<?> cls, Enum<?>[] enumArr, String[][] strArr) {
        io.c cVar;
        for (Field field : cls.getDeclaredFields()) {
            if (field.isEnumConstant() && (cVar = (io.c) field.getAnnotation(io.c.class)) != null) {
                String[] strArrValue = cVar.value();
                if (strArrValue.length != 0) {
                    String name = field.getName();
                    int length = enumArr.length;
                    for (int i11 = 0; i11 < length; i11++) {
                        if (name.equals(enumArr[i11].name())) {
                            strArr[i11] = strArrValue;
                        }
                    }
                }
            }
        }
    }

    @Override // ro.b
    public Boolean n0(b bVar) {
        io.h0 h0Var = (io.h0) a(bVar, io.h0.class);
        if (h0Var == null) {
            return null;
        }
        return Boolean.valueOf(h0Var.value());
    }

    @Override // ro.b
    public Object o(to.q<?> qVar, d dVar) {
        so.a aVar = (so.a) a(dVar, so.a.class);
        if (aVar == null) {
            return null;
        }
        return aVar.value();
    }

    @Override // ro.b
    @Deprecated
    public boolean o0(l lVar) {
        io.h0 h0Var = (io.h0) a(lVar, io.h0.class);
        return h0Var != null && h0Var.value();
    }

    @Override // ro.b
    public String[] p(Class<?> cls, Enum<?>[] enumArr, String[] strArr) {
        io.w wVar;
        HashMap map = null;
        for (Field field : cls.getDeclaredFields()) {
            if (field.isEnumConstant() && (wVar = (io.w) field.getAnnotation(io.w.class)) != null) {
                String strValue = wVar.value();
                if (!strValue.isEmpty()) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(field.getName(), strValue);
                }
            }
        }
        if (map != null) {
            int length = enumArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                String str = (String) map.get(enumArr[i11].name());
                if (str != null) {
                    strArr[i11] = str;
                }
            }
        }
        return strArr;
    }

    @Override // ro.b
    @Deprecated
    public boolean p0(b bVar) {
        xo.d dVar;
        Boolean boolC;
        io.h hVar = (io.h) a(bVar, io.h.class);
        if (hVar != null) {
            return hVar.mode() != h.a.DISABLED;
        }
        if (!this.f90907b || !(bVar instanceof f) || (dVar = f90905e) == null || (boolC = dVar.c(bVar)) == null) {
            return false;
        }
        return boolC.booleanValue();
    }

    @Override // ro.b
    public Object q(b bVar) {
        io.j jVar = (io.j) a(bVar, io.j.class);
        if (jVar == null) {
            return null;
        }
        String strValue = jVar.value();
        if (strValue.isEmpty()) {
            return null;
        }
        return strValue;
    }

    @Override // ro.b
    public boolean q0(k kVar) {
        return K0(kVar);
    }

    @Override // ro.b
    public k.d r(b bVar) {
        io.k kVar = (io.k) a(bVar, io.k.class);
        if (kVar == null) {
            return null;
        }
        return k.d.d(kVar);
    }

    @Override // ro.b
    public Boolean r0(k kVar) {
        io.w wVar = (io.w) a(kVar, io.w.class);
        if (wVar != null) {
            return Boolean.valueOf(wVar.required());
        }
        return null;
    }

    @Override // ro.b
    public String s(k kVar) {
        ro.w wVarH0 = H0(kVar);
        if (wVarH0 == null) {
            return null;
        }
        return wVarH0.c();
    }

    @Override // ro.b
    public boolean s0(Annotation annotation) {
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        String name = clsAnnotationType.getName();
        Boolean boolValueOf = this.f90906a.get(name);
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(clsAnnotationType.getAnnotation(io.a.class) != null);
            this.f90906a.putIfAbsent(name, boolValueOf);
        }
        return boolValueOf.booleanValue();
    }

    @Override // ro.b
    public b.a t(k kVar) {
        String name;
        io.b bVar = (io.b) a(kVar, io.b.class);
        if (bVar == null) {
            return null;
        }
        b.a aVarD = b.a.d(bVar);
        if (aVarD.f()) {
            return aVarD;
        }
        if (kVar instanceof l) {
            l lVar = (l) kVar;
            name = lVar.v() == 0 ? kVar.e().getName() : lVar.y(0).getName();
        } else {
            name = kVar.e().getName();
        }
        return aVarD.h(name);
    }

    @Override // ro.b
    public Boolean t0(d dVar) {
        io.q qVar = (io.q) a(dVar, io.q.class);
        if (qVar == null) {
            return null;
        }
        return Boolean.valueOf(qVar.value());
    }

    @Override // ro.b
    @Deprecated
    public Object u(k kVar) {
        b.a aVarT = t(kVar);
        if (aVarT == null) {
            return null;
        }
        return aVarT.e();
    }

    @Override // ro.b
    public Boolean u0(k kVar) {
        return Boolean.valueOf(b(kVar, io.d0.class));
    }

    @Override // ro.b
    public Object v(b bVar) {
        Class<? extends ro.p> clsKeyUsing;
        so.d dVar = (so.d) a(bVar, so.d.class);
        if (dVar == null || (clsKeyUsing = dVar.keyUsing()) == p.a.class) {
            return null;
        }
        return clsKeyUsing;
    }

    @Override // ro.b
    public ro.k w0(to.q<?> qVar, b bVar, ro.k kVar) throws JsonMappingException {
        hp.p pVarA = qVar.A();
        so.d dVar = (so.d) a(bVar, so.d.class);
        Class<?> clsZ0 = dVar == null ? null : z0(dVar.as());
        if (clsZ0 != null && !kVar.z(clsZ0) && !M0(kVar, clsZ0)) {
            try {
                kVar = pVarA.G(kVar, clsZ0);
            } catch (IllegalArgumentException e11) {
                throw G0(e11, String.format("Failed to narrow type %s with annotation (value %s), from '%s': %s", kVar, clsZ0.getName(), bVar.d(), e11.getMessage()));
            }
        }
        if (kVar.K()) {
            ro.k kVarP = kVar.p();
            Class<?> clsZ02 = dVar == null ? null : z0(dVar.keyAs());
            if (clsZ02 != null && !M0(kVarP, clsZ02)) {
                try {
                    kVar = ((hp.h) kVar).e0(pVarA.G(kVarP, clsZ02));
                } catch (IllegalArgumentException e12) {
                    throw G0(e12, String.format("Failed to narrow key type of %s with concrete-type annotation (value %s), from '%s': %s", kVar, clsZ02.getName(), bVar.d(), e12.getMessage()));
                }
            }
        }
        ro.k kVarK = kVar.k();
        if (kVarK != null) {
            Class<?> clsZ03 = dVar != null ? z0(dVar.contentAs()) : null;
            if (clsZ03 != null && !M0(kVarK, clsZ03)) {
                try {
                    return kVar.S(pVarA.G(kVarK, clsZ03));
                } catch (IllegalArgumentException e13) {
                    throw G0(e13, String.format("Failed to narrow value type of %s with concrete-type annotation (value %s), from '%s': %s", kVar, clsZ03.getName(), bVar.d(), e13.getMessage()));
                }
            }
        }
        return kVar;
    }

    @Override // ro.b
    public Object x(b bVar) {
        Class<? extends ro.o> clsKeyUsing;
        so.g gVar = (so.g) a(bVar, so.g.class);
        if (gVar == null || (clsKeyUsing = gVar.keyUsing()) == o.a.class) {
            return null;
        }
        return clsKeyUsing;
    }

    @Override // ro.b
    public ro.k x0(to.q<?> qVar, b bVar, ro.k kVar) throws JsonMappingException {
        ro.k kVarW;
        ro.k kVarW2;
        hp.p pVarA = qVar.A();
        so.g gVar = (so.g) a(bVar, so.g.class);
        Class<?> clsZ0 = gVar == null ? null : z0(gVar.as());
        if (clsZ0 != null) {
            if (kVar.z(clsZ0)) {
                kVar = kVar.W();
            } else {
                Class<?> clsQ = kVar.q();
                try {
                    if (clsZ0.isAssignableFrom(clsQ)) {
                        kVar = pVarA.C(kVar, clsZ0);
                    } else if (clsQ.isAssignableFrom(clsZ0)) {
                        kVar = pVarA.G(kVar, clsZ0);
                    } else {
                        if (!L0(clsQ, clsZ0)) {
                            throw F0(String.format("Cannot refine serialization type %s into %s; types not related", kVar, clsZ0.getName()));
                        }
                        kVar = kVar.W();
                    }
                } catch (IllegalArgumentException e11) {
                    throw G0(e11, String.format("Failed to widen type %s with annotation (value %s), from '%s': %s", kVar, clsZ0.getName(), bVar.d(), e11.getMessage()));
                }
            }
        }
        if (kVar.K()) {
            ro.k kVarP = kVar.p();
            Class<?> clsZ02 = gVar == null ? null : z0(gVar.keyAs());
            if (clsZ02 != null) {
                if (kVarP.z(clsZ02)) {
                    kVarW2 = kVarP.W();
                } else {
                    Class<?> clsQ2 = kVarP.q();
                    try {
                        if (clsZ02.isAssignableFrom(clsQ2)) {
                            kVarW2 = pVarA.C(kVarP, clsZ02);
                        } else if (clsQ2.isAssignableFrom(clsZ02)) {
                            kVarW2 = pVarA.G(kVarP, clsZ02);
                        } else {
                            if (!L0(clsQ2, clsZ02)) {
                                throw F0(String.format("Cannot refine serialization key type %s into %s; types not related", kVarP, clsZ02.getName()));
                            }
                            kVarW2 = kVarP.W();
                        }
                    } catch (IllegalArgumentException e12) {
                        throw G0(e12, String.format("Failed to widen key type of %s with concrete-type annotation (value %s), from '%s': %s", kVar, clsZ02.getName(), bVar.d(), e12.getMessage()));
                    }
                }
                kVar = ((hp.h) kVar).e0(kVarW2);
            }
        }
        ro.k kVarK = kVar.k();
        if (kVarK != null) {
            Class<?> clsZ03 = gVar != null ? z0(gVar.contentAs()) : null;
            if (clsZ03 != null) {
                if (kVarK.z(clsZ03)) {
                    kVarW = kVarK.W();
                } else {
                    Class<?> clsQ3 = kVarK.q();
                    try {
                        if (clsZ03.isAssignableFrom(clsQ3)) {
                            kVarW = pVarA.C(kVarK, clsZ03);
                        } else if (clsQ3.isAssignableFrom(clsZ03)) {
                            kVarW = pVarA.G(kVarK, clsZ03);
                        } else {
                            if (!L0(clsQ3, clsZ03)) {
                                throw F0(String.format("Cannot refine serialization content type %s into %s; types not related", kVarK, clsZ03.getName()));
                            }
                            kVarW = kVarK.W();
                        }
                    } catch (IllegalArgumentException e13) {
                        throw G0(e13, String.format("Internal error: failed to refine value type of %s with concrete-type annotation (value %s), from '%s': %s", kVar, clsZ03.getName(), bVar.d(), e13.getMessage()));
                    }
                }
                return kVar.S(kVarW);
            }
        }
        return kVar;
    }

    @Override // ro.b
    public Boolean y(b bVar) {
        io.v vVar = (io.v) a(bVar, io.v.class);
        if (vVar == null) {
            return null;
        }
        return vVar.value().a();
    }

    @Override // ro.b
    public l y0(to.q<?> qVar, l lVar, l lVar2) {
        Class<?> clsY = lVar.y(0);
        Class<?> clsY2 = lVar2.y(0);
        if (!clsY.isPrimitive()) {
            if (!clsY2.isPrimitive()) {
                if (clsY == String.class) {
                    if (clsY2 != String.class) {
                    }
                } else if (clsY2 == String.class) {
                }
                return null;
            }
            return lVar2;
        }
        if (clsY2.isPrimitive()) {
            return null;
        }
        return lVar;
    }

    @Override // ro.b
    public ro.w z(b bVar) {
        boolean z11;
        io.b0 b0Var = (io.b0) a(bVar, io.b0.class);
        if (b0Var != null) {
            String strValue = b0Var.value();
            if (!strValue.isEmpty()) {
                return ro.w.a(strValue);
            }
            z11 = true;
        } else {
            z11 = false;
        }
        io.w wVar = (io.w) a(bVar, io.w.class);
        if (wVar != null) {
            String strNamespace = wVar.namespace();
            return ro.w.b(wVar.value(), (strNamespace == null || !strNamespace.isEmpty()) ? strNamespace : null);
        }
        if (z11 || c(bVar, f90904d)) {
            return ro.w.f66183d;
        }
        return null;
    }

    protected Class<?> z0(Class<?> cls) {
        if (cls == null || ip.h.J(cls)) {
            return null;
        }
        return cls;
    }
}
