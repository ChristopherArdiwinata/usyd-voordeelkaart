package at;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f9103c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile o f9104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f9105b = f9103c;

    private j(o oVar) {
        this.f9104a = oVar;
    }

    public static o b(o oVar) {
        return oVar instanceof j ? oVar : new j(oVar);
    }

    @Override // at.p
    public final Object a() {
        Object objA;
        Object obj = this.f9105b;
        Object obj2 = f9103c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objA = this.f9105b;
                if (objA == obj2) {
                    objA = this.f9104a.a();
                    Object obj3 = this.f9105b;
                    if (obj3 != obj2 && obj3 != objA) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objA + ". This is likely due to a circular dependency.");
                    }
                    this.f9105b = objA;
                    this.f9104a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objA;
    }
}
