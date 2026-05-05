package mu;

/* JADX INFO: compiled from: Dependency.java */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0<?> f50081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f50082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f50083c;

    private q(Class<?> cls, int i11, int i12) {
        this((a0<?>) a0.b(cls), i11, i12);
    }

    public static q a(Class<?> cls) {
        return new q(cls, 0, 2);
    }

    private static String b(int i11) {
        if (i11 == 0) {
            return "direct";
        }
        if (i11 == 1) {
            return "provider";
        }
        if (i11 == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i11);
    }

    @Deprecated
    public static q h(Class<?> cls) {
        return new q(cls, 0, 0);
    }

    public static q i(Class<?> cls) {
        return new q(cls, 0, 1);
    }

    public static q j(a0<?> a0Var) {
        return new q(a0Var, 0, 1);
    }

    public static q k(Class<?> cls) {
        return new q(cls, 1, 0);
    }

    public static q l(a0<?> a0Var) {
        return new q(a0Var, 1, 0);
    }

    public static q m(Class<?> cls) {
        return new q(cls, 1, 1);
    }

    public static q n(a0<?> a0Var) {
        return new q(a0Var, 1, 1);
    }

    public static q o(Class<?> cls) {
        return new q(cls, 2, 0);
    }

    public a0<?> c() {
        return this.f50081a;
    }

    public boolean d() {
        return this.f50083c == 2;
    }

    public boolean e() {
        return this.f50083c == 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f50081a.equals(qVar.f50081a) && this.f50082b == qVar.f50082b && this.f50083c == qVar.f50083c) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.f50082b == 1;
    }

    public boolean g() {
        return this.f50082b == 2;
    }

    public int hashCode() {
        return ((((this.f50081a.hashCode() ^ 1000003) * 1000003) ^ this.f50082b) * 1000003) ^ this.f50083c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f50081a);
        sb2.append(", type=");
        int i11 = this.f50082b;
        sb2.append(i11 == 1 ? "required" : i11 == 0 ? "optional" : "set");
        sb2.append(", injection=");
        sb2.append(b(this.f50083c));
        sb2.append("}");
        return sb2.toString();
    }

    private q(a0<?> a0Var, int i11, int i12) {
        this.f50081a = (a0) z.c(a0Var, "Null dependency anInterface.");
        this.f50082b = i11;
        this.f50083c = i12;
    }
}
