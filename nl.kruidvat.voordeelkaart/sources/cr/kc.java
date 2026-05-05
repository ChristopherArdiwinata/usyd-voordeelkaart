package cr;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class kc extends h6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final mc f22172c;

    kc(mc mcVar, int i11) {
        super(mcVar.size(), i11);
        this.f22172c = mcVar;
    }

    @Override // cr.h6
    protected final Object a(int i11) {
        return this.f22172c.get(i11);
    }
}
