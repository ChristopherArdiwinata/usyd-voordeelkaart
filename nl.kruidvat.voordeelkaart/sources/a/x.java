package a;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x f444b = new x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f445a = 5;

    public x() {
        a();
    }

    private void a() {
        this.f445a = 3;
    }

    public static void b(String str, String str2, Throwable... thArr) {
        e().g(3, str, str2, thArr);
    }

    public static void c(String str, String str2, Throwable... thArr) {
        e().g(6, str, str2, thArr);
    }

    private void d(int i11, String str, String str2) {
        String str3;
        String str4 = d1.a("[HO5") + str;
        if (str2.length() <= 4000) {
            Log.println(i11, str4, str2);
            return;
        }
        int length = str2.length() / 4000;
        int i12 = 0;
        while (i12 <= length) {
            int i13 = i12 + 1;
            int i14 = i13 * 4000;
            if (i14 >= str2.length()) {
                str3 = d1.a("Idm{\r") + i12 + d1.a("#%") + str2.substring(i12 * 4000);
            } else {
                str3 = d1.a("Idm{\r") + i12 + d1.a("#%") + str2.substring(i12 * 4000, i14);
            }
            Log.println(i11, str4, str3);
            i12 = i13;
        }
    }

    public static x e() {
        return f444b;
    }

    public static void f(String str, String str2, Throwable... thArr) {
        e().g(4, str, str2, thArr);
    }

    private void g(int i11, String str, String str2, Throwable... thArr) {
        if (i11 < this.f445a) {
            return;
        }
        if (thArr.length <= 0) {
            d(i11, str, str2);
            return;
        }
        d(i11, str, str2 + '\n' + Log.getStackTraceString(thArr[0]));
    }

    public static void h(String str, String str2, Throwable... thArr) {
        e().g(5, str, str2, thArr);
    }
}
