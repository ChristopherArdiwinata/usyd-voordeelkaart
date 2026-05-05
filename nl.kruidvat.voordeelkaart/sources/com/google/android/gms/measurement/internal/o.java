package com.google.android.gms.measurement.internal;

import java.util.EnumMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumMap f16446a;

    o() {
        this.f16446a = new EnumMap(mr.r.class);
    }

    public static o d(String str) {
        EnumMap enumMap = new EnumMap(mr.r.class);
        if (str.length() >= mr.r.values().length) {
            int i11 = 0;
            if (str.charAt(0) == '1') {
                mr.r[] rVarArrValues = mr.r.values();
                int length = rVarArrValues.length;
                int i12 = 1;
                while (i11 < length) {
                    enumMap.put(rVarArrValues[i11], n.a(str.charAt(i12)));
                    i11++;
                    i12++;
                }
                return new o(enumMap);
            }
        }
        return new o();
    }

    public final n a(mr.r rVar) {
        n nVar = (n) this.f16446a.get(rVar);
        return nVar == null ? n.UNSET : nVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(mr.r r3, int r4) {
        /*
            r2 = this;
            com.google.android.gms.measurement.internal.n r0 = com.google.android.gms.measurement.internal.n.UNSET
            r1 = -30
            if (r4 == r1) goto L1e
            r1 = -20
            if (r4 == r1) goto L1b
            r1 = -10
            if (r4 == r1) goto L18
            if (r4 == 0) goto L1b
            r1 = 30
            if (r4 == r1) goto L15
            goto L20
        L15:
            com.google.android.gms.measurement.internal.n r0 = com.google.android.gms.measurement.internal.n.INITIALIZATION
            goto L20
        L18:
            com.google.android.gms.measurement.internal.n r0 = com.google.android.gms.measurement.internal.n.MANIFEST
            goto L20
        L1b:
            com.google.android.gms.measurement.internal.n r0 = com.google.android.gms.measurement.internal.n.API
            goto L20
        L1e:
            com.google.android.gms.measurement.internal.n r0 = com.google.android.gms.measurement.internal.n.TCF
        L20:
            java.util.EnumMap r4 = r2.f16446a
            r4.put(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.o.b(mr.r, int):void");
    }

    public final void c(mr.r rVar, n nVar) {
        this.f16446a.put(rVar, nVar);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("1");
        for (mr.r rVar : mr.r.values()) {
            n nVar = (n) this.f16446a.get(rVar);
            if (nVar == null) {
                nVar = n.UNSET;
            }
            sb2.append(nVar.b());
        }
        return sb2.toString();
    }

    private o(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(mr.r.class);
        this.f16446a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
