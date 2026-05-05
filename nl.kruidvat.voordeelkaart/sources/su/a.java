package su;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.List;

/* JADX INFO: compiled from: AppData.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f69451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<f> f69452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f69453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f69454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f69455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f69456g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final pu.f f69457h;

    public a(String str, String str2, List<f> list, String str3, String str4, String str5, String str6, pu.f fVar) {
        this.f69450a = str;
        this.f69451b = str2;
        this.f69452c = list;
        this.f69453d = str3;
        this.f69454e = str4;
        this.f69455f = str5;
        this.f69456g = str6;
        this.f69457h = fVar;
    }

    public static a a(Context context, i0 i0Var, String str, String str2, List<f> list, pu.f fVar) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String strG = i0Var.g();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strB = b(packageInfo);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new a(str, str2, list, strG, packageName, strB, str3, fVar);
    }

    private static String b(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : Integer.toString(packageInfo.versionCode);
    }
}
