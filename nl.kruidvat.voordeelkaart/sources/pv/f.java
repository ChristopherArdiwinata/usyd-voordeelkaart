package pv;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: DatabaseId.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Comparable<f> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f61949c = b("", "");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f61950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f61951b;

    private f(String str, String str2) {
        this.f61950a = str;
        this.f61951b = str2;
    }

    public static f b(String str, String str2) {
        return new f(str, str2);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull f fVar) {
        int iCompareTo = this.f61950a.compareTo(fVar.f61950a);
        return iCompareTo != 0 ? iCompareTo : this.f61951b.compareTo(fVar.f61951b);
    }

    public String c() {
        return this.f61951b;
    }

    public String d() {
        return this.f61950a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (this.f61950a.equals(fVar.f61950a) && this.f61951b.equals(fVar.f61951b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f61950a.hashCode() * 31) + this.f61951b.hashCode();
    }

    public String toString() {
        return "DatabaseId(" + this.f61950a + ", " + this.f61951b + ")";
    }
}
