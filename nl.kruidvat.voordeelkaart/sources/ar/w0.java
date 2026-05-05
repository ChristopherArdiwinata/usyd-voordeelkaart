package ar;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static w0 f9067a;

    private w0() {
    }

    public static synchronized w0 a() {
        try {
            if (f9067a == null) {
                f9067a = new w0();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f9067a;
    }

    public static void b() {
        v0.a();
    }
}
