package cp;

import java.io.IOException;
import java.util.EnumMap;
import java.util.EnumSet;

/* JADX INFO: compiled from: ClassNameIdResolver.java */
/* JADX INFO: loaded from: classes4.dex */
public class l extends s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final bp.c f21793c;

    public l(ro.k kVar, hp.p pVar, bp.c cVar) {
        super(kVar, pVar);
        this.f21793c = cVar;
    }

    public static l i(ro.k kVar, to.q<?> qVar, bp.c cVar) {
        return new l(kVar, qVar.A(), cVar);
    }

    @Override // bp.f
    public String a(Object obj) {
        return g(obj, obj.getClass(), this.f21817a);
    }

    @Override // bp.f
    public String b() {
        return "class name used as type id";
    }

    @Override // bp.f
    public ro.k d(ro.e eVar, String str) throws IOException {
        return h(str, eVar);
    }

    @Override // bp.f
    public String e(Object obj, Class<?> cls) {
        return g(obj, cls, this.f21817a);
    }

    protected String g(Object obj, Class<?> cls, hp.p pVar) {
        if (ip.h.M(cls) && !cls.isEnum()) {
            cls = cls.getSuperclass();
        }
        String name = cls.getName();
        if (name.startsWith("java.util.")) {
            if (obj instanceof EnumSet) {
                return pVar.z(EnumSet.class, ip.h.u((EnumSet) obj)).e();
            }
            if (obj instanceof EnumMap) {
                return pVar.D(EnumMap.class, ip.h.t((EnumMap) obj), Object.class).e();
            }
        } else if (name.indexOf(36) >= 0 && ip.h.E(cls) != null && ip.h.E(this.f21818b.q()) == null) {
            return this.f21818b.q().getName();
        }
        return name;
    }

    protected ro.k h(String str, ro.e eVar) throws IOException {
        ro.k kVarR = eVar.r(this.f21818b, str, this.f21793c);
        return (kVarR == null && (eVar instanceof ro.g)) ? ((ro.g) eVar).l0(this.f21818b, str, this, "no such class found") : kVarR;
    }
}
