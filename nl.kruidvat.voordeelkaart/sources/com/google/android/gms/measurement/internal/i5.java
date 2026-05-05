package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final AtomicReference f16274b = new AtomicReference();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final AtomicReference f16275c = new AtomicReference();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final AtomicReference f16276d = new AtomicReference();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mr.l f16277a;

    public i5(mr.l lVar) {
        this.f16277a = lVar;
    }

    private static final String g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        kq.q.l(strArr);
        kq.q.l(strArr2);
        kq.q.l(atomicReference);
        kq.q.a(strArr.length == strArr2.length);
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (Objects.equals(str, strArr[i11])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i11];
                        if (str2 == null) {
                            str2 = strArr2[i11] + "(" + strArr[i11] + ")";
                            strArr3[i11] = str2;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    protected final String a(String str) {
        if (str == null) {
            return null;
        }
        return !this.f16277a.zza() ? str : g(str, mr.s.f50011c, mr.s.f50009a, f16274b);
    }

    protected final String b(String str) {
        if (str == null) {
            return null;
        }
        return !this.f16277a.zza() ? str : g(str, mr.t.f50014b, mr.t.f50013a, f16275c);
    }

    protected final String c(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f16277a.zza()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return g(str, mr.u.f50018b, mr.u.f50017a, f16276d);
        }
        return "experiment_id(" + str + ")";
    }

    protected final String d(g0 g0Var) {
        mr.l lVar = this.f16277a;
        if (!lVar.zza()) {
            return g0Var.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("origin=");
        sb2.append(g0Var.f16200c);
        sb2.append(",name=");
        sb2.append(a(g0Var.f16198a));
        sb2.append(",params=");
        e0 e0Var = g0Var.f16199b;
        sb2.append(e0Var == null ? null : !lVar.zza() ? e0Var.toString() : e(e0Var.A()));
        return sb2.toString();
    }

    protected final String e(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (!this.f16277a.zza()) {
            return bundle.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sb2.length() != 8) {
                sb2.append(", ");
            }
            sb2.append(b(str));
            sb2.append("=");
            Object obj = bundle.get(str);
            sb2.append(obj instanceof Bundle ? f(new Object[]{obj}) : obj instanceof Object[] ? f((Object[]) obj) : obj instanceof ArrayList ? f(((ArrayList) obj).toArray()) : String.valueOf(obj));
        }
        sb2.append("}]");
        return sb2.toString();
    }

    protected final String f(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        for (Object obj : objArr) {
            String strE = obj instanceof Bundle ? e((Bundle) obj) : String.valueOf(obj);
            if (strE != null) {
                if (sb2.length() != 1) {
                    sb2.append(", ");
                }
                sb2.append(strE);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
