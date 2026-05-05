package gu;

import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final b f32976c = new b("FirebaseAppCheck");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f32978b = 4;

    public b(@NonNull String str) {
        this.f32977a = str;
    }

    private boolean a(int i11) {
        return this.f32978b <= i11 || Log.isLoggable(this.f32977a, i11);
    }

    @NonNull
    public static b f() {
        return f32976c;
    }

    public void b(@NonNull String str) {
        c(str, null);
    }

    public void c(@NonNull String str, Throwable th2) {
        if (a(3)) {
            Log.d(this.f32977a, str, th2);
        }
    }

    public void d(@NonNull String str) {
        e(str, null);
    }

    public void e(@NonNull String str, Throwable th2) {
        if (a(6)) {
            Log.e(this.f32977a, str, th2);
        }
    }
}
