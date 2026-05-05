package io.grpc;

import io.grpc.a;
import io.grpc.n;

/* JADX INFO: compiled from: InternalConfigSelector.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a.c<i> f38668a = a.c.a("internal:io.grpc.config-selector");

    /* JADX INFO: compiled from: InternalConfigSelector.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x f38669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f38670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c30.f f38671c;

        /* JADX INFO: compiled from: InternalConfigSelector.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Object f38672a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private c30.f f38673b;

            public b a() {
                ct.o.u(this.f38672a != null, "config is not set");
                return new b(x.f39796e, this.f38672a, this.f38673b);
            }

            public a b(Object obj) {
                this.f38672a = ct.o.o(obj, "config");
                return this;
            }

            private a() {
            }
        }

        public static a d() {
            return new a();
        }

        public Object a() {
            return this.f38670b;
        }

        public c30.f b() {
            return this.f38671c;
        }

        public x c() {
            return this.f38669a;
        }

        private b(x xVar, Object obj, c30.f fVar) {
            this.f38669a = (x) ct.o.o(xVar, "status");
            this.f38670b = obj;
            this.f38671c = fVar;
        }
    }

    public abstract b a(n.g gVar);
}
