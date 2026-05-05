package h1;

import h1.u0;

/* JADX INFO: compiled from: AutoValue_ProcessingNode_InputPacket.java */
/* JADX INFO: loaded from: classes.dex */
final class h extends u0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v0 f33474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.camera.core.o f33475b;

    h(v0 v0Var, androidx.camera.core.o oVar) {
        if (v0Var == null) {
            throw new NullPointerException("Null processingRequest");
        }
        this.f33474a = v0Var;
        if (oVar == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.f33475b = oVar;
    }

    @Override // h1.u0.b
    androidx.camera.core.o a() {
        return this.f33475b;
    }

    @Override // h1.u0.b
    v0 b() {
        return this.f33474a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u0.b) {
            u0.b bVar = (u0.b) obj;
            if (this.f33474a.equals(bVar.b()) && this.f33475b.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f33474a.hashCode() ^ 1000003) * 1000003) ^ this.f33475b.hashCode();
    }

    public String toString() {
        return "InputPacket{processingRequest=" + this.f33474a + ", imageProxy=" + this.f33475b + "}";
    }
}
