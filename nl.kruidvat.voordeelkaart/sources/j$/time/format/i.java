package j$.time.format;

import j$.time.DateTimeException;

/* JADX INFO: loaded from: classes2.dex */
public class i implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long[] f40635f = {0, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, 10000000000L};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j$.time.temporal.o f40636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f40639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f40640e;

    public long a(x xVar, long j11) {
        return j11;
    }

    public i(j$.time.temporal.o oVar, int i11, int i12, d0 d0Var) {
        this.f40636a = oVar;
        this.f40637b = i11;
        this.f40638c = i12;
        this.f40639d = d0Var;
        this.f40640e = 0;
    }

    public i(j$.time.temporal.o oVar, int i11, int i12, d0 d0Var, int i13) {
        this.f40636a = oVar;
        this.f40637b = i11;
        this.f40638c = i12;
        this.f40639d = d0Var;
        this.f40640e = i13;
    }

    public i d() {
        if (this.f40640e == -1) {
            return this;
        }
        return new i(this.f40636a, this.f40637b, this.f40638c, this.f40639d, -1);
    }

    public i e(int i11) {
        return new i(this.f40636a, this.f40637b, this.f40638c, this.f40639d, this.f40640e + i11);
    }

    @Override // j$.time.format.e
    public boolean y(x xVar, StringBuilder sb2) {
        j$.time.temporal.o oVar = this.f40636a;
        Long lA = xVar.a(oVar);
        if (lA == null) {
            return false;
        }
        long jA = a(xVar, lA.longValue());
        b0 b0Var = xVar.f40688b.f40591c;
        String string = jA == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(jA));
        int length = string.length();
        int i11 = this.f40638c;
        if (length > i11) {
            throw new DateTimeException("Field " + oVar + " cannot be printed as the value " + jA + " exceeds the maximum print width of " + i11);
        }
        b0Var.getClass();
        int i12 = this.f40637b;
        d0 d0Var = this.f40639d;
        if (jA >= 0) {
            int i13 = b.f40609a[d0Var.ordinal()];
            if (i13 != 1) {
                if (i13 == 2) {
                    sb2.append('+');
                }
            } else if (i12 < 19 && jA >= f40635f[i12]) {
                sb2.append('+');
            }
        } else {
            int i14 = b.f40609a[d0Var.ordinal()];
            if (i14 == 1 || i14 == 2 || i14 == 3) {
                sb2.append('-');
            } else if (i14 == 4) {
                throw new DateTimeException("Field " + oVar + " cannot be printed as the value " + jA + " cannot be negative according to the SignStyle");
            }
        }
        for (int i15 = 0; i15 < i12 - string.length(); i15++) {
            sb2.append('0');
        }
        sb2.append(string);
        return true;
    }

    public boolean b(u uVar) {
        int i11 = this.f40640e;
        if (i11 != -1) {
            return i11 > 0 && this.f40637b == this.f40638c && this.f40639d == d0.NOT_NEGATIVE;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x0174, code lost:
    
        if (r6 <= r10) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0198  */
    @Override // j$.time.format.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int D(j$.time.format.u r27, java.lang.CharSequence r28, int r29) {
        /*
            Method dump skipped, instruction units count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.i.D(j$.time.format.u, java.lang.CharSequence, int):int");
    }

    public int c(u uVar, long j11, int i11, int i12) {
        return uVar.f(this.f40636a, j11, i11, i12);
    }

    public String toString() {
        int i11 = this.f40638c;
        j$.time.temporal.o oVar = this.f40636a;
        d0 d0Var = this.f40639d;
        int i12 = this.f40637b;
        if (i12 == 1 && i11 == 19 && d0Var == d0.NORMAL) {
            return "Value(" + oVar + ")";
        }
        if (i12 == i11 && d0Var == d0.NOT_NEGATIVE) {
            return "Value(" + oVar + "," + i12 + ")";
        }
        return "Value(" + oVar + "," + i12 + "," + i11 + "," + d0Var + ")";
    }
}
