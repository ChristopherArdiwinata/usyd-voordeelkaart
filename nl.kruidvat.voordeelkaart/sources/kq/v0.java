package kq;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f45448a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f45449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f45450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f45451d;

    public static int a(Context context) {
        b(context);
        return f45451d;
    }

    private static void b(Context context) {
        synchronized (f45448a) {
            try {
                if (f45449b) {
                    return;
                }
                f45449b = true;
                try {
                    Bundle bundle = rq.d.a(context).c(context.getPackageName(), 128).metaData;
                    if (bundle == null) {
                        return;
                    }
                    f45450c = bundle.getString("com.google.app.id");
                    f45451d = bundle.getInt("com.google.android.gms.version");
                } catch (PackageManager.NameNotFoundException e11) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
