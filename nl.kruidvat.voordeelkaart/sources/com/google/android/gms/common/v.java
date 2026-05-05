package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import kq.q1;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends lq.a {
    public static final Parcelable.Creator<v> CREATOR = new w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f15163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f15164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f15165d;

    v(String str, n nVar, boolean z11, boolean z12) {
        this.f15162a = str;
        this.f15163b = nVar;
        this.f15164c = z11;
        this.f15165d = z12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        String str = this.f15162a;
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, str, false);
        n nVar = this.f15163b;
        if (nVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            nVar = null;
        }
        lq.b.m(parcel, 2, nVar, false);
        lq.b.c(parcel, 3, this.f15164c);
        lq.b.c(parcel, 4, this.f15165d);
        lq.b.b(parcel, iA);
    }

    v(String str, IBinder iBinder, boolean z11, boolean z12) {
        this.f15162a = str;
        o oVar = null;
        if (iBinder != null) {
            try {
                sq.b bVarG = q1.A(iBinder).g();
                byte[] bArr = bVarG == null ? null : (byte[]) sq.d.C(bVarG);
                if (bArr != null) {
                    oVar = new o(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e11) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e11);
            }
        }
        this.f15163b = oVar;
        this.f15164c = z11;
        this.f15165d = z12;
    }
}
