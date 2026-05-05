package wv;

import java.util.List;

/* JADX INFO: compiled from: AutoValue_HeartBeatResult.java */
/* JADX INFO: loaded from: classes4.dex */
final class a extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f84690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f84691b;

    a(String str, List<String> list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f84690a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f84691b = list;
    }

    @Override // wv.q
    public List<String> b() {
        return this.f84691b;
    }

    @Override // wv.q
    public String c() {
        return this.f84690a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f84690a.equals(qVar.c()) && this.f84691b.equals(qVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f84690a.hashCode() ^ 1000003) * 1000003) ^ this.f84691b.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f84690a + ", usedDates=" + this.f84691b + "}";
    }
}
