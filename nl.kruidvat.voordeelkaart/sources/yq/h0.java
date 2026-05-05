package yq;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.location.LocationRequest;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class h0 extends lq.a {
    public static final Parcelable.Creator<h0> CREATOR = new i0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LocationRequest f91110a;

    h0(LocationRequest locationRequest, List list, boolean z11, boolean z12, boolean z13, boolean z14, String str, long j11) {
        WorkSource workSource;
        LocationRequest.a aVar = new LocationRequest.a(locationRequest);
        if (list != null) {
            if (list.isEmpty()) {
                workSource = null;
            } else {
                workSource = new WorkSource();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    kq.d dVar = (kq.d) it.next();
                    com.google.android.gms.common.util.p.a(workSource, dVar.f45319a, dVar.f45320b);
                }
            }
            aVar.n(workSource);
        }
        if (z11) {
            aVar.c(1);
        }
        if (z12) {
            aVar.l(2);
        }
        if (z13) {
            aVar.m(true);
        }
        if (z14) {
            aVar.k(true);
        }
        if (j11 != Long.MAX_VALUE) {
            aVar.e(j11);
        }
        this.f91110a = aVar.a();
    }

    @Deprecated
    public static h0 f(String str, LocationRequest locationRequest) {
        return new h0(locationRequest, null, false, false, false, false, null, Long.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h0) {
            return kq.p.a(this.f91110a, ((h0) obj).f91110a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f91110a.hashCode();
    }

    public final String toString() {
        return this.f91110a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 1, this.f91110a, i11, false);
        lq.b.b(parcel, iA);
    }
}
