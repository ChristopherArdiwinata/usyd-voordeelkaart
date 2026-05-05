package ir;

import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import jr.r0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class q implements sq.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f40035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final jr.d f40036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f40037c;

    public q(ViewGroup viewGroup, jr.d dVar) {
        this.f40036b = (jr.d) kq.q.l(dVar);
        this.f40035a = (ViewGroup) kq.q.l(viewGroup);
    }

    public final void a(h hVar) {
        try {
            this.f40036b.R0(new p(this, hVar));
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    @Override // sq.c
    public final void k() {
        try {
            this.f40036b.k();
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    @Override // sq.c
    public final void l() {
        try {
            this.f40036b.l();
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    @Override // sq.c
    public final void onDestroy() {
        try {
            this.f40036b.onDestroy();
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    @Override // sq.c
    public final void onLowMemory() {
        try {
            this.f40036b.onLowMemory();
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    @Override // sq.c
    public final void onPause() {
        try {
            this.f40036b.onPause();
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    @Override // sq.c
    public final void onResume() {
        try {
            this.f40036b.onResume();
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    @Override // sq.c
    public final void v(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            r0.b(bundle, bundle2);
            jr.d dVar = this.f40036b;
            dVar.v(bundle2);
            r0.b(bundle2, bundle);
            this.f40037c = (View) sq.d.C(dVar.getView());
            ViewGroup viewGroup = this.f40035a;
            viewGroup.removeAllViews();
            viewGroup.addView(this.f40037c);
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }
}
