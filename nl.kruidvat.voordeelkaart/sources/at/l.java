package at;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f9106a;

    private l(Object obj) {
        this.f9106a = obj;
    }

    public static k b(Object obj) {
        if (obj != null) {
            return new l(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // at.p
    public final Object a() {
        return this.f9106a;
    }
}
