package ro;

import com.fasterxml.jackson.databind.JsonMappingException;
import io.b;
import io.b0;
import io.h;
import io.k;
import io.p;
import io.r;
import io.s;
import io.w;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import so.f;
import so.g;
import yo.d0;
import yo.e0;
import yo.l0;

/* JADX INFO: compiled from: AnnotationIntrospector.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b implements Serializable {

    /* JADX INFO: compiled from: AnnotationIntrospector.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EnumC1033a f66102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f66103b;

        /* JADX INFO: renamed from: ro.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnnotationIntrospector.java */
        public enum EnumC1033a {
            MANAGED_REFERENCE,
            BACK_REFERENCE
        }

        public a(EnumC1033a enumC1033a, String str) {
            this.f66102a = enumC1033a;
            this.f66103b = str;
        }

        public static a a(String str) {
            return new a(EnumC1033a.BACK_REFERENCE, str);
        }

        public static a e(String str) {
            return new a(EnumC1033a.MANAGED_REFERENCE, str);
        }

        public String b() {
            return this.f66103b;
        }

        public boolean c() {
            return this.f66102a == EnumC1033a.BACK_REFERENCE;
        }

        public boolean d() {
            return this.f66102a == EnumC1033a.MANAGED_REFERENCE;
        }
    }

    public static b v0() {
        return d0.f90932a;
    }

    public w A(yo.b bVar) {
        return null;
    }

    public Object B(yo.d dVar) {
        return null;
    }

    public Object C(yo.b bVar) {
        return null;
    }

    public e0 D(yo.b bVar) {
        return null;
    }

    public Class<?> F(yo.d dVar) {
        return null;
    }

    public f.a G(yo.d dVar) {
        return null;
    }

    public w.a H(yo.b bVar) {
        return null;
    }

    public List<w> I(yo.b bVar) {
        return null;
    }

    public bp.g<?> J(to.q<?> qVar, yo.k kVar, k kVar2) {
        return null;
    }

    public String K(yo.b bVar) {
        return null;
    }

    public String L(yo.b bVar) {
        return null;
    }

    public p.a M(to.q<?> qVar, yo.b bVar) {
        return N(bVar);
    }

    @Deprecated
    public p.a N(yo.b bVar) {
        return p.a.f();
    }

    public r.b O(yo.b bVar) {
        return r.b.c();
    }

    public s.a P(to.q<?> qVar, yo.b bVar) {
        return s.a.c();
    }

    public Integer Q(yo.b bVar) {
        return null;
    }

    public bp.g<?> R(to.q<?> qVar, yo.k kVar, k kVar2) {
        return null;
    }

    public a S(yo.k kVar) {
        return null;
    }

    public w T(to.q<?> qVar, yo.i iVar, w wVar) {
        return null;
    }

    public w U(yo.d dVar) {
        return null;
    }

    public Object V(yo.k kVar) {
        return null;
    }

    public Object W(yo.b bVar) {
        return null;
    }

    public String[] X(yo.d dVar) {
        return null;
    }

    public Boolean Y(yo.b bVar) {
        return null;
    }

    public g.b Z(yo.b bVar) {
        return null;
    }

    protected <A extends Annotation> A a(yo.b bVar, Class<A> cls) {
        return (A) bVar.c(cls);
    }

    public Object a0(yo.b bVar) {
        return null;
    }

    protected boolean b(yo.b bVar, Class<? extends Annotation> cls) {
        return bVar.g(cls);
    }

    public b0.a b0(yo.b bVar) {
        return b0.a.c();
    }

    protected boolean c(yo.b bVar, Class<? extends Annotation>[] clsArr) {
        return bVar.h(clsArr);
    }

    public List<bp.b> c0(yo.b bVar) {
        return null;
    }

    public String d0(yo.d dVar) {
        return null;
    }

    public bp.g<?> e0(to.q<?> qVar, yo.d dVar, k kVar) {
        return null;
    }

    public Object f(yo.b bVar) {
        return null;
    }

    public ip.s f0(yo.k kVar) {
        return null;
    }

    public Object g(yo.b bVar) {
        return null;
    }

    public Object g0(yo.d dVar) {
        return null;
    }

    public h.a h(to.q<?> qVar, yo.b bVar) {
        if (!p0(bVar)) {
            return null;
        }
        h.a aVarI = i(bVar);
        return aVarI == null ? h.a.DEFAULT : aVarI;
    }

    public Class<?>[] h0(yo.b bVar) {
        return null;
    }

    @Deprecated
    public h.a i(yo.b bVar) {
        return null;
    }

    public w i0(yo.b bVar) {
        return null;
    }

    public Enum<?> j(Class<Enum<?>> cls) {
        return null;
    }

    public Boolean j0(yo.b bVar) {
        if ((bVar instanceof yo.l) && k0((yo.l) bVar)) {
            return Boolean.TRUE;
        }
        return null;
    }

    public Object k(yo.k kVar) {
        return null;
    }

    @Deprecated
    public boolean k0(yo.l lVar) {
        return false;
    }

    public Object l(yo.b bVar) {
        return null;
    }

    public Boolean l0(yo.b bVar) {
        return null;
    }

    public Object m(yo.b bVar) {
        return null;
    }

    public Boolean m0(to.q<?> qVar, yo.b bVar) {
        return null;
    }

    public Boolean n0(yo.b bVar) {
        if ((bVar instanceof yo.l) && o0((yo.l) bVar)) {
            return Boolean.TRUE;
        }
        return null;
    }

    public Object o(to.q<?> qVar, yo.d dVar) {
        return null;
    }

    @Deprecated
    public boolean o0(yo.l lVar) {
        return false;
    }

    @Deprecated
    public boolean p0(yo.b bVar) {
        return false;
    }

    public Object q(yo.b bVar) {
        return null;
    }

    public boolean q0(yo.k kVar) {
        return false;
    }

    public k.d r(yo.b bVar) {
        return k.d.b();
    }

    public Boolean r0(yo.k kVar) {
        return null;
    }

    public String s(yo.k kVar) {
        return null;
    }

    public boolean s0(Annotation annotation) {
        return false;
    }

    public b.a t(yo.k kVar) {
        Object objU = u(kVar);
        if (objU != null) {
            return b.a.c(objU);
        }
        return null;
    }

    public Boolean t0(yo.d dVar) {
        return null;
    }

    @Deprecated
    public Object u(yo.k kVar) {
        return null;
    }

    public Boolean u0(yo.k kVar) {
        return null;
    }

    public Object v(yo.b bVar) {
        return null;
    }

    public Object x(yo.b bVar) {
        return null;
    }

    public Boolean y(yo.b bVar) {
        return null;
    }

    public yo.l y0(to.q<?> qVar, yo.l lVar, yo.l lVar2) {
        return null;
    }

    public w z(yo.b bVar) {
        return null;
    }

    public e0 E(yo.b bVar, e0 e0Var) {
        return e0Var;
    }

    public l0<?> e(yo.d dVar, l0<?> l0Var) {
        return l0Var;
    }

    public void d(to.q<?> qVar, yo.d dVar, List<ep.c> list) {
    }

    public void n(Class<?> cls, Enum<?>[] enumArr, String[][] strArr) {
    }

    public String[] p(Class<?> cls, Enum<?>[] enumArr, String[] strArr) {
        return strArr;
    }

    public k w0(to.q<?> qVar, yo.b bVar, k kVar) throws JsonMappingException {
        return kVar;
    }

    public k x0(to.q<?> qVar, yo.b bVar, k kVar) throws JsonMappingException {
        return kVar;
    }
}
