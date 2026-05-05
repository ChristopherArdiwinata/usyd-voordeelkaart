package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ta {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ta f15681d = new ta(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final cd f15682a = new yc();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15684c;

    private ta() {
    }

    public static ta a() {
        return f15681d;
    }

    static void f(ja jaVar, qd qdVar, int i11, Object obj) throws IOException {
        if (qdVar == qd.zzj) {
            jc jcVar = (jc) obj;
            nb.d(jcVar);
            jaVar.i(i11, 3);
            jcVar.c(jaVar);
            jaVar.i(i11, 4);
            return;
        }
        jaVar.i(i11, qdVar.b());
        rd rdVar = rd.INT;
        switch (qdVar.ordinal()) {
            case 0:
                jaVar.C(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                jaVar.A(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                jaVar.B(((Long) obj).longValue());
                break;
            case 3:
                jaVar.B(((Long) obj).longValue());
                break;
            case 4:
                jaVar.y(((Integer) obj).intValue());
                break;
            case 5:
                jaVar.C(((Long) obj).longValue());
                break;
            case 6:
                jaVar.A(((Integer) obj).intValue());
                break;
            case 7:
                jaVar.x(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof fa)) {
                    jaVar.E((String) obj);
                } else {
                    jaVar.r((fa) obj);
                }
                break;
            case 9:
                ((jc) obj).c(jaVar);
                break;
            case 10:
                jaVar.w((jc) obj);
                break;
            case 11:
                if (!(obj instanceof fa)) {
                    byte[] bArr = (byte[]) obj;
                    jaVar.s(bArr, 0, bArr.length);
                } else {
                    jaVar.r((fa) obj);
                }
                break;
            case 12:
                jaVar.z(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof hb)) {
                    jaVar.y(((Integer) obj).intValue());
                } else {
                    jaVar.y(((hb) obj).zza());
                }
                break;
            case 14:
                jaVar.A(((Integer) obj).intValue());
                break;
            case 15:
                jaVar.C(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                jaVar.z((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                jaVar.B((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    static int h(qd qdVar, int i11, Object obj) {
        int iG = ja.G(i11 << 3);
        if (qdVar == qd.zzj) {
            nb.d((jc) obj);
            iG += iG;
        }
        return iG + i(qdVar, obj);
    }

    static int i(qd qdVar, Object obj) {
        int iC;
        int iG;
        qd qdVar2 = qd.zza;
        rd rdVar = rd.INT;
        switch (qdVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                int i11 = ja.f15464d;
                return 8;
            case 1:
                ((Float) obj).getClass();
                int i12 = ja.f15464d;
                return 4;
            case 2:
                return ja.a(((Long) obj).longValue());
            case 3:
                return ja.a(((Long) obj).longValue());
            case 4:
                return ja.a(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                int i13 = ja.f15464d;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                int i14 = ja.f15464d;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                int i15 = ja.f15464d;
                return 1;
            case 8:
                if (!(obj instanceof fa)) {
                    return ja.b((String) obj);
                }
                int i16 = ja.f15464d;
                iC = ((fa) obj).c();
                iG = ja.G(iC);
                break;
                break;
            case 9:
                return ((jc) obj).a();
            case 10:
                if (!(obj instanceof rb)) {
                    return ja.c((jc) obj);
                }
                int i17 = ja.f15464d;
                iC = ((rb) obj).b();
                iG = ja.G(iC);
                break;
                break;
            case 11:
                if (!(obj instanceof fa)) {
                    int i18 = ja.f15464d;
                    iC = ((byte[]) obj).length;
                    iG = ja.G(iC);
                } else {
                    int i19 = ja.f15464d;
                    iC = ((fa) obj).c();
                    iG = ja.G(iC);
                }
                break;
            case 12:
                return ja.G(((Integer) obj).intValue());
            case 13:
                return obj instanceof hb ? ja.a(((hb) obj).zza()) : ja.a(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                int i21 = ja.f15464d;
                return 4;
            case 15:
                ((Long) obj).getClass();
                int i22 = ja.f15464d;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return ja.G((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return ja.a((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iG + iC;
    }

    public static int j(sa saVar, Object obj) {
        qd qdVarZzb = saVar.zzb();
        int iZza = saVar.zza();
        if (!saVar.g()) {
            return h(qdVarZzb, iZza, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i11 = 0;
        if (!saVar.f()) {
            int iH = 0;
            while (i11 < size) {
                iH += h(qdVarZzb, iZza, list.get(i11));
                i11++;
            }
            return iH;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int i12 = 0;
        while (i11 < size) {
            i12 += i(qdVarZzb, list.get(i11));
            i11++;
        }
        return ja.G(iZza << 3) + i12 + ja.G(i12);
    }

    private static boolean k(Map.Entry entry) {
        sa saVar = (sa) entry.getKey();
        if (saVar.e() != rd.MESSAGE) {
            return true;
        }
        if (!saVar.g()) {
            return l(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!l(list.get(i11))) {
                return false;
            }
        }
        return true;
    }

    private static boolean l(Object obj) {
        if (obj instanceof kc) {
            return ((kc) obj).e();
        }
        if (obj instanceof rb) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int m(Map.Entry entry) {
        int i11;
        int iG;
        int iG2;
        sa saVar = (sa) entry.getKey();
        Object value = entry.getValue();
        if (saVar.e() != rd.MESSAGE || saVar.g() || saVar.f()) {
            return j(saVar, value);
        }
        if (value instanceof rb) {
            int iZza = ((sa) entry.getKey()).zza();
            int iG3 = ja.G(8);
            i11 = iG3 + iG3;
            iG = ja.G(16) + ja.G(iZza);
            int iG4 = ja.G(24);
            int iB = ((rb) value).b();
            iG2 = iG4 + ja.G(iB) + iB;
        } else {
            int iZza2 = ((sa) entry.getKey()).zza();
            int iG5 = ja.G(8);
            i11 = iG5 + iG5;
            iG = ja.G(16) + ja.G(iZza2);
            iG2 = ja.G(24) + ja.c((jc) value);
        }
        return i11 + iG + iG2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0047 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void n(com.google.android.gms.internal.measurement.sa r2, java.lang.Object r3) {
        /*
            com.google.android.gms.internal.measurement.qd r0 = r2.zzb()
            byte[] r1 = com.google.android.gms.internal.measurement.nb.f15561b
            r3.getClass()
            com.google.android.gms.internal.measurement.qd r1 = com.google.android.gms.internal.measurement.qd.zza
            com.google.android.gms.internal.measurement.rd r1 = com.google.android.gms.internal.measurement.rd.INT
            com.google.android.gms.internal.measurement.rd r0 = r0.a()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L43;
                case 1: goto L40;
                case 2: goto L3d;
                case 3: goto L3a;
                case 4: goto L37;
                case 5: goto L34;
                case 6: goto L2b;
                case 7: goto L22;
                case 8: goto L19;
                default: goto L18;
            }
        L18:
            goto L48
        L19:
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.jc
            if (r0 != 0) goto L21
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.rb
            if (r0 == 0) goto L48
        L21:
            return
        L22:
            boolean r0 = r3 instanceof java.lang.Integer
            if (r0 != 0) goto L2a
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.hb
            if (r0 == 0) goto L48
        L2a:
            return
        L2b:
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.fa
            if (r0 != 0) goto L33
            boolean r0 = r3 instanceof byte[]
            if (r0 == 0) goto L48
        L33:
            return
        L34:
            boolean r0 = r3 instanceof java.lang.String
            goto L45
        L37:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L45
        L3a:
            boolean r0 = r3 instanceof java.lang.Double
            goto L45
        L3d:
            boolean r0 = r3 instanceof java.lang.Float
            goto L45
        L40:
            boolean r0 = r3 instanceof java.lang.Long
            goto L45
        L43:
            boolean r0 = r3 instanceof java.lang.Integer
        L45:
            if (r0 == 0) goto L48
            return
        L48:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r2.zza()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.google.android.gms.internal.measurement.qd r2 = r2.zzb()
            com.google.android.gms.internal.measurement.rd r2 = r2.a()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2, r3}
            java.lang.String r3 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.ta.n(com.google.android.gms.internal.measurement.sa, java.lang.Object):void");
    }

    public final void b() {
        if (this.f15683b) {
            return;
        }
        cd cdVar = this.f15682a;
        int iD = cdVar.d();
        for (int i11 = 0; i11 < iD; i11++) {
            Object value = cdVar.e(i11).getValue();
            if (value instanceof db) {
                ((db) value).o();
            }
        }
        Iterator it = cdVar.f().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof db) {
                ((db) value2).o();
            }
        }
        cdVar.b();
        this.f15683b = true;
    }

    public final Iterator c() {
        cd cdVar = this.f15682a;
        return cdVar.isEmpty() ? Collections.emptyIterator() : this.f15684c ? new qb(cdVar.entrySet().iterator()) : cdVar.entrySet().iterator();
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        ta taVar = new ta();
        cd cdVar = this.f15682a;
        int iD = cdVar.d();
        for (int i11 = 0; i11 < iD; i11++) {
            Map.Entry entryE = cdVar.e(i11);
            taVar.d((sa) ((zc) entryE).a(), entryE.getValue());
        }
        for (Map.Entry entry : cdVar.f()) {
            taVar.d((sa) entry.getKey(), entry.getValue());
        }
        taVar.f15684c = this.f15684c;
        return taVar;
    }

    public final void d(sa saVar, Object obj) {
        if (!saVar.g()) {
            n(saVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i11 = 0; i11 < size; i11++) {
                Object obj2 = list.get(i11);
                n(saVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof rb) {
            this.f15684c = true;
        }
        this.f15682a.put(saVar, obj);
    }

    public final boolean e() {
        cd cdVar = this.f15682a;
        int iD = cdVar.d();
        for (int i11 = 0; i11 < iD; i11++) {
            if (!k(cdVar.e(i11))) {
                return false;
            }
        }
        Iterator it = cdVar.f().iterator();
        while (it.hasNext()) {
            if (!k((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ta) {
            return this.f15682a.equals(((ta) obj).f15682a);
        }
        return false;
    }

    public final int g() {
        cd cdVar = this.f15682a;
        int iD = cdVar.d();
        int iM = 0;
        for (int i11 = 0; i11 < iD; i11++) {
            iM += m(cdVar.e(i11));
        }
        Iterator it = cdVar.f().iterator();
        while (it.hasNext()) {
            iM += m((Map.Entry) it.next());
        }
        return iM;
    }

    public final int hashCode() {
        return this.f15682a.hashCode();
    }

    private ta(boolean z11) {
        b();
        b();
    }
}
