package pv;

import com.google.firebase.Timestamp;

/* JADX INFO: compiled from: SnapshotVersion.java */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements Comparable<v> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v f61980b = new v(new Timestamp(0, 0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Timestamp f61981a;

    public v(Timestamp timestamp) {
        this.f61981a = timestamp;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(v vVar) {
        return this.f61981a.compareTo(vVar.f61981a);
    }

    public Timestamp b() {
        return this.f61981a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof v) && compareTo((v) obj) == 0;
    }

    public int hashCode() {
        return b().hashCode();
    }

    public String toString() {
        return "SnapshotVersion(seconds=" + this.f61981a.getSeconds() + ", nanos=" + this.f61981a.getNanoseconds() + ")";
    }
}
