package com.google.android.gms.common;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.UserManager;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final int f15101a = 12451000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f15103c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f15104d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    static final AtomicBoolean f15102b = new AtomicBoolean();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicBoolean f15105e = new AtomicBoolean();

    @Deprecated
    public static void a(@NonNull Context context, int i11) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        int iH = b.f().h(context, i11);
        if (iH != 0) {
            Intent intentB = b.f().b(context, iH, "e");
            StringBuilder sb2 = new StringBuilder(String.valueOf(iH).length() + 46);
            sb2.append("GooglePlayServices not available due to error ");
            sb2.append(iH);
            Log.e("GooglePlayServicesUtil", sb2.toString());
            if (intentB != null) {
                throw new GooglePlayServicesRepairableException(iH, "Google Play Services not available", intentB);
            }
            throw new GooglePlayServicesNotAvailableException(iH);
        }
    }

    @Deprecated
    public static int b(@NonNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 0;
        }
    }

    @NonNull
    @Deprecated
    public static String c(int i11) {
        return ConnectionResult.C(i11);
    }

    public static Context d(@NonNull Context context) {
        try {
            return context.createPackageContext("com.google.android.gms", 3);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static Resources e(@NonNull Context context) {
        try {
            return context.getPackageManager().getResourcesForApplication("com.google.android.gms");
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static boolean f(@NonNull Context context) {
        try {
            if (!f15104d) {
                try {
                    PackageInfo packageInfoE = rq.d.a(context).e("com.google.android.gms", Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                    e.a(context);
                    if (packageInfoE == null || e.d(packageInfoE, false) || !e.d(packageInfoE, true)) {
                        f15103c = false;
                    } else {
                        f15103c = true;
                    }
                    f15104d = true;
                } catch (PackageManager.NameNotFoundException e11) {
                    Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e11);
                    f15104d = true;
                }
            }
            return f15103c || !com.google.android.gms.common.util.i.b();
        } catch (Throwable th2) {
            f15104d = true;
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00c4  */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int g(@androidx.annotation.NonNull android.content.Context r11, int r12) {
        /*
            Method dump skipped, instruction units count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.d.g(android.content.Context, int):int");
    }

    @Deprecated
    public static boolean h(@NonNull Context context, int i11) {
        if (i11 == 18) {
            return true;
        }
        if (i11 == 1) {
            return l(context, "com.google.android.gms");
        }
        return false;
    }

    public static boolean i(@NonNull Context context) {
        Object systemService = context.getSystemService("user");
        kq.q.l(systemService);
        Bundle applicationRestrictions = ((UserManager) systemService).getApplicationRestrictions(context.getPackageName());
        return applicationRestrictions != null && "true".equals(applicationRestrictions.getString("restricted_profile"));
    }

    @Deprecated
    public static boolean j(int i11) {
        return i11 == 1 || i11 == 2 || i11 == 3 || i11 == 9;
    }

    @Deprecated
    public static boolean k(@NonNull Context context, int i11, @NonNull String str) {
        return com.google.android.gms.common.util.o.b(context, i11, str);
    }

    static boolean l(Context context, String str) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        boolean zEquals = str.equals("com.google.android.gms");
        try {
            Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().getAppPackageName())) {
                    return true;
                }
            }
            applicationInfo = context.getPackageManager().getApplicationInfo(str, 8192);
        } catch (PackageManager.NameNotFoundException | Exception unused) {
        }
        return zEquals ? applicationInfo.enabled : applicationInfo.enabled && !i(context);
    }
}
