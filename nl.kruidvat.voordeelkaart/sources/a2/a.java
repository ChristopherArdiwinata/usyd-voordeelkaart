package a2;

import a2.h;
import b1.o;

/* JADX INFO: compiled from: AutoValue_LifecycleCameraRepository_Key.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f494b;

    a(int i11, o oVar) {
        this.f493a = i11;
        if (oVar == null) {
            throw new NullPointerException("Null cameraIdentifier");
        }
        this.f494b = oVar;
    }

    @Override // a2.h.a
    public o b() {
        return this.f494b;
    }

    @Override // a2.h.a
    public int c() {
        return this.f493a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h.a) {
            h.a aVar = (h.a) obj;
            if (this.f493a == aVar.c() && this.f494b.equals(aVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f493a ^ 1000003) * 1000003) ^ this.f494b.hashCode();
    }

    public String toString() {
        return "Key{lifecycleOwnerHash=" + this.f493a + ", cameraIdentifier=" + this.f494b + "}";
    }
}
