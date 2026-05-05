package io.grpc.internal;

import io.grpc.s;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: DnsNameResolverProvider.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends io.grpc.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f39022a = io.grpc.l.a(e0.class.getClassLoader());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f39023b = 0;

    @Override // io.grpc.s.d
    public String a() {
        return "dns";
    }

    @Override // io.grpc.s.d
    public io.grpc.s b(URI uri, s.b bVar) {
        if (!"dns".equals(uri.getScheme())) {
            return null;
        }
        String str = (String) ct.o.o(uri.getPath(), "targetPath");
        ct.o.k(str.startsWith("/"), "the path component (%s) of the target (%s) must start with '/'", str, uri);
        return new d0(uri.getAuthority(), str.substring(1), bVar, r0.f39456u, ct.s.c(), f39022a);
    }

    @Override // io.grpc.t
    public Collection<Class<? extends SocketAddress>> c() {
        return Collections.singleton(InetSocketAddress.class);
    }

    @Override // io.grpc.t
    protected boolean e() {
        return true;
    }

    @Override // io.grpc.t
    public int f() {
        return 5;
    }
}
