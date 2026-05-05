package br;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static al f10659a;

    private al() {
    }

    public static synchronized al a() {
        try {
            if (f10659a == null) {
                f10659a = new al();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f10659a;
    }
}
