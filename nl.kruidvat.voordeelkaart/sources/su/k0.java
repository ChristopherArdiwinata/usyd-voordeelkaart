package su;

import android.content.Context;

/* JADX INFO: compiled from: InstallerPackageNameProvider.java */
/* JADX INFO: loaded from: classes4.dex */
class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f69511a;

    k0() {
    }

    private static String b(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? "" : installerPackageName;
    }

    synchronized String a(Context context) {
        try {
            if (this.f69511a == null) {
                this.f69511a = b(context);
            }
        } finally {
        }
        return "".equals(this.f69511a) ? null : this.f69511a;
    }
}
