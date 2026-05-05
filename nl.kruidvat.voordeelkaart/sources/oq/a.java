package oq;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class a extends lq.a {

    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Comparator f58479e = e.f58486a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f58480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f58481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f58482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f58483d;

    public a(@NonNull List list, boolean z11, String str, String str2) {
        kq.q.l(list);
        this.f58480a = list;
        this.f58481b = z11;
        this.f58482c = str;
        this.f58483d = str2;
    }

    @NonNull
    public static a f(@NonNull nq.f fVar) {
        return i(fVar.a(), true);
    }

    static a i(List list, boolean z11) {
        TreeSet treeSet = new TreeSet(f58479e);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((iq.b) it.next()).e());
        }
        return new a(new ArrayList(treeSet), z11, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f58481b == aVar.f58481b && kq.p.a(this.f58480a, aVar.f58480a) && kq.p.a(this.f58482c, aVar.f58482c) && kq.p.a(this.f58483d, aVar.f58483d);
    }

    @NonNull
    public List<hq.c> g() {
        return this.f58480a;
    }

    public final int hashCode() {
        return kq.p.b(Boolean.valueOf(this.f58481b), this.f58480a, this.f58482c, this.f58483d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.y(parcel, 1, g(), false);
        lq.b.c(parcel, 2, this.f58481b);
        lq.b.u(parcel, 3, this.f58482c, false);
        lq.b.u(parcel, 4, this.f58483d, false);
        lq.b.b(parcel, iA);
    }
}
