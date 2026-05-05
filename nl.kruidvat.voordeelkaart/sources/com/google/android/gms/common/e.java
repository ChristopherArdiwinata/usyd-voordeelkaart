package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static e f15106c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile String f15108b;

    public e(@NonNull Context context) {
        this.f15107a = context.getApplicationContext();
    }

    @NonNull
    public static e a(@NonNull Context context) {
        kq.q.l(context);
        synchronized (e.class) {
            try {
                if (f15106c == null) {
                    s.a(context);
                    f15106c = new e(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f15106c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c0, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final boolean d(android.content.pm.PackageInfo r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.e.d(android.content.pm.PackageInfo, boolean):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r8v6, types: [int] */
    private final a0 e(String str, boolean z11, boolean z12) {
        a0 a0VarC;
        ApplicationInfo applicationInfo;
        if (str == null) {
            return a0.c("null pkg");
        }
        if (str.equals(this.f15108b)) {
            return a0.b();
        }
        q qVar = s.f15122a;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                s.b();
            } finally {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            }
        } catch (RemoteException | DynamiteModule.LoadingException e11) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
        }
        if (s.f15128g.i()) {
            x xVar = new x(null);
            xVar.a(str);
            xVar.b(d.f(this.f15107a));
            xVar.c(true);
            a0VarC = s.c(xVar.d());
        } else {
            threadPolicyAllowThreadDiskReads = Build.VERSION.SDK_INT;
            try {
                PackageInfo packageInfo = this.f15107a.getPackageManager().getPackageInfo(str, threadPolicyAllowThreadDiskReads >= 28 ? 134217792 : 64);
                boolean zF = d.f(this.f15107a);
                if (packageInfo == null) {
                    a0VarC = a0.c("null pkg");
                } else {
                    Signature[] signatureArr = packageInfo.signatures;
                    if (signatureArr == null || signatureArr.length != 1) {
                        a0VarC = a0.c("single cert required");
                    } else {
                        o oVar = new o(packageInfo.signatures[0].toByteArray());
                        String str2 = packageInfo.packageName;
                        a0 a0VarD = s.d(str2, oVar, zF, false);
                        a0VarC = (!a0VarD.f15040a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !s.d(str2, oVar, false, true).f15040a) ? a0VarD : a0.c("debuggable release cert app rejected");
                    }
                }
            } catch (PackageManager.NameNotFoundException e12) {
                return a0.d("no pkg ".concat(str), e12);
            }
        }
        if (a0VarC.f15040a) {
            this.f15108b = str;
        }
        return a0VarC;
    }

    private static n f(PackageInfo packageInfo, n... nVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            o oVar = new o(packageInfo.signatures[0].toByteArray());
            for (int i11 = 0; i11 < nVarArr.length; i11++) {
                if (nVarArr[i11].equals(oVar)) {
                    return nVarArr[i11];
                }
            }
        }
        return null;
    }

    public boolean b(@NonNull PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (d(packageInfo, false)) {
            return true;
        }
        if (d(packageInfo, true)) {
            if (d.f(this.f15107a)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    public boolean c(int i11) {
        a0 a0VarC;
        int length;
        String[] packagesForUid = this.f15107a.getPackageManager().getPackagesForUid(i11);
        if (packagesForUid != null && (length = packagesForUid.length) != 0) {
            a0VarC = null;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    kq.q.l(a0VarC);
                    break;
                }
                a0VarC = e(packagesForUid[i12], false, false);
                if (a0VarC.f15040a) {
                    break;
                }
                i12++;
            }
        } else {
            a0VarC = a0.c("no pkgs");
        }
        a0VarC.e();
        return a0VarC.f15040a;
    }
}
