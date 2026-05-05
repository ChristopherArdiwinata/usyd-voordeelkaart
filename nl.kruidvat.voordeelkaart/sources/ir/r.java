package ir;

import android.content.Context;
import android.os.RemoteException;
import android.view.ViewGroup;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jr.s0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class r extends sq.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ViewGroup f40038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f40039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected sq.e f40040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final GoogleMapOptions f40041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f40042i = new ArrayList();

    r(ViewGroup viewGroup, Context context, GoogleMapOptions googleMapOptions) {
        this.f40038e = viewGroup;
        this.f40039f = context;
        this.f40041h = googleMapOptions;
    }

    @Override // sq.a
    protected final void a(sq.e eVar) {
        this.f40040g = eVar;
        r();
    }

    public final void q(h hVar) {
        if (b() != null) {
            ((q) b()).a(hVar);
        } else {
            this.f40042i.add(hVar);
        }
    }

    public final void r() {
        if (this.f40040g == null || b() != null) {
            return;
        }
        try {
            Context context = this.f40039f;
            g.a(context);
            jr.d dVarY2 = s0.a(context, null).Y2(sq.d.t3(context), this.f40041h);
            if (dVarY2 == null) {
                return;
            }
            this.f40040g.a(new q(this.f40038e, dVarY2));
            List list = this.f40042i;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((q) b()).a((h) it.next());
            }
            list.clear();
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        } catch (GooglePlayServicesNotAvailableException unused) {
        }
    }
}
