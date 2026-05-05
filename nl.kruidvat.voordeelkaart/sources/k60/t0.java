package k60;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class t0 implements q40.a, o60.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f43259a;

    public /* synthetic */ t0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final int J0() {
        return x0.a(this) ? super.hashCode() : (((M0().hashCode() * 31) + K0().hashCode()) * 31) + (N0() ? 1 : 0);
    }

    public abstract List<d2> K0();

    public abstract t1 L0();

    public abstract x1 M0();

    public abstract boolean N0();

    /* JADX INFO: renamed from: O0 */
    public abstract t0 R0(l60.g gVar);

    public abstract o2 P0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return N0() == t0Var.N0() && l60.v.f46373a.a(P0(), t0Var.P0());
    }

    @Override // q40.a
    public q40.h getAnnotations() {
        return u.a(L0());
    }

    public final int hashCode() {
        int i11 = this.f43259a;
        if (i11 != 0) {
            return i11;
        }
        int iJ0 = J0();
        this.f43259a = iJ0;
        return iJ0;
    }

    public abstract d60.k m();

    private t0() {
    }
}
