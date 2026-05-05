package g30;

import io.grpc.okhttp.internal.e;

/* JADX INFO: compiled from: Request.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g30.a f31199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f31200b;

    /* JADX INFO: renamed from: g30.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Request.java */
    public static class C0432b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g30.a f31201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e.b f31202b = new e.b();

        public b c() {
            if (this.f31201a != null) {
                return new b(this);
            }
            throw new IllegalStateException("url == null");
        }

        public C0432b d(String str, String str2) {
            this.f31202b.f(str, str2);
            return this;
        }

        public C0432b e(g30.a aVar) {
            if (aVar == null) {
                throw new IllegalArgumentException("url == null");
            }
            this.f31201a = aVar;
            return this;
        }
    }

    public e a() {
        return this.f31200b;
    }

    public g30.a b() {
        return this.f31199a;
    }

    public String toString() {
        return "Request{url=" + this.f31199a + '}';
    }

    private b(C0432b c0432b) {
        this.f31199a = c0432b.f31201a;
        this.f31200b = c0432b.f31202b.c();
    }
}
