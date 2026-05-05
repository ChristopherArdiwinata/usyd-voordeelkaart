package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: ProxyNotificationPreferences.java */
/* JADX INFO: loaded from: classes4.dex */
final class o0 {
    private static SharedPreferences b(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    static boolean c(Context context) {
        return b(context).getBoolean("proxy_notification_initialized", false);
    }

    static boolean d(SharedPreferences sharedPreferences, boolean z11) {
        return sharedPreferences.contains("proxy_retention") && sharedPreferences.getBoolean("proxy_retention", false) == z11;
    }

    static void e(Context context, boolean z11) {
        SharedPreferences.Editor editorEdit = b(context).edit();
        editorEdit.putBoolean("proxy_notification_initialized", z11);
        editorEdit.apply();
    }

    static void f(final Context context, d0 d0Var, final boolean z11) {
        if (com.google.android.gms.common.util.l.f() && !d(b(context), z11)) {
            d0Var.j(z11).g(new androidx.privacysandbox.ads.adservices.measurement.g(), new sr.g() { // from class: com.google.firebase.messaging.n0
                @Override // sr.g
                public final void a(Object obj) {
                    o0.g(context, z11);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void g(Context context, boolean z11) {
        SharedPreferences.Editor editorEdit = b(context).edit();
        editorEdit.putBoolean("proxy_retention", z11);
        editorEdit.apply();
    }
}
