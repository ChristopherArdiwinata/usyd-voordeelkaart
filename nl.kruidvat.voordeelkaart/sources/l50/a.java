package l50;

import l50.e;

/* JADX INFO: loaded from: classes5.dex */
class a implements z30.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f46181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.a f46182b;

    public a(e eVar, e.a aVar) {
        this.f46181a = eVar;
        this.f46182b = aVar;
    }

    @Override // z30.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(e.l(this.f46181a, this.f46182b, obj));
    }
}
