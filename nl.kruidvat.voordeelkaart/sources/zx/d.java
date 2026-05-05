package zx;

import zx.n;

/* JADX INFO: compiled from: Compiler.java */
/* JADX INFO: loaded from: classes4.dex */
class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f93716b = {0, 9, 11, 1114111};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f93717c = {0, 1114111};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f93718a = new l();

    /* JADX INFO: compiled from: Compiler.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f93719a;

        static {
            int[] iArr = new int[n.b.values().length];
            f93719a = iArr;
            try {
                iArr[n.b.NO_MATCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93719a[n.b.EMPTY_MATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93719a[n.b.LITERAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93719a[n.b.CHAR_CLASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f93719a[n.b.ANY_CHAR_NOT_NL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f93719a[n.b.ANY_CHAR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f93719a[n.b.BEGIN_LINE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f93719a[n.b.END_LINE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f93719a[n.b.BEGIN_TEXT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f93719a[n.b.END_TEXT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f93719a[n.b.WORD_BOUNDARY.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f93719a[n.b.NO_WORD_BOUNDARY.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f93719a[n.b.CAPTURE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f93719a[n.b.STAR.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f93719a[n.b.PLUS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f93719a[n.b.QUEST.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f93719a[n.b.CONCAT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f93719a[n.b.ALTERNATE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* JADX INFO: compiled from: Compiler.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f93720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f93721b;

        b() {
            this(0, 0);
        }

        b(int i11) {
            this(i11, 0);
        }

        b(int i11, int i12) {
            this.f93720a = i11;
            this.f93721b = i12;
        }
    }

    private d() {
        h(5);
    }

    private b a(b bVar, b bVar2) {
        if (bVar.f93720a == 0) {
            return bVar2;
        }
        if (bVar2.f93720a == 0) {
            return bVar;
        }
        b bVarH = h(1);
        e eVarC = this.f93718a.c(bVarH.f93720a);
        eVarC.f93723b = bVar.f93720a;
        eVarC.f93724c = bVar2.f93720a;
        bVarH.f93721b = this.f93718a.b(bVar.f93721b, bVar2.f93721b);
        return bVarH;
    }

    private b b(int i11) {
        b bVarH = h(3);
        int i12 = bVarH.f93720a;
        bVarH.f93721b = i12 << 1;
        this.f93718a.c(i12).f93724c = i11;
        l lVar = this.f93718a;
        int i13 = i11 + 1;
        if (lVar.f93776d < i13) {
            lVar.f93776d = i13;
        }
        return bVarH;
    }

    private b c(b bVar, b bVar2) {
        int i11;
        if (bVar.f93720a == 0 || (i11 = bVar2.f93720a) == 0) {
            return g();
        }
        this.f93718a.f(bVar.f93721b, i11);
        return new b(bVar.f93720a, bVar2.f93721b);
    }

    private b d(n nVar) {
        b bVarC = null;
        int i11 = 0;
        switch (a.f93719a[nVar.f93789a.ordinal()]) {
            case 1:
                return g();
            case 2:
                return i();
            case 3:
                int[] iArr = nVar.f93792d;
                if (iArr.length == 0) {
                    return i();
                }
                int length = iArr.length;
                while (i11 < length) {
                    b bVarL = l(iArr[i11], nVar.f93790b);
                    bVarC = bVarC == null ? bVarL : c(bVarC, bVarL);
                    i11++;
                }
                return bVarC;
            case 4:
                return m(nVar.f93792d, nVar.f93790b);
            case 5:
                return m(f93716b, 0);
            case 6:
                return m(f93717c, 0);
            case 7:
                return f(1);
            case 8:
                return f(2);
            case 9:
                return f(4);
            case 10:
                return f(8);
            case 11:
                return f(16);
            case 12:
                return f(32);
            case 13:
                return c(c(b(nVar.f93795g << 1), d(nVar.f93791c[0])), b((nVar.f93795g << 1) | 1));
            case 14:
                return n(d(nVar.f93791c[0]), (nVar.f93790b & 32) != 0);
            case 15:
                return j(d(nVar.f93791c[0]), (nVar.f93790b & 32) != 0);
            case 16:
                return k(d(nVar.f93791c[0]), (nVar.f93790b & 32) != 0);
            case 17:
                n[] nVarArr = nVar.f93791c;
                if (nVarArr.length == 0) {
                    return i();
                }
                int length2 = nVarArr.length;
                while (i11 < length2) {
                    b bVarD = d(nVarArr[i11]);
                    bVarC = bVarC == null ? bVarD : c(bVarC, bVarD);
                    i11++;
                }
                return bVarC;
            case 18:
                n[] nVarArr2 = nVar.f93791c;
                if (nVarArr2.length == 0) {
                    return i();
                }
                int length3 = nVarArr2.length;
                while (i11 < length3) {
                    b bVarD2 = d(nVarArr2[i11]);
                    bVarC = bVarC == null ? bVarD2 : a(bVarC, bVarD2);
                    i11++;
                }
                return bVarC;
            default:
                throw new IllegalStateException("regexp: unhandled case in compile");
        }
    }

    static l e(n nVar) {
        d dVar = new d();
        b bVarD = dVar.d(nVar);
        dVar.f93718a.f(bVarD.f93721b, dVar.h(6).f93720a);
        l lVar = dVar.f93718a;
        lVar.f93775c = bVarD.f93720a;
        return lVar;
    }

    private b f(int i11) {
        b bVarH = h(4);
        this.f93718a.c(bVarH.f93720a).f93724c = i11;
        bVarH.f93721b = bVarH.f93720a << 1;
        return bVarH;
    }

    private b g() {
        return new b();
    }

    private b h(int i11) {
        this.f93718a.a(i11);
        return new b(this.f93718a.e() - 1);
    }

    private b i() {
        b bVarH = h(7);
        bVarH.f93721b = bVarH.f93720a << 1;
        return bVarH;
    }

    private b j(b bVar, boolean z11) {
        return new b(bVar.f93720a, n(bVar, z11).f93721b);
    }

    private b k(b bVar, boolean z11) {
        b bVarH = h(1);
        e eVarC = this.f93718a.c(bVarH.f93720a);
        if (z11) {
            eVarC.f93724c = bVar.f93720a;
            bVarH.f93721b = bVarH.f93720a << 1;
        } else {
            eVarC.f93723b = bVar.f93720a;
            bVarH.f93721b = (bVarH.f93720a << 1) | 1;
        }
        bVarH.f93721b = this.f93718a.b(bVarH.f93721b, bVar.f93721b);
        return bVarH;
    }

    private b l(int i11, int i12) {
        return m(new int[]{i11}, i12);
    }

    private b m(int[] iArr, int i11) {
        b bVarH = h(8);
        e eVarC = this.f93718a.c(bVarH.f93720a);
        eVarC.f93725d = iArr;
        int i12 = i11 & 1;
        if (iArr.length != 1 || p.d(iArr[0]) == iArr[0]) {
            i12 = 0;
        }
        eVarC.f93724c = i12;
        bVarH.f93721b = bVarH.f93720a << 1;
        if (((i12 & 1) == 0 && iArr.length == 1) || (iArr.length == 2 && iArr[0] == iArr[1])) {
            eVarC.f93722a = 9;
            return bVarH;
        }
        if (iArr.length == 2 && iArr[0] == 0 && iArr[1] == 1114111) {
            eVarC.f93722a = 10;
            return bVarH;
        }
        if (iArr.length == 4 && iArr[0] == 0 && iArr[1] == 9 && iArr[2] == 11 && iArr[3] == 1114111) {
            eVarC.f93722a = 11;
        }
        return bVarH;
    }

    private b n(b bVar, boolean z11) {
        b bVarH = h(1);
        e eVarC = this.f93718a.c(bVarH.f93720a);
        if (z11) {
            eVarC.f93724c = bVar.f93720a;
            bVarH.f93721b = bVarH.f93720a << 1;
        } else {
            eVarC.f93723b = bVar.f93720a;
            bVarH.f93721b = (bVarH.f93720a << 1) | 1;
        }
        this.f93718a.f(bVar.f93721b, bVarH.f93720a);
        return bVarH;
    }
}
