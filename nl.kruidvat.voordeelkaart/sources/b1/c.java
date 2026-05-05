package b1;

import b1.t;

/* JADX INFO: compiled from: AutoValue_CameraState_StateError.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f9379b;

    c(int i11, Throwable th2) {
        this.f9378a = i11;
        this.f9379b = th2;
    }

    @Override // b1.t.a
    public Throwable c() {
        return this.f9379b;
    }

    @Override // b1.t.a
    public int d() {
        return this.f9378a;
    }

    public boolean equals(Object obj) {
        Throwable th2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof t.a) {
            t.a aVar = (t.a) obj;
            if (this.f9378a == aVar.d() && ((th2 = this.f9379b) != null ? th2.equals(aVar.c()) : aVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i11 = (this.f9378a ^ 1000003) * 1000003;
        Throwable th2 = this.f9379b;
        return i11 ^ (th2 == null ? 0 : th2.hashCode());
    }

    public String toString() {
        return "StateError{code=" + this.f9378a + ", cause=" + this.f9379b + "}";
    }
}
