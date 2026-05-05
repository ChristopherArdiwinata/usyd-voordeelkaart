package xs;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes4.dex */
final class k extends j {
    k(l lVar, sr.k kVar, String str) {
        super(lVar, new ys.i("OnRequestInstallCallback"), kVar);
    }

    @Override // xs.j, ys.h
    public final void B(Bundle bundle) throws RemoteException {
        super.B(bundle);
        this.f88311f.e(new d((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
