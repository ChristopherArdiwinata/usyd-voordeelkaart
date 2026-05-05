package hp;

import java.io.Serializable;

/* JADX INFO: compiled from: ClassKey.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Comparable<b>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f35570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class<?> f35571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f35572c;

    public b() {
        this.f35571b = null;
        this.f35570a = null;
        this.f35572c = 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(b bVar) {
        return this.f35570a.compareTo(bVar.f35570a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && obj.getClass() == b.class && ((b) obj).f35571b == this.f35571b;
    }

    public int hashCode() {
        return this.f35572c;
    }

    public String toString() {
        return this.f35570a;
    }

    public b(Class<?> cls) {
        this.f35571b = cls;
        String name = cls.getName();
        this.f35570a = name;
        this.f35572c = name.hashCode();
    }
}
