package cp;

import io.e0;

/* JADX INFO: compiled from: AsPropertyTypeSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class i extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final String f21792c;

    public i(bp.f fVar, ro.d dVar, String str) {
        super(fVar, dVar);
        this.f21792c = str;
    }

    @Override // cp.u, bp.h
    public String b() {
        return this.f21792c;
    }

    @Override // cp.b, bp.h
    public e0.a c() {
        return e0.a.PROPERTY;
    }

    @Override // cp.b
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public i a(ro.d dVar) {
        return this.f21824b == dVar ? this : new i(this.f21823a, dVar, this.f21792c);
    }
}
