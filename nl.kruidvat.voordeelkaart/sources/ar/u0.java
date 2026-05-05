package ar;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static t0 f9062a;

    public static synchronized m0 a(i0 i0Var) {
        try {
            if (f9062a == null) {
                f9062a = new t0(null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (m0) f9062a.b(i0Var);
    }

    public static synchronized m0 b(String str) {
        return a(i0.d("common").c());
    }
}
