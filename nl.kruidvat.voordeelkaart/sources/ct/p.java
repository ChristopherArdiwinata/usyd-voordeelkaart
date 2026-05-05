package ct;

/* JADX INFO: compiled from: Present.java */
/* JADX INFO: loaded from: classes4.dex */
final class p<T> extends l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f22737a;

    p(T t11) {
        this.f22737a = t11;
    }

    @Override // ct.l
    public T b() {
        return this.f22737a;
    }

    @Override // ct.l
    public boolean c() {
        return true;
    }

    public boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f22737a.equals(((p) obj).f22737a);
        }
        return false;
    }

    public int hashCode() {
        return this.f22737a.hashCode() + 1502476572;
    }

    public String toString() {
        return "Optional.of(" + this.f22737a + ")";
    }
}
