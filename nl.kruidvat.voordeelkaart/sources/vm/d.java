package vm;

import android.util.Log;
import hm.f0;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: LogcatLogger.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f81278a = new HashSet();

    @Override // hm.f0
    public void a(String str) {
        d(str, null);
    }

    @Override // hm.f0
    public void b(String str, Throwable th2) {
        if (hm.e.f35406a) {
            Log.d("LOTTIE", str, th2);
        }
    }

    @Override // hm.f0
    public void c(String str) {
        e(str, null);
    }

    @Override // hm.f0
    public void d(String str, Throwable th2) {
        Set<String> set = f81278a;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th2);
        set.add(str);
    }

    public void e(String str, Throwable th2) {
        if (hm.e.f35406a) {
            Log.d("LOTTIE", str, th2);
        }
    }
}
