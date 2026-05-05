package sq;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f69308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Intent f69309b;

    h(Context context, Intent intent) {
        this.f69308a = context;
        this.f69309b = intent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.f69308a.startActivity(this.f69309b);
        } catch (ActivityNotFoundException e11) {
            Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e11);
        }
    }
}
