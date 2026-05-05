package xs;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes4.dex */
final class f extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ sr.k f88305a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    f(g gVar, Handler handler, sr.k kVar) {
        super(handler);
        this.f88305a = kVar;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i11, Bundle bundle) {
        this.f88305a.e(null);
    }
}
