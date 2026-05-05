package mr;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 extends lq.a {
    public static final Parcelable.Creator<e0> CREATOR = new f0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f50004a;

    e0(List list) {
        this.f50004a = list;
    }

    public static e0 f(b0... b0VarArr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(b0VarArr[0].zza()));
        return new e0(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        List list = this.f50004a;
        int iA = lq.b.a(parcel);
        lq.b.p(parcel, 1, list, false);
        lq.b.b(parcel, iA);
    }
}
