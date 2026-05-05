package l50;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NullabilityQualifierWithMigrationStatus.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f46241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f46242b;

    public m(l qualifier, boolean z11) {
        kotlin.jvm.internal.s.i(qualifier, "qualifier");
        this.f46241a = qualifier;
        this.f46242b = z11;
    }

    public static /* synthetic */ m b(m mVar, l lVar, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lVar = mVar.f46241a;
        }
        if ((i11 & 2) != 0) {
            z11 = mVar.f46242b;
        }
        return mVar.a(lVar, z11);
    }

    public final m a(l qualifier, boolean z11) {
        kotlin.jvm.internal.s.i(qualifier, "qualifier");
        return new m(qualifier, z11);
    }

    public final l c() {
        return this.f46241a;
    }

    public final boolean d() {
        return this.f46242b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f46241a == mVar.f46241a && this.f46242b == mVar.f46242b;
    }

    public int hashCode() {
        return (this.f46241a.hashCode() * 31) + Boolean.hashCode(this.f46242b);
    }

    public String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.f46241a + ", isForWarningOnly=" + this.f46242b + ')';
    }

    public /* synthetic */ m(l lVar, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(lVar, (i11 & 2) != 0 ? false : z11);
    }
}
