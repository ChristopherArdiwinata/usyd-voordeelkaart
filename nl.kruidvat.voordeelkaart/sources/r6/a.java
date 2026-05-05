package r6;

import java.util.Arrays;

/* JADX INFO: compiled from: ArcCurveFit.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double[] f64587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    C1014a[] f64588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f64589c = true;

    /* JADX INFO: renamed from: r6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArcCurveFit.java */
    private static class C1014a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static double[] f64590s = new double[91];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        double[] f64591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f64592b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        double f64593c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        double f64594d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        double f64595e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        double f64596f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        double f64597g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        double f64598h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        double f64599i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        double f64600j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        double f64601k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        double f64602l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        double f64603m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        double f64604n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        double f64605o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        double f64606p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f64607q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f64608r;

        C1014a(int i11, double d11, double d12, double d13, double d14, double d15, double d16) {
            this.f64608r = false;
            double d17 = d15 - d13;
            double d18 = d16 - d14;
            if (i11 == 1) {
                this.f64607q = true;
            } else if (i11 == 4) {
                this.f64607q = d18 > 0.0d;
            } else if (i11 != 5) {
                this.f64607q = false;
            } else {
                this.f64607q = d18 < 0.0d;
            }
            this.f64593c = d11;
            this.f64594d = d12;
            this.f64599i = 1.0d / (d12 - d11);
            if (3 == i11) {
                this.f64608r = true;
            }
            if (!this.f64608r && Math.abs(d17) >= 0.001d && Math.abs(d18) >= 0.001d) {
                this.f64591a = new double[101];
                boolean z11 = this.f64607q;
                this.f64600j = d17 * ((double) (z11 ? -1 : 1));
                this.f64601k = d18 * ((double) (z11 ? 1 : -1));
                this.f64602l = z11 ? d15 : d13;
                this.f64603m = z11 ? d14 : d16;
                a(d13, d14, d15, d16);
                this.f64604n = this.f64592b * this.f64599i;
                return;
            }
            this.f64608r = true;
            this.f64595e = d13;
            this.f64596f = d15;
            this.f64597g = d14;
            this.f64598h = d16;
            double dHypot = Math.hypot(d18, d17);
            this.f64592b = dHypot;
            this.f64604n = dHypot * this.f64599i;
            double d19 = this.f64594d;
            double d21 = this.f64593c;
            this.f64602l = d17 / (d19 - d21);
            this.f64603m = d18 / (d19 - d21);
        }

        private void a(double d11, double d12, double d13, double d14) {
            double d15 = d13 - d11;
            double d16 = d12 - d14;
            int i11 = 0;
            double dHypot = 0.0d;
            double d17 = 0.0d;
            double d18 = 0.0d;
            while (true) {
                if (i11 >= f64590s.length) {
                    break;
                }
                int i12 = i11;
                double radians = Math.toRadians((((double) i11) * 90.0d) / ((double) (r15.length - 1)));
                double dSin = Math.sin(radians) * d15;
                double dCos = Math.cos(radians) * d16;
                if (i12 > 0) {
                    dHypot += Math.hypot(dSin - d17, dCos - d18);
                    f64590s[i12] = dHypot;
                }
                i11 = i12 + 1;
                d17 = dSin;
                d18 = dCos;
            }
            this.f64592b = dHypot;
            int i13 = 0;
            while (true) {
                double[] dArr = f64590s;
                if (i13 >= dArr.length) {
                    break;
                }
                dArr[i13] = dArr[i13] / dHypot;
                i13++;
            }
            int i14 = 0;
            while (true) {
                if (i14 >= this.f64591a.length) {
                    return;
                }
                double length = ((double) i14) / ((double) (r1.length - 1));
                int iBinarySearch = Arrays.binarySearch(f64590s, length);
                if (iBinarySearch >= 0) {
                    this.f64591a[i14] = ((double) iBinarySearch) / ((double) (f64590s.length - 1));
                } else if (iBinarySearch == -1) {
                    this.f64591a[i14] = 0.0d;
                } else {
                    int i15 = -iBinarySearch;
                    int i16 = i15 - 2;
                    double[] dArr2 = f64590s;
                    double d19 = dArr2[i16];
                    this.f64591a[i14] = (((double) i16) + ((length - d19) / (dArr2[i15 - 1] - d19))) / ((double) (dArr2.length - 1));
                }
                i14++;
            }
        }

        double b() {
            double d11 = this.f64600j * this.f64606p;
            double dHypot = this.f64604n / Math.hypot(d11, (-this.f64601k) * this.f64605o);
            return this.f64607q ? (-d11) * dHypot : d11 * dHypot;
        }

        double c() {
            double d11 = this.f64600j * this.f64606p;
            double d12 = (-this.f64601k) * this.f64605o;
            double dHypot = this.f64604n / Math.hypot(d11, d12);
            return this.f64607q ? (-d12) * dHypot : d12 * dHypot;
        }

        public double d(double d11) {
            return this.f64602l;
        }

        public double e(double d11) {
            return this.f64603m;
        }

        public double f(double d11) {
            double d12 = (d11 - this.f64593c) * this.f64599i;
            double d13 = this.f64595e;
            return d13 + (d12 * (this.f64596f - d13));
        }

        public double g(double d11) {
            double d12 = (d11 - this.f64593c) * this.f64599i;
            double d13 = this.f64597g;
            return d13 + (d12 * (this.f64598h - d13));
        }

        double h() {
            return this.f64602l + (this.f64600j * this.f64605o);
        }

        double i() {
            return this.f64603m + (this.f64601k * this.f64606p);
        }

        double j(double d11) {
            if (d11 <= 0.0d) {
                return 0.0d;
            }
            if (d11 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f64591a;
            double length = d11 * ((double) (dArr.length - 1));
            int i11 = (int) length;
            double d12 = length - ((double) i11);
            double d13 = dArr[i11];
            return d13 + (d12 * (dArr[i11 + 1] - d13));
        }

        void k(double d11) {
            double dJ = j((this.f64607q ? this.f64594d - d11 : d11 - this.f64593c) * this.f64599i) * 1.5707963267948966d;
            this.f64605o = Math.sin(dJ);
            this.f64606p = Math.cos(dJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(int[] r24, double[] r25, double[][] r26) {
        /*
            r23 = this;
            r0 = r23
            r1 = r25
            r0.<init>()
            r2 = 1
            r0.f64589c = r2
            r0.f64587a = r1
            int r3 = r1.length
            int r3 = r3 - r2
            r6.a$a[] r3 = new r6.a.C1014a[r3]
            r0.f64588b = r3
            r3 = 0
            r5 = r2
            r6 = r5
            r4 = r3
        L16:
            r6.a$a[] r7 = r0.f64588b
            int r8 = r7.length
            if (r4 >= r8) goto L5b
            r8 = r24[r4]
            r9 = 3
            if (r8 == 0) goto L38
            if (r8 == r2) goto L36
            r10 = 2
            if (r8 == r10) goto L34
            if (r8 == r9) goto L2f
            r9 = 4
            if (r8 == r9) goto L38
            r9 = 5
            if (r8 == r9) goto L38
            r9 = r6
            goto L38
        L2f:
            if (r5 != r2) goto L36
            goto L34
        L32:
            r9 = r5
            goto L38
        L34:
            r5 = r10
            goto L32
        L36:
            r5 = r2
            goto L32
        L38:
            r6.a$a r8 = new r6.a$a
            r10 = r1[r4]
            int r6 = r4 + 1
            r12 = r1[r6]
            r14 = r26[r4]
            r15 = r14[r3]
            r17 = r14[r2]
            r14 = r26[r6]
            r19 = r14[r3]
            r21 = r14[r2]
            r14 = r15
            r16 = r17
            r18 = r19
            r20 = r21
            r8.<init>(r9, r10, r12, r14, r16, r18, r20)
            r7[r4] = r8
            r4 = r6
            r6 = r9
            goto L16
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r6.a.<init>(int[], double[], double[][]):void");
    }

    @Override // r6.b
    public double c(double d11, int i11) {
        double dG;
        double dE;
        double dI;
        double dC;
        double dG2;
        double dE2;
        int i12 = 0;
        if (this.f64589c) {
            C1014a[] c1014aArr = this.f64588b;
            C1014a c1014a = c1014aArr[0];
            double d12 = c1014a.f64593c;
            if (d11 < d12) {
                double d13 = d11 - d12;
                if (c1014a.f64608r) {
                    if (i11 == 0) {
                        dG2 = c1014a.f(d12);
                        dE2 = this.f64588b[0].d(d12);
                    } else {
                        dG2 = c1014a.g(d12);
                        dE2 = this.f64588b[0].e(d12);
                    }
                    return dG2 + (d13 * dE2);
                }
                c1014a.k(d12);
                if (i11 == 0) {
                    dI = this.f64588b[0].h();
                    dC = this.f64588b[0].b();
                } else {
                    dI = this.f64588b[0].i();
                    dC = this.f64588b[0].c();
                }
                return dI + (d13 * dC);
            }
            if (d11 > c1014aArr[c1014aArr.length - 1].f64594d) {
                double d14 = c1014aArr[c1014aArr.length - 1].f64594d;
                double d15 = d11 - d14;
                int length = c1014aArr.length - 1;
                if (i11 == 0) {
                    dG = c1014aArr[length].f(d14);
                    dE = this.f64588b[length].d(d14);
                } else {
                    dG = c1014aArr[length].g(d14);
                    dE = this.f64588b[length].e(d14);
                }
                return dG + (d15 * dE);
            }
        } else {
            C1014a[] c1014aArr2 = this.f64588b;
            double d16 = c1014aArr2[0].f64593c;
            if (d11 < d16) {
                d11 = d16;
            } else if (d11 > c1014aArr2[c1014aArr2.length - 1].f64594d) {
                d11 = c1014aArr2[c1014aArr2.length - 1].f64594d;
            }
        }
        while (true) {
            C1014a[] c1014aArr3 = this.f64588b;
            if (i12 >= c1014aArr3.length) {
                return Double.NaN;
            }
            C1014a c1014a2 = c1014aArr3[i12];
            if (d11 <= c1014a2.f64594d) {
                if (c1014a2.f64608r) {
                    return i11 == 0 ? c1014a2.f(d11) : c1014a2.g(d11);
                }
                c1014a2.k(d11);
                return i11 == 0 ? this.f64588b[i12].h() : this.f64588b[i12].i();
            }
            i12++;
        }
    }

    @Override // r6.b
    public void d(double d11, double[] dArr) {
        if (this.f64589c) {
            C1014a[] c1014aArr = this.f64588b;
            C1014a c1014a = c1014aArr[0];
            double d12 = c1014a.f64593c;
            if (d11 < d12) {
                double d13 = d11 - d12;
                if (c1014a.f64608r) {
                    dArr[0] = c1014a.f(d12) + (this.f64588b[0].d(d12) * d13);
                    dArr[1] = this.f64588b[0].g(d12) + (d13 * this.f64588b[0].e(d12));
                    return;
                } else {
                    c1014a.k(d12);
                    dArr[0] = this.f64588b[0].h() + (this.f64588b[0].b() * d13);
                    dArr[1] = this.f64588b[0].i() + (d13 * this.f64588b[0].c());
                    return;
                }
            }
            if (d11 > c1014aArr[c1014aArr.length - 1].f64594d) {
                double d14 = c1014aArr[c1014aArr.length - 1].f64594d;
                double d15 = d11 - d14;
                int length = c1014aArr.length - 1;
                C1014a c1014a2 = c1014aArr[length];
                if (c1014a2.f64608r) {
                    dArr[0] = c1014a2.f(d14) + (this.f64588b[length].d(d14) * d15);
                    dArr[1] = this.f64588b[length].g(d14) + (d15 * this.f64588b[length].e(d14));
                    return;
                } else {
                    c1014a2.k(d11);
                    dArr[0] = this.f64588b[length].h() + (this.f64588b[length].b() * d15);
                    dArr[1] = this.f64588b[length].i() + (d15 * this.f64588b[length].c());
                    return;
                }
            }
        } else {
            C1014a[] c1014aArr2 = this.f64588b;
            double d16 = c1014aArr2[0].f64593c;
            if (d11 < d16) {
                d11 = d16;
            }
            if (d11 > c1014aArr2[c1014aArr2.length - 1].f64594d) {
                d11 = c1014aArr2[c1014aArr2.length - 1].f64594d;
            }
        }
        int i11 = 0;
        while (true) {
            C1014a[] c1014aArr3 = this.f64588b;
            if (i11 >= c1014aArr3.length) {
                return;
            }
            C1014a c1014a3 = c1014aArr3[i11];
            if (d11 <= c1014a3.f64594d) {
                if (c1014a3.f64608r) {
                    dArr[0] = c1014a3.f(d11);
                    dArr[1] = this.f64588b[i11].g(d11);
                    return;
                } else {
                    c1014a3.k(d11);
                    dArr[0] = this.f64588b[i11].h();
                    dArr[1] = this.f64588b[i11].i();
                    return;
                }
            }
            i11++;
        }
    }

    @Override // r6.b
    public void e(double d11, float[] fArr) {
        if (this.f64589c) {
            C1014a[] c1014aArr = this.f64588b;
            C1014a c1014a = c1014aArr[0];
            double d12 = c1014a.f64593c;
            if (d11 < d12) {
                double d13 = d11 - d12;
                if (c1014a.f64608r) {
                    fArr[0] = (float) (c1014a.f(d12) + (this.f64588b[0].d(d12) * d13));
                    fArr[1] = (float) (this.f64588b[0].g(d12) + (d13 * this.f64588b[0].e(d12)));
                    return;
                } else {
                    c1014a.k(d12);
                    fArr[0] = (float) (this.f64588b[0].h() + (this.f64588b[0].b() * d13));
                    fArr[1] = (float) (this.f64588b[0].i() + (d13 * this.f64588b[0].c()));
                    return;
                }
            }
            if (d11 > c1014aArr[c1014aArr.length - 1].f64594d) {
                double d14 = c1014aArr[c1014aArr.length - 1].f64594d;
                double d15 = d11 - d14;
                int length = c1014aArr.length - 1;
                C1014a c1014a2 = c1014aArr[length];
                if (c1014a2.f64608r) {
                    fArr[0] = (float) (c1014a2.f(d14) + (this.f64588b[length].d(d14) * d15));
                    fArr[1] = (float) (this.f64588b[length].g(d14) + (d15 * this.f64588b[length].e(d14)));
                    return;
                } else {
                    c1014a2.k(d11);
                    fArr[0] = (float) this.f64588b[length].h();
                    fArr[1] = (float) this.f64588b[length].i();
                    return;
                }
            }
        } else {
            C1014a[] c1014aArr2 = this.f64588b;
            double d16 = c1014aArr2[0].f64593c;
            if (d11 < d16) {
                d11 = d16;
            } else if (d11 > c1014aArr2[c1014aArr2.length - 1].f64594d) {
                d11 = c1014aArr2[c1014aArr2.length - 1].f64594d;
            }
        }
        int i11 = 0;
        while (true) {
            C1014a[] c1014aArr3 = this.f64588b;
            if (i11 >= c1014aArr3.length) {
                return;
            }
            C1014a c1014a3 = c1014aArr3[i11];
            if (d11 <= c1014a3.f64594d) {
                if (c1014a3.f64608r) {
                    fArr[0] = (float) c1014a3.f(d11);
                    fArr[1] = (float) this.f64588b[i11].g(d11);
                    return;
                } else {
                    c1014a3.k(d11);
                    fArr[0] = (float) this.f64588b[i11].h();
                    fArr[1] = (float) this.f64588b[i11].i();
                    return;
                }
            }
            i11++;
        }
    }

    @Override // r6.b
    public void f(double d11, double[] dArr) {
        C1014a[] c1014aArr = this.f64588b;
        double d12 = c1014aArr[0].f64593c;
        if (d11 < d12) {
            d11 = d12;
        } else if (d11 > c1014aArr[c1014aArr.length - 1].f64594d) {
            d11 = c1014aArr[c1014aArr.length - 1].f64594d;
        }
        int i11 = 0;
        while (true) {
            C1014a[] c1014aArr2 = this.f64588b;
            if (i11 >= c1014aArr2.length) {
                return;
            }
            C1014a c1014a = c1014aArr2[i11];
            if (d11 <= c1014a.f64594d) {
                if (c1014a.f64608r) {
                    dArr[0] = c1014a.d(d11);
                    dArr[1] = this.f64588b[i11].e(d11);
                    return;
                } else {
                    c1014a.k(d11);
                    dArr[0] = this.f64588b[i11].b();
                    dArr[1] = this.f64588b[i11].c();
                    return;
                }
            }
            i11++;
        }
    }

    @Override // r6.b
    public double[] g() {
        return this.f64587a;
    }
}
