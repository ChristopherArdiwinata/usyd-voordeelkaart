package d50;

import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: JavaDefaultQualifiers.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l50.m f23219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection<c> f23220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f23221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f23222d;

    /* JADX WARN: Multi-variable type inference failed */
    public w(l50.m nullabilityQualifier, Collection<? extends c> qualifierApplicabilityTypes, boolean z11, boolean z12) {
        kotlin.jvm.internal.s.i(nullabilityQualifier, "nullabilityQualifier");
        kotlin.jvm.internal.s.i(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f23219a = nullabilityQualifier;
        this.f23220b = qualifierApplicabilityTypes;
        this.f23221c = z11;
        this.f23222d = z12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ w b(w wVar, l50.m mVar, Collection collection, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            mVar = wVar.f23219a;
        }
        if ((i11 & 2) != 0) {
            collection = wVar.f23220b;
        }
        if ((i11 & 4) != 0) {
            z11 = wVar.f23221c;
        }
        if ((i11 & 8) != 0) {
            z12 = wVar.f23222d;
        }
        return wVar.a(mVar, collection, z11, z12);
    }

    public final w a(l50.m nullabilityQualifier, Collection<? extends c> qualifierApplicabilityTypes, boolean z11, boolean z12) {
        kotlin.jvm.internal.s.i(nullabilityQualifier, "nullabilityQualifier");
        kotlin.jvm.internal.s.i(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        return new w(nullabilityQualifier, qualifierApplicabilityTypes, z11, z12);
    }

    public final boolean c() {
        return this.f23221c;
    }

    public final l50.m d() {
        return this.f23219a;
    }

    public final Collection<c> e() {
        return this.f23220b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return kotlin.jvm.internal.s.e(this.f23219a, wVar.f23219a) && kotlin.jvm.internal.s.e(this.f23220b, wVar.f23220b) && this.f23221c == wVar.f23221c && this.f23222d == wVar.f23222d;
    }

    public int hashCode() {
        return (((((this.f23219a.hashCode() * 31) + this.f23220b.hashCode()) * 31) + Boolean.hashCode(this.f23221c)) * 31) + Boolean.hashCode(this.f23222d);
    }

    public String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.f23219a + ", qualifierApplicabilityTypes=" + this.f23220b + ", definitelyNotNull=" + this.f23221c + ", preferQualifierOverBound=" + this.f23222d + ')';
    }

    public /* synthetic */ w(l50.m mVar, Collection collection, boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, collection, (i11 & 4) != 0 ? mVar.c() == l50.l.NOT_NULL : z11, (i11 & 8) != 0 ? false : z12);
    }
}
