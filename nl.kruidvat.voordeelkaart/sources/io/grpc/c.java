package io.grpc;

import c30.m0;
import io.grpc.b;

/* JADX INFO: compiled from: ClientStreamTracer.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c extends m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b.c<Long> f38654a = b.c.b("io.grpc.ClientStreamTracer.NAME_RESOLUTION_DELAYED");

    /* JADX INFO: compiled from: ClientStreamTracer.java */
    public static abstract class a {
        public c a(b bVar, r rVar) {
            throw new UnsupportedOperationException("Not implemented");
        }
    }

    /* JADX INFO: compiled from: ClientStreamTracer.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.grpc.b f38655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f38656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f38657c;

        /* JADX INFO: compiled from: ClientStreamTracer.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private io.grpc.b f38658a = io.grpc.b.f38631k;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f38659b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f38660c;

            a() {
            }

            public b a() {
                return new b(this.f38658a, this.f38659b, this.f38660c);
            }

            public a b(io.grpc.b bVar) {
                this.f38658a = (io.grpc.b) ct.o.o(bVar, "callOptions cannot be null");
                return this;
            }

            public a c(boolean z11) {
                this.f38660c = z11;
                return this;
            }

            public a d(int i11) {
                this.f38659b = i11;
                return this;
            }
        }

        b(io.grpc.b bVar, int i11, boolean z11) {
            this.f38655a = (io.grpc.b) ct.o.o(bVar, "callOptions");
            this.f38656b = i11;
            this.f38657c = z11;
        }

        public static a a() {
            return new a();
        }

        public String toString() {
            return ct.i.c(this).d("callOptions", this.f38655a).b("previousAttempts", this.f38656b).e("isTransparentRetry", this.f38657c).toString();
        }
    }

    public void j() {
    }

    public void k() {
    }

    public void m() {
    }

    public void l(r rVar) {
    }

    public void n(io.grpc.a aVar, r rVar) {
    }
}
