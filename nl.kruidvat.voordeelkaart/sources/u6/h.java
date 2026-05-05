package u6;

/* JADX INFO: compiled from: GuidelineReference.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements e, t6.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final t6.g f75292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f75293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private w6.h f75294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f75295d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f75296e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f75297f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object f75298g;

    public h(t6.g gVar) {
        this.f75292a = gVar;
    }

    @Override // u6.e, t6.f
    public w6.e a() {
        if (this.f75294c == null) {
            this.f75294c = new w6.h();
        }
        return this.f75294c;
    }

    @Override // u6.e, t6.f
    public void apply() {
        this.f75294c.H1(this.f75293b);
        int i11 = this.f75295d;
        if (i11 != -1) {
            this.f75294c.E1(i11);
            return;
        }
        int i12 = this.f75296e;
        if (i12 != -1) {
            this.f75294c.F1(i12);
        } else {
            this.f75294c.G1(this.f75297f);
        }
    }

    @Override // t6.f
    public void b(Object obj) {
        this.f75298g = obj;
    }

    @Override // t6.f
    public void c(w6.e eVar) {
        if (eVar instanceof w6.h) {
            this.f75294c = (w6.h) eVar;
        } else {
            this.f75294c = null;
        }
    }

    @Override // t6.f
    public e d() {
        return null;
    }

    public h e(Object obj) {
        this.f75295d = -1;
        this.f75296e = this.f75292a.e(obj);
        this.f75297f = 0.0f;
        return this;
    }

    public h f(float f11) {
        this.f75295d = -1;
        this.f75296e = -1;
        this.f75297f = f11;
        return this;
    }

    public void g(int i11) {
        this.f75293b = i11;
    }

    @Override // t6.f
    public Object getKey() {
        return this.f75298g;
    }

    public h h(Object obj) {
        this.f75295d = this.f75292a.e(obj);
        this.f75296e = -1;
        this.f75297f = 0.0f;
        return this;
    }
}
