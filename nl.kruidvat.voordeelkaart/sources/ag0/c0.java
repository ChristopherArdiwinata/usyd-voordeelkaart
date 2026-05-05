package ag0;

import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f2259a;

    public c0(zg0.e eVar) {
        this.f2259a = eVar;
    }

    public InputStream a(InputStream inputStream) {
        Object obj = this.f2259a;
        return obj instanceof zg0.e ? ((zg0.e) obj).a(inputStream) : new vi0.b(inputStream, ((zg0.f) this.f2259a).a());
    }
}
