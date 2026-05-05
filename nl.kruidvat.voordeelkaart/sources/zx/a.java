package zx;

/* JADX INFO: compiled from: CharClass.java */
/* JADX INFO: loaded from: classes4.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f93693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f93694b;

    a(int[] iArr) {
        this.f93693a = iArr;
        this.f93694b = iArr.length;
    }

    static String l(int[] iArr, int i11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        for (int i12 = 0; i12 < i11; i12 += 2) {
            if (i12 > 0) {
                sb2.append(' ');
            }
            int i13 = iArr[i12];
            int i14 = iArr[i12 + 1];
            if (i13 == i14) {
                sb2.append("0x");
                sb2.append(Integer.toHexString(i13));
            } else {
                sb2.append("0x");
                sb2.append(Integer.toHexString(i13));
                sb2.append("-0x");
                sb2.append(Integer.toHexString(i14));
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    private static int n(int[] iArr, int i11, int i12, int i13) {
        int i14 = iArr[i11] - i12;
        return i14 != 0 ? i14 : i13 - iArr[i11 + 1];
    }

    private void o(int i11) {
        int[] iArr = this.f93693a;
        if (iArr.length < i11) {
            int i12 = this.f93694b;
            if (i11 < i12 * 2) {
                i11 = i12 * 2;
            }
            int[] iArr2 = new int[i11];
            System.arraycopy(iArr, 0, iArr2, 0, i12);
            this.f93693a = iArr2;
        }
    }

    private static void q(int[] iArr, int i11, int i12) {
        int i13 = ((i11 + i12) / 2) & (-2);
        int i14 = iArr[i13];
        int i15 = iArr[i13 + 1];
        int i16 = i11;
        int i17 = i12;
        while (i16 <= i17) {
            while (i16 < i12 && n(iArr, i16, i14, i15) < 0) {
                i16 += 2;
            }
            while (i17 > i11 && n(iArr, i17, i14, i15) > 0) {
                i17 -= 2;
            }
            if (i16 <= i17) {
                if (i16 != i17) {
                    int i18 = iArr[i16];
                    iArr[i16] = iArr[i17];
                    iArr[i17] = i18;
                    int i19 = i16 + 1;
                    int i21 = iArr[i19];
                    int i22 = i17 + 1;
                    iArr[i19] = iArr[i22];
                    iArr[i22] = i21;
                }
                i16 += 2;
                i17 -= 2;
            }
        }
        if (i11 < i17) {
            q(iArr, i11, i17);
        }
        if (i16 < i12) {
            q(iArr, i16, i12);
        }
    }

    a a(int[] iArr) {
        for (int i11 = 0; i11 < iArr.length; i11 += 2) {
            i(iArr[i11], iArr[i11 + 1]);
        }
        return this;
    }

    a b(int[] iArr, int i11) {
        return i11 < 0 ? g(iArr) : a(iArr);
    }

    a c(int[] iArr) {
        for (int i11 = 0; i11 < iArr.length; i11 += 2) {
            d(iArr[i11], iArr[i11 + 1]);
        }
        return this;
    }

    a d(int i11, int i12) {
        if (i11 <= 65 && i12 >= 66639) {
            return i(i11, i12);
        }
        if (i12 < 65 || i11 > 66639) {
            return i(i11, i12);
        }
        if (i11 < 65) {
            i(i11, 64);
            i11 = 65;
        }
        if (i12 > 66639) {
            i(66640, i12);
            i12 = 66639;
        }
        while (i11 <= i12) {
            i(i11, i11);
            for (int iD = p.d(i11); iD != i11; iD = p.d(iD)) {
                i(iD, iD);
            }
            i11++;
        }
        return this;
    }

    a e(b bVar, boolean z11) {
        int[] iArrR = bVar.f93715b;
        if (z11) {
            iArrR = new a().c(iArrR).m().r();
        }
        return b(iArrR, bVar.f93714a);
    }

    a f(int i11, int i12) {
        return (i12 & 1) != 0 ? d(i11, i11) : i(i11, i11);
    }

    a g(int[] iArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < iArr.length; i12 += 2) {
            int i13 = iArr[i12];
            int i14 = iArr[i12 + 1];
            int i15 = i13 - 1;
            if (i11 <= i15) {
                i(i11, i15);
            }
            i11 = i14 + 1;
        }
        if (i11 <= 1114111) {
            i(i11, 1114111);
        }
        return this;
    }

    a h(int[][] iArr) {
        int i11 = 0;
        for (int[] iArr2 : iArr) {
            int i12 = iArr2[0];
            int i13 = iArr2[1];
            int i14 = iArr2[2];
            if (i14 == 1) {
                int i15 = i12 - 1;
                if (i11 <= i15) {
                    i(i11, i15);
                }
                i11 = i13 + 1;
            } else {
                while (i12 <= i13) {
                    int i16 = i12 - 1;
                    if (i11 <= i16) {
                        i(i11, i16);
                    }
                    i11 = i12 + 1;
                    i12 += i14;
                }
            }
        }
        if (i11 <= 1114111) {
            i(i11, 1114111);
        }
        return this;
    }

    a i(int i11, int i12) {
        if (this.f93694b > 0) {
            for (int i13 = 2; i13 <= 4; i13 += 2) {
                int i14 = this.f93694b;
                if (i14 >= i13) {
                    int[] iArr = this.f93693a;
                    int i15 = iArr[i14 - i13];
                    int i16 = iArr[(i14 - i13) + 1];
                    if (i11 <= i16 + 1 && i15 <= i12 + 1) {
                        if (i11 < i15) {
                            iArr[i14 - i13] = i11;
                        }
                        if (i12 > i16) {
                            iArr[(i14 - i13) + 1] = i12;
                        }
                        return this;
                    }
                }
            }
        }
        o(this.f93694b + 2);
        int[] iArr2 = this.f93693a;
        int i17 = this.f93694b;
        int i18 = i17 + 1;
        this.f93694b = i18;
        iArr2[i17] = i11;
        this.f93694b = i17 + 2;
        iArr2[i18] = i12;
        return this;
    }

    a j(int[][] iArr) {
        for (int[] iArr2 : iArr) {
            int i11 = iArr2[0];
            int i12 = iArr2[1];
            int i13 = iArr2[2];
            if (i13 == 1) {
                i(i11, i12);
            } else {
                while (i11 <= i12) {
                    i(i11, i11);
                    i11 += i13;
                }
            }
        }
        return this;
    }

    a k(int[][] iArr, int i11) {
        return i11 < 0 ? h(iArr) : j(iArr);
    }

    a m() {
        int i11 = this.f93694b;
        if (i11 < 4) {
            return this;
        }
        q(this.f93693a, 0, i11 - 2);
        int i12 = 2;
        for (int i13 = 2; i13 < this.f93694b; i13 += 2) {
            int[] iArr = this.f93693a;
            int i14 = iArr[i13];
            int i15 = iArr[i13 + 1];
            int i16 = i12 - 1;
            int i17 = iArr[i16];
            if (i14 > i17 + 1) {
                iArr[i12] = i14;
                iArr[i12 + 1] = i15;
                i12 += 2;
            } else if (i15 > i17) {
                iArr[i16] = i15;
            }
        }
        this.f93694b = i12;
        return this;
    }

    a p() {
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < this.f93694b; i13 += 2) {
            int[] iArr = this.f93693a;
            int i14 = iArr[i13];
            int i15 = iArr[i13 + 1];
            int i16 = i14 - 1;
            if (i12 <= i16) {
                iArr[i11] = i12;
                iArr[i11 + 1] = i16;
                i11 += 2;
            }
            i12 = i15 + 1;
        }
        this.f93694b = i11;
        if (i12 <= 1114111) {
            o(i11 + 2);
            int[] iArr2 = this.f93693a;
            int i17 = this.f93694b;
            int i18 = i17 + 1;
            this.f93694b = i18;
            iArr2[i17] = i12;
            this.f93694b = i17 + 2;
            iArr2[i18] = 1114111;
        }
        return this;
    }

    int[] r() {
        int i11 = this.f93694b;
        int[] iArr = this.f93693a;
        if (i11 == iArr.length) {
            return iArr;
        }
        int[] iArr2 = new int[i11];
        System.arraycopy(iArr, 0, iArr2, 0, i11);
        return iArr2;
    }

    public String toString() {
        return l(this.f93693a, this.f93694b);
    }

    a() {
        this.f93693a = r.f93878a;
        this.f93694b = 0;
    }
}
