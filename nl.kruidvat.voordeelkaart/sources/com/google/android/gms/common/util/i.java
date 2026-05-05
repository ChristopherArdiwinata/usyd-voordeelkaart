package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.SideEffectFree;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f15142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f15143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f15144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Boolean f15145d;

    @SideEffectFree
    public static boolean a(@NonNull Context context) {
        return h(context.getPackageManager());
    }

    public static boolean b() {
        int i11 = com.google.android.gms.common.d.f15101a;
        return "user".equals(Build.TYPE);
    }

    @SideEffectFree
    public static boolean c(@NonNull Context context) {
        return e(context.getPackageManager());
    }

    public static boolean d(@NonNull Context context) {
        if (c(context) && !l.c()) {
            return true;
        }
        if (f(context)) {
            return !l.d() || l.g();
        }
        return false;
    }

    @SideEffectFree
    public static boolean e(@NonNull PackageManager packageManager) {
        if (f15142a == null) {
            f15142a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return f15142a.booleanValue();
    }

    public static boolean f(@NonNull Context context) {
        if (f15143b == null) {
            f15143b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f15143b.booleanValue();
    }

    public static boolean g(@NonNull Context context) {
        if (f15144c == null) {
            f15144c = Boolean.valueOf(l.d() ? context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") : context.getPackageManager().hasSystemFeature("android.hardware.type.iot"));
        }
        return f15144c.booleanValue();
    }

    @SideEffectFree
    public static boolean h(@NonNull PackageManager packageManager) {
        if (f15145d == null) {
            boolean z11 = false;
            if (l.d() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z11 = true;
            }
            f15145d = Boolean.valueOf(z11);
        }
        return f15145d.booleanValue();
    }
}
