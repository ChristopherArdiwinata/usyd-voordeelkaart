package vv;

import android.util.Log;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes4.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f82031a = b.WARN;

    /* JADX INFO: compiled from: Logger.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f82032a;

        static {
            int[] iArr = new int[b.values().length];
            f82032a = iArr;
            try {
                iArr[b.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f82032a[b.WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f82032a[b.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: Logger.java */
    public enum b {
        DEBUG,
        WARN,
        NONE
    }

    public static void a(String str, String str2, Object... objArr) {
        b(b.DEBUG, str, str2, objArr);
    }

    private static void b(b bVar, String str, String str2, Object... objArr) {
        if (bVar.ordinal() >= f82031a.ordinal()) {
            String str3 = String.format("(%s) [%s]: ", "26.1.0", str);
            if (objArr.length > 0) {
                str2 = String.format(str2, objArr);
            }
            String str4 = str3 + str2;
            int i11 = a.f82032a[bVar.ordinal()];
            if (i11 == 1) {
                Log.i("Firestore", str4);
            } else if (i11 == 2) {
                Log.w("Firestore", str4);
            } else if (i11 == 3) {
                throw new IllegalStateException("Trying to log something on level NONE");
            }
        }
    }

    public static boolean c() {
        return f82031a.ordinal() >= b.DEBUG.ordinal();
    }

    public static void d(String str, String str2, Object... objArr) {
        b(b.WARN, str, str2, objArr);
    }
}
