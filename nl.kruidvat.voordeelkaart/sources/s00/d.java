package s00;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import z30.p;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends m implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f66903a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar, Continuation continuation) {
        super(2, continuation);
        this.f66903a = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f66903a, continuation);
    }

    @Override // z30.p
    public final Object invoke(Object obj, Object obj2) {
        return new d(this.f66903a, (Continuation) obj2).invokeSuspend(j0.f45804a);
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        q30.b.f();
        v.b(obj);
        return AdvertisingIdClient.getAdvertisingIdInfo(this.f66903a.f66899a);
    }
}
