package cr;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class fc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ec f22004a;

    public static synchronized wb a(rb rbVar) {
        try {
            if (f22004a == null) {
                f22004a = new ec(null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (wb) f22004a.b(rbVar);
    }

    public static synchronized wb b(String str) {
        return a(rb.d("vision-common").c());
    }
}
