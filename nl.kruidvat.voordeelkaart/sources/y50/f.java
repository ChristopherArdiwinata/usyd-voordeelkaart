package y50;

/* JADX INFO: compiled from: ClassLiteralValue.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t50.b f90019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f90020b;

    public f(t50.b classId, int i11) {
        kotlin.jvm.internal.s.i(classId, "classId");
        this.f90019a = classId;
        this.f90020b = i11;
    }

    public final t50.b a() {
        return this.f90019a;
    }

    public final int b() {
        return this.f90020b;
    }

    public final int c() {
        return this.f90020b;
    }

    public final t50.b d() {
        return this.f90019a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.s.e(this.f90019a, fVar.f90019a) && this.f90020b == fVar.f90020b;
    }

    public int hashCode() {
        return (this.f90019a.hashCode() * 31) + Integer.hashCode(this.f90020b);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i11 = this.f90020b;
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append("kotlin/Array<");
        }
        sb2.append(this.f90019a);
        int i13 = this.f90020b;
        for (int i14 = 0; i14 < i13; i14++) {
            sb2.append(">");
        }
        return sb2.toString();
    }
}
