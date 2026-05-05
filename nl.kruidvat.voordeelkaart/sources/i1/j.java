package i1;

import i1.j2;

/* JADX INFO: compiled from: AutoValue_StateObservable_ErrorWrapper.java */
/* JADX INFO: loaded from: classes.dex */
final class j extends j2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f35883a;

    j(Throwable th2) {
        if (th2 == null) {
            throw new NullPointerException("Null error");
        }
        this.f35883a = th2;
    }

    @Override // i1.j2.a
    public Throwable a() {
        return this.f35883a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j2.a) {
            return this.f35883a.equals(((j2.a) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f35883a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ErrorWrapper{error=" + this.f35883a + "}";
    }
}
