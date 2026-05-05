package k40;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class b implements z30.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f43104a;

    public b(Map map) {
        this.f43104a = map;
    }

    @Override // z30.a
    public Object invoke() {
        return Integer.valueOf(f.j(this.f43104a));
    }
}
