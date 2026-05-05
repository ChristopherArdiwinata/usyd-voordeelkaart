package yo;

import io.h;
import io.k;
import io.r;
import ip.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ro.b;
import so.f;

/* JADX INFO: compiled from: BasicBeanDescription.java */
/* JADX INFO: loaded from: classes4.dex */
public class s extends ro.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Class<?>[] f91052j = new Class[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final f0 f91053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final to.q<?> f91054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ro.b f91055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final d f91056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Class<?>[] f91057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected boolean f91058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected List<u> f91059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected e0 f91060i;

    protected s(f0 f0Var, ro.k kVar, d dVar) {
        super(kVar);
        this.f91053b = f0Var;
        to.q<?> qVarE = f0Var.E();
        this.f91054c = qVarE;
        if (qVarE == null) {
            this.f91055d = null;
        } else {
            this.f91055d = qVarE.g();
        }
        this.f91056e = dVar;
    }

    public static s J(f0 f0Var) {
        return new s(f0Var);
    }

    public static s K(to.q<?> qVar, ro.k kVar, d dVar) {
        return new s(qVar, kVar, dVar, Collections.EMPTY_LIST);
    }

    public static s L(f0 f0Var) {
        return new s(f0Var);
    }

    @Override // ro.c
    public boolean A() {
        return this.f91056e.s();
    }

    @Override // ro.c
    public Object B(boolean z11) {
        f fVarQ = this.f91056e.q();
        if (fVarQ == null) {
            return null;
        }
        if (z11) {
            fVarQ.i(this.f91054c.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        try {
            return fVarQ.q();
        } catch (Exception e11) {
            e = e11;
            while (e.getCause() != null) {
                e = e.getCause();
            }
            ip.h.i0(e);
            ip.h.k0(e);
            throw new IllegalArgumentException("Failed to instantiate bean of type " + this.f91056e.n().getName() + ": (" + e.getClass().getName() + ") " + ip.h.o(e), e);
        }
    }

    protected ip.j<Object, Object> E(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof ip.j) {
            return (ip.j) obj;
        }
        if (!(obj instanceof Class)) {
            throw new IllegalStateException("AnnotationIntrospector returned Converter definition of type " + obj.getClass().getName() + "; expected type Converter or Class<Converter> instead");
        }
        Class cls = (Class) obj;
        if (cls == j.a.class || ip.h.J(cls)) {
            return null;
        }
        if (ip.j.class.isAssignableFrom(cls)) {
            this.f91054c.u();
            return (ip.j) ip.h.l(cls, this.f91054c.b());
        }
        throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<Converter>");
    }

    protected List<u> F() {
        if (this.f91059h == null) {
            this.f91059h = this.f91053b.K();
        }
        return this.f91059h;
    }

    public boolean G(u uVar) {
        if (M(uVar.getFullName())) {
            return false;
        }
        F().add(uVar);
        return true;
    }

    protected c<l, h.a> H(l lVar) {
        Class<?> clsY;
        if (!q().isAssignableFrom(lVar.E())) {
            return null;
        }
        h.a aVarH = this.f91055d.h(this.f91054c, lVar);
        if (aVarH != null) {
            if (aVarH == h.a.DISABLED) {
                return null;
            }
            return c.a(lVar, aVarH);
        }
        String strD = lVar.d();
        if ("valueOf".equals(strD) && lVar.v() == 1) {
            return c.a(lVar, aVarH);
        }
        if ("fromString".equals(strD) && lVar.v() == 1 && ((clsY = lVar.y(0)) == String.class || CharSequence.class.isAssignableFrom(clsY))) {
            return c.a(lVar, aVarH);
        }
        return null;
    }

    public u I(ro.w wVar) {
        for (u uVar : F()) {
            if (uVar.D(wVar)) {
                return uVar;
            }
        }
        return null;
    }

    public boolean M(ro.w wVar) {
        return I(wVar) != null;
    }

    protected boolean N(l lVar) {
        Class<?> clsY;
        if (!q().isAssignableFrom(lVar.E())) {
            return false;
        }
        h.a aVarH = this.f91055d.h(this.f91054c, lVar);
        if (aVarH != null && aVarH != h.a.DISABLED) {
            return true;
        }
        String strD = lVar.d();
        if ("valueOf".equals(strD) && lVar.v() == 1) {
            return true;
        }
        return "fromString".equals(strD) && lVar.v() == 1 && ((clsY = lVar.y(0)) == String.class || CharSequence.class.isAssignableFrom(clsY));
    }

    public boolean O(String str) {
        Iterator<u> it = F().iterator();
        while (it.hasNext()) {
            if (it.next().getName().equals(str)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override // ro.c
    public k a() throws IllegalArgumentException {
        f0 f0Var = this.f91053b;
        if (f0Var == null) {
            return null;
        }
        k kVarA = f0Var.A();
        if (kVarA != null) {
            if (Map.class.isAssignableFrom(kVarA.e())) {
                return kVarA;
            }
            throw new IllegalArgumentException(String.format("Invalid 'any-getter' annotation on method %s(): return type is not instance of java.util.Map", kVarA.d()));
        }
        k kVarZ = this.f91053b.z();
        if (kVarZ == null) {
            return null;
        }
        if (Map.class.isAssignableFrom(kVarZ.e())) {
            return kVarZ;
        }
        throw new IllegalArgumentException(String.format("Invalid 'any-getter' annotation on field '%s': type is not instance of java.util.Map", kVarZ.d()));
    }

    @Override // ro.c
    public k b() throws IllegalArgumentException {
        f0 f0Var = this.f91053b;
        if (f0Var == null) {
            return null;
        }
        l lVarC = f0Var.C();
        if (lVarC != null) {
            Class<?> clsY = lVarC.y(0);
            if (clsY == String.class || clsY == Object.class) {
                return lVarC;
            }
            throw new IllegalArgumentException(String.format("Invalid 'any-setter' annotation on method '%s()': first argument not of type String or Object, but %s", lVarC.d(), clsY.getName()));
        }
        k kVarB = this.f91053b.B();
        if (kVarB == null) {
            return null;
        }
        Class<?> clsE = kVarB.e();
        if (Map.class.isAssignableFrom(clsE) || ro.m.class.isAssignableFrom(clsE)) {
            return kVarB;
        }
        throw new IllegalArgumentException(String.format("Invalid 'any-setter' annotation on field '%s': type is not instance of `java.util.Map` or `JsonNode`", kVarB.d()));
    }

    @Override // ro.c
    public List<u> c() {
        ArrayList arrayList = null;
        HashSet hashSet = null;
        for (u uVar : F()) {
            b.a aVarM = uVar.m();
            if (aVarM != null && aVarM.c()) {
                String strB = aVarM.b();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashSet = new HashSet();
                    hashSet.add(strB);
                } else if (!hashSet.add(strB)) {
                    throw new IllegalArgumentException("Multiple back-reference properties with name " + ip.h.V(strB));
                }
                arrayList.add(uVar);
            }
        }
        return arrayList;
    }

    @Override // ro.c
    public f d() {
        return this.f91056e.q();
    }

    @Override // ro.c
    public Class<?>[] e() {
        if (!this.f91058g) {
            this.f91058g = true;
            ro.b bVar = this.f91055d;
            Class<?>[] clsArrH0 = bVar == null ? null : bVar.h0(this.f91056e);
            if (clsArrH0 == null && !this.f91054c.E(ro.q.DEFAULT_VIEW_INCLUSION)) {
                clsArrH0 = f91052j;
            }
            this.f91057f = clsArrH0;
        }
        return this.f91057f;
    }

    @Override // ro.c
    public ip.j<Object, Object> f() {
        ro.b bVar = this.f91055d;
        if (bVar == null) {
            return null;
        }
        return E(bVar.l(this.f91056e));
    }

    @Override // ro.c
    public k.d g(k.d dVar) {
        k.d dVarR;
        ro.b bVar = this.f91055d;
        if (bVar != null && (dVarR = bVar.r(this.f91056e)) != null) {
            dVar = dVar == null ? dVarR : dVar.r(dVarR);
        }
        k.d dVarO = this.f91054c.o(this.f91056e.e());
        return dVarO != null ? dVar == null ? dVarO : dVar.r(dVarO) : dVar;
    }

    @Override // ro.c
    public Map<Object, k> h() {
        f0 f0Var = this.f91053b;
        return f0Var != null ? f0Var.G() : Collections.EMPTY_MAP;
    }

    @Override // ro.c
    public k i() {
        f0 f0Var = this.f91053b;
        if (f0Var == null) {
            return null;
        }
        return f0Var.H();
    }

    @Override // ro.c
    public k j() {
        f0 f0Var = this.f91053b;
        if (f0Var == null) {
            return null;
        }
        return f0Var.I();
    }

    @Override // ro.c
    public l k(String str, Class<?>[] clsArr) {
        return this.f91056e.m(str, clsArr);
    }

    @Override // ro.c
    public Class<?> l() {
        ro.b bVar = this.f91055d;
        if (bVar == null) {
            return null;
        }
        return bVar.F(this.f91056e);
    }

    @Override // ro.c
    public f.a m() {
        ro.b bVar = this.f91055d;
        if (bVar == null) {
            return null;
        }
        return bVar.G(this.f91056e);
    }

    @Override // ro.c
    public List<u> n() {
        return F();
    }

    @Override // ro.c
    public r.b o(r.b bVar) {
        r.b bVarO;
        ro.b bVar2 = this.f91055d;
        return (bVar2 == null || (bVarO = bVar2.O(this.f91056e)) == null) ? bVar : bVar == null ? bVarO : bVar.m(bVarO);
    }

    @Override // ro.c
    public ip.j<Object, Object> p() {
        ro.b bVar = this.f91055d;
        if (bVar == null) {
            return null;
        }
        return E(bVar.W(this.f91056e));
    }

    @Override // ro.c
    public ip.b r() {
        return this.f91056e.o();
    }

    @Override // ro.c
    public d s() {
        return this.f91056e;
    }

    @Override // ro.c
    public List<f> t() {
        return this.f91056e.p();
    }

    @Override // ro.c
    public List<c<f, h.a>> u() {
        List<f> listP = this.f91056e.p();
        if (listP.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (f fVar : listP) {
            h.a aVarH = this.f91055d.h(this.f91054c, fVar);
            if (aVarH != h.a.DISABLED) {
                arrayList.add(c.a(fVar, aVarH));
            }
        }
        return arrayList;
    }

    @Override // ro.c
    public List<l> v() {
        List<l> listR = this.f91056e.r();
        if (listR.isEmpty()) {
            return listR;
        }
        ArrayList arrayList = null;
        for (l lVar : listR) {
            if (N(lVar)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(lVar);
            }
        }
        return arrayList == null ? Collections.EMPTY_LIST : arrayList;
    }

    @Override // ro.c
    public List<c<l, h.a>> w() {
        List<l> listR = this.f91056e.r();
        if (listR.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        Iterator<l> it = listR.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            c<l, h.a> cVarH = H(it.next());
            if (cVarH != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(cVarH);
            }
        }
        return arrayList == null ? Collections.EMPTY_LIST : arrayList;
    }

    @Override // ro.c
    public Set<String> x() {
        f0 f0Var = this.f91053b;
        Set<String> setF = f0Var == null ? null : f0Var.F();
        return setF == null ? Collections.EMPTY_SET : setF;
    }

    @Override // ro.c
    public e0 y() {
        return this.f91060i;
    }

    protected s(to.q<?> qVar, ro.k kVar, d dVar, List<u> list) {
        super(kVar);
        this.f91053b = null;
        this.f91054c = qVar;
        if (qVar == null) {
            this.f91055d = null;
        } else {
            this.f91055d = qVar.g();
        }
        this.f91056e = dVar;
        this.f91059h = list;
    }

    protected s(f0 f0Var) {
        this(f0Var, f0Var.M(), f0Var.D());
        this.f91060i = f0Var.J();
    }
}
