package mr;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.measurement.internal.p5;
import com.google.android.gms.measurement.internal.w6;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f50008a;

    public n(m mVar) {
        kq.q.l(mVar);
        this.f50008a = mVar;
    }

    public final void a(Context context, Intent intent) {
        w6 w6VarO = w6.O(context, null, null);
        p5 p5VarA = w6VarO.a();
        if (intent == null) {
            p5VarA.r().a("Receiver called with null intent");
            return;
        }
        w6VarO.c();
        String action = intent.getAction();
        p5VarA.w().b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                p5VarA.r().a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            p5VarA.w().a("Starting wakeful intent.");
            this.f50008a.a(context, className);
        }
    }
}
