package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class d8 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d8 f16089c = new d8(null, null, 100);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumMap f16090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16091b;

    public d8(Boolean bool, Boolean bool2, int i11) {
        EnumMap enumMap = new EnumMap(mr.r.class);
        this.f16090a = enumMap;
        enumMap.put(mr.r.AD_STORAGE, h(null));
        enumMap.put(mr.r.ANALYTICS_STORAGE, h(null));
        this.f16091b = i11;
    }

    public static d8 a(mr.q qVar, mr.q qVar2, int i11) {
        EnumMap enumMap = new EnumMap(mr.r.class);
        enumMap.put(mr.r.AD_STORAGE, qVar);
        enumMap.put(mr.r.ANALYTICS_STORAGE, qVar2);
        return new d8(enumMap, -10);
    }

    static String d(int i11) {
        return i11 != -30 ? i11 != -20 ? i11 != -10 ? i11 != 0 ? i11 != 30 ? i11 != 90 ? i11 != 100 ? "OTHER" : "UNKNOWN" : "REMOTE_CONFIG" : "1P_INIT" : "1P_API" : "MANIFEST" : "API" : "TCF";
    }

    public static d8 e(Bundle bundle, int i11) {
        if (bundle == null) {
            return new d8(null, null, i11);
        }
        EnumMap enumMap = new EnumMap(mr.r.class);
        for (mr.r rVar : c8.STORAGE.b()) {
            enumMap.put(rVar, g(bundle.getString(rVar.zze)));
        }
        return new d8(enumMap, i11);
    }

    public static d8 f(String str, int i11) {
        EnumMap enumMap = new EnumMap(mr.r.class);
        mr.r[] rVarArrA = c8.STORAGE.a();
        for (int i12 = 0; i12 < rVarArrA.length; i12++) {
            String str2 = str == null ? "" : str;
            mr.r rVar = rVarArrA[i12];
            int i13 = i12 + 2;
            if (i13 < str2.length()) {
                enumMap.put(rVar, j(str2.charAt(i13)));
            } else {
                enumMap.put(rVar, mr.q.UNINITIALIZED);
            }
        }
        return new d8(enumMap, i11);
    }

    static mr.q g(String str) {
        return str == null ? mr.q.UNINITIALIZED : str.equals("granted") ? mr.q.GRANTED : str.equals("denied") ? mr.q.DENIED : mr.q.UNINITIALIZED;
    }

    static mr.q h(Boolean bool) {
        return bool == null ? mr.q.UNINITIALIZED : bool.booleanValue() ? mr.q.GRANTED : mr.q.DENIED;
    }

    static String i(mr.q qVar) {
        int iOrdinal = qVar.ordinal();
        if (iOrdinal == 2) {
            return "denied";
        }
        if (iOrdinal != 3) {
            return null;
        }
        return "granted";
    }

    static mr.q j(char c11) {
        return c11 != '+' ? c11 != '0' ? c11 != '1' ? mr.q.UNINITIALIZED : mr.q.GRANTED : mr.q.DENIED : mr.q.POLICY;
    }

    static char m(mr.q qVar) {
        if (qVar == null) {
            return '-';
        }
        int iOrdinal = qVar.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? '-' : '1';
        }
        return '0';
    }

    public static boolean u(int i11, int i12) {
        int i13 = -30;
        if (i11 == -20) {
            if (i12 == -30) {
                return true;
            }
            i11 = -20;
        }
        if (i11 != -30) {
            i13 = i11;
        } else if (i12 == -20) {
            return true;
        }
        return i13 == i12 || i11 < i12;
    }

    public final int b() {
        return this.f16091b;
    }

    public final boolean c() {
        Iterator it = this.f16090a.values().iterator();
        while (it.hasNext()) {
            if (((mr.q) it.next()) != mr.q.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d8)) {
            return false;
        }
        d8 d8Var = (d8) obj;
        for (mr.r rVar : c8.STORAGE.b()) {
            if (this.f16090a.get(rVar) != d8Var.f16090a.get(rVar)) {
                return false;
            }
        }
        return this.f16091b == d8Var.f16091b;
    }

    public final int hashCode() {
        Iterator it = this.f16090a.values().iterator();
        int iHashCode = this.f16091b * 17;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((mr.q) it.next()).hashCode();
        }
        return iHashCode;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String k() {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "G1"
            r0.<init>(r1)
            com.google.android.gms.measurement.internal.c8 r1 = com.google.android.gms.measurement.internal.c8.STORAGE
            mr.r[] r1 = r1.a()
            int r2 = r1.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L3a
            r4 = r1[r3]
            java.util.EnumMap r5 = r7.f16090a
            java.lang.Object r4 = r5.get(r4)
            mr.q r4 = (mr.q) r4
            r5 = 45
            if (r4 == 0) goto L34
            int r4 = r4.ordinal()
            if (r4 == 0) goto L34
            r6 = 1
            if (r4 == r6) goto L32
            r6 = 2
            if (r4 == r6) goto L2f
            r6 = 3
            if (r4 == r6) goto L32
            goto L34
        L2f:
            r5 = 48
            goto L34
        L32:
            r5 = 49
        L34:
            r0.append(r5)
            int r3 = r3 + 1
            goto Lf
        L3a:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d8.k():java.lang.String");
    }

    public final String l() {
        StringBuilder sb2 = new StringBuilder("G1");
        for (mr.r rVar : c8.STORAGE.a()) {
            sb2.append(m((mr.q) this.f16090a.get(rVar)));
        }
        return sb2.toString();
    }

    public final Bundle n() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f16090a.entrySet()) {
            String strI = i((mr.q) entry.getValue());
            if (strI != null) {
                bundle.putString(((mr.r) entry.getKey()).zze, strI);
            }
        }
        return bundle;
    }

    public final boolean o(mr.r rVar) {
        return ((mr.q) this.f16090a.get(rVar)) != mr.q.DENIED;
    }

    public final mr.q p() {
        mr.q qVar = (mr.q) this.f16090a.get(mr.r.AD_STORAGE);
        return qVar == null ? mr.q.UNINITIALIZED : qVar;
    }

    public final mr.q q() {
        mr.q qVar = (mr.q) this.f16090a.get(mr.r.ANALYTICS_STORAGE);
        return qVar == null ? mr.q.UNINITIALIZED : qVar;
    }

    public final boolean r(d8 d8Var) {
        EnumMap enumMap = this.f16090a;
        for (mr.r rVar : (mr.r[]) enumMap.keySet().toArray(new mr.r[0])) {
            mr.q qVar = (mr.q) enumMap.get(rVar);
            mr.q qVar2 = (mr.q) d8Var.f16090a.get(rVar);
            mr.q qVar3 = mr.q.DENIED;
            if (qVar == qVar3 && qVar2 != qVar3) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.d8 s(com.google.android.gms.measurement.internal.d8 r9) {
        /*
            r8 = this;
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<mr.r> r1 = mr.r.class
            r0.<init>(r1)
            com.google.android.gms.measurement.internal.c8 r1 = com.google.android.gms.measurement.internal.c8.STORAGE
            mr.r[] r1 = r1.b()
            int r2 = r1.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L4a
            r4 = r1[r3]
            java.util.EnumMap r5 = r8.f16090a
            java.lang.Object r5 = r5.get(r4)
            mr.q r5 = (mr.q) r5
            java.util.EnumMap r6 = r9.f16090a
            java.lang.Object r6 = r6.get(r4)
            mr.q r6 = (mr.q) r6
            if (r5 != 0) goto L26
            goto L33
        L26:
            if (r6 == 0) goto L42
            mr.q r7 = mr.q.UNINITIALIZED
            if (r5 != r7) goto L2d
            goto L33
        L2d:
            if (r6 == r7) goto L42
            mr.q r7 = mr.q.POLICY
            if (r5 != r7) goto L35
        L33:
            r5 = r6
            goto L42
        L35:
            if (r6 == r7) goto L42
            mr.q r7 = mr.q.DENIED
            if (r5 == r7) goto L41
            if (r6 != r7) goto L3e
            goto L41
        L3e:
            mr.q r5 = mr.q.GRANTED
            goto L42
        L41:
            r5 = r7
        L42:
            if (r5 == 0) goto L47
            r0.put(r4, r5)
        L47:
            int r3 = r3 + 1
            goto Lf
        L4a:
            com.google.android.gms.measurement.internal.d8 r9 = new com.google.android.gms.measurement.internal.d8
            r1 = 100
            r9.<init>(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d8.s(com.google.android.gms.measurement.internal.d8):com.google.android.gms.measurement.internal.d8");
    }

    public final d8 t(d8 d8Var) {
        EnumMap enumMap = new EnumMap(mr.r.class);
        for (mr.r rVar : c8.STORAGE.b()) {
            mr.q qVar = (mr.q) this.f16090a.get(rVar);
            if (qVar == mr.q.UNINITIALIZED) {
                qVar = (mr.q) d8Var.f16090a.get(rVar);
            }
            if (qVar != null) {
                enumMap.put(rVar, qVar);
            }
        }
        return new d8(enumMap, this.f16091b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(d(this.f16091b));
        for (mr.r rVar : c8.STORAGE.b()) {
            sb2.append(",");
            sb2.append(rVar.zze);
            sb2.append("=");
            mr.q qVar = (mr.q) this.f16090a.get(rVar);
            if (qVar == null) {
                qVar = mr.q.UNINITIALIZED;
            }
            sb2.append(qVar);
        }
        return sb2.toString();
    }

    private d8(EnumMap enumMap, int i11) {
        EnumMap enumMap2 = new EnumMap(mr.r.class);
        this.f16090a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f16091b = i11;
    }
}
