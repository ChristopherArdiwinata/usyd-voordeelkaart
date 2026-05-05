package cp;

import io.e0;
import java.io.IOException;

/* JADX INFO: compiled from: AsDeductionTypeSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class d extends u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f21787c = new d();

    protected d() {
        super(null, null);
    }

    public static d n() {
        return f21787c;
    }

    @Override // bp.h
    public e0.a c() {
        return e0.a.EXISTING_PROPERTY;
    }

    @Override // cp.u, bp.h
    public po.b g(com.fasterxml.jackson.core.e eVar, po.b bVar) throws IOException {
        if (!bVar.f61776f.j()) {
            return null;
        }
        if (!eVar.A()) {
            return eVar.z2(bVar);
        }
        bVar.f61777g = false;
        com.fasterxml.jackson.core.i iVar = bVar.f61776f;
        if (iVar == com.fasterxml.jackson.core.i.START_OBJECT) {
            eVar.s2(bVar.f61771a);
            return bVar;
        }
        if (iVar == com.fasterxml.jackson.core.i.START_ARRAY) {
            eVar.p2(bVar.f61771a);
        }
        return bVar;
    }

    @Override // cp.u, bp.h
    public po.b h(com.fasterxml.jackson.core.e eVar, po.b bVar) throws IOException {
        if (bVar == null) {
            return null;
        }
        return eVar.A2(bVar);
    }

    @Override // bp.h
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public d a(ro.d dVar) {
        return this;
    }
}
