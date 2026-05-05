package fp;

import io.k0;
import ro.w;

/* JADX INFO: compiled from: ObjectIdWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ro.k f30581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.fasterxml.jackson.core.l f30582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k0<?> f30583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ro.o<Object> f30584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30585e;

    protected i(ro.k kVar, com.fasterxml.jackson.core.l lVar, k0<?> k0Var, ro.o<?> oVar, boolean z11) {
        this.f30581a = kVar;
        this.f30582b = lVar;
        this.f30583c = k0Var;
        this.f30584d = oVar;
        this.f30585e = z11;
    }

    public static i a(ro.k kVar, w wVar, k0<?> k0Var, boolean z11) {
        String strC = wVar == null ? null : wVar.c();
        return new i(kVar, strC != null ? new ko.k(strC) : null, k0Var, null, z11);
    }

    public i b(boolean z11) {
        return z11 == this.f30585e ? this : new i(this.f30581a, this.f30582b, this.f30583c, this.f30584d, z11);
    }

    public i c(ro.o<?> oVar) {
        return new i(this.f30581a, this.f30582b, this.f30583c, oVar, this.f30585e);
    }
}
