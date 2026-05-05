package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f15152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Method f15153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Method f15154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Method f15155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Method f15156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Method f15157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Method f15158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Method f15159h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Method f15160i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Boolean f15161j;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Method method7;
        Method method8;
        Class cls = Integer.TYPE;
        f15152a = Process.myUid();
        try {
            method = WorkSource.class.getMethod("add", cls);
        } catch (Exception unused) {
            method = null;
        }
        f15153b = method;
        try {
            method2 = WorkSource.class.getMethod("add", cls, String.class);
        } catch (Exception unused2) {
            method2 = null;
        }
        f15154c = method2;
        try {
            method3 = WorkSource.class.getMethod("size", null);
        } catch (Exception unused3) {
            method3 = null;
        }
        f15155d = method3;
        try {
            method4 = WorkSource.class.getMethod("get", cls);
        } catch (Exception unused4) {
            method4 = null;
        }
        f15156e = method4;
        try {
            method5 = WorkSource.class.getMethod("getName", cls);
        } catch (Exception unused5) {
            method5 = null;
        }
        f15157f = method5;
        if (l.e()) {
            try {
                method6 = WorkSource.class.getMethod("createWorkChain", null);
            } catch (Exception e11) {
                Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", e11);
                method6 = null;
            }
        } else {
            method6 = null;
        }
        f15158g = method6;
        if (l.e()) {
            try {
                method7 = Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", cls, String.class);
            } catch (Exception e12) {
                Log.w("WorkSourceUtil", "Missing WorkChain class", e12);
                method7 = null;
            }
        } else {
            method7 = null;
        }
        f15159h = method7;
        if (l.e()) {
            try {
                method8 = WorkSource.class.getMethod("isEmpty", null);
                try {
                    method8.setAccessible(true);
                } catch (Exception unused6) {
                }
            } catch (Exception unused7) {
                method8 = null;
            }
        } else {
            method8 = null;
        }
        f15160i = method8;
        f15161j = null;
    }

    public static void a(@NonNull WorkSource workSource, int i11, @NonNull String str) {
        Method method = f15154c;
        if (method != null) {
            if (str == null) {
                str = "";
            }
            try {
                method.invoke(workSource, Integer.valueOf(i11), str);
                return;
            } catch (Exception e11) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e11);
                return;
            }
        }
        Method method2 = f15153b;
        if (method2 != null) {
            try {
                method2.invoke(workSource, Integer.valueOf(i11));
            } catch (Exception e12) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e12);
            }
        }
    }

    @NonNull
    public static WorkSource b(@NonNull Context context, @NonNull String str) {
        if (context != null && context.getPackageManager() != null && str != null) {
            try {
                ApplicationInfo applicationInfoC = rq.d.a(context).c(str, 0);
                if (applicationInfoC == null) {
                    Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(str));
                    return null;
                }
                int i11 = applicationInfoC.uid;
                WorkSource workSource = new WorkSource();
                a(workSource, i11, str);
                return workSource;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("WorkSourceUtil", "Could not find package: ".concat(str));
            }
        }
        return null;
    }

    public static synchronized boolean c(@NonNull Context context) {
        Boolean bool = f15161j;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return false;
        }
        boolean z11 = b7.a.a(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
        f15161j = Boolean.valueOf(z11);
        return z11;
    }

    public static boolean d(@NonNull WorkSource workSource) {
        Method method = f15160i;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(workSource, null);
                kq.q.l(objInvoke);
                return ((Boolean) objInvoke).booleanValue();
            } catch (Exception e11) {
                Log.e("WorkSourceUtil", "Unable to check WorkSource emptiness", e11);
            }
        }
        return e(workSource) == 0;
    }

    public static int e(@NonNull WorkSource workSource) {
        Method method = f15155d;
        if (method == null) {
            return 0;
        }
        try {
            Object objInvoke = method.invoke(workSource, null);
            kq.q.l(objInvoke);
            return ((Integer) objInvoke).intValue();
        } catch (Exception e11) {
            Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e11);
            return 0;
        }
    }
}
