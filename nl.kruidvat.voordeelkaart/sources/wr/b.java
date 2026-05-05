package wr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends lq.a {

    @NonNull
    public static final Parcelable.Creator<b> CREATOR = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    String f84629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    String f84630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList f84631c;

    b(String str, String str2, ArrayList arrayList) {
        this.f84629a = str;
        this.f84630b = str2;
        this.f84631c = arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 2, this.f84629a, false);
        lq.b.u(parcel, 3, this.f84630b, false);
        lq.b.y(parcel, 4, this.f84631c, false);
        lq.b.b(parcel, iA);
    }
}
