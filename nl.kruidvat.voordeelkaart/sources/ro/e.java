package ro;

import bp.c;
import com.fasterxml.jackson.databind.JsonMappingException;
import io.k0;
import io.o0;
import ip.j;
import java.lang.reflect.Type;
import yo.e0;

/* JADX INFO: compiled from: DatabindContext.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e {
    private k d(k kVar, String str, bp.c cVar, int i11) throws JsonMappingException {
        to.q<?> qVarK = k();
        c.b bVarB = cVar.b(qVarK, kVar, str.substring(0, i11));
        if (bVarB == c.b.DENIED) {
            return (k) g(kVar, str, cVar);
        }
        k kVarB = l().B(str);
        if (!kVarB.O(kVar.q())) {
            return (k) e(kVar, str);
        }
        c.b bVar = c.b.ALLOWED;
        return (bVarB == bVar || cVar.c(qVarK, kVar, kVarB) == bVar) ? kVarB : (k) f(kVar, str, cVar);
    }

    protected String a(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        return str + ": " + str2;
    }

    protected final String b(String str, Object... objArr) {
        return objArr.length > 0 ? String.format(str, objArr) : str;
    }

    protected String c(String str) {
        return str == null ? "[N/A]" : String.format("\"%s\"", h(str));
    }

    protected <T> T e(k kVar, String str) throws JsonMappingException {
        throw m(kVar, str, "Not a subtype");
    }

    protected <T> T f(k kVar, String str, bp.c cVar) throws JsonMappingException {
        throw m(kVar, str, "Configured `PolymorphicTypeValidator` (of type " + ip.h.h(cVar) + ") denied resolution");
    }

    protected <T> T g(k kVar, String str, bp.c cVar) throws JsonMappingException {
        throw m(kVar, str, "Configured `PolymorphicTypeValidator` (of type " + ip.h.h(cVar) + ") denied resolution");
    }

    protected final String h(String str) {
        if (str == null) {
            return "";
        }
        if (str.length() <= 500) {
            return str;
        }
        return str.substring(0, 500) + "]...[" + str.substring(str.length() - 500);
    }

    public k i(Type type) {
        if (type == null) {
            return null;
        }
        return l().I(type);
    }

    public ip.j<Object, Object> j(yo.b bVar, Object obj) throws JsonMappingException {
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
            to.q<?> qVarK = k();
            qVarK.u();
            return (ip.j) ip.h.l(cls, qVarK.b());
        }
        throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<Converter>");
    }

    public abstract to.q<?> k();

    public abstract hp.p l();

    protected abstract JsonMappingException m(k kVar, String str, String str2);

    public k0<?> n(yo.b bVar, e0 e0Var) throws JsonMappingException {
        Class<? extends k0<?>> clsC = e0Var.c();
        to.q<?> qVarK = k();
        qVarK.u();
        return ((k0) ip.h.l(clsC, qVarK.b())).b(e0Var.f());
    }

    public o0 o(yo.b bVar, e0 e0Var) {
        Class<? extends o0> clsE = e0Var.e();
        to.q<?> qVarK = k();
        qVarK.u();
        return (o0) ip.h.l(clsE, qVarK.b());
    }

    public <T> T p(Class<?> cls, String str) throws JsonMappingException {
        return (T) q(i(cls), str);
    }

    public abstract <T> T q(k kVar, String str) throws JsonMappingException;

    public k r(k kVar, String str, bp.c cVar) throws JsonMappingException {
        int iIndexOf = str.indexOf(60);
        if (iIndexOf > 0) {
            return d(kVar, str, cVar, iIndexOf);
        }
        to.q<?> qVarK = k();
        c.b bVarB = cVar.b(qVarK, kVar, str);
        if (bVarB == c.b.DENIED) {
            return (k) g(kVar, str, cVar);
        }
        try {
            Class<?> clsK = l().K(str);
            if (!kVar.P(clsK)) {
                return (k) e(kVar, str);
            }
            k kVarG = qVarK.A().G(kVar, clsK);
            return (bVarB != c.b.INDETERMINATE || cVar.c(qVarK, kVar, kVarG) == c.b.ALLOWED) ? kVarG : (k) f(kVar, str, cVar);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Exception e11) {
            throw m(kVar, str, String.format("problem: (%s) %s", e11.getClass().getName(), ip.h.o(e11)));
        }
    }
}
