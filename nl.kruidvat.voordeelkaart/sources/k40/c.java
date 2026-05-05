package k40;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class c implements z30.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f43105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f43106b;

    public c(Class cls, Map map) {
        this.f43105a = cls;
        this.f43106b = map;
    }

    @Override // z30.a
    public Object invoke() {
        return f.l(this.f43105a, this.f43106b);
    }
}
