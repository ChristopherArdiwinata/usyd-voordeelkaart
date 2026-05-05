package cr;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class sb implements pb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f22398a;

    public sb(Context context, rb rbVar) {
        ArrayList arrayList = new ArrayList();
        this.f22398a = arrayList;
        if (rbVar.c()) {
            arrayList.add(new cc(context, rbVar));
        }
    }

    @Override // cr.pb
    public final void a(ob obVar) {
        Iterator it = this.f22398a.iterator();
        while (it.hasNext()) {
            ((pb) it.next()).a(obVar);
        }
    }
}
