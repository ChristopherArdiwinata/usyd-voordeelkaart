package wo;

import java.io.IOException;

/* JADX INFO: compiled from: NullifyingDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class v extends c0<Object> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final v f84515e = new v();

    public v() {
        super((Class<?>) Object.class);
    }

    @Override // ro.l
    public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (!gVar.f2(com.fasterxml.jackson.core.i.FIELD_NAME)) {
            gVar.w2();
            return null;
        }
        while (true) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            if (iVarP2 == null || iVarP2 == com.fasterxml.jackson.core.i.END_OBJECT) {
                return null;
            }
            gVar.w2();
        }
    }

    @Override // wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        int iA = gVar.A();
        if (iA == 1 || iA == 3 || iA == 5) {
            return eVar.c(gVar, gVar2);
        }
        return null;
    }

    @Override // ro.l
    public Boolean r(ro.f fVar) {
        return Boolean.FALSE;
    }
}
