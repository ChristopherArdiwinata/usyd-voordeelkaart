package c60;

import j60.n;
import k60.e1;
import kotlin.jvm.internal.s;
import p40.e;

/* JADX INFO: compiled from: SamConversionResolverImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable<Object> f12467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j60.b<e, e1> f12468b;

    public b(n storageManager, Iterable<? extends Object> samWithReceiverResolvers) {
        s.i(storageManager, "storageManager");
        s.i(samWithReceiverResolvers, "samWithReceiverResolvers");
        this.f12467a = samWithReceiverResolvers;
        this.f12468b = storageManager.g();
    }
}
