package vo;

import java.io.IOException;

/* JADX INFO: compiled from: UnsupportedTypeDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class c0 extends wo.c0<Object> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.k f81404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final String f81405f;

    public c0(ro.k kVar, String str) {
        super(kVar);
        this.f81404e = kVar;
        this.f81405f = str;
    }

    @Override // ro.l
    public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        Object objV0;
        if (gVar.z() == com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT && ((objV0 = gVar.v0()) == null || this.f81404e.q().isAssignableFrom(objV0.getClass()))) {
            return objV0;
        }
        gVar2.q(this.f81404e, this.f81405f);
        return null;
    }
}
