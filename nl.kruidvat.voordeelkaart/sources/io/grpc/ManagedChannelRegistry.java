package io.grpc;

import io.grpc.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public final class ManagedChannelRegistry {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f38614c = Logger.getLogger(ManagedChannelRegistry.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ManagedChannelRegistry f38615d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashSet<ManagedChannelProvider> f38616a = new LinkedHashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ManagedChannelProvider> f38617b = Collections.EMPTY_LIST;

    public static final class ProviderNotFoundException extends RuntimeException {
    }

    class a implements Comparator<ManagedChannelProvider> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ManagedChannelProvider managedChannelProvider, ManagedChannelProvider managedChannelProvider2) {
            return managedChannelProvider.c() - managedChannelProvider2.c();
        }
    }

    private static final class b implements w.b<ManagedChannelProvider> {
        private b() {
        }

        @Override // io.grpc.w.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int b(ManagedChannelProvider managedChannelProvider) {
            return managedChannelProvider.c();
        }

        @Override // io.grpc.w.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ManagedChannelProvider managedChannelProvider) {
            return managedChannelProvider.b();
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    private synchronized void a(ManagedChannelProvider managedChannelProvider) {
        ct.o.e(managedChannelProvider.b(), "isAvailable() returned false");
        this.f38616a.add(managedChannelProvider);
    }

    public static synchronized ManagedChannelRegistry b() {
        try {
            if (f38615d == null) {
                List<ManagedChannelProvider> listE = w.e(ManagedChannelProvider.class, c(), ManagedChannelProvider.class.getClassLoader(), new b(null));
                f38615d = new ManagedChannelRegistry();
                for (ManagedChannelProvider managedChannelProvider : listE) {
                    f38614c.fine("Service loader found " + managedChannelProvider);
                    f38615d.a(managedChannelProvider);
                }
                f38615d.f();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f38615d;
    }

    static List<Class<?>> c() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(e30.g.class);
        } catch (ClassNotFoundException e11) {
            f38614c.log(Level.FINE, "Unable to find OkHttpChannelProvider", (Throwable) e11);
        }
        try {
            arrayList.add(Class.forName("io.grpc.netty.NettyChannelProvider"));
        } catch (ClassNotFoundException e12) {
            f38614c.log(Level.FINE, "Unable to find NettyChannelProvider", (Throwable) e12);
        }
        try {
            arrayList.add(Class.forName("io.grpc.netty.UdsNettyChannelProvider"));
        } catch (ClassNotFoundException e13) {
            f38614c.log(Level.FINE, "Unable to find UdsNettyChannelProvider", (Throwable) e13);
        }
        return Collections.unmodifiableList(arrayList);
    }

    private synchronized void f() {
        ArrayList arrayList = new ArrayList(this.f38616a);
        Collections.sort(arrayList, Collections.reverseOrder(new a()));
        this.f38617b = Collections.unmodifiableList(arrayList);
    }

    ManagedChannelProvider d() {
        List<ManagedChannelProvider> listE = e();
        if (listE.isEmpty()) {
            return null;
        }
        return listE.get(0);
    }

    synchronized List<ManagedChannelProvider> e() {
        return this.f38617b;
    }
}
