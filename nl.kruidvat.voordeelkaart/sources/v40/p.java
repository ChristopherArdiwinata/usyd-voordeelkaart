package v40;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
class p implements z30.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f80088a;

    public p(q qVar) {
        this.f80088a = qVar;
    }

    @Override // z30.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(q.Q(this.f80088a, (Method) obj));
    }
}
