package y40;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f89913c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f89914d = new x(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private z f89915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u f89916b;

    /* JADX INFO: compiled from: Nodes.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public x(z zVar, u uVar) {
        this.f89915a = zVar;
        this.f89916b = uVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f89915a == xVar.f89915a && kotlin.jvm.internal.s.e(this.f89916b, xVar.f89916b);
    }

    public int hashCode() {
        z zVar = this.f89915a;
        int iHashCode = (zVar == null ? 0 : zVar.hashCode()) * 31;
        u uVar = this.f89916b;
        return iHashCode + (uVar != null ? uVar.hashCode() : 0);
    }

    public String toString() {
        return "KmTypeProjection(variance=" + this.f89915a + ", type=" + this.f89916b + ')';
    }
}
