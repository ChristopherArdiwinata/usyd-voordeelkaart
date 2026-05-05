package zx;

import java.util.Arrays;

/* JADX INFO: compiled from: Machine.java */
/* JADX INFO: loaded from: classes4.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f93726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f93727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f93728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f93729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b[] f93730e = new b[10];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f93731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f93732g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f93733h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f93734i;

    /* JADX INFO: compiled from: Machine.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b[] f93735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int[] f93736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int[] f93737c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f93738d;

        a(int i11) {
            this.f93737c = new int[i11];
            this.f93736b = new int[i11];
            this.f93735a = new b[i11];
        }

        int a(int i11) {
            int i12 = this.f93738d;
            this.f93738d = i12 + 1;
            this.f93737c[i11] = i12;
            this.f93735a[i12] = null;
            this.f93736b[i12] = i11;
            return i12;
        }

        void b() {
            this.f93738d = 0;
        }

        boolean c(int i11) {
            int i12 = this.f93737c[i11];
            return i12 < this.f93738d && this.f93736b[i12] == i11;
        }

        boolean d() {
            return this.f93738d == 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('{');
            for (int i11 = 0; i11 < this.f93738d; i11++) {
                if (i11 != 0) {
                    sb2.append(", ");
                }
                sb2.append(this.f93736b[i11]);
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Machine.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f93739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        e f93740b;

        b(int i11) {
            this.f93739a = new int[i11];
        }
    }

    f(m mVar) {
        l lVar = mVar.f93778b;
        this.f93727b = lVar;
        this.f93726a = mVar;
        this.f93728c = new a(lVar.e());
        this.f93729d = new a(lVar.e());
        int i11 = lVar.f93776d;
        this.f93733h = new int[i11 < 2 ? 2 : i11];
    }

    private b a(a aVar, int i11, int i12, int[] iArr, int i13, b bVar) {
        b bVarB;
        int[] iArr2;
        if (i11 != 0 && !aVar.c(i11)) {
            int iA = aVar.a(i11);
            e eVar = this.f93727b.f93773a[i11];
            switch (eVar.f93722a) {
                case 1:
                case 2:
                    return a(aVar, eVar.f93724c, i12, iArr, i13, a(aVar, eVar.f93723b, i12, iArr, i13, bVar));
                case 3:
                    int i14 = eVar.f93724c;
                    if (i14 >= this.f93734i) {
                        return a(aVar, eVar.f93723b, i12, iArr, i13, bVar);
                    }
                    int i15 = iArr[i14];
                    iArr[i14] = i12;
                    a(aVar, eVar.f93723b, i12, iArr, i13, null);
                    iArr[eVar.f93724c] = i15;
                    return bVar;
                case 4:
                    return (eVar.f93724c & (~i13)) == 0 ? a(aVar, eVar.f93723b, i12, iArr, i13, bVar) : bVar;
                case 5:
                    break;
                case 6:
                case 8:
                case 9:
                case 10:
                case 11:
                    if (bVar == null) {
                        bVarB = b(eVar);
                    } else {
                        bVar.f93740b = eVar;
                        bVarB = bVar;
                    }
                    int i16 = this.f93734i;
                    if (i16 > 0 && (iArr2 = bVarB.f93739a) != iArr) {
                        System.arraycopy(iArr, 0, iArr2, 0, i16);
                    }
                    aVar.f93735a[iA] = bVarB;
                    return null;
                case 7:
                    return a(aVar, eVar.f93723b, i12, iArr, i13, bVar);
                default:
                    throw new IllegalStateException("unhandled");
            }
        }
        return bVar;
    }

    private b b(e eVar) {
        b bVar;
        int i11 = this.f93731f;
        if (i11 > 0) {
            int i12 = i11 - 1;
            this.f93731f = i12;
            bVar = this.f93730e[i12];
        } else {
            bVar = new b(this.f93733h.length);
        }
        bVar.f93740b = eVar;
        return bVar;
    }

    private void c(a aVar) {
        d(aVar, 0);
    }

    private void d(a aVar, int i11) {
        int i12 = this.f93731f + (aVar.f93738d - i11);
        b[] bVarArr = this.f93730e;
        if (bVarArr.length < i12) {
            this.f93730e = (b[]) Arrays.copyOf(bVarArr, Math.max(bVarArr.length * 2, i12));
        }
        while (i11 < aVar.f93738d) {
            b bVar = aVar.f93735a[i11];
            if (bVar != null) {
                b[] bVarArr2 = this.f93730e;
                int i13 = this.f93731f;
                bVarArr2[i13] = bVar;
                this.f93731f = i13 + 1;
            }
            i11++;
        }
        aVar.b();
    }

    private void e(b bVar) {
        b[] bVarArr = this.f93730e;
        if (bVarArr.length <= this.f93731f) {
            this.f93730e = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
        }
        b[] bVarArr2 = this.f93730e;
        int i11 = this.f93731f;
        bVarArr2[i11] = bVar;
        this.f93731f = i11 + 1;
    }

    private void g(int i11) {
        for (int i12 = 0; i12 < this.f93731f; i12++) {
            this.f93730e[i12].f93739a = new int[i11];
        }
        this.f93733h = new int[i11];
    }

    private void i(int i11) {
        for (int i12 = 0; i12 < this.f93731f; i12++) {
            Arrays.fill(this.f93730e[i12].f93739a, 0, i11, 0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j(zx.f.a r14, zx.f.a r15, int r16, int r17, int r18, int r19, int r20, boolean r21) {
        /*
            r13 = this;
            r7 = r16
            r8 = r18
            zx.m r1 = r13.f93726a
            boolean r9 = r1.f93781e
            r10 = 0
            r11 = r10
        La:
            int r1 = r14.f93738d
            if (r11 >= r1) goto L9e
            zx.f$b[] r1 = r14.f93735a
            r6 = r1[r11]
            if (r6 != 0) goto L18
        L14:
            r12 = r20
            goto L9a
        L18:
            if (r9 == 0) goto L30
            boolean r1 = r13.f93732g
            if (r1 == 0) goto L30
            int r1 = r13.f93734i
            if (r1 <= 0) goto L30
            int[] r1 = r13.f93733h
            r1 = r1[r10]
            int[] r2 = r6.f93739a
            r2 = r2[r10]
            if (r1 >= r2) goto L30
            r13.e(r6)
            goto L14
        L30:
            zx.e r1 = r6.f93740b
            int r2 = r1.f93722a
            r3 = 1
            switch(r2) {
                case 6: goto L55;
                case 7: goto L38;
                case 8: goto L50;
                case 9: goto L49;
                case 10: goto L46;
                case 11: goto L40;
                default: goto L38;
            }
        L38:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "bad inst"
            r1.<init>(r2)
            throw r1
        L40:
            r2 = 10
            if (r8 == r2) goto L45
            goto L46
        L45:
            r3 = r10
        L46:
            r12 = r20
            goto L80
        L49:
            int[] r2 = r1.f93725d
            r2 = r2[r10]
            if (r8 != r2) goto L45
            goto L46
        L50:
            boolean r3 = r1.c(r8)
            goto L46
        L55:
            r2 = 2
            r12 = r20
            if (r12 != r2) goto L5d
            if (r21 != 0) goto L5d
            goto L7f
        L5d:
            int r2 = r13.f93734i
            if (r2 <= 0) goto L76
            if (r9 == 0) goto L6d
            boolean r4 = r13.f93732g
            if (r4 == 0) goto L6d
            int[] r4 = r13.f93733h
            r4 = r4[r3]
            if (r4 >= r7) goto L76
        L6d:
            int[] r4 = r6.f93739a
            r4[r3] = r7
            int[] r5 = r13.f93733h
            java.lang.System.arraycopy(r4, r10, r5, r10, r2)
        L76:
            if (r9 != 0) goto L7d
            int r2 = r11 + 1
            r13.d(r14, r2)
        L7d:
            r13.f93732g = r3
        L7f:
            r3 = r10
        L80:
            if (r3 == 0) goto L90
            int r2 = r1.f93723b
            int[] r4 = r6.f93739a
            r0 = r13
            r1 = r15
            r3 = r17
            r5 = r19
            zx.f$b r6 = r0.a(r1, r2, r3, r4, r5, r6)
        L90:
            if (r6 == 0) goto L9a
            r13.e(r6)
            zx.f$b[] r1 = r14.f93735a
            r2 = 0
            r1[r11] = r2
        L9a:
            int r11 = r11 + 1
            goto La
        L9e:
            r14.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zx.f.j(zx.f$a, zx.f$a, int, int, int, int, int, boolean):void");
    }

    void f(int i11) {
        this.f93734i = i11;
        if (i11 > this.f93733h.length) {
            g(i11);
        } else {
            i(i11);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        r2 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean h(zx.g r20, int r21, int r22) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zx.f.h(zx.g, int, int):boolean");
    }

    int[] k() {
        int i11 = this.f93734i;
        return i11 == 0 ? r.f93878a : Arrays.copyOf(this.f93733h, i11);
    }
}
