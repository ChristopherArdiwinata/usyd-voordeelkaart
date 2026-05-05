package a;

import FQF.TgU.HEh.FAz;
import android.util.Log;
import com.cyberfend.cyfsecurity.CircleProgressBar;

/* JADX INFO: loaded from: classes.dex */
public class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static FAz f137b;

    static {
        a(false);
    }

    public static /* synthetic */ void a(boolean z11) {
        if (z11) {
            a(false);
        }
        f136a = CircleProgressBar.h("443=\u0001\u0004\u0015\u001f\u000e\f\u0011-7");
        f137b = CircleProgressBar.h("443=\u0001\u0004\u0015\u001f\u000e\f\u0011-6\b");
    }

    private static String b(Exception exc) {
        String stackTraceString = Log.getStackTraceString(exc);
        return (stackTraceString == null || stackTraceString.length() <= 500) ? stackTraceString : stackTraceString.substring(0, 500);
    }

    public static void c(Exception exc) {
        try {
            if (h0.f183a.length() < 10000) {
                h0.f183a = ((String) h0.f183a) + ";" + u.a(b(exc));
            }
        } catch (Exception unused) {
        }
    }
}
