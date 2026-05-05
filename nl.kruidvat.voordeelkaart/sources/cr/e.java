package cr;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class e implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f21956b;

    e(int i11, i iVar) {
        this.f21955a = i11;
        this.f21956b = iVar;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return j.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f21955a == jVar.zza() && this.f21956b.equals(jVar.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f21955a ^ 14552422) + (this.f21956b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f21955a + "intEncoding=" + this.f21956b + ')';
    }

    @Override // cr.j
    public final int zza() {
        return this.f21955a;
    }

    @Override // cr.j
    public final i zzb() {
        return this.f21956b;
    }
}
