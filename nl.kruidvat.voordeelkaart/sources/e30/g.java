package e30;

import io.grpc.ManagedChannelProvider;

/* JADX INFO: compiled from: OkHttpChannelProvider.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends ManagedChannelProvider {
    @Override // io.grpc.ManagedChannelProvider
    public boolean b() {
        return true;
    }

    @Override // io.grpc.ManagedChannelProvider
    public int c() {
        return io.grpc.l.a(g.class.getClassLoader()) ? 8 : 3;
    }

    @Override // io.grpc.ManagedChannelProvider
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public f a(String str) {
        return f.h(str);
    }
}
