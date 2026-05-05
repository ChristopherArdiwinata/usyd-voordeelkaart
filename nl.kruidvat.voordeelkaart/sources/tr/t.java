package tr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends lq.a {

    @NonNull
    public static final Parcelable.Creator<t> CREATOR = new g0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList f74156a;

    private t() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.w(parcel, 1, this.f74156a, false);
        lq.b.b(parcel, iA);
    }

    t(ArrayList arrayList) {
        this.f74156a = arrayList;
    }
}
