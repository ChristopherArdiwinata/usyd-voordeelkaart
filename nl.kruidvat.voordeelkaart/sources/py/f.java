package py;

/* JADX INFO: compiled from: QRCode.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private oy.b f62073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private oy.a f62074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private oy.c f62075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f62076d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f62077e;

    public static boolean b(int i11) {
        return i11 >= 0 && i11 < 8;
    }

    public b a() {
        return this.f62077e;
    }

    public void c(oy.a aVar) {
        this.f62074b = aVar;
    }

    public void d(int i11) {
        this.f62076d = i11;
    }

    public void e(b bVar) {
        this.f62077e = bVar;
    }

    public void f(oy.b bVar) {
        this.f62073a = bVar;
    }

    public void g(oy.c cVar) {
        this.f62075c = cVar;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(200);
        sb2.append("<<\n");
        sb2.append(" mode: ");
        sb2.append(this.f62073a);
        sb2.append("\n ecLevel: ");
        sb2.append(this.f62074b);
        sb2.append("\n version: ");
        sb2.append(this.f62075c);
        sb2.append("\n maskPattern: ");
        sb2.append(this.f62076d);
        if (this.f62077e == null) {
            sb2.append("\n matrix: null\n");
        } else {
            sb2.append("\n matrix:\n");
            sb2.append(this.f62077e);
        }
        sb2.append(">>\n");
        return sb2.toString();
    }
}
