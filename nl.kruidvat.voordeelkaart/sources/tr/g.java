package tr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.wallet.wobs.CommonWalletObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends lq.a {

    @NonNull
    public static final Parcelable.Creator<g> CREATOR = new u0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f74101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f74102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f74103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    CommonWalletObject f74104d;

    g() {
        this.f74101a = 3;
    }

    public int f() {
        return this.f74101a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, f());
        lq.b.u(parcel, 2, this.f74102b, false);
        lq.b.u(parcel, 3, this.f74103c, false);
        lq.b.t(parcel, 4, this.f74104d, i11, false);
        lq.b.b(parcel, iA);
    }

    g(int i11, String str, String str2, CommonWalletObject commonWalletObject) {
        this.f74101a = i11;
        this.f74103c = str2;
        if (i11 >= 3) {
            this.f74104d = commonWalletObject;
            return;
        }
        com.google.android.gms.wallet.wobs.a aVarF = CommonWalletObject.f();
        aVarF.a(str);
        this.f74104d = aVarF.b();
    }
}
