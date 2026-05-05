package kq;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class y0 extends xq.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f45456b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(c cVar, Looper looper) {
        super(looper);
        Objects.requireNonNull(cVar);
        this.f45456b = cVar;
    }

    private static final void a(Message message) {
        z0 z0Var = (z0) message.obj;
        if (z0Var != null) {
            z0Var.c();
        }
    }

    private static final boolean b(Message message) {
        int i11 = message.what;
        return i11 == 2 || i11 == 1 || i11 == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        c cVar = this.f45456b;
        if (cVar.N.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i11 = message.what;
        if ((i11 == 1 || i11 == 7 || ((i11 == 4 && !cVar.t()) || message.what == 5)) && !cVar.b()) {
            a(message);
            return;
        }
        int i12 = message.what;
        if (i12 == 4) {
            cVar.h0(new ConnectionResult(message.arg2));
            if (cVar.a0() && !cVar.i0()) {
                cVar.X(3, null);
                return;
            }
            ConnectionResult connectionResultG0 = cVar.g0() != null ? cVar.g0() : new ConnectionResult(8);
            cVar.f45311p.a(connectionResultG0);
            cVar.L(connectionResultG0);
            return;
        }
        if (i12 == 5) {
            ConnectionResult connectionResultG02 = cVar.g0() != null ? cVar.g0() : new ConnectionResult(8);
            cVar.f45311p.a(connectionResultG02);
            cVar.L(connectionResultG02);
            return;
        }
        if (i12 == 3) {
            Object obj = message.obj;
            ConnectionResult connectionResult = new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            cVar.f45311p.a(connectionResult);
            cVar.L(connectionResult);
            return;
        }
        if (i12 == 6) {
            cVar.X(5, null);
            if (cVar.e0() != null) {
                cVar.e0().A(message.arg2);
            }
            cVar.M(message.arg2);
            cVar.Y(5, 1, null);
            return;
        }
        if (i12 == 2 && !cVar.l()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((z0) message.obj).b();
            return;
        }
        int i13 = message.what;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i13).length() + 34);
        sb2.append("Don't know how to handle message: ");
        sb2.append(i13);
        Log.wtf("GmsClient", sb2.toString(), new Exception());
    }
}
