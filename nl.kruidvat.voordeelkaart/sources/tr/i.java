package tr;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.identity.intents.model.UserAddress;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends lq.a {

    @NonNull
    public static final Parcelable.Creator<i> CREATOR = new x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f74106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    b f74107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    UserAddress f74108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    k f74109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f74110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Bundle f74111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f74112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Bundle f74113h;

    private i() {
    }

    public static i f(@NonNull Intent intent) {
        return (i) lq.d.b(intent, "com.google.android.gms.wallet.PaymentData", CREATOR);
    }

    @NonNull
    public String g() {
        return this.f74112g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, this.f74106a, false);
        lq.b.t(parcel, 2, this.f74107b, i11, false);
        lq.b.t(parcel, 3, this.f74108c, i11, false);
        lq.b.t(parcel, 4, this.f74109d, i11, false);
        lq.b.u(parcel, 5, this.f74110e, false);
        lq.b.e(parcel, 6, this.f74111f, false);
        lq.b.u(parcel, 7, this.f74112g, false);
        lq.b.e(parcel, 8, this.f74113h, false);
        lq.b.b(parcel, iA);
    }

    i(String str, b bVar, UserAddress userAddress, k kVar, String str2, Bundle bundle, String str3, Bundle bundle2) {
        this.f74106a = str;
        this.f74107b = bVar;
        this.f74108c = userAddress;
        this.f74109d = kVar;
        this.f74110e = str2;
        this.f74111f = bundle;
        this.f74112g = str3;
        this.f74113h = bundle2;
    }
}
