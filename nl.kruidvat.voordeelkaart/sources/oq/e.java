package oq;

import android.os.Parcelable;
import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class e implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ e f58486a = new e();

    private /* synthetic */ e() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        hq.c cVar = (hq.c) obj2;
        hq.c cVar2 = (hq.c) obj;
        Parcelable.Creator<a> creator = a.CREATOR;
        return !cVar2.g().equals(cVar.g()) ? cVar2.g().compareTo(cVar.g()) : Long.compare(cVar2.i(), cVar.i());
    }
}
