package cp;

import io.e0;

/* JADX INFO: compiled from: AsExternalTypeSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class g extends u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final String f21788c;

    public g(bp.f fVar, ro.d dVar, String str) {
        super(fVar, dVar);
        this.f21788c = str;
    }

    @Override // cp.u, bp.h
    public String b() {
        return this.f21788c;
    }

    @Override // bp.h
    public e0.a c() {
        return e0.a.EXTERNAL_PROPERTY;
    }

    @Override // bp.h
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public g a(ro.d dVar) {
        return this.f21824b == dVar ? this : new g(this.f21823a, dVar, this.f21788c);
    }
}
