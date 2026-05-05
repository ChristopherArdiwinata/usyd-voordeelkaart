package i60;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeserializedContainerSource.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class t0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f36789c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final t0 f36790d = new t0(false, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f36791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f36792b;

    /* JADX INFO: compiled from: DeserializedContainerSource.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public t0(boolean z11, List<String> poisoningFeatures) {
        kotlin.jvm.internal.s.i(poisoningFeatures, "poisoningFeatures");
        this.f36791a = z11;
        this.f36792b = poisoningFeatures;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f36791a == t0Var.f36791a && kotlin.jvm.internal.s.e(this.f36792b, t0Var.f36792b);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f36791a) * 31) + this.f36792b.hashCode();
    }

    public String toString() {
        return "PreReleaseInfo(isInvisible=" + this.f36791a + ", poisoningFeatures=" + this.f36792b + ')';
    }

    public /* synthetic */ t0(boolean z11, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, (i11 & 2) != 0 ? kotlin.collections.u.n() : list);
    }
}
