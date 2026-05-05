package kq;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class k1 implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ l1 f45397a;

    /* synthetic */ k1(l1 l1Var, byte[] bArr) {
        Objects.requireNonNull(l1Var);
        this.f45397a = l1Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i11 = message.what;
        if (i11 == 0) {
            l1 l1Var = this.f45397a;
            synchronized (l1Var.f()) {
                try {
                    i1 i1Var = (i1) message.obj;
                    j1 j1Var = (j1) l1Var.f().get(i1Var);
                    if (j1Var != null && j1Var.g()) {
                        if (j1Var.d()) {
                            j1Var.a("GmsClientSupervisor");
                        }
                        l1Var.f().remove(i1Var);
                    }
                } finally {
                }
            }
            return true;
        }
        if (i11 != 1) {
            return false;
        }
        l1 l1Var2 = this.f45397a;
        synchronized (l1Var2.f()) {
            try {
                i1 i1Var2 = (i1) message.obj;
                j1 j1Var2 = (j1) l1Var2.f().get(i1Var2);
                if (j1Var2 != null && j1Var2.e() == 3) {
                    String strValueOf = String.valueOf(i1Var2);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 47);
                    sb2.append("Timeout waiting for ServiceConnection callback ");
                    sb2.append(strValueOf);
                    Log.e("GmsClientSupervisor", sb2.toString(), new Exception());
                    ComponentName componentNameI = j1Var2.i();
                    if (componentNameI == null) {
                        componentNameI = i1Var2.c();
                    }
                    if (componentNameI == null) {
                        String strB = i1Var2.b();
                        q.l(strB);
                        componentNameI = new ComponentName(strB, "unknown");
                    }
                    j1Var2.onServiceDisconnected(componentNameI);
                }
            } finally {
            }
        }
        return true;
    }
}
