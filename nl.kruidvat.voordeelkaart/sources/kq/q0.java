package kq;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class q0 extends z0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f45432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f45433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ c f45434f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected q0(c cVar, int i11, Bundle bundle) {
        super(cVar, Boolean.TRUE);
        Objects.requireNonNull(cVar);
        this.f45434f = cVar;
        this.f45432d = i11;
        this.f45433e = bundle;
    }

    @Override // kq.z0
    protected final /* bridge */ /* synthetic */ void a(Object obj) {
        int i11 = this.f45432d;
        if (i11 != 0) {
            this.f45434f.X(1, null);
            Bundle bundle = this.f45433e;
            f(new ConnectionResult(i11, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (e()) {
                return;
            }
            this.f45434f.X(1, null);
            f(new ConnectionResult(8, null));
        }
    }

    protected abstract boolean e();

    protected abstract void f(ConnectionResult connectionResult);
}
