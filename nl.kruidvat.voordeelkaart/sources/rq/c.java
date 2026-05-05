package rq;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Process;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    protected final Context f66209a;

    public c(@NonNull Context context) {
        this.f66209a = context;
    }

    public int a(@NonNull String str) {
        return this.f66209a.checkCallingOrSelfPermission(str);
    }

    public int b(@NonNull String str, @NonNull String str2) {
        return this.f66209a.getPackageManager().checkPermission(str, str2);
    }

    @NonNull
    public ApplicationInfo c(@NonNull String str, int i11) throws PackageManager.NameNotFoundException {
        return this.f66209a.getPackageManager().getApplicationInfo(str, i11);
    }

    @NonNull
    public CharSequence d(@NonNull String str) throws PackageManager.NameNotFoundException {
        Context context = this.f66209a;
        return context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0));
    }

    @NonNull
    public PackageInfo e(@NonNull String str, int i11) throws PackageManager.NameNotFoundException {
        return this.f66209a.getPackageManager().getPackageInfo(str, i11);
    }

    public boolean f() {
        if (Binder.getCallingUid() == Process.myUid()) {
            return b.a(this.f66209a);
        }
        if (!l.d()) {
            return false;
        }
        Context context = this.f66209a;
        String nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid());
        if (nameForUid != null) {
            return context.getPackageManager().isInstantApp(nameForUid);
        }
        return false;
    }

    public final boolean g(int i11, @NonNull String str) {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) this.f66209a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i11, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }
}
