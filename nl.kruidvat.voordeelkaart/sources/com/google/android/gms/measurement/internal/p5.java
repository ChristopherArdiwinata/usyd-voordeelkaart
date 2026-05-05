package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class p5 extends a8 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private char f16484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f16485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f16486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n5 f16487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final n5 f16488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final n5 f16489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final n5 f16490i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final n5 f16491j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final n5 f16492k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final n5 f16493l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final n5 f16494m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final n5 f16495n;

    p5(w6 w6Var) {
        super(w6Var);
        this.f16484c = (char) 0;
        this.f16485d = -1L;
        this.f16487f = new n5(this, 6, false, false);
        this.f16488g = new n5(this, 6, true, false);
        this.f16489h = new n5(this, 6, false, true);
        this.f16490i = new n5(this, 5, false, false);
        this.f16491j = new n5(this, 5, true, false);
        this.f16492k = new n5(this, 5, false, true);
        this.f16493l = new n5(this, 4, false, false);
        this.f16494m = new n5(this, 3, false, false);
        this.f16495n = new n5(this, 2, false, false);
    }

    static String A(boolean z11, String str, Object obj, Object obj2, Object obj3) {
        String strB = B(z11, obj);
        String strB2 = B(z11, obj2);
        String strB3 = B(z11, obj3);
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strB)) {
            sb2.append(str2);
            sb2.append(strB);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strB2)) {
            str3 = str2;
        } else {
            sb2.append(str2);
            sb2.append(strB2);
        }
        if (!TextUtils.isEmpty(strB3)) {
            sb2.append(str3);
            sb2.append(strB3);
        }
        return sb2.toString();
    }

    static String B(boolean z11, Object obj) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        int i11 = 0;
        if (obj instanceof Long) {
            if (!z11) {
                return obj.toString();
            }
            Long l11 = (Long) obj;
            if (Math.abs(l11.longValue()) < 100) {
                return obj.toString();
            }
            char cCharAt = obj.toString().charAt(0);
            String strValueOf = String.valueOf(Math.abs(l11.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            int length = String.valueOf(jRound).length();
            String str = cCharAt == '-' ? "-" : "";
            StringBuilder sb2 = new StringBuilder(str.length() + length + 3 + str.length() + String.valueOf(jRound2).length());
            sb2.append(str);
            sb2.append(jRound);
            sb2.append("...");
            sb2.append(str);
            sb2.append(jRound2);
            return sb2.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            return obj instanceof o5 ? ((o5) obj).a() : z11 ? "-" : obj.toString();
        }
        Throwable th2 = (Throwable) obj;
        StringBuilder sb3 = new StringBuilder(z11 ? th2.getClass().getName() : th2.toString());
        String strC = C(w6.class.getCanonicalName());
        StackTraceElement[] stackTrace = th2.getStackTrace();
        int length2 = stackTrace.length;
        while (true) {
            if (i11 >= length2) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i11];
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && C(className).equals(strC)) {
                sb3.append(": ");
                sb3.append(stackTraceElement);
                break;
            }
            i11++;
        }
        return sb3.toString();
    }

    static String C(String str) {
        int iLastIndexOf;
        return (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(46)) == -1) ? "" : str.substring(0, iLastIndexOf);
    }

    protected static Object x(String str) {
        if (str == null) {
            return null;
        }
        return new o5(str);
    }

    final /* synthetic */ char D() {
        return this.f16484c;
    }

    final /* synthetic */ void E(char c11) {
        this.f16484c = c11;
    }

    final /* synthetic */ long F() {
        return this.f16485d;
    }

    final /* synthetic */ void G(long j11) {
        this.f16485d = 133005L;
    }

    @Override // com.google.android.gms.measurement.internal.a8
    protected final boolean i() {
        return false;
    }

    public final n5 o() {
        return this.f16487f;
    }

    public final n5 p() {
        return this.f16488g;
    }

    public final n5 q() {
        return this.f16489h;
    }

    public final n5 r() {
        return this.f16490i;
    }

    public final n5 s() {
        return this.f16491j;
    }

    public final n5 t() {
        return this.f16492k;
    }

    public final n5 u() {
        return this.f16493l;
    }

    public final n5 v() {
        return this.f16494m;
    }

    public final n5 w() {
        return this.f16495n;
    }

    protected final void y(int i11, boolean z11, boolean z12, String str, Object obj, Object obj2, Object obj3) {
        if (!z11 && Log.isLoggable(z(), i11)) {
            Log.println(i11, z(), A(false, str, obj, obj2, obj3));
        }
        if (z12 || i11 < 5) {
            return;
        }
        kq.q.l(str);
        s6 s6VarA = this.f16952a.A();
        if (s6VarA == null) {
            Log.println(6, z(), "Scheduler not set. Not logging error/warn");
        } else {
            if (!s6VarA.k()) {
                Log.println(6, z(), "Scheduler not initialized. Not logging error/warn");
                return;
            }
            if (i11 >= 9) {
                i11 = 8;
            }
            s6VarA.t(new m5(this, i11, str, obj, obj2, obj3));
        }
    }

    @EnsuresNonNull({"logTagDoNotUseDirectly"})
    protected final String z() {
        String str;
        synchronized (this) {
            try {
                if (this.f16486e == null) {
                    this.f16486e = this.f16952a.w().u();
                }
                kq.q.l(this.f16486e);
                str = this.f16486e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }
}
