package c7;

import android.content.pm.PackageInfo;
import android.os.Build;

/* JADX INFO: compiled from: PackageInfoCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PackageInfoCompat.java */
    private static class C0192a {
        static long a(PackageInfo packageInfo) {
            return packageInfo.getLongVersionCode();
        }
    }

    public static long a(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? C0192a.a(packageInfo) : packageInfo.versionCode;
    }
}
