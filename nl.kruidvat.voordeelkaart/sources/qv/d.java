package qv;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: FieldMask.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d f63790b = b(new HashSet());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<pv.q> f63791a;

    private d(Set<pv.q> set) {
        this.f63791a = set;
    }

    public static d b(Set<pv.q> set) {
        return new d(set);
    }

    public boolean a(pv.q qVar) {
        Iterator<pv.q> it = this.f63791a.iterator();
        while (it.hasNext()) {
            if (it.next().o(qVar)) {
                return true;
            }
        }
        return false;
    }

    public Set<pv.q> c() {
        return this.f63791a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        return this.f63791a.equals(((d) obj).f63791a);
    }

    public int hashCode() {
        return this.f63791a.hashCode();
    }

    public String toString() {
        return "FieldMask{mask=" + this.f63791a.toString() + "}";
    }
}
