package ew;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import kv.c;

/* JADX INFO: compiled from: DataCollectionConfigStorage.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f26726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f26727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f26728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f26729d;

    public a(Context context, String str, c cVar) {
        Context contextA = a(context);
        this.f26726a = contextA;
        this.f26727b = contextA.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f26728c = cVar;
        this.f26729d = c();
    }

    private static Context a(Context context) {
        return b7.a.b(context);
    }

    private boolean c() {
        return this.f26727b.contains("firebase_data_collection_default_enabled") ? this.f26727b.getBoolean("firebase_data_collection_default_enabled", true) : d();
    }

    private boolean d() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f26726a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f26726a.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    public synchronized boolean b() {
        return this.f26729d;
    }
}
