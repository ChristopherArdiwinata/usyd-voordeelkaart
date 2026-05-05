package br;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class gk implements dk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f10787a;

    public gk(Context context, fk fkVar) {
        ArrayList arrayList = new ArrayList();
        this.f10787a = arrayList;
        if (fkVar.c()) {
            arrayList.add(new vk(context, fkVar));
        }
    }

    @Override // br.dk
    public final void a(ck ckVar) {
        Iterator it = this.f10787a.iterator();
        while (it.hasNext()) {
            ((dk) it.next()).a(ckVar);
        }
    }
}
