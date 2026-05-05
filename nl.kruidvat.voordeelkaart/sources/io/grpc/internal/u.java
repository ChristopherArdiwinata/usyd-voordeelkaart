package io.grpc.internal;

import java.io.Closeable;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: ClientTransportFactory.java */
/* JADX INFO: loaded from: classes5.dex */
public interface u extends Closeable {

    /* JADX INFO: compiled from: ClientTransportFactory.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f39515a = "unknown-authority";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private io.grpc.a f39516b = io.grpc.a.f38626c;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f39517c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c30.w f39518d;

        public String a() {
            return this.f39515a;
        }

        public io.grpc.a b() {
            return this.f39516b;
        }

        public c30.w c() {
            return this.f39518d;
        }

        public String d() {
            return this.f39517c;
        }

        public a e(String str) {
            this.f39515a = (String) ct.o.o(str, "authority");
            return this;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f39515a.equals(aVar.f39515a) && this.f39516b.equals(aVar.f39516b) && ct.k.a(this.f39517c, aVar.f39517c) && ct.k.a(this.f39518d, aVar.f39518d);
        }

        public a f(io.grpc.a aVar) {
            ct.o.o(aVar, "eagAttributes");
            this.f39516b = aVar;
            return this;
        }

        public a g(c30.w wVar) {
            this.f39518d = wVar;
            return this;
        }

        public a h(String str) {
            this.f39517c = str;
            return this;
        }

        public int hashCode() {
            return ct.k.b(this.f39515a, this.f39516b, this.f39517c, this.f39518d);
        }
    }

    ScheduledExecutorService G0();

    Collection<Class<? extends SocketAddress>> O1();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    w n1(SocketAddress socketAddress, a aVar, c30.d dVar);
}
