package k60;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class u0 implements z30.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x1 f43264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f43265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t1 f43266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f43267d;

    public u0(x1 x1Var, List list, t1 t1Var, boolean z11) {
        this.f43264a = x1Var;
        this.f43265b = list;
        this.f43266c = t1Var;
        this.f43267d = z11;
    }

    @Override // z30.l
    public Object invoke(Object obj) {
        return w0.l(this.f43264a, this.f43265b, this.f43266c, this.f43267d, (l60.g) obj);
    }
}
