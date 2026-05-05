package yq;

import android.content.Context;
import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.location.LocationRequest;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends com.google.android.gms.common.api.b implements hr.b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final a.g f91111l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a f91112m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object f91113n;

    static {
        a.g gVar = new a.g();
        f91111l = gVar;
        f91112m = new com.google.android.gms.common.api.a("LocationServices.API", new f(), gVar);
        f91113n = new Object();
    }

    public i(Context context) {
        super(context, (com.google.android.gms.common.api.a<a.d.c>) f91112m, a.d.f15065a, b.a.f15077c);
    }

    private final sr.j x(final LocationRequest locationRequest, jq.j jVar) {
        final h hVar = new h(this, jVar, n.f91129a);
        return m(jq.o.a().b(new jq.p() { // from class: yq.j
            @Override // jq.p
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                com.google.android.gms.common.api.a aVar = i.f91112m;
                ((d0) obj).p0(hVar, locationRequest, (sr.k) obj2);
            }
        }).f(hVar).g(jVar).e(2435).a());
    }

    @Override // hr.b
    public final sr.j<Void> d(LocationRequest locationRequest, Executor executor, hr.e eVar) {
        return x(locationRequest, jq.k.b(eVar, executor, hr.e.class.getSimpleName()));
    }

    @Override // hr.b
    public final sr.j<Location> g() {
        return l(jq.r.a().b(l.f91124a).e(2414).a());
    }

    @Override // hr.b
    public final sr.j<Void> i(hr.e eVar) {
        return n(jq.k.c(eVar, hr.e.class.getSimpleName()), 2418).i(o.f91130a, k.f91123a);
    }

    @Override // com.google.android.gms.common.api.b
    protected final String p(Context context) {
        return null;
    }
}
