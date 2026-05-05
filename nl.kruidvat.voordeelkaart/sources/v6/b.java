package v6;

import androidx.annotation.NonNull;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import p6.d;
import w6.e;
import w6.f;
import w6.m;

/* JADX INFO: compiled from: GridCore.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends m {
    private int[][] B1;
    private int C1;
    private int[][] D1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    f f80223k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private e[] f80224l1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private int f80226n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private int f80227o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f80228p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private int f80229q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private float f80230r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private float f80231s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private String f80232t1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private String f80233u1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private String f80234v1;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private String f80235w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f80236x1;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    private boolean[][] f80238z1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private boolean f80225m1 = false;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f80237y1 = 0;
    Set<String> A1 = new HashSet();
    private int E1 = 0;

    public b() {
        E2();
        j2();
    }

    private void D2(boolean z11) {
        int[][] iArrP2;
        if (this.f80226n1 < 1 || this.f80228p1 < 1) {
            return;
        }
        if (z11) {
            for (int i11 = 0; i11 < this.f80238z1.length; i11++) {
                int i12 = 0;
                while (true) {
                    boolean[][] zArr = this.f80238z1;
                    if (i12 < zArr[0].length) {
                        zArr[i11][i12] = true;
                        i12++;
                    }
                }
            }
            this.A1.clear();
        }
        this.f80237y1 = 0;
        String str = this.f80235w1;
        if (str != null && !str.trim().isEmpty() && (iArrP2 = p2(this.f80235w1, false)) != null) {
            h2(iArrP2);
        }
        String str2 = this.f80234v1;
        if (str2 != null && !str2.trim().isEmpty()) {
            this.D1 = p2(this.f80234v1, true);
        }
        c2();
        int[][] iArr = this.D1;
        if (iArr != null) {
            i2(iArr);
        }
    }

    private void E2() {
        int i11;
        int i12 = this.f80227o1;
        if (i12 != 0 && (i11 = this.f80229q1) != 0) {
            this.f80226n1 = i12;
            this.f80228p1 = i11;
            return;
        }
        int i13 = this.f80229q1;
        if (i13 > 0) {
            this.f80228p1 = i13;
            this.f80226n1 = ((this.W0 + i13) - 1) / i13;
        } else if (i12 > 0) {
            this.f80226n1 = i12;
            this.f80228p1 = ((this.W0 + i12) - 1) / i12;
        } else {
            int iSqrt = (int) (Math.sqrt(this.W0) + 1.5d);
            this.f80226n1 = iSqrt;
            this.f80228p1 = ((this.W0 + iSqrt) - 1) / iSqrt;
        }
    }

    public static /* synthetic */ int W1(String str, String str2) {
        return Integer.parseInt(str.split(":")[0]) - Integer.parseInt(str2.split(":")[0]);
    }

    private void X1() {
        s2();
        r2();
        Y1();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Y1() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            int r2 = r10.W0
            if (r1 >= r2) goto L73
            java.util.Set<java.lang.String> r2 = r10.A1
            w6.e[] r3 = r10.V0
            r3 = r3[r1]
            java.lang.String r3 = r3.f83103o
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L15
            goto L70
        L15:
            int r2 = r10.f2()
            int r5 = r10.g2(r2)
            int r6 = r10.e2(r2)
            r3 = -1
            if (r2 != r3) goto L25
            goto L73
        L25:
            boolean r3 = r10.m2()
            if (r3 == 0) goto L66
            int[][] r3 = r10.D1
            if (r3 == 0) goto L66
            int r4 = r10.E1
            int r7 = r3.length
            if (r4 >= r7) goto L66
            r3 = r3[r4]
            r4 = r3[r0]
            if (r4 != r2) goto L66
            boolean[][] r2 = r10.f80238z1
            r2 = r2[r5]
            r9 = 1
            r2[r6] = r9
            r2 = r3[r9]
            r4 = 2
            r3 = r3[r4]
            boolean r2 = r10.l2(r5, r6, r2, r3)
            if (r2 != 0) goto L4d
            goto L70
        L4d:
            w6.e[] r2 = r10.V0
            r2 = r2[r1]
            int[][] r3 = r10.D1
            int r7 = r10.E1
            r3 = r3[r7]
            r7 = r3[r9]
            r8 = r3[r4]
            r3 = r10
            r4 = r2
            r3.b2(r4, r5, r6, r7, r8)
            int r2 = r3.E1
            int r2 = r2 + r9
            r3.E1 = r2
            goto L70
        L66:
            r3 = r10
            w6.e[] r2 = r3.V0
            r4 = r2[r1]
            r7 = 1
            r8 = 1
            r3.b2(r4, r5, r6, r7, r8)
        L70:
            int r1 = r1 + 1
            goto L2
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v6.b.Y1():void");
    }

    private void Z1(e eVar) {
        eVar.Y0(-1.0f);
        eVar.Q.q();
        eVar.S.q();
    }

    private void a2(e eVar) {
        eVar.p1(-1.0f);
        eVar.R.q();
        eVar.T.q();
        eVar.U.q();
    }

    private void b2(e eVar, int i11, int i12, int i13, int i14) {
        eVar.Q.a(this.f80224l1[i12].Q, 0);
        eVar.R.a(this.f80224l1[i11].R, 0);
        eVar.S.a(this.f80224l1[(i12 + i14) - 1].S, 0);
        eVar.T.a(this.f80224l1[(i11 + i13) - 1].T, 0);
    }

    private void c2() {
        int iMax = Math.max(this.f80226n1, this.f80228p1);
        e[] eVarArr = this.f80224l1;
        int i11 = 0;
        if (eVarArr == null) {
            this.f80224l1 = new e[iMax];
            while (true) {
                e[] eVarArr2 = this.f80224l1;
                if (i11 >= eVarArr2.length) {
                    return;
                }
                eVarArr2[i11] = o2();
                i11++;
            }
        } else {
            if (iMax == eVarArr.length) {
                return;
            }
            e[] eVarArr3 = new e[iMax];
            while (i11 < iMax) {
                e[] eVarArr4 = this.f80224l1;
                if (i11 < eVarArr4.length) {
                    eVarArr3[i11] = eVarArr4[i11];
                } else {
                    eVarArr3[i11] = o2();
                }
                i11++;
            }
            while (true) {
                e[] eVarArr5 = this.f80224l1;
                if (iMax >= eVarArr5.length) {
                    this.f80224l1 = eVarArr3;
                    return;
                } else {
                    this.f80223k1.B1(eVarArr5[iMax]);
                    iMax++;
                }
            }
        }
    }

    private void d2(boolean z11) {
        int[][] iArrP2;
        int[][] iArrP22;
        if (z11) {
            for (int i11 = 0; i11 < this.f80238z1.length; i11++) {
                int i12 = 0;
                while (true) {
                    boolean[][] zArr = this.f80238z1;
                    if (i12 < zArr[0].length) {
                        zArr[i11][i12] = true;
                        i12++;
                    }
                }
            }
            for (int i13 = 0; i13 < this.B1.length; i13++) {
                int i14 = 0;
                while (true) {
                    int[][] iArr = this.B1;
                    if (i14 < iArr[0].length) {
                        iArr[i13][i14] = -1;
                        i14++;
                    }
                }
            }
        }
        this.f80237y1 = 0;
        String str = this.f80235w1;
        if (str != null && !str.trim().isEmpty() && (iArrP22 = p2(this.f80235w1, false)) != null) {
            h2(iArrP22);
        }
        String str2 = this.f80234v1;
        if (str2 == null || str2.trim().isEmpty() || (iArrP2 = p2(this.f80234v1, true)) == null) {
            return;
        }
        i2(iArrP2);
    }

    private int e2(int i11) {
        return this.f80236x1 == 1 ? i11 / this.f80226n1 : i11 % this.f80228p1;
    }

    private int f2() {
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            i11 = this.f80237y1;
            if (i11 >= this.f80226n1 * this.f80228p1) {
                return -1;
            }
            int iG2 = g2(i11);
            int iE2 = e2(this.f80237y1);
            boolean[] zArr = this.f80238z1[iG2];
            if (zArr[iE2]) {
                zArr[iE2] = false;
                z11 = true;
            }
            this.f80237y1++;
        }
        return i11;
    }

    private int g2(int i11) {
        return this.f80236x1 == 1 ? i11 % this.f80226n1 : i11 / this.f80228p1;
    }

    private void h2(int[][] iArr) {
        for (int[] iArr2 : iArr) {
            if (!l2(g2(iArr2[0]), e2(iArr2[0]), iArr2[1], iArr2[2])) {
                return;
            }
        }
    }

    private void i2(int[][] iArr) {
        if (!m2()) {
            for (int i11 = 0; i11 < iArr.length; i11++) {
                int iG2 = g2(iArr[i11][0]);
                int iE2 = e2(iArr[i11][0]);
                int[] iArr2 = iArr[i11];
                if (!l2(iG2, iE2, iArr2[1], iArr2[2])) {
                    break;
                }
                e eVar = this.V0[i11];
                int[] iArr3 = iArr[i11];
                b2(eVar, iG2, iE2, iArr3[1], iArr3[2]);
                this.A1.add(this.V0[i11].f83103o);
            }
        }
    }

    private void j2() {
        boolean[][] zArr;
        int[][] iArr = this.B1;
        boolean z11 = false;
        if (iArr != null && iArr.length == this.W0 && (zArr = this.f80238z1) != null && zArr.length == this.f80226n1 && zArr[0].length == this.f80228p1) {
            z11 = true;
        }
        if (!z11) {
            k2();
        }
        d2(z11);
    }

    private void k2() {
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, this.f80226n1, this.f80228p1);
        this.f80238z1 = zArr;
        for (boolean[] zArr2 : zArr) {
            Arrays.fill(zArr2, true);
        }
        int i11 = this.W0;
        if (i11 > 0) {
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i11, 4);
            this.B1 = iArr;
            for (int[] iArr2 : iArr) {
                Arrays.fill(iArr2, -1);
            }
        }
    }

    private boolean l2(int i11, int i12, int i13, int i14) {
        for (int i15 = i11; i15 < i11 + i13; i15++) {
            for (int i16 = i12; i16 < i12 + i14; i16++) {
                boolean[][] zArr = this.f80238z1;
                if (i15 < zArr.length && i16 < zArr[0].length) {
                    boolean[] zArr2 = zArr[i15];
                    if (zArr2[i16]) {
                        zArr2[i16] = false;
                    }
                }
                return false;
            }
        }
        return true;
    }

    private boolean m2() {
        return (this.C1 & 2) > 0;
    }

    private boolean n2() {
        return (this.C1 & 1) > 0;
    }

    private e o2() {
        e eVar = new e();
        e.b[] bVarArr = eVar.f83078b0;
        e.b bVar = e.b.MATCH_CONSTRAINT;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        eVar.f83103o = String.valueOf(eVar.hashCode());
        return eVar;
    }

    private int[][] p2(String str, boolean z11) {
        try {
            String[] strArrSplit = str.split(",");
            Arrays.sort(strArrSplit, new Comparator() { // from class: v6.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return b.W1((String) obj, (String) obj2);
                }
            });
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, strArrSplit.length, 3);
            if (this.f80226n1 != 1 && this.f80228p1 != 1) {
                for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                    String[] strArrSplit2 = strArrSplit[i11].trim().split(":");
                    String[] strArrSplit3 = strArrSplit2[1].split("x");
                    iArr[i11][0] = Integer.parseInt(strArrSplit2[0]);
                    if (n2()) {
                        iArr[i11][1] = Integer.parseInt(strArrSplit3[1]);
                        iArr[i11][2] = Integer.parseInt(strArrSplit3[0]);
                    } else {
                        iArr[i11][1] = Integer.parseInt(strArrSplit3[0]);
                        iArr[i11][2] = Integer.parseInt(strArrSplit3[1]);
                    }
                }
                return iArr;
            }
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < strArrSplit.length; i14++) {
                String[] strArrSplit4 = strArrSplit[i14].trim().split(":");
                iArr[i14][0] = Integer.parseInt(strArrSplit4[0]);
                int[] iArr2 = iArr[i14];
                iArr2[1] = 1;
                iArr2[2] = 1;
                if (this.f80228p1 == 1) {
                    iArr2[1] = Integer.parseInt(strArrSplit4[1]);
                    i12 += iArr[i14][1];
                    if (z11) {
                        i12--;
                    }
                }
                if (this.f80226n1 == 1) {
                    iArr[i14][2] = Integer.parseInt(strArrSplit4[1]);
                    i13 += iArr[i14][2];
                    if (z11) {
                        i13--;
                    }
                }
            }
            if (i12 != 0 && !this.f80225m1) {
                z2(this.f80226n1 + i12);
            }
            if (i13 != 0 && !this.f80225m1) {
                u2(this.f80228p1 + i13);
            }
            this.f80225m1 = true;
            return iArr;
        } catch (Exception unused) {
            return null;
        }
    }

    private float[] q2(int i11, String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        String[] strArrSplit = str.split(",");
        float[] fArr = new float[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 < strArrSplit.length) {
                try {
                    fArr[i12] = Float.parseFloat(strArrSplit[i12]);
                } catch (Exception e11) {
                    System.err.println("Error parsing `" + strArrSplit[i12] + "`: " + e11.getMessage());
                    fArr[i12] = 1.0f;
                }
            } else {
                fArr[i12] = 1.0f;
            }
        }
        return fArr;
    }

    private void r2() {
        int i11;
        int iMax = Math.max(this.f80226n1, this.f80228p1);
        e eVar = this.f80224l1[0];
        float[] fArrQ2 = q2(this.f80228p1, this.f80233u1);
        if (this.f80228p1 == 1) {
            Z1(eVar);
            eVar.Q.a(this.Q, 0);
            eVar.S.a(this.S, 0);
            return;
        }
        int i12 = 0;
        while (true) {
            i11 = this.f80228p1;
            if (i12 >= i11) {
                break;
            }
            e eVar2 = this.f80224l1[i12];
            Z1(eVar2);
            if (fArrQ2 != null) {
                eVar2.Y0(fArrQ2[i12]);
            }
            if (i12 > 0) {
                eVar2.Q.a(this.f80224l1[i12 - 1].S, 0);
            } else {
                eVar2.Q.a(this.Q, 0);
            }
            if (i12 < this.f80228p1 - 1) {
                eVar2.S.a(this.f80224l1[i12 + 1].Q, 0);
            } else {
                eVar2.S.a(this.S, 0);
            }
            if (i12 > 0) {
                eVar2.Q.f83072g = (int) this.f80230r1;
            }
            i12++;
        }
        while (i11 < iMax) {
            e eVar3 = this.f80224l1[i11];
            Z1(eVar3);
            eVar3.Q.a(this.Q, 0);
            eVar3.S.a(this.S, 0);
            i11++;
        }
    }

    private void s2() {
        int i11;
        int iMax = Math.max(this.f80226n1, this.f80228p1);
        e eVar = this.f80224l1[0];
        float[] fArrQ2 = q2(this.f80226n1, this.f80232t1);
        if (this.f80226n1 == 1) {
            a2(eVar);
            eVar.R.a(this.R, 0);
            eVar.T.a(this.T, 0);
            return;
        }
        int i12 = 0;
        while (true) {
            i11 = this.f80226n1;
            if (i12 >= i11) {
                break;
            }
            e eVar2 = this.f80224l1[i12];
            a2(eVar2);
            if (fArrQ2 != null) {
                eVar2.p1(fArrQ2[i12]);
            }
            if (i12 > 0) {
                eVar2.R.a(this.f80224l1[i12 - 1].T, 0);
            } else {
                eVar2.R.a(this.R, 0);
            }
            if (i12 < this.f80226n1 - 1) {
                eVar2.T.a(this.f80224l1[i12 + 1].R, 0);
            } else {
                eVar2.T.a(this.T, 0);
            }
            if (i12 > 0) {
                eVar2.R.f83072g = (int) this.f80231s1;
            }
            i12++;
        }
        while (i11 < iMax) {
            e eVar3 = this.f80224l1[i11];
            a2(eVar3);
            eVar3.R.a(this.R, 0);
            eVar3.T.a(this.T, 0);
            i11++;
        }
    }

    public void A2(@NonNull String str) {
        String str2 = this.f80235w1;
        if (str2 == null || !str2.equals(str)) {
            this.f80225m1 = false;
            this.f80235w1 = str;
        }
    }

    public void B2(@NonNull CharSequence charSequence) {
        String str = this.f80234v1;
        if (str == null || !str.equals(charSequence.toString())) {
            this.f80225m1 = false;
            this.f80234v1 = charSequence.toString();
        }
    }

    public void C2(float f11) {
        if (f11 >= 0.0f && this.f80231s1 != f11) {
            this.f80231s1 = f11;
        }
    }

    @Override // w6.m
    public void J1(int i11, int i12, int i13, int i14) {
        super.J1(i11, i12, i13, i14);
        this.f80223k1 = (f) N();
        D2(false);
        this.f80223k1.y1(this.f80224l1);
    }

    @Override // w6.e
    public void g(d dVar, boolean z11) {
        super.g(dVar, z11);
        X1();
    }

    public void t2(@NonNull String str) {
        String str2 = this.f80233u1;
        if (str2 == null || !str2.equals(str)) {
            this.f80233u1 = str;
        }
    }

    public void u2(int i11) {
        if (i11 <= 50 && this.f80229q1 != i11) {
            this.f80229q1 = i11;
            E2();
            k2();
        }
    }

    public void v2(int i11) {
        this.C1 = i11;
    }

    public void w2(float f11) {
        if (f11 >= 0.0f && this.f80230r1 != f11) {
            this.f80230r1 = f11;
        }
    }

    public void x2(int i11) {
        if ((i11 == 0 || i11 == 1) && this.f80236x1 != i11) {
            this.f80236x1 = i11;
        }
    }

    public void y2(@NonNull String str) {
        String str2 = this.f80232t1;
        if (str2 == null || !str2.equals(str)) {
            this.f80232t1 = str;
        }
    }

    public void z2(int i11) {
        if (i11 <= 50 && this.f80227o1 != i11) {
            this.f80227o1 = i11;
            E2();
            k2();
        }
    }
}
