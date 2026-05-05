package su;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;

/* JADX INFO: compiled from: DataCollectionArbiter.java */
/* JADX INFO: loaded from: classes4.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f69469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.f f69470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f69471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    sr.k<Void> f69472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f69473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f69474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f69475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final sr.k<Void> f69476h;

    public d0(com.google.firebase.f fVar) {
        Object obj = new Object();
        this.f69471c = obj;
        this.f69472d = new sr.k<>();
        this.f69473e = false;
        this.f69474f = false;
        this.f69476h = new sr.k<>();
        Context contextK = fVar.k();
        this.f69470b = fVar;
        this.f69469a = i.q(contextK);
        Boolean boolB = b();
        this.f69475g = boolB == null ? a(contextK) : boolB;
        synchronized (obj) {
            try {
                if (d()) {
                    this.f69472d.e(null);
                    this.f69473e = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private Boolean a(Context context) {
        Boolean boolG = g(context);
        if (boolG == null) {
            this.f69474f = false;
            return null;
        }
        this.f69474f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolG));
    }

    private Boolean b() {
        if (!this.f69469a.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f69474f = false;
        return Boolean.valueOf(this.f69469a.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    private boolean e() {
        try {
            return this.f69470b.t();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    private void f(boolean z11) {
        pu.g.f().b(String.format("Crashlytics automatic data collection %s by %s.", z11 ? "ENABLED" : "DISABLED", this.f69475g == null ? "global Firebase setting" : this.f69474f ? "firebase_crashlytics_collection_enabled manifest flag" : "API"));
    }

    private static Boolean g(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e11) {
            pu.g.f().e("Could not read data collection permission from manifest", e11);
            return null;
        }
    }

    private static void i(SharedPreferences sharedPreferences, Boolean bool) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (bool != null) {
            editorEdit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("firebase_crashlytics_collection_enabled");
        }
        editorEdit.apply();
    }

    public void c(boolean z11) {
        if (!z11) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.f69476h.e(null);
    }

    public synchronized boolean d() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.f69475g;
            zBooleanValue = bool != null ? bool.booleanValue() : e();
            f(zBooleanValue);
        } catch (Throwable th2) {
            throw th2;
        }
        return zBooleanValue;
    }

    public synchronized void h(Boolean bool) {
        if (bool != null) {
            try {
                this.f69474f = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f69475g = bool != null ? bool : a(this.f69470b.k());
        i(this.f69469a, bool);
        synchronized (this.f69471c) {
            try {
                if (d()) {
                    if (!this.f69473e) {
                        this.f69472d.e(null);
                        this.f69473e = true;
                    }
                } else if (this.f69473e) {
                    this.f69472d = new sr.k<>();
                    this.f69473e = false;
                }
            } finally {
            }
        }
    }

    public sr.j<Void> j() {
        sr.j<Void> jVarA;
        synchronized (this.f69471c) {
            jVarA = this.f69472d.a();
        }
        return jVarA;
    }

    public sr.j<Void> k() {
        return tu.b.b(this.f69476h.a(), j());
    }
}
