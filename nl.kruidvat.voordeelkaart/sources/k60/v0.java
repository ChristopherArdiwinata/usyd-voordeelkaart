package k60;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class v0 implements z30.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x1 f43271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f43272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t1 f43273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f43274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d60.k f43275e;

    public v0(x1 x1Var, List list, t1 t1Var, boolean z11, d60.k kVar) {
        this.f43271a = x1Var;
        this.f43272b = list;
        this.f43273c = t1Var;
        this.f43274d = z11;
        this.f43275e = kVar;
    }

    @Override // z30.l
    public Object invoke(Object obj) {
        return w0.o(this.f43271a, this.f43272b, this.f43273c, this.f43274d, this.f43275e, (l60.g) obj);
    }
}
