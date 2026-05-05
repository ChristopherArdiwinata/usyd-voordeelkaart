package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: WakeLockHolder.java */
/* JADX INFO: loaded from: classes4.dex */
final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f19734a = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f19735b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static rr.a f19736c;

    private static void b(Context context) {
        if (f19736c == null) {
            rr.a aVar = new rr.a(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f19736c = aVar;
            aVar.d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(@NonNull Intent intent) {
        synchronized (f19735b) {
            try {
                if (f19736c != null && d(intent)) {
                    f(intent, false);
                    f19736c.c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    static boolean d(@NonNull Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    static void e(Context context, j1 j1Var, final Intent intent) {
        synchronized (f19735b) {
            try {
                b(context);
                boolean zD = d(intent);
                f(intent, true);
                if (!zD) {
                    f19736c.a(f19734a);
                }
                j1Var.d(intent).d(new sr.e() { // from class: com.google.firebase.messaging.d1
                    @Override // sr.e
                    public final void a(sr.j jVar) {
                        e1.c(intent);
                    }
                });
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void f(@NonNull Intent intent, boolean z11) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z11);
    }

    static ComponentName g(@NonNull Context context, @NonNull Intent intent) {
        synchronized (f19735b) {
            try {
                b(context);
                boolean zD = d(intent);
                f(intent, true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!zD) {
                    f19736c.a(f19734a);
                }
                return componentNameStartService;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
