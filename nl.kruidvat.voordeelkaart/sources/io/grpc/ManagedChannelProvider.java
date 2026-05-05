package io.grpc;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ManagedChannelProvider {

    public static final class ProviderNotFoundException extends RuntimeException {
        public ProviderNotFoundException(String str) {
            super(str);
        }
    }

    public static ManagedChannelProvider d() {
        ManagedChannelProvider managedChannelProviderD = ManagedChannelRegistry.b().d();
        if (managedChannelProviderD != null) {
            return managedChannelProviderD;
        }
        throw new ProviderNotFoundException("No functional channel service provider found. Try adding a dependency on the grpc-okhttp, grpc-netty, or grpc-netty-shaded artifact");
    }

    protected abstract q<?> a(String str);

    protected abstract boolean b();

    protected abstract int c();
}
