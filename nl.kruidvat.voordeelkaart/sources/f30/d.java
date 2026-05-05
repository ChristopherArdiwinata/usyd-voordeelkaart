package f30;

/* JADX INFO: compiled from: Header.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final jf0.h f27127d = jf0.h.d(":status");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final jf0.h f27128e = jf0.h.d(":method");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final jf0.h f27129f = jf0.h.d(":path");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final jf0.h f27130g = jf0.h.d(":scheme");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final jf0.h f27131h = jf0.h.d(":authority");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final jf0.h f27132i = jf0.h.d(":host");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final jf0.h f27133j = jf0.h.d(":version");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jf0.h f27134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jf0.h f27135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f27136c;

    public d(String str, String str2) {
        this(jf0.h.d(str), jf0.h.d(str2));
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f27134a.equals(dVar.f27134a) && this.f27135b.equals(dVar.f27135b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f27134a.hashCode()) * 31) + this.f27135b.hashCode();
    }

    public String toString() {
        return String.format("%s: %s", this.f27134a.M(), this.f27135b.M());
    }

    public d(jf0.h hVar, String str) {
        this(hVar, jf0.h.d(str));
    }

    public d(jf0.h hVar, jf0.h hVar2) {
        this.f27134a = hVar;
        this.f27135b = hVar2;
        this.f27136c = hVar.F() + 32 + hVar2.F();
    }
}
