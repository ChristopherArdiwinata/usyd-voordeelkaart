package g60;

import p40.g1;

/* JADX INFO: compiled from: ClassData.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q50.d f31345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o50.c f31346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q50.a f31347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g1 f31348d;

    public i(q50.d nameResolver, o50.c classProto, q50.a metadataVersion, g1 sourceElement) {
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        kotlin.jvm.internal.s.i(classProto, "classProto");
        kotlin.jvm.internal.s.i(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.s.i(sourceElement, "sourceElement");
        this.f31345a = nameResolver;
        this.f31346b = classProto;
        this.f31347c = metadataVersion;
        this.f31348d = sourceElement;
    }

    public final q50.d a() {
        return this.f31345a;
    }

    public final o50.c b() {
        return this.f31346b;
    }

    public final q50.a c() {
        return this.f31347c;
    }

    public final g1 d() {
        return this.f31348d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.s.e(this.f31345a, iVar.f31345a) && kotlin.jvm.internal.s.e(this.f31346b, iVar.f31346b) && kotlin.jvm.internal.s.e(this.f31347c, iVar.f31347c) && kotlin.jvm.internal.s.e(this.f31348d, iVar.f31348d);
    }

    public int hashCode() {
        return (((((this.f31345a.hashCode() * 31) + this.f31346b.hashCode()) * 31) + this.f31347c.hashCode()) * 31) + this.f31348d.hashCode();
    }

    public String toString() {
        return "ClassData(nameResolver=" + this.f31345a + ", classProto=" + this.f31346b + ", metadataVersion=" + this.f31347c + ", sourceElement=" + this.f31348d + ')';
    }
}
