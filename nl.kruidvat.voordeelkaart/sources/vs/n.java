package vs;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static l f81544a;

    static synchronized l a(Context context) {
        try {
            if (f81544a == null) {
                j jVar = new j(null);
                jVar.a(at.g.a(context));
                f81544a = jVar.b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f81544a;
    }
}
