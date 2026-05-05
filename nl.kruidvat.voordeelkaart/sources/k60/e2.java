package k60;

/* JADX INFO: compiled from: TypeProjectionBase.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e2 implements d2 {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) obj;
        return a() == d2Var.a() && b() == d2Var.b() && getType().equals(d2Var.getType());
    }

    public int hashCode() {
        int iHashCode = b().hashCode();
        if (l2.w(getType())) {
            return (iHashCode * 31) + 19;
        }
        return (iHashCode * 31) + (a() ? 17 : getType().hashCode());
    }

    public String toString() {
        if (a()) {
            return "*";
        }
        if (b() == p2.INVARIANT) {
            return getType().toString();
        }
        return b() + " " + getType();
    }
}
