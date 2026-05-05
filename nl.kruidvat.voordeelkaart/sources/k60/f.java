package k60;

import java.util.Collection;
import k60.w1;

/* JADX INFO: loaded from: classes5.dex */
class f implements z30.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Collection f43172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w1 f43173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o60.s f43174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o60.j f43175d;

    public f(Collection collection, w1 w1Var, o60.s sVar, o60.j jVar) {
        this.f43172a = collection;
        this.f43173b = w1Var;
        this.f43174c = sVar;
        this.f43175d = jVar;
    }

    @Override // z30.l
    public Object invoke(Object obj) {
        return h.y(this.f43172a, this.f43173b, this.f43174c, this.f43175d, (w1.a) obj);
    }
}
