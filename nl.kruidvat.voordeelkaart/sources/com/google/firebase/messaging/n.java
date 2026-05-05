package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: FcmBroadcastProcessor.java */
/* JADX INFO: loaded from: classes4.dex */
public class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f19781c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static j1 f19782d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f19784b = new androidx.privacysandbox.ads.adservices.measurement.g();

    public n(Context context) {
        this.f19783a = context;
    }

    public static /* synthetic */ sr.j a(Context context, Intent intent, boolean z11, sr.j jVar) {
        return (com.google.android.gms.common.util.l.d() && ((Integer) jVar.l()).intValue() == 402) ? e(context, intent, z11).i(new androidx.privacysandbox.ads.adservices.measurement.g(), new sr.c() { // from class: com.google.firebase.messaging.l
            @Override // sr.c
            public final Object a(sr.j jVar2) {
                return n.d(jVar2);
            }
        }) : jVar;
    }

    public static /* synthetic */ Integer c(sr.j jVar) {
        return -1;
    }

    public static /* synthetic */ Integer d(sr.j jVar) {
        return 403;
    }

    private static sr.j<Integer> e(Context context, Intent intent, boolean z11) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        j1 j1VarF = f(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z11) {
            return j1VarF.d(intent).i(new androidx.privacysandbox.ads.adservices.measurement.g(), new sr.c() { // from class: com.google.firebase.messaging.m
                @Override // sr.c
                public final Object a(sr.j jVar) {
                    return n.c(jVar);
                }
            });
        }
        if (t0.b().e(context)) {
            e1.e(context, j1VarF, intent);
        } else {
            j1VarF.d(intent);
        }
        return sr.m.f(-1);
    }

    private static j1 f(Context context, String str) {
        j1 j1Var;
        synchronized (f19781c) {
            try {
                if (f19782d == null) {
                    f19782d = new j1(context, str);
                }
                j1Var = f19782d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return j1Var;
    }

    public sr.j<Integer> g(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return h(this.f19783a, intent);
    }

    public sr.j<Integer> h(final Context context, final Intent intent) {
        boolean z11 = com.google.android.gms.common.util.l.d() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z12 = (intent.getFlags() & 268435456) != 0;
        return (!z11 || z12) ? sr.m.c(this.f19784b, new Callable() { // from class: com.google.firebase.messaging.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(t0.b().g(context, intent));
            }
        }).j(this.f19784b, new sr.c() { // from class: com.google.firebase.messaging.k
            @Override // sr.c
            public final Object a(sr.j jVar) {
                return n.a(context, intent, z12, jVar);
            }
        }) : e(context, intent, z12);
    }
}
