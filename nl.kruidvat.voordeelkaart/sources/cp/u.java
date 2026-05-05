package cp;

import java.io.IOException;

/* JADX INFO: compiled from: TypeSerializerBase.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class u extends bp.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final bp.f f21823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ro.d f21824b;

    protected u(bp.f fVar, ro.d dVar) {
        this.f21823a = fVar;
        this.f21824b = dVar;
    }

    @Override // bp.h
    public String b() {
        return null;
    }

    @Override // bp.h
    public po.b g(com.fasterxml.jackson.core.e eVar, po.b bVar) throws IOException {
        i(bVar);
        if (bVar.f61773c == null) {
            return null;
        }
        return eVar.z2(bVar);
    }

    @Override // bp.h
    public po.b h(com.fasterxml.jackson.core.e eVar, po.b bVar) throws IOException {
        if (bVar == null) {
            return null;
        }
        return eVar.A2(bVar);
    }

    protected void i(po.b bVar) {
        if (bVar.f61773c == null) {
            Object obj = bVar.f61771a;
            Class<?> cls = bVar.f61772b;
            bVar.f61773c = cls == null ? k(obj) : l(obj, cls);
        }
    }

    protected String k(Object obj) {
        String strA = this.f21823a.a(obj);
        if (strA == null) {
            j(obj);
        }
        return strA;
    }

    protected String l(Object obj, Class<?> cls) {
        String strE = this.f21823a.e(obj, cls);
        if (strE == null) {
            j(obj);
        }
        return strE;
    }

    protected void j(Object obj) {
    }
}
