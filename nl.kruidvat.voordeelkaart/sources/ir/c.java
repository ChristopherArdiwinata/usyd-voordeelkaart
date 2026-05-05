package ir;

import android.location.Location;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final jr.b f39982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f39983b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f39984c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ir.l f39985d;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface a {
        void a();

        void onCancel();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface b {
        View c(@NonNull kr.h hVar);

        View f(@NonNull kr.h hVar);
    }

    /* JADX INFO: renamed from: ir.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface InterfaceC0567c {
        void a();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface d {
        void a();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface e {
        void a();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface f {
        void a(int i11);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface g {
        void a(@NonNull kr.d dVar);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface h {
        void a(@NonNull kr.e eVar);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface i {
        void a();

        void b(@NonNull kr.f fVar);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface j {
        void e(@NonNull kr.h hVar);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface k {
        void a(@NonNull kr.h hVar);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface l {
        void d(@NonNull kr.h hVar);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface m {
        void a(@NonNull LatLng latLng);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface n {
        void a();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface o {
        void a(@NonNull LatLng latLng);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface p {
        boolean h(@NonNull kr.h hVar);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface q {
        void a(@NonNull kr.h hVar);

        void b(@NonNull kr.h hVar);

        void g(@NonNull kr.h hVar);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface r {
        boolean a();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface s {
        void a(@NonNull Location location);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface t {
        void a(@NonNull kr.j jVar);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface u {
        void a(@NonNull kr.k kVar);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface v {
        void a(@NonNull kr.l lVar);
    }

    public c(@NonNull jr.b bVar) {
        this.f39982a = (jr.b) kq.q.l(bVar);
    }

    public final void A(j jVar) {
        try {
            if (jVar == null) {
                this.f39982a.V1(null);
            } else {
                this.f39982a.V1(new ir.u(this, jVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void B(k kVar) {
        try {
            if (kVar == null) {
                this.f39982a.j3(null);
            } else {
                this.f39982a.j3(new w(this, kVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void C(l lVar) {
        try {
            if (lVar == null) {
                this.f39982a.x1(null);
            } else {
                this.f39982a.x1(new ir.v(this, lVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void D(m mVar) {
        try {
            if (mVar == null) {
                this.f39982a.S0(null);
            } else {
                this.f39982a.S0(new n0(this, mVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public void E(n nVar) {
        try {
            if (nVar == null) {
                this.f39982a.I2(null);
            } else {
                this.f39982a.I2(new a0(this, nVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void F(o oVar) {
        try {
            if (oVar == null) {
                this.f39982a.K2(null);
            } else {
                this.f39982a.K2(new ir.n(this, oVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void G(p pVar) {
        try {
            if (pVar == null) {
                this.f39982a.A0(null);
            } else {
                this.f39982a.A0(new ir.m(this, pVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void H(q qVar) {
        try {
            if (qVar == null) {
                this.f39982a.w0(null);
            } else {
                this.f39982a.w0(new ir.t(this, qVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void I(r rVar) {
        try {
            if (rVar == null) {
                this.f39982a.F1(null);
            } else {
                this.f39982a.F1(new y(this, rVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void J(s sVar) {
        try {
            if (sVar == null) {
                this.f39982a.I1(null);
            } else {
                this.f39982a.I1(new z(this, sVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void K(t tVar) {
        try {
            if (tVar == null) {
                this.f39982a.u2(null);
            } else {
                this.f39982a.u2(new h0(this, tVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void L(u uVar) {
        try {
            if (uVar == null) {
                this.f39982a.Z1(null);
            } else {
                this.f39982a.Z1(new f0(this, uVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void M(v vVar) {
        try {
            if (vVar == null) {
                this.f39982a.y2(null);
            } else {
                this.f39982a.y2(new g0(this, vVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void N(int i11, int i12, int i13, int i14) {
        try {
            this.f39982a.U1(i11, i12, i13, i14);
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void O(boolean z11) {
        try {
            this.f39982a.p2(z11);
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void P() {
        try {
            this.f39982a.t();
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final kr.h a(@NonNull kr.i iVar) {
        try {
            kq.q.m(iVar, "MarkerOptions must not be null.");
            zq.e eVarI0 = this.f39982a.i0(iVar);
            if (eVarI0 != null) {
                return iVar.o0() == 1 ? new kr.a(eVarI0) : new kr.h(eVarI0);
            }
            return null;
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void b(@NonNull ir.a aVar, int i11, a aVar2) {
        try {
            kq.q.m(aVar, "CameraUpdate must not be null.");
            this.f39982a.V(aVar.a(), i11, aVar2 == null ? null : new ir.o(aVar2));
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void c(@NonNull ir.a aVar, a aVar2) {
        try {
            kq.q.m(aVar, "CameraUpdate must not be null.");
            this.f39982a.m0(aVar.a(), aVar2 == null ? null : new ir.o(aVar2));
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void d() {
        try {
            this.f39982a.clear();
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    @NonNull
    public final CameraPosition e() {
        try {
            return this.f39982a.o0();
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    @NonNull
    public final ir.j f() {
        try {
            return new ir.j(this.f39982a.s());
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    @NonNull
    public final ir.l g() {
        try {
            if (this.f39985d == null) {
                this.f39985d = new ir.l(this.f39982a.F2());
            }
            return this.f39985d;
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void h(@NonNull ir.a aVar) {
        try {
            kq.q.m(aVar, "CameraUpdate must not be null.");
            this.f39982a.r3(aVar.a());
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void i(boolean z11) {
        try {
            this.f39982a.A1(z11);
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void j(String str) {
        try {
            this.f39982a.u1(str);
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final boolean k(boolean z11) {
        try {
            return this.f39982a.H1(z11);
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void l(b bVar) {
        try {
            if (bVar == null) {
                this.f39982a.f2(null);
            } else {
                this.f39982a.f2(new x(this, bVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public void m(LatLngBounds latLngBounds) {
        try {
            this.f39982a.S(latLngBounds);
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void n(ir.d dVar) {
        try {
            if (dVar == null) {
                this.f39982a.b2(null);
            } else {
                this.f39982a.b2(new i0(this, dVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public boolean o(kr.g gVar) {
        try {
            return this.f39982a.O2(gVar);
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void p(int i11) {
        try {
            this.f39982a.J0(i11);
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public void q(float f11) {
        try {
            this.f39982a.z0(f11);
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public void r(float f11) {
        try {
            this.f39982a.q2(f11);
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void s(boolean z11) {
        try {
            this.f39982a.a3(z11);
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void t(InterfaceC0567c interfaceC0567c) {
        try {
            if (interfaceC0567c == null) {
                this.f39982a.j0(null);
            } else {
                this.f39982a.j0(new m0(this, interfaceC0567c));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void u(d dVar) {
        try {
            if (dVar == null) {
                this.f39982a.J(null);
            } else {
                this.f39982a.J(new l0(this, dVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void v(e eVar) {
        try {
            if (eVar == null) {
                this.f39982a.c2(null);
            } else {
                this.f39982a.c2(new k0(this, eVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void w(f fVar) {
        try {
            if (fVar == null) {
                this.f39982a.r2(null);
            } else {
                this.f39982a.r2(new j0(this, fVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void x(g gVar) {
        try {
            if (gVar == null) {
                this.f39982a.U0(null);
            } else {
                this.f39982a.U0(new e0(this, gVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void y(h hVar) {
        try {
            if (hVar == null) {
                this.f39982a.d3(null);
            } else {
                this.f39982a.d3(new d0(this, hVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    public final void z(i iVar) {
        try {
            if (iVar == null) {
                this.f39982a.G1(null);
            } else {
                this.f39982a.G1(new b0(this, iVar));
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }
}
