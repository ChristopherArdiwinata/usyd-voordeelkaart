package j40;

import j40.b2;

/* JADX INFO: loaded from: classes5.dex */
class y1 implements z30.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b2.a f41390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b2 f41391b;

    public y1(b2.a aVar, b2 b2Var) {
        this.f41390a = aVar;
        this.f41391b = b2Var;
    }

    @Override // z30.a
    public Object invoke() {
        return b2.a.p(this.f41390a, this.f41391b);
    }
}
