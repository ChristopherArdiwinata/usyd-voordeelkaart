package pi0;

/* JADX INFO: loaded from: classes6.dex */
public class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f61539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f61540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ri0.a f61541e;

    public c(int i11, int i12, ri0.a aVar, String str) {
        super(false, str);
        this.f61539c = i11;
        this.f61540d = i12;
        this.f61541e = new ri0.a(aVar);
    }

    public ri0.a c() {
        return this.f61541e;
    }

    public int d() {
        return this.f61539c;
    }

    public int e() {
        return this.f61540d;
    }
}
