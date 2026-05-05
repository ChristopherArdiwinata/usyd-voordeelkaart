package tr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends lq.a {

    @NonNull
    public static final Parcelable.Creator<d> CREATOR = new q0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f74066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f74067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f74068c;

    private d() {
    }

    public int f() {
        int i11 = this.f74068c;
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            return i11;
        }
        return 0;
    }

    @NonNull
    public String g() {
        return this.f74067b;
    }

    @NonNull
    public String i() {
        return this.f74066a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, i(), false);
        lq.b.u(parcel, 3, g(), false);
        lq.b.n(parcel, 4, f());
        lq.b.b(parcel, iA);
    }

    public d(@NonNull String str, @NonNull String str2, int i11) {
        this.f74066a = str;
        this.f74067b = str2;
        this.f74068c = i11;
    }
}
