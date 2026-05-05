package tr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.identity.intents.model.UserAddress;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends lq.a {

    @NonNull
    public static final Parcelable.Creator<b> CREATOR = new n0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f74056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f74057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f74058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f74059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    UserAddress f74060e;

    private b() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, this.f74056a, false);
        lq.b.u(parcel, 2, this.f74057b, false);
        lq.b.u(parcel, 3, this.f74058c, false);
        lq.b.n(parcel, 4, this.f74059d);
        lq.b.t(parcel, 5, this.f74060e, i11, false);
        lq.b.b(parcel, iA);
    }

    b(String str, String str2, String str3, int i11, UserAddress userAddress) {
        this.f74056a = str;
        this.f74057b = str2;
        this.f74058c = str3;
        this.f74059d = i11;
        this.f74060e = userAddress;
    }
}
