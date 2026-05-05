package tr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends lq.a {

    @NonNull
    public static final Parcelable.Creator<c> CREATOR = new o0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList f74061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f74062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f74063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f74064d;

    private c() {
        this.f74062b = true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.p(parcel, 1, this.f74061a, false);
        lq.b.c(parcel, 2, this.f74062b);
        lq.b.c(parcel, 3, this.f74063c);
        lq.b.n(parcel, 4, this.f74064d);
        lq.b.b(parcel, iA);
    }

    c(ArrayList arrayList, boolean z11, boolean z12, int i11) {
        this.f74061a = arrayList;
        this.f74062b = z11;
        this.f74063c = z12;
        this.f74064d = i11;
    }
}
