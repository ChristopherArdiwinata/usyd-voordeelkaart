package rq;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f66207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f66208b;

    public static synchronized boolean a(@NonNull Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f66207a;
        if (context2 != null && (bool = f66208b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f66208b = null;
        if (l.d()) {
            f66208b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f66208b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f66208b = Boolean.FALSE;
            }
        }
        f66207a = applicationContext;
        return f66208b.booleanValue();
    }
}
