package nq;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class b extends lq.a {

    @NonNull
    public static final Parcelable.Creator<b> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f55002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f55003b;

    public b(boolean z11, int i11) {
        this.f55002a = z11;
        this.f55003b = i11;
    }

    public boolean f() {
        return this.f55002a;
    }

    public int g() {
        return this.f55003b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.c(parcel, 1, f());
        lq.b.n(parcel, 2, g());
        lq.b.b(parcel, iA);
    }
}
