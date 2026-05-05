package br;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class zk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static xk f11408a;

    public static synchronized nk a(fk fkVar) {
        try {
            if (f11408a == null) {
                f11408a = new xk(null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (nk) f11408a.b(fkVar);
    }

    public static synchronized nk b(String str) {
        return a(fk.d(str).c());
    }
}
