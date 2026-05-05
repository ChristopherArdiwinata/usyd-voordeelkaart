package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
import tr.d;
import tr.f;
import tr.g;
import tr.w;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class MaskedWallet extends lq.a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<MaskedWallet> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f16979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f16980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String[] f16981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f16982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    w f16983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    w f16984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    f[] f16985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    g[] f16986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    UserAddress f16987i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    UserAddress f16988j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    d[] f16989k;

    private MaskedWallet() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f16979a, false);
        lq.b.u(parcel, 3, this.f16980b, false);
        lq.b.v(parcel, 4, this.f16981c, false);
        lq.b.u(parcel, 5, this.f16982d, false);
        lq.b.t(parcel, 6, this.f16983e, i11, false);
        lq.b.t(parcel, 7, this.f16984f, i11, false);
        lq.b.x(parcel, 8, this.f16985g, i11, false);
        lq.b.x(parcel, 9, this.f16986h, i11, false);
        lq.b.t(parcel, 10, this.f16987i, i11, false);
        lq.b.t(parcel, 11, this.f16988j, i11, false);
        lq.b.x(parcel, 12, this.f16989k, i11, false);
        lq.b.b(parcel, iA);
    }

    MaskedWallet(String str, String str2, String[] strArr, String str3, w wVar, w wVar2, f[] fVarArr, g[] gVarArr, UserAddress userAddress, UserAddress userAddress2, d[] dVarArr) {
        this.f16979a = str;
        this.f16980b = str2;
        this.f16981c = strArr;
        this.f16982d = str3;
        this.f16983e = wVar;
        this.f16984f = wVar2;
        this.f16985g = fVarArr;
        this.f16986h = gVarArr;
        this.f16987i = userAddress;
        this.f16988j = userAddress2;
        this.f16989k = dVarArr;
    }
}
