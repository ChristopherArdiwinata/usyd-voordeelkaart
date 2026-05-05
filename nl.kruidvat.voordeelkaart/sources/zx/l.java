package zx;

import java.util.Arrays;

/* JADX INFO: compiled from: Prog.java */
/* JADX INFO: loaded from: classes4.dex */
final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f93775c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    e[] f93773a = new e[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f93774b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f93776d = 2;

    l() {
    }

    void a(int i11) {
        int i12 = this.f93774b;
        e[] eVarArr = this.f93773a;
        if (i12 >= eVarArr.length) {
            this.f93773a = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
        }
        this.f93773a[this.f93774b] = new e(i11);
        this.f93774b++;
    }

    int b(int i11, int i12) {
        if (i11 == 0) {
            return i12;
        }
        if (i12 == 0) {
            return i11;
        }
        int i13 = i11;
        while (true) {
            int iD = d(i13);
            if (iD == 0) {
                break;
            }
            i13 = iD;
        }
        e eVar = this.f93773a[i13 >> 1];
        if ((i13 & 1) == 0) {
            eVar.f93723b = i12;
            return i11;
        }
        eVar.f93724c = i12;
        return i11;
    }

    e c(int i11) {
        return this.f93773a[i11];
    }

    int d(int i11) {
        e eVar = this.f93773a[i11 >> 1];
        return (i11 & 1) == 0 ? eVar.f93723b : eVar.f93724c;
    }

    int e() {
        return this.f93774b;
    }

    void f(int i11, int i12) {
        while (i11 != 0) {
            e eVar = this.f93773a[i11 >> 1];
            if ((i11 & 1) == 0) {
                i11 = eVar.f93723b;
                eVar.f93723b = i12;
            } else {
                i11 = eVar.f93724c;
                eVar.f93724c = i12;
            }
        }
    }

    boolean g(StringBuilder sb2) {
        e eVarH = h(this.f93775c);
        if (!e.b(eVarH.f93722a) || eVarH.f93725d.length != 1) {
            return eVarH.f93722a == 6;
        }
        while (e.b(eVarH.f93722a)) {
            int[] iArr = eVarH.f93725d;
            if (iArr.length != 1 || (eVarH.f93724c & 1) != 0) {
                break;
            }
            sb2.appendCodePoint(iArr[0]);
            eVarH = h(eVarH.f93723b);
        }
        return eVarH.f93722a == 6;
    }

    e h(int i11) {
        e eVar = this.f93773a[i11];
        while (true) {
            int i12 = eVar.f93722a;
            if (i12 != 7 && i12 != 3) {
                return eVar;
            }
            eVar = this.f93773a[i11];
            i11 = eVar.f93723b;
        }
    }

    int i() {
        int i11 = this.f93775c;
        int i12 = 0;
        while (true) {
            e eVar = this.f93773a[i11];
            int i13 = eVar.f93722a;
            if (i13 != 3) {
                if (i13 == 4) {
                    i12 |= eVar.f93724c;
                } else {
                    if (i13 == 5) {
                        return -1;
                    }
                    if (i13 != 7) {
                        return i12;
                    }
                }
            }
            i11 = eVar.f93723b;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < this.f93774b; i11++) {
            int length = sb2.length();
            sb2.append(i11);
            if (i11 == this.f93775c) {
                sb2.append('*');
            }
            sb2.append("        ".substring(sb2.length() - length));
            sb2.append(this.f93773a[i11]);
            sb2.append('\n');
        }
        return sb2.toString();
    }
}
