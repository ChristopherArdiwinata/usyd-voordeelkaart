package l50;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: typeQualifiers.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f46226e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final i f46227f = new i(null, null, false, false, 8, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f46228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f46229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f46230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f46231d;

    /* JADX INFO: compiled from: typeQualifiers.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final i a() {
            return i.f46227f;
        }

        private a() {
        }
    }

    public i(l lVar, j jVar, boolean z11, boolean z12) {
        this.f46228a = lVar;
        this.f46229b = jVar;
        this.f46230c = z11;
        this.f46231d = z12;
    }

    public static /* synthetic */ i c(i iVar, l lVar, j jVar, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lVar = iVar.f46228a;
        }
        if ((i11 & 2) != 0) {
            jVar = iVar.f46229b;
        }
        if ((i11 & 4) != 0) {
            z11 = iVar.f46230c;
        }
        if ((i11 & 8) != 0) {
            z12 = iVar.f46231d;
        }
        return iVar.b(lVar, jVar, z11, z12);
    }

    public final i b(l lVar, j jVar, boolean z11, boolean z12) {
        return new i(lVar, jVar, z11, z12);
    }

    public final boolean d() {
        return this.f46230c;
    }

    public final j e() {
        return this.f46229b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f46228a == iVar.f46228a && this.f46229b == iVar.f46229b && this.f46230c == iVar.f46230c && this.f46231d == iVar.f46231d;
    }

    public final l f() {
        return this.f46228a;
    }

    public final boolean g() {
        return this.f46231d;
    }

    public int hashCode() {
        l lVar = this.f46228a;
        int iHashCode = (lVar == null ? 0 : lVar.hashCode()) * 31;
        j jVar = this.f46229b;
        return ((((iHashCode + (jVar != null ? jVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.f46230c)) * 31) + Boolean.hashCode(this.f46231d);
    }

    public String toString() {
        return "JavaTypeQualifiers(nullability=" + this.f46228a + ", mutability=" + this.f46229b + ", definitelyNotNull=" + this.f46230c + ", isNullabilityQualifierForWarning=" + this.f46231d + ')';
    }

    public /* synthetic */ i(l lVar, j jVar, boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(lVar, jVar, z11, (i11 & 8) != 0 ? false : z12);
    }
}
