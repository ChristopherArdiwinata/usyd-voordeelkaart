package g20;

/* JADX INFO: compiled from: COSObjectKey.java */
/* JADX INFO: loaded from: classes5.dex */
public class m implements Comparable<m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f31174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f31175b;

    public m(l lVar) {
        this(lVar.X0(), lVar.P0());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(m mVar) {
        if (c() < mVar.c()) {
            return -1;
        }
        if (c() > mVar.c()) {
            return 1;
        }
        if (b() < mVar.b()) {
            return -1;
        }
        return b() > mVar.b() ? 1 : 0;
    }

    public int b() {
        return this.f31175b;
    }

    public long c() {
        return this.f31174a;
    }

    public boolean equals(Object obj) {
        m mVar = obj instanceof m ? (m) obj : null;
        return mVar != null && mVar.c() == c() && mVar.b() == b();
    }

    public int hashCode() {
        return Long.valueOf((this.f31174a << 4) + ((long) this.f31175b)).hashCode();
    }

    public String toString() {
        return this.f31174a + " " + this.f31175b + " R";
    }

    public m(long j11, int i11) {
        this.f31174a = j11;
        this.f31175b = i11;
    }
}
