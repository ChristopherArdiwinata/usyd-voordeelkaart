package kh0;

/* JADX INFO: loaded from: classes6.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j[] f44730a;

    k(a aVar) {
        int iF = aVar.f();
        this.f44730a = new j[iF];
        for (int i11 = 0; i11 < iF; i11++) {
            this.f44730a[i11] = new j(aVar);
        }
    }

    public void a(byte[] bArr) {
        int i11 = 0;
        while (true) {
            j[] jVarArr = this.f44730a;
            if (i11 >= jVarArr.length) {
                return;
            }
            jVarArr[i11].d(bArr, i11 << 8);
            i11++;
        }
    }

    public void b(i iVar, j jVar) {
        for (int i11 = 0; i11 < this.f44730a.length; i11++) {
            iVar.c(i11).g(this.f44730a[i11], jVar);
        }
    }
}
