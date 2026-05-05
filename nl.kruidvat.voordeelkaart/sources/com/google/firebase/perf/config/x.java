package com.google.firebase.perf.config;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: DeviceCacheManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final kw.a f19903c = kw.a.e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static x f19904d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile SharedPreferences f19905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f19906b;

    public x(ExecutorService executorService) {
        this.f19906b = executorService;
    }

    public static /* synthetic */ void a(x xVar, Context context) {
        if (xVar.f19905a != null || context == null) {
            return;
        }
        xVar.f19905a = context.getSharedPreferences("FirebasePerfSharedPrefs", 0);
    }

    private Context e() {
        try {
            com.google.firebase.f.l();
            return com.google.firebase.f.l().k();
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public static synchronized x f() {
        try {
            if (f19904d == null) {
                f19904d = new x(Executors.newSingleThreadExecutor());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f19904d;
    }

    public void b(String str) {
        if (str == null) {
            f19903c.a("Key is null. Cannot clear nullable key");
        } else {
            this.f19905a.edit().remove(str).apply();
        }
    }

    public com.google.firebase.perf.util.g<Boolean> c(String str) {
        if (str == null) {
            f19903c.a("Key is null when getting boolean value on device cache.");
            return com.google.firebase.perf.util.g.a();
        }
        if (this.f19905a == null) {
            i(e());
            if (this.f19905a == null) {
                return com.google.firebase.perf.util.g.a();
            }
        }
        if (!this.f19905a.contains(str)) {
            return com.google.firebase.perf.util.g.a();
        }
        try {
            return com.google.firebase.perf.util.g.e(Boolean.valueOf(this.f19905a.getBoolean(str, false)));
        } catch (ClassCastException e11) {
            f19903c.b("Key %s from sharedPreferences has type other than long: %s", str, e11.getMessage());
            return com.google.firebase.perf.util.g.a();
        }
    }

    public com.google.firebase.perf.util.g<Double> d(String str) {
        if (str == null) {
            f19903c.a("Key is null when getting double value on device cache.");
            return com.google.firebase.perf.util.g.a();
        }
        if (this.f19905a == null) {
            i(e());
            if (this.f19905a == null) {
                return com.google.firebase.perf.util.g.a();
            }
        }
        if (!this.f19905a.contains(str)) {
            return com.google.firebase.perf.util.g.a();
        }
        try {
            try {
                return com.google.firebase.perf.util.g.e(Double.valueOf(Double.longBitsToDouble(this.f19905a.getLong(str, 0L))));
            } catch (ClassCastException unused) {
                return com.google.firebase.perf.util.g.e(Double.valueOf(Float.valueOf(this.f19905a.getFloat(str, 0.0f)).doubleValue()));
            }
        } catch (ClassCastException e11) {
            f19903c.b("Key %s from sharedPreferences has type other than double: %s", str, e11.getMessage());
            return com.google.firebase.perf.util.g.a();
        }
    }

    public com.google.firebase.perf.util.g<Long> g(String str) {
        if (str == null) {
            f19903c.a("Key is null when getting long value on device cache.");
            return com.google.firebase.perf.util.g.a();
        }
        if (this.f19905a == null) {
            i(e());
            if (this.f19905a == null) {
                return com.google.firebase.perf.util.g.a();
            }
        }
        if (!this.f19905a.contains(str)) {
            return com.google.firebase.perf.util.g.a();
        }
        try {
            return com.google.firebase.perf.util.g.e(Long.valueOf(this.f19905a.getLong(str, 0L)));
        } catch (ClassCastException e11) {
            f19903c.b("Key %s from sharedPreferences has type other than long: %s", str, e11.getMessage());
            return com.google.firebase.perf.util.g.a();
        }
    }

    public com.google.firebase.perf.util.g<String> h(String str) {
        if (str == null) {
            f19903c.a("Key is null when getting String value on device cache.");
            return com.google.firebase.perf.util.g.a();
        }
        if (this.f19905a == null) {
            i(e());
            if (this.f19905a == null) {
                return com.google.firebase.perf.util.g.a();
            }
        }
        if (!this.f19905a.contains(str)) {
            return com.google.firebase.perf.util.g.a();
        }
        try {
            return com.google.firebase.perf.util.g.e(this.f19905a.getString(str, ""));
        } catch (ClassCastException e11) {
            f19903c.b("Key %s from sharedPreferences has type other than String: %s", str, e11.getMessage());
            return com.google.firebase.perf.util.g.a();
        }
    }

    public synchronized void i(final Context context) {
        if (this.f19905a == null && context != null) {
            this.f19906b.execute(new Runnable() { // from class: com.google.firebase.perf.config.w
                @Override // java.lang.Runnable
                public final void run() {
                    x.a(this.f19901a, context);
                }
            });
        }
    }

    public boolean j(String str, double d11) {
        if (str == null) {
            f19903c.a("Key is null when setting double value on device cache.");
            return false;
        }
        if (this.f19905a == null) {
            i(e());
            if (this.f19905a == null) {
                return false;
            }
        }
        this.f19905a.edit().putLong(str, Double.doubleToRawLongBits(d11)).apply();
        return true;
    }

    public boolean k(String str, long j11) {
        if (str == null) {
            f19903c.a("Key is null when setting long value on device cache.");
            return false;
        }
        if (this.f19905a == null) {
            i(e());
            if (this.f19905a == null) {
                return false;
            }
        }
        this.f19905a.edit().putLong(str, j11).apply();
        return true;
    }

    public boolean l(String str, String str2) {
        if (str == null) {
            f19903c.a("Key is null when setting String value on device cache.");
            return false;
        }
        if (this.f19905a == null) {
            i(e());
            if (this.f19905a == null) {
                return false;
            }
        }
        if (str2 == null) {
            this.f19905a.edit().remove(str).apply();
            return true;
        }
        this.f19905a.edit().putString(str, str2).apply();
        return true;
    }

    public boolean m(String str, boolean z11) {
        if (str == null) {
            f19903c.a("Key is null when setting boolean value on device cache.");
            return false;
        }
        if (this.f19905a == null) {
            i(e());
            if (this.f19905a == null) {
                return false;
            }
        }
        this.f19905a.edit().putBoolean(str, z11).apply();
        return true;
    }
}
