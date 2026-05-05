package vo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.Serializable;

/* JADX INFO: compiled from: NullsAsEmptyProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class p implements uo.r, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ro.l<?> f81456a;

    public p(ro.l<?> lVar) {
        this.f81456a = lVar;
    }

    @Override // uo.r
    public Object d(ro.g gVar) throws JsonMappingException {
        return this.f81456a.k(gVar);
    }
}
