package kh0;

/* JADX INFO: loaded from: classes6.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h[] f44729a;

    j(a aVar) {
        int iG = aVar.g();
        this.f44729a = new h[iG];
        for (int i11 = 0; i11 < iG; i11++) {
            this.f44729a[i11] = new h(aVar);
        }
    }

    void a(j jVar) {
        int i11 = 0;
        while (true) {
            h[] hVarArr = this.f44729a;
            if (i11 >= hVarArr.length) {
                return;
            }
            hVarArr[i11].c(jVar.f44729a[i11]);
            i11++;
        }
    }

    public h b(int i11) {
        return this.f44729a[i11];
    }

    public void c() {
        int i11 = 0;
        while (true) {
            h[] hVarArr = this.f44729a;
            if (i11 >= hVarArr.length) {
                return;
            }
            hVarArr[i11].k();
            i11++;
        }
    }

    void d(byte[] bArr, int i11) {
        int i12 = 0;
        while (true) {
            h[] hVarArr = this.f44729a;
            if (i12 >= hVarArr.length) {
                return;
            }
            hVarArr[i12].u(bArr, (short) (i11 + i12));
            i12++;
        }
    }

    public void e(byte[] bArr, short s11) {
        int i11 = 0;
        while (i11 < this.f44729a.length) {
            b(i11).v(bArr, s11);
            i11++;
            s11 = (short) (s11 + 1);
        }
    }

    public String toString() {
        String str = "\n[";
        for (int i11 = 0; i11 < this.f44729a.length; i11++) {
            str = str + "Inner Matrix " + i11 + " " + b(i11).toString();
            if (i11 != this.f44729a.length - 1) {
                str = str + ",\n";
            }
        }
        return str + "]";
    }
}
