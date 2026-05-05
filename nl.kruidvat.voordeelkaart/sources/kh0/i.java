package kh0;

/* JADX INFO: loaded from: classes6.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h[] f44728a;

    i(a aVar) {
        int iF = aVar.f();
        this.f44728a = new h[iF];
        for (int i11 = 0; i11 < iF; i11++) {
            this.f44728a[i11] = new h(aVar);
        }
    }

    public void a(i iVar) {
        for (int i11 = 0; i11 < this.f44728a.length; i11++) {
            c(i11).a(iVar.c(i11));
        }
    }

    public void b() {
        for (int i11 = 0; i11 < this.f44728a.length; i11++) {
            c(i11).b();
        }
    }

    h c(int i11) {
        return this.f44728a[i11];
    }

    public void d() {
        for (int i11 = 0; i11 < this.f44728a.length; i11++) {
            c(i11).f();
        }
    }

    public void e(i iVar) {
        for (int i11 = 0; i11 < this.f44728a.length; i11++) {
            c(i11).o(iVar.c(i11));
        }
    }

    public void f() {
        for (int i11 = 0; i11 < this.f44728a.length; i11++) {
            c(i11).p();
        }
    }

    public void g(byte[] bArr, short s11) {
        int i11 = 0;
        while (true) {
            h[] hVarArr = this.f44728a;
            if (i11 >= hVarArr.length) {
                return;
            }
            hVarArr[i11].v(bArr, s11);
            i11++;
            s11 = (short) (s11 + 1);
        }
    }

    public String toString() {
        String str = "[";
        for (int i11 = 0; i11 < this.f44728a.length; i11++) {
            str = str + i11 + " " + c(i11).toString();
            if (i11 != this.f44728a.length - 1) {
                str = str + ",\n";
            }
        }
        return str + "]";
    }
}
