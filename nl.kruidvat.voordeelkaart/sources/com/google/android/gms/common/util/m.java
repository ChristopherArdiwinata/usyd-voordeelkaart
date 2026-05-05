package com.google.android.gms.common.util;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import com.google.android.gms.internal.common.zzy;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import xq.u;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f15148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f15149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f15150c;

    public static String a() throws Throwable {
        BufferedReader bufferedReader;
        if (f15148a == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                f15148a = Application.getProcessName();
            } else {
                int iMyPid = f15149b;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    f15149b = iMyPid;
                }
                String strTrim = null;
                strTrim = null;
                strTrim = null;
                BufferedReader bufferedReader2 = null;
                if (iMyPid > 0) {
                    try {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iMyPid).length() + 14);
                        sb2.append("/proc/");
                        sb2.append(iMyPid);
                        sb2.append("/cmdline");
                        String string = sb2.toString();
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            bufferedReader = new BufferedReader(new FileReader(string));
                        } finally {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        }
                    } catch (IOException unused) {
                        bufferedReader = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        String line = bufferedReader.readLine();
                        kq.q.l(line);
                        strTrim = line.trim();
                    } catch (IOException unused2) {
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader2 = bufferedReader;
                        k.a(bufferedReader2);
                        throw th;
                    }
                    k.a(bufferedReader);
                }
                f15148a = strTrim;
            }
        }
        return f15148a;
    }

    public static boolean b() {
        Boolean boolValueOf = f15150c;
        if (boolValueOf == null) {
            if (l.e()) {
                boolValueOf = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object objA = xq.s.a(Process.class, "isIsolated", new xq.r[0]);
                    Object[] objArr = new Object[0];
                    if (objA == null) {
                        throw new zzy(u.a("expected a non-null reference", objArr));
                    }
                    boolValueOf = (Boolean) objA;
                } catch (ReflectiveOperationException unused) {
                    boolValueOf = Boolean.FALSE;
                }
            }
            f15150c = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}
