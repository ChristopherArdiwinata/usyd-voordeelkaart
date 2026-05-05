package nq;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class g extends lq.a {

    @NonNull
    public static final Parcelable.Creator<g> CREATOR = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f55011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f55012b;

    public g(int i11) {
        this(i11, false);
    }

    public int f() {
        return this.f55011a;
    }

    public final boolean g() {
        return this.f55012b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, f());
        lq.b.c(parcel, 2, this.f55012b);
        lq.b.b(parcel, iA);
    }

    public g(int i11, boolean z11) {
        this.f55011a = i11;
        this.f55012b = z11;
    }
}
