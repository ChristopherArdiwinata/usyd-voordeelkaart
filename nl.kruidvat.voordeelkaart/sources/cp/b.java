package cp;

import io.e0;

/* JADX INFO: compiled from: AsArrayTypeSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class b extends u {
    public b(bp.f fVar, ro.d dVar) {
        super(fVar, dVar);
    }

    @Override // bp.h
    public e0.a c() {
        return e0.a.WRAPPER_ARRAY;
    }

    @Override // bp.h
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public b a(ro.d dVar) {
        return this.f21824b == dVar ? this : new b(this.f21823a, dVar);
    }
}
