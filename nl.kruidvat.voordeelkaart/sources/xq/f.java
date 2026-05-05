package xq;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class f extends v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f87800c;

    f(i iVar, int i11) {
        super(iVar.size(), i11);
        this.f87800c = iVar;
    }

    @Override // xq.v
    protected final Object a(int i11) {
        return this.f87800c.get(i11);
    }
}
