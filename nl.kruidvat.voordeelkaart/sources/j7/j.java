package j7;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: TraceCompat.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f41464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f41465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f41466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f41467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f41468e;

    /* JADX INFO: compiled from: TraceCompat.java */
    static class a {
        static boolean a() {
            return Trace.isEnabled();
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f41464a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f41465b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f41466c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f41467d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f41468e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception e11) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e11);
            }
        }
    }

    public static void a(String str) {
        Trace.beginSection(str);
    }

    public static void b() {
        Trace.endSection();
    }

    public static boolean c() {
        if (Build.VERSION.SDK_INT >= 29) {
            return a.a();
        }
        try {
            return ((Boolean) f41465b.invoke(null, Long.valueOf(f41464a))).booleanValue();
        } catch (Exception unused) {
            Log.v("TraceCompat", "Unable to invoke isTagEnabled() via reflection.");
            return false;
        }
    }
}
