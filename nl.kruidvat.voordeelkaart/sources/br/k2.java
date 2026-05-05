package br;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class k2 implements p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o2 f10878b;

    k2(int i11, o2 o2Var) {
        this.f10877a = i11;
        this.f10878b = o2Var;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return p2.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p2)) {
            return false;
        }
        p2 p2Var = (p2) obj;
        return this.f10877a == p2Var.zza() && this.f10878b.equals(p2Var.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f10877a ^ 14552422) + (this.f10878b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f10877a + "intEncoding=" + this.f10878b + ')';
    }

    @Override // br.p2
    public final int zza() {
        return this.f10877a;
    }

    @Override // br.p2
    public final o2 zzb() {
        return this.f10878b;
    }
}
