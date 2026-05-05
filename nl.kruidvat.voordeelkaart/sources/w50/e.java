package w50;

import k60.x1;
import l60.e;

/* JADX INFO: loaded from: classes5.dex */
class e implements e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f83006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p40.a f83007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p40.a f83008c;

    public e(boolean z11, p40.a aVar, p40.a aVar2) {
        this.f83006a = z11;
        this.f83007b = aVar;
        this.f83008c = aVar2;
    }

    @Override // l60.e.a
    public boolean a(x1 x1Var, x1 x1Var2) {
        return g.h(this.f83006a, this.f83007b, this.f83008c, x1Var, x1Var2);
    }
}
