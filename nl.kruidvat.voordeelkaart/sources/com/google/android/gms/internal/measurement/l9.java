package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class l9 implements r8 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map f15490f = new f2.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f15491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SharedPreferences.OnSharedPreferenceChangeListener f15492b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Map f15494d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f15493c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f15495e = new ArrayList();

    private l9(SharedPreferences sharedPreferences, Runnable runnable) {
        this.f15491a = sharedPreferences;
    }

    static l9 c(Context context, String str, Runnable runnable) {
        final l9 l9Var;
        SharedPreferences sharedPreferencesA;
        if (i8.a() && !str.startsWith("direct_boot:") && !i8.c(context)) {
            return null;
        }
        synchronized (l9.class) {
            Map map = f15490f;
            l9Var = (l9) map.get(str);
            if (l9Var == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    if (str.startsWith("direct_boot:")) {
                        if (i8.a()) {
                            context = context.createDeviceProtectedStorageContext();
                        }
                        sharedPreferencesA = i1.a(context, str.substring(12), 0, e1.f15341a);
                    } else {
                        sharedPreferencesA = i1.a(context, str, 0, e1.f15341a);
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    l9Var = new l9(sharedPreferencesA, runnable);
                    SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.internal.measurement.k9
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final /* synthetic */ void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str2) {
                            this.f15478a.e(sharedPreferences, str2);
                        }
                    };
                    l9Var.f15492b = onSharedPreferenceChangeListener;
                    l9Var.f15491a.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
                    map.put(str, l9Var);
                } catch (Throwable th2) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th2;
                }
            }
        }
        return l9Var;
    }

    static synchronized void d() {
        try {
            Map map = f15490f;
            for (l9 l9Var : map.values()) {
                l9Var.f15491a.unregisterOnSharedPreferenceChangeListener((SharedPreferences.OnSharedPreferenceChangeListener) ct.o.n(l9Var.f15492b));
            }
            map.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.measurement.r8
    public final Object b(String str) {
        Map<String, ?> map = this.f15494d;
        if (map == null) {
            synchronized (this.f15493c) {
                try {
                    map = this.f15494d;
                    if (map == null) {
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            Map<String, ?> all = this.f15491a.getAll();
                            this.f15494d = all;
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            map = all;
                        } catch (Throwable th2) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th2;
                        }
                    }
                } finally {
                }
            }
        }
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    final /* synthetic */ void e(SharedPreferences sharedPreferences, String str) {
        synchronized (this.f15493c) {
            this.f15494d = null;
            j9.c();
        }
        synchronized (this) {
            try {
                Iterator it = this.f15495e.iterator();
                while (it.hasNext()) {
                    ((o8) it.next()).zza();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
