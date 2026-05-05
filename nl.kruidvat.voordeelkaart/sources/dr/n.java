package dr;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f24443a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f24444f;

    public n(Activity activity, int i11) {
        this.f24443a = new WeakReference(activity);
        this.f24444f = i11;
    }

    @Override // dr.m, dr.h
    public final void n2(Status status) {
        Activity activity = (Activity) this.f24443a.get();
        if (activity == null) {
            Log.d("PayClientImpl", "Ignoring onPendingIntent, Activity is gone");
            return;
        }
        if (status.y()) {
            try {
                status.C(activity, this.f24444f);
                return;
            } catch (IntentSender.SendIntentException e11) {
                Log.w("PayClientImpl", "Exception starting pending intent", e11);
            }
        }
        PendingIntent pendingIntentCreatePendingResult = activity.createPendingResult(this.f24444f, new Intent(), WXVideoFileObject.FILE_SIZE_LIMIT);
        if (pendingIntentCreatePendingResult == null) {
            Log.w("PayClientImpl", "Null pending result returned for onPendingIntent");
            return;
        }
        try {
            pendingIntentCreatePendingResult.send(status.A() ? -1 : status.i());
        } catch (PendingIntent.CanceledException e12) {
            Log.w("PayClientImpl", "Exception setting pending result", e12);
        }
    }
}
