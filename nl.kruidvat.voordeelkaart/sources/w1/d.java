package w1;

/* JADX INFO: compiled from: ClientVersion.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static d f82184b = new d("1.5.0");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f82185a;

    public d(String str) {
        this.f82185a = h.l(str);
    }

    public static d a() {
        return f82184b;
    }

    public static boolean c(h hVar) {
        return a().f82185a.a(hVar.i(), hVar.j()) >= 0;
    }

    public h b() {
        return this.f82185a;
    }

    public String d() {
        return this.f82185a.toString();
    }
}
