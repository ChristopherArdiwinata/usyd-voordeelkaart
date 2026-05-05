package pu;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DevelopmentPlatformProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f61926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f61927b = null;

    /* JADX INFO: compiled from: DevelopmentPlatformProvider.java */
    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f61928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f61929b;

        private b() {
            int iP = su.i.p(f.this.f61926a, "com.google.firebase.crashlytics.unity_version", "string");
            if (iP == 0) {
                if (!f.this.c("flutter_assets/NOTICES.Z")) {
                    this.f61928a = null;
                    this.f61929b = null;
                    return;
                } else {
                    this.f61928a = "Flutter";
                    this.f61929b = null;
                    g.f().i("Development platform is: Flutter");
                    return;
                }
            }
            this.f61928a = "Unity";
            String string = f.this.f61926a.getResources().getString(iP);
            this.f61929b = string;
            g.f().i("Unity Editor version is: " + string);
        }
    }

    public f(Context context) {
        this.f61926a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(String str) {
        if (this.f61926a.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.f61926a.getAssets().open(str);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    private b f() {
        if (this.f61927b == null) {
            this.f61927b = new b();
        }
        return this.f61927b;
    }

    public String d() {
        return f().f61928a;
    }

    public String e() {
        return f().f61929b;
    }
}
