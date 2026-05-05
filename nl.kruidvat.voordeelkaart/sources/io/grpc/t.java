package io.grpc;

import io.grpc.s;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: NameResolverProvider.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class t extends s.d {
    public Collection<Class<? extends SocketAddress>> c() {
        return Collections.singleton(InetSocketAddress.class);
    }

    protected String d() {
        return a();
    }

    protected abstract boolean e();

    protected abstract int f();
}
