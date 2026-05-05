package a;

/* JADX INFO: loaded from: classes.dex */
public final class d1<A, B, C> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static char[] f128d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C f131c;

    public d1(A a11, B b11, C c11) {
        this.f129a = a11;
        this.f130b = b11;
        this.f131c = c11;
    }

    /* JADX WARN: Incorrect return type in method signature: ()V */
    public static /* synthetic */ String a(String str) {
        if (f128d == null) {
            f128d = new char[32767];
            int i11 = 3;
            for (int i12 = 0; i12 < 32767; i12++) {
                i11 = ((i11 + (i11 ^ i12)) + 19) % 63;
                f128d[i12] = (char) i11;
            }
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        for (int i13 = 0; i13 < str.length(); i13++) {
            cArr[i13] = (char) (cArr[i13] + ((char) (charArray[i13] ^ f128d[i13])));
        }
        return new String(cArr);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return d1Var.f129a.equals(this.f129a) && d1Var.f130b.equals(this.f130b) && d1Var.f131c.equals(this.f131c);
    }

    public int hashCode() {
        A a11 = this.f129a;
        int iHashCode = a11 == null ? 0 : a11.hashCode();
        B b11 = this.f130b;
        int iHashCode2 = iHashCode ^ (b11 == null ? 0 : b11.hashCode());
        C c11 = this.f131c;
        return iHashCode2 ^ (c11 != null ? c11.hashCode() : 0);
    }
}
