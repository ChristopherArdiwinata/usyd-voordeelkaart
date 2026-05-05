package ar;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f9029a;

    public j0(Context context, i0 i0Var) {
        ArrayList arrayList = new ArrayList();
        this.f9029a = arrayList;
        if (i0Var.c()) {
            arrayList.add(new r0(context, i0Var));
        }
    }
}
