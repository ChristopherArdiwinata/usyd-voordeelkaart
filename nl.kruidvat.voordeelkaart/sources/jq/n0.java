package jq;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class n0 implements sr.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f42608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f42609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f42610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f42611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f42612e;

    n0(e eVar, int i11, b bVar, long j11, long j12, String str, String str2) {
        this.f42608a = eVar;
        this.f42609b = i11;
        this.f42610c = bVar;
        this.f42611d = j11;
        this.f42612e = j12;
    }

    static n0 b(e eVar, int i11, b bVar) {
        boolean zW;
        if (!eVar.u()) {
            return null;
        }
        kq.s sVarA = kq.r.b().a();
        if (sVarA == null) {
            zW = true;
        } else {
            if (!sVarA.i()) {
                return null;
            }
            zW = sVarA.w();
            d0 d0VarR = eVar.r(bVar);
            if (d0VarR != null) {
                if (!(d0VarR.t() instanceof kq.c)) {
                    return null;
                }
                kq.c cVar = (kq.c) d0VarR.t();
                if (cVar.J() && !cVar.b()) {
                    kq.f fVarC = c(d0VarR, cVar, i11);
                    if (fVarC == null) {
                        return null;
                    }
                    d0VarR.J();
                    zW = fVarC.y();
                }
            }
        }
        return new n0(eVar, i11, bVar, zW ? System.currentTimeMillis() : 0L, zW ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    private static kq.f c(d0 d0Var, kq.c cVar, int i11) {
        int[] iArrG;
        int[] iArrI;
        kq.f fVarH = cVar.H();
        if (fVarH == null || !fVarH.w() || ((iArrG = fVarH.g()) != null ? !com.google.android.gms.common.util.b.a(iArrG, i11) : !((iArrI = fVarH.i()) == null || !com.google.android.gms.common.util.b.a(iArrI, i11))) || d0Var.I() >= fVarH.f()) {
            return null;
        }
        return fVarH;
    }

    @Override // sr.e
    public final void a(@NonNull sr.j jVar) {
        d0 d0VarR;
        long j11;
        int i11;
        int i12;
        int i13;
        int i14;
        int iG;
        int i15;
        long j12;
        long j13;
        int iElapsedRealtime;
        e eVar = this.f42608a;
        if (eVar.u()) {
            kq.s sVarA = kq.r.b().a();
            if ((sVarA == null || sVarA.i()) && (d0VarR = eVar.r(this.f42610c)) != null && (d0VarR.t() instanceof kq.c)) {
                kq.c cVar = (kq.c) d0VarR.t();
                long j14 = this.f42611d;
                boolean zW = j14 > 0;
                int iZ = cVar.z();
                if (sVarA != null) {
                    zW &= sVarA.w();
                    int iF = sVarA.f();
                    int iG2 = sVarA.g();
                    int iY = sVarA.y();
                    if (!cVar.J() || cVar.b()) {
                        i11 = iY;
                        j11 = j14;
                    } else {
                        kq.f fVarC = c(d0VarR, cVar, this.f42609b);
                        if (fVarC == null) {
                            return;
                        }
                        boolean z11 = fVarC.y() && j14 > 0;
                        iG2 = fVarC.f();
                        i11 = iY;
                        j11 = j14;
                        zW = z11;
                    }
                    i13 = iF;
                    i12 = iG2;
                } else {
                    j11 = j14;
                    i11 = 0;
                    i12 = 100;
                    i13 = 5000;
                }
                if (jVar.p()) {
                    i15 = 0;
                    iG = 0;
                } else if (jVar.n()) {
                    iG = -1;
                    i15 = 100;
                } else {
                    Exception excK = jVar.k();
                    if (excK instanceof ApiException) {
                        Status statusA = ((ApiException) excK).a();
                        i14 = statusA.i();
                        ConnectionResult connectionResultF = statusA.f();
                        if (connectionResultF != null) {
                            iG = connectionResultF.g();
                        }
                        i15 = i14;
                    } else {
                        i14 = 101;
                    }
                    iG = -1;
                    i15 = i14;
                }
                if (zW) {
                    long j15 = this.f42612e;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    j12 = j11;
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j15);
                    j13 = jCurrentTimeMillis;
                } else {
                    j12 = 0;
                    j13 = 0;
                    iElapsedRealtime = -1;
                }
                eVar.z(new kq.o(this.f42609b, i15, iG, j12, j13, null, null, iZ, iElapsedRealtime), i11, i13, i12);
            }
        }
    }
}
