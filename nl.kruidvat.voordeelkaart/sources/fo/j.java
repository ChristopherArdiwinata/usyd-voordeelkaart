package fo;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: MultiClassKey.java */
/* JADX INFO: loaded from: classes3.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<?> f30558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class<?> f30559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class<?> f30560c;

    public j() {
    }

    public void a(@NonNull Class<?> cls, @NonNull Class<?> cls2, Class<?> cls3) {
        this.f30558a = cls;
        this.f30559b = cls2;
        this.f30560c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f30558a.equals(jVar.f30558a) && this.f30559b.equals(jVar.f30559b) && l.e(this.f30560c, jVar.f30560c);
    }

    public int hashCode() {
        int iHashCode = ((this.f30558a.hashCode() * 31) + this.f30559b.hashCode()) * 31;
        Class<?> cls = this.f30560c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f30558a + ", second=" + this.f30559b + '}';
    }

    public j(@NonNull Class<?> cls, @NonNull Class<?> cls2, Class<?> cls3) {
        a(cls, cls2, cls3);
    }
}
