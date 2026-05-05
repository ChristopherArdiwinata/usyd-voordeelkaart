package cp;

import io.e0;

/* JADX INFO: compiled from: AsWrapperTypeSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class k extends u {
    public k(bp.f fVar, ro.d dVar) {
        super(fVar, dVar);
    }

    @Override // bp.h
    public e0.a c() {
        return e0.a.WRAPPER_OBJECT;
    }

    @Override // bp.h
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public k a(ro.d dVar) {
        return this.f21824b == dVar ? this : new k(this.f21823a, dVar);
    }
}
