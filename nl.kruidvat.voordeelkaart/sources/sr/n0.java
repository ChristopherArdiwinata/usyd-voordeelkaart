package sr;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class n0 implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Collection f69345a;

    n0(Collection collection) {
        this.f69345a = collection;
    }

    @Override // sr.c
    public final /* bridge */ /* synthetic */ Object a(@NonNull j jVar) throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f69345a);
        return m.f(arrayList);
    }
}
