package kw;

import android.util.Log;

/* JADX INFO: compiled from: LogWrapper.java */
/* JADX INFO: loaded from: classes4.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f45631a;

    private c() {
    }

    public static synchronized c c() {
        try {
            if (f45631a == null) {
                f45631a = new c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f45631a;
    }

    void a(String str) {
        Log.d("FirebasePerformance", str);
    }

    void b(String str) {
        Log.e("FirebasePerformance", str);
    }

    void d(String str) {
        Log.i("FirebasePerformance", str);
    }

    void e(String str) {
        Log.w("FirebasePerformance", str);
    }
}
