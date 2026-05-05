package rw;

/* JADX INFO: compiled from: AutoValue_LibraryVersion.java */
/* JADX INFO: loaded from: classes4.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f66346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f66347b;

    a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f66346a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f66347b = str2;
    }

    @Override // rw.f
    public String b() {
        return this.f66346a;
    }

    @Override // rw.f
    public String c() {
        return this.f66347b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f66346a.equals(fVar.b()) && this.f66347b.equals(fVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f66346a.hashCode() ^ 1000003) * 1000003) ^ this.f66347b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f66346a + ", version=" + this.f66347b + "}";
    }
}
