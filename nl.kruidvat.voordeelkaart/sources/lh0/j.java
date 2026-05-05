package lh0;

/* JADX INFO: loaded from: classes6.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    i[] f48450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f48451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f48453d;

    public j(b bVar) {
        this.f48451b = bVar;
        this.f48452c = bVar.g();
        this.f48453d = bVar.i();
        this.f48450a = new i[this.f48452c];
        for (int i11 = 0; i11 < this.f48452c; i11++) {
            this.f48450a[i11] = new i(bVar);
        }
    }

    public static void c(i iVar, j jVar, j jVar2, b bVar) {
        i iVar2 = new i(bVar);
        i.b(iVar, jVar.b(0), jVar2.b(0));
        for (int i11 = 1; i11 < bVar.g(); i11++) {
            i.b(iVar2, jVar.b(i11), jVar2.b(i11));
            iVar.a(iVar2);
        }
        iVar.i();
    }

    public void a(j jVar) {
        for (int i11 = 0; i11 < this.f48452c; i11++) {
            b(i11).a(jVar.b(i11));
        }
    }

    public i b(int i11) {
        return this.f48450a[i11];
    }

    public void d() {
        for (int i11 = 0; i11 < this.f48452c; i11++) {
            b(i11).h();
        }
    }

    public void e() {
        for (int i11 = 0; i11 < this.f48452c; i11++) {
            b(i11).i();
        }
    }

    public byte[] f() {
        byte[] bArr = new byte[this.f48453d];
        for (int i11 = 0; i11 < this.f48452c; i11++) {
            System.arraycopy(this.f48450a[i11].l(), 0, bArr, i11 * 384, 384);
        }
        return bArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        for (int i11 = 0; i11 < this.f48452c; i11++) {
            stringBuffer.append(this.f48450a[i11].toString());
            if (i11 != this.f48452c - 1) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
