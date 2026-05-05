package v1;

import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import java.util.UUID;

/* JADX INFO: compiled from: StreamSharingBuilder.java */
/* JADX INFO: loaded from: classes.dex */
class h implements d0.b<g, i, h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f77113a;

    h() {
        this(s.k0());
    }

    @Override // b1.g0
    public r a() {
        return this.f77113a;
    }

    @Override // androidx.camera.core.impl.d0.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public i b() {
        return new i(t.j0(this.f77113a));
    }

    public h d(e0.b bVar) {
        a().t(d0.G, bVar);
        return this;
    }

    public h e(Class<g> cls) {
        a().t(m1.n.N, cls);
        if (a().g(m1.n.M, null) == null) {
            f(cls.getCanonicalName() + "-" + UUID.randomUUID());
        }
        return this;
    }

    public h f(String str) {
        a().t(m1.n.M, str);
        return this;
    }

    h(s sVar) {
        this.f77113a = sVar;
        Class cls = (Class) sVar.g(m1.n.N, null);
        if (cls == null || cls.equals(g.class)) {
            d(e0.b.STREAM_SHARING);
            e(g.class);
            return;
        }
        throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
    }
}
