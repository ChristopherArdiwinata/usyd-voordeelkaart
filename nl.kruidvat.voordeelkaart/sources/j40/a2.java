package j40;

import j40.b2;

/* JADX INFO: loaded from: classes5.dex */
class a2 implements z30.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b2 f41149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b2.a f41150b;

    public a2(b2 b2Var, b2.a aVar) {
        this.f41149a = b2Var;
        this.f41150b = aVar;
    }

    @Override // z30.a
    public Object invoke() {
        return b2.a.n(this.f41149a, this.f41150b);
    }
}
