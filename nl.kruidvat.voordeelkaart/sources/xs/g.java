package xs;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f88306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f88307b = new Handler(Looper.getMainLooper());

    g(l lVar) {
        this.f88306a = lVar;
    }

    @Override // xs.b
    @NonNull
    public final sr.j<a> a() {
        return this.f88306a.a();
    }

    @Override // xs.b
    @NonNull
    public final sr.j<Void> b(@NonNull Activity activity, @NonNull a aVar) {
        if (aVar.e()) {
            return sr.m.f(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", aVar.a());
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        sr.k kVar = new sr.k();
        intent.putExtra("result_receiver", new f(this, this.f88307b, kVar));
        activity.startActivity(intent);
        return kVar.a();
    }
}
