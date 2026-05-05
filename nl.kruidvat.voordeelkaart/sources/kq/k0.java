package kq;

import android.content.Context;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseIntArray f45395a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.gms.common.b f45396b;

    public k0(@NonNull com.google.android.gms.common.b bVar) {
        q.l(bVar);
        this.f45396b = bVar;
    }

    public final int a(@NonNull Context context, @NonNull a.f fVar) {
        q.l(context);
        q.l(fVar);
        int iH = 0;
        if (!fVar.e()) {
            return 0;
        }
        int iM = fVar.m();
        int iB = b(context, iM);
        if (iB != -1) {
            return iB;
        }
        SparseIntArray sparseIntArray = this.f45395a;
        synchronized (sparseIntArray) {
            int i11 = 0;
            while (true) {
                try {
                    if (i11 >= sparseIntArray.size()) {
                        iH = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray.keyAt(i11);
                    if (iKeyAt > iM && sparseIntArray.get(iKeyAt) == 0) {
                        break;
                    }
                    i11++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (iH == -1) {
                iH = this.f45396b.h(context, iM);
            }
            sparseIntArray.put(iM, iH);
        }
        return iH;
    }

    public final int b(Context context, int i11) {
        int i12;
        SparseIntArray sparseIntArray = this.f45395a;
        synchronized (sparseIntArray) {
            i12 = sparseIntArray.get(i11, -1);
        }
        return i12;
    }

    public final void c() {
        SparseIntArray sparseIntArray = this.f45395a;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
    }
}
