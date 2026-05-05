package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f15098a = d.f15101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f15099b = new b();

    b() {
    }

    @NonNull
    public static b f() {
        return f15099b;
    }

    public int a(@NonNull Context context) {
        return d.b(context);
    }

    public Intent b(Context context, int i11, String str) {
        if (i11 != 1 && i11 != 2) {
            if (i11 != 3) {
                return null;
            }
            Uri uriFromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && com.google.android.gms.common.util.i.d(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("gcore_");
        sb2.append(f15098a);
        sb2.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
        }
        sb2.append("-");
        if (context != null) {
            sb2.append(context.getPackageName());
        }
        sb2.append("-");
        if (context != null) {
            try {
                sb2.append(rq.d.a(context).e(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb2.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }

    public PendingIntent c(@NonNull Context context, int i11, int i12) {
        return d(context, i11, i12, null);
    }

    public PendingIntent d(@NonNull Context context, int i11, int i12, String str) {
        Intent intentB = b(context, i11, str);
        if (intentB == null) {
            return null;
        }
        return androidx.core.app.s.b(context, i12, intentB, 134217728, false);
    }

    @NonNull
    public String e(int i11) {
        return d.c(i11);
    }

    public int g(@NonNull Context context) {
        return h(context, f15098a);
    }

    public int h(@NonNull Context context, int i11) {
        int iG = d.g(context, i11);
        if (d.h(context, iG)) {
            return 18;
        }
        return iG;
    }

    public boolean i(@NonNull Context context, @NonNull String str) {
        return d.l(context, str);
    }

    public boolean j(int i11) {
        return d.j(i11);
    }

    public void k(@NonNull Context context, int i11) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        d.a(context, i11);
    }
}
