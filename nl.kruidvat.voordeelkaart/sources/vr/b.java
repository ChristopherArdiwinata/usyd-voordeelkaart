package vr;

import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import sr.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<T> extends d<T, a<T>> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // vr.d
    @NonNull
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public a<T> f(@NonNull j<T> jVar) {
        if (jVar.p()) {
            return new a<>(jVar.l(), Status.f15050f);
        }
        if (jVar.n()) {
            return new a<>(new Status(16, "The task has been canceled."));
        }
        Status status = this.f81534a;
        return status != null ? new a<>(status) : new a<>(Status.f15052h);
    }

    @NonNull
    public a<T> h(int i11, Intent intent) {
        if (i11 != -1) {
            return i11 != 0 ? new a<>(null, Status.f15052h) : new a<>(null, Status.f15054j);
        }
        T tI = intent != null ? i(intent) : null;
        return tI != null ? new a<>(tI, Status.f15050f) : new a<>(null, Status.f15052h);
    }

    protected abstract T i(@NonNull Intent intent);
}
