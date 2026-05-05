package cp;

import io.e0;

/* JADX INFO: compiled from: AsExternalTypeDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class f extends a {
    public f(ro.k kVar, bp.f fVar, String str, boolean z11, ro.k kVar2) {
        super(kVar, fVar, str, z11, kVar2);
    }

    @Override // cp.a, bp.e
    public bp.e g(ro.d dVar) {
        return dVar == this.f21811c ? this : new f(this, dVar);
    }

    @Override // cp.a, bp.e
    public e0.a k() {
        return e0.a.EXTERNAL_PROPERTY;
    }

    @Override // cp.a
    protected boolean v() {
        return true;
    }

    public f(f fVar, ro.d dVar) {
        super(fVar, dVar);
    }
}
