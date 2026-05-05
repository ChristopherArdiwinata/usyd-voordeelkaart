package y40;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f89781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f89782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f89783c;

    public a0(int i11, int i12, int i13) {
        this.f89781a = i11;
        this.f89782b = i12;
        this.f89783c = i13;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f89781a == a0Var.f89781a && this.f89782b == a0Var.f89782b && this.f89783c == a0Var.f89783c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f89781a) * 31) + Integer.hashCode(this.f89782b)) * 31) + Integer.hashCode(this.f89783c);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f89781a);
        sb2.append(com.modiface.mfecommon.utils.h.f20778d);
        sb2.append(this.f89782b);
        sb2.append(com.modiface.mfecommon.utils.h.f20778d);
        sb2.append(this.f89783c);
        return sb2.toString();
    }
}
