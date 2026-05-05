package ar;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
final class d extends z0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f9010c;

    d(f fVar, int i11) {
        super(fVar.size(), i11);
        this.f9010c = fVar;
    }

    @Override // ar.z0
    protected final Object a(int i11) {
        return this.f9010c.get(i11);
    }
}
