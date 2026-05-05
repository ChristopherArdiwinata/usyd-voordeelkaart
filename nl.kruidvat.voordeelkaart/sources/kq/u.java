package kq;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class u extends lq.a {

    @NonNull
    public static final Parcelable.Creator<u> CREATOR = new z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f45446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f45447b;

    public u(int i11, List list) {
        this.f45446a = i11;
        this.f45447b = list;
    }

    public final int f() {
        return this.f45446a;
    }

    public final List g() {
        return this.f45447b;
    }

    public final void i(@NonNull o oVar) {
        if (this.f45447b == null) {
            this.f45447b = new ArrayList();
        }
        this.f45447b.add(oVar);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, this.f45446a);
        lq.b.y(parcel, 2, this.f45447b, false);
        lq.b.b(parcel, iA);
    }
}
