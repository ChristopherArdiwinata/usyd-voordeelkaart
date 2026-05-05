package y40;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f89855c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private u f89856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f89857b;

    /* JADX INFO: compiled from: Nodes.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public q(u type, String str) {
        kotlin.jvm.internal.s.i(type, "type");
        this.f89856a = type;
        this.f89857b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.s.e(this.f89856a, qVar.f89856a) && kotlin.jvm.internal.s.e(this.f89857b, qVar.f89857b);
    }

    public int hashCode() {
        int iHashCode = this.f89856a.hashCode() * 31;
        String str = this.f89857b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "KmFlexibleTypeUpperBound(type=" + this.f89856a + ", typeFlexibilityId=" + this.f89857b + ')';
    }
}
