package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
import tr.d;
import tr.e0;
import tr.k;
import tr.w;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class FullWallet extends lq.a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<FullWallet> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f16968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f16969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    e0 f16970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f16971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    w f16972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    w f16973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String[] f16974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    UserAddress f16975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    UserAddress f16976i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    d[] f16977j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    k f16978k;

    private FullWallet() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f16968a, false);
        lq.b.u(parcel, 3, this.f16969b, false);
        lq.b.t(parcel, 4, this.f16970c, i11, false);
        lq.b.u(parcel, 5, this.f16971d, false);
        lq.b.t(parcel, 6, this.f16972e, i11, false);
        lq.b.t(parcel, 7, this.f16973f, i11, false);
        lq.b.v(parcel, 8, this.f16974g, false);
        lq.b.t(parcel, 9, this.f16975h, i11, false);
        lq.b.t(parcel, 10, this.f16976i, i11, false);
        lq.b.x(parcel, 11, this.f16977j, i11, false);
        lq.b.t(parcel, 12, this.f16978k, i11, false);
        lq.b.b(parcel, iA);
    }

    FullWallet(String str, String str2, e0 e0Var, String str3, w wVar, w wVar2, String[] strArr, UserAddress userAddress, UserAddress userAddress2, d[] dVarArr, k kVar) {
        this.f16968a = str;
        this.f16969b = str2;
        this.f16970c = e0Var;
        this.f16971d = str3;
        this.f16972e = wVar;
        this.f16973f = wVar2;
        this.f16974g = strArr;
        this.f16975h = userAddress;
        this.f16976i = userAddress2;
        this.f16977j = dVarArr;
        this.f16978k = kVar;
    }
}
