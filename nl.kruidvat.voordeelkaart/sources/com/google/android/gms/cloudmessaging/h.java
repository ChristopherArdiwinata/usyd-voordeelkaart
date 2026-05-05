package com.google.android.gms.cloudmessaging;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes4.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Messenger f15013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gq.l f15014b;

    h(IBinder iBinder) throws RemoteException {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f15013a = new Messenger(iBinder);
            this.f15014b = null;
        } else {
            if (!Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
                Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
                throw new RemoteException();
            }
            this.f15014b = new gq.l(iBinder);
            this.f15013a = null;
        }
    }

    final void a(Message message) throws RemoteException {
        Messenger messenger = this.f15013a;
        if (messenger != null) {
            messenger.send(message);
            return;
        }
        gq.l lVar = this.f15014b;
        if (lVar == null) {
            throw new IllegalStateException("Both messengers are null");
        }
        lVar.e(message);
    }
}
