package gq;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes4.dex */
final class i extends wq.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f32942b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(c cVar, Looper looper) {
        super(looper);
        this.f32942b = cVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        c.g(this.f32942b, message);
    }
}
