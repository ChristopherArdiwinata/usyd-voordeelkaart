package cp;

import io.e0;

/* JADX INFO: compiled from: AsExistingPropertyTypeSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class e extends i {
    public e(bp.f fVar, ro.d dVar, String str) {
        super(fVar, dVar, str);
    }

    @Override // cp.i, cp.b, bp.h
    public e0.a c() {
        return e0.a.EXISTING_PROPERTY;
    }

    @Override // cp.i
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public e a(ro.d dVar) {
        return this.f21824b == dVar ? this : new e(this.f21823a, dVar, this.f21792c);
    }
}
