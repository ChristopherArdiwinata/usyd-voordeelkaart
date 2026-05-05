package vo;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidNullException;
import java.io.Serializable;

/* JADX INFO: compiled from: NullsFailProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class r implements uo.r, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ro.w f81461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ro.k f81462b;

    protected r(ro.w wVar, ro.k kVar) {
        this.f81461a = wVar;
        this.f81462b = kVar;
    }

    public static r a(ro.d dVar) {
        return c(dVar, dVar.getType());
    }

    public static r c(ro.d dVar, ro.k kVar) {
        return new r(dVar.getFullName(), kVar);
    }

    public static r e(ro.k kVar) {
        return new r(null, kVar);
    }

    @Override // uo.r
    public Object d(ro.g gVar) throws JsonMappingException {
        throw InvalidNullException.y(gVar, this.f81461a, this.f81462b);
    }
}
