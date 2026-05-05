package vr;

import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import tr.i;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends b<i> {
    @Override // androidx.view.result.contract.ActivityResultContract
    @NonNull
    public final /* bridge */ /* synthetic */ Object c(int i11, Intent intent) {
        return h(i11, intent);
    }

    @Override // vr.b
    @NonNull
    public a<i> h(int i11, Intent intent) {
        if (i11 != 1) {
            return super.h(i11, intent);
        }
        Status statusA = tr.a.a(intent);
        if (statusA == null) {
            statusA = Status.f15052h;
        }
        return new a<>(statusA);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // vr.b
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public i i(@NonNull Intent intent) {
        return i.f(intent);
    }
}
