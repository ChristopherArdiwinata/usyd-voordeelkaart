package eh0;

import cg0.o;
import eg0.l;

/* JADX INFO: loaded from: classes6.dex */
abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f26599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f26600b;

    @Deprecated
    static class a extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o f26601c;

        a() {
            super(64, 64);
            this.f26601c = gg0.b.b(fg0.a.k());
        }
    }

    static class b extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final l f26602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final l f26603d;

        b() {
            super(168, 136);
            this.f26602c = new l(128);
            this.f26603d = new l(256);
        }
    }

    f(int i11, int i12) {
        this.f26599a = i11;
        this.f26600b = i12;
    }
}
