package o20;

import android.util.Log;
import java.io.IOException;
import java.util.Set;

/* JADX INFO: compiled from: PDCIDFontType2.java */
/* JADX INFO: loaded from: classes5.dex */
public class o extends m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final x10.g0 f55615j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f55616k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f55617l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f55618m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final x10.c f55619n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a30.c f55620o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private z10.a f55621p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Set<Integer> f55622q;

    public o(g20.d dVar, z zVar) throws IOException {
        this(dVar, zVar, null);
    }

    private x10.g0 u() throws IOException {
        a aVarA = j.a().a(d(), m(), i());
        x10.w wVarA = aVarA.d() ? aVarA.a() : (x10.g0) aVarA.c();
        if (aVarA.b()) {
            Log.w("PdfBox-Android", "Using fallback font " + wVarA.getName() + " for CID-keyed TrueType font " + d());
        }
        return wVarA;
    }

    private z10.a v() throws IOException {
        l20.g gVarF;
        return (m() == null || (gVarF = m().f()) == null || (Float.compare(gVarF.d(), 0.0f) == 0 && Float.compare(gVarF.e(), 0.0f) == 0 && Float.compare(gVarF.f(), 0.0f) == 0 && Float.compare(gVarF.g(), 0.0f) == 0)) ? this.f55615j.f() : new z10.a(gVarF.d(), gVarF.e(), gVarF.f(), gVarF.g());
    }

    @Override // o20.m
    public int a(int i11) {
        String strW;
        u10.b bVarZ = this.f55595a.z();
        return (bVarZ.k() || !bVarZ.l() || (strW = bVarZ.w(i11)) == null) ? bVarZ.u(i11) : strW.codePointAt(0);
    }

    @Override // o20.m
    public int b(int i11) throws IOException {
        if (this.f55617l) {
            int iA = a(i11);
            int[] iArr = this.f55616k;
            if (iArr != null) {
                if (iA < iArr.length) {
                    return iArr[iA];
                }
                return 0;
            }
            if (iA < this.f55615j.i0()) {
                return iA;
            }
            return 0;
        }
        if (this.f55616k != null && !this.f55618m) {
            Log.w("PdfBox-Android", "Using non-embedded GIDs in font " + getName());
            int iA2 = a(i11);
            int[] iArr2 = this.f55616k;
            if (iA2 < iArr2.length) {
                return iArr2[iA2];
            }
            return 0;
        }
        String strU = this.f55595a.u(i11);
        if (strU != null) {
            if (strU.length() > 1) {
                Log.w("PdfBox-Android", "Trying to map multi-byte character using 'cmap', result will be poor");
            }
            return this.f55619n.b(strU.codePointAt(0));
        }
        if (!this.f55622q.contains(Integer.valueOf(i11))) {
            this.f55622q.add(Integer.valueOf(i11));
            Log.w("PdfBox-Android", "Failed to find a character mapping for " + i11 + " in " + getName());
        }
        return a(i11);
    }

    @Override // o20.t
    public a30.c e() {
        if (this.f55620o == null) {
            this.f55620o = new a30.c(0.001f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
        }
        return this.f55620o;
    }

    @Override // o20.t
    public z10.a f() throws IOException {
        if (this.f55621p == null) {
            this.f55621p = v();
        }
        return this.f55621p;
    }

    @Override // o20.t
    public float g(int i11) throws IOException {
        float fU = this.f55615j.u(b(i11));
        int iT0 = this.f55615j.T0();
        return iT0 != 1000 ? fU * (1000.0f / iT0) : fU;
    }

    @Override // o20.t
    public boolean h() {
        return this.f55617l;
    }

    public x10.g0 w() {
        return this.f55615j;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public o(g20.d r5, o20.z r6, x10.g0 r7) throws java.io.IOException {
        /*
            r4 = this;
            java.lang.String r0 = "PdfBox-Android"
            r4.<init>(r5, r6)
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            r4.f55622q = r5
            o20.r r5 = r4.m()
            r6 = 0
            r1 = 1
            if (r7 == 0) goto L1c
            r4.f55615j = r7
            r4.f55617l = r1
            r4.f55618m = r6
            goto L8b
        L1c:
            r7 = 0
            if (r5 == 0) goto L30
            l20.h r2 = r5.i()
            if (r2 != 0) goto L29
            l20.h r2 = r5.j()
        L29:
            if (r2 != 0) goto L31
            l20.h r2 = r5.h()
            goto L31
        L30:
            r2 = r7
        L31:
            if (r2 == 0) goto L7a
            x10.u r3 = new x10.u     // Catch: java.io.IOException -> L5f
            r3.<init>(r1)     // Catch: java.io.IOException -> L5f
            g20.g r2 = r2.a()     // Catch: java.io.IOException -> L5f
            x10.w r7 = r3.d(r2)     // Catch: java.io.IOException -> L5f
            boolean r2 = r7.T1()     // Catch: java.io.IOException -> L5f
            if (r2 == 0) goto L7a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L5f
            r2.<init>()     // Catch: java.io.IOException -> L5f
            java.lang.String r3 = "Found CFF/OTF but expected embedded TTF font "
            r2.append(r3)     // Catch: java.io.IOException -> L5f
            java.lang.String r5 = r5.k()     // Catch: java.io.IOException -> L5f
            r2.append(r5)     // Catch: java.io.IOException -> L5f
            java.lang.String r5 = r2.toString()     // Catch: java.io.IOException -> L5f
            android.util.Log.w(r0, r5)     // Catch: java.io.IOException -> L5f
            goto L78
        L5f:
            r5 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Could not read embedded OTF for font "
            r2.append(r3)
            java.lang.String r3 = r4.d()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.util.Log.w(r0, r2, r5)
        L78:
            r5 = r1
            goto L7b
        L7a:
            r5 = r6
        L7b:
            if (r7 == 0) goto L7e
            goto L7f
        L7e:
            r1 = r6
        L7f:
            r4.f55617l = r1
            r4.f55618m = r5
            if (r7 != 0) goto L89
            x10.g0 r7 = r4.u()
        L89:
            r4.f55615j = r7
        L8b:
            x10.g0 r5 = r4.f55615j
            x10.c r5 = r5.P0(r6)
            r4.f55619n = r5
            int[] r5 = r4.r()
            r4.f55616k = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o20.o.<init>(g20.d, o20.z, x10.g0):void");
    }
}
