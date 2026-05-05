package i1;

/* JADX INFO: compiled from: AutoValue_Identifier.java */
/* JADX INFO: loaded from: classes.dex */
final class g extends f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f35867a;

    g(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null value");
        }
        this.f35867a = obj;
    }

    @Override // i1.f1
    public Object b() {
        return this.f35867a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f1) {
            return this.f35867a.equals(((f1) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f35867a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Identifier{value=" + this.f35867a + "}";
    }
}
