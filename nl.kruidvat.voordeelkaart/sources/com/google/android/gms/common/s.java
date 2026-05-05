package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.util.concurrent.Callable;
import kq.t0;
import kq.u0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static volatile u0 f15128g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Context f15130i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final q f15122a = new h(n.t3("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final q f15123b = new i(n.t3("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final q f15124c = new j(n.t3("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final q f15125d = new k(n.t3("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final q f15126e = new l(n.t3("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final q f15127f = new m(n.t3("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f15129h = new Object();

    static synchronized void a(Context context) {
        if (f15130i != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            f15130i = context.getApplicationContext();
        }
    }

    static void b() throws DynamiteModule.LoadingException {
        if (f15128g != null) {
            return;
        }
        kq.q.l(f15130i);
        synchronized (f15129h) {
            try {
                if (f15128g == null) {
                    f15128g = t0.A(DynamiteModule.e(f15130i, DynamiteModule.f15177f, "com.google.android.gms.googlecertificates").d("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    static a0 c(y yVar) {
        a0 a0VarD;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            kq.q.l(f15130i);
            try {
                b();
                kq.q.l(f15130i);
                t tVarB = yVar.b(f15130i);
                try {
                    hq.i iVarL2 = yVar.a() ? f15128g.L2(tVarB) : f15128g.e3(tVarB);
                    if (iVarL2.zza()) {
                        a0VarD = a0.f(iVarL2.w(), iVarL2.g());
                    } else {
                        String strF = iVarL2.f();
                        PackageManager.NameNotFoundException nameNotFoundException = iVarL2.i() == 4 ? new PackageManager.NameNotFoundException() : null;
                        if (strF == null) {
                            strF = "error checking package certificate";
                        }
                        a0VarD = a0.g(iVarL2.w(), iVarL2.i(), strF, nameNotFoundException);
                    }
                } catch (RemoteException e11) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
                    a0VarD = a0.d("module call", e11);
                }
            } catch (DynamiteModule.LoadingException e12) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e12);
                a0VarD = a0.d("module init: ".concat(String.valueOf(e12.getMessage())), e12);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return a0VarD;
        } catch (Throwable th2) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th2;
        }
    }

    @Deprecated
    static a0 d(String str, n nVar, boolean z11, boolean z12) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return f(str, nVar, z11, z12);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    static /* synthetic */ String e(boolean z11, String str, n nVar) {
        String str2 = (z11 || !f(str, nVar, true, false).f15040a) ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigestB = com.google.android.gms.common.util.a.b("SHA-256");
        kq.q.l(messageDigestB);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, com.google.android.gms.common.util.j.a(messageDigestB.digest(nVar.C())), Boolean.valueOf(z11), "12451000.false");
    }

    @Deprecated
    private static a0 f(final String str, final n nVar, final boolean z11, boolean z12) {
        try {
            b();
            kq.q.l(f15130i);
            try {
                return f15128g.t0(new v(str, nVar, z11, z12), sq.d.t3(f15130i.getPackageManager())) ? a0.b() : new z(new Callable() { // from class: com.google.android.gms.common.p
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return s.e(z11, str, nVar);
                    }
                }, null);
            } catch (RemoteException e11) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
                return a0.d("module call", e11);
            }
        } catch (DynamiteModule.LoadingException e12) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e12);
            return a0.d("module init: ".concat(String.valueOf(e12.getMessage())), e12);
        }
    }
}
