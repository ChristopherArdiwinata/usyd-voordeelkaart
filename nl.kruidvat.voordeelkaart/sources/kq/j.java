package kq;

import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f45385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f45386b;

    public j(@NonNull String str, String str2) {
        q.m(str, "log tag cannot be null");
        q.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f45385a = str;
        this.f45386b = (str2 == null || str2.length() <= 0) ? null : str2;
    }

    private final String g(String str) {
        String str2 = this.f45386b;
        return str2 == null ? str : str2.concat(str);
    }

    public boolean a(int i11) {
        return Log.isLoggable(this.f45385a, i11);
    }

    public void b(@NonNull String str, @NonNull String str2) {
        if (a(3)) {
            Log.d(str, g(str2));
        }
    }

    public void c(@NonNull String str, @NonNull String str2) {
        if (a(6)) {
            Log.e(str, g(str2));
        }
    }

    public void d(@NonNull String str, @NonNull String str2, @NonNull Throwable th2) {
        if (a(6)) {
            Log.e(str, g(str2), th2);
        }
    }

    public void e(@NonNull String str, @NonNull String str2) {
        if (a(2)) {
            Log.v(str, g(str2));
        }
    }

    public void f(@NonNull String str, @NonNull String str2) {
        if (a(5)) {
            Log.w(str, g(str2));
        }
    }
}
