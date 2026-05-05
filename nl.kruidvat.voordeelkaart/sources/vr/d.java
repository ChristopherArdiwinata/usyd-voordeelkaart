package vr;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.view.result.contract.ActivityResultContract;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;
import f0.e;
import sr.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d<I, O> extends ActivityResultContract<j<I>, O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Status f81534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PendingIntent f81535b;

    @Override // androidx.view.result.contract.ActivityResultContract
    @NonNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(@NonNull Context context, @NonNull j<I> jVar) {
        return new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", new e.a(this.f81535b).a());
    }

    @Override // androidx.view.result.contract.ActivityResultContract
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public ActivityResultContract.a<O> b(@NonNull Context context, @NonNull j<I> jVar) {
        if (!jVar.o()) {
            throw new IllegalArgumentException("The task has to be executed before using this API to resolve its result.");
        }
        Exception excK = jVar.k();
        if (excK instanceof ApiException) {
            this.f81534a = ((ApiException) excK).a();
            if (excK instanceof ResolvableApiException) {
                this.f81535b = ((ResolvableApiException) excK).c();
            }
        }
        if (this.f81535b == null) {
            return new ActivityResultContract.a<>(f(jVar));
        }
        return null;
    }

    protected abstract O f(@NonNull j<I> jVar);
}
