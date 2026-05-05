package jq;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class a1 extends p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final sr.k f42508b;

    public a1(int i11, sr.k kVar) {
        super(i11);
        this.f42508b = kVar;
    }

    @Override // jq.e1
    public final void a(@NonNull Status status) {
        this.f42508b.d(new ApiException(status));
    }

    @Override // jq.e1
    public final void b(@NonNull Exception exc) {
        this.f42508b.d(exc);
    }

    @Override // jq.e1
    public final void d(d0 d0Var) throws DeadObjectException {
        try {
            i(d0Var);
        } catch (DeadObjectException e11) {
            a(e1.e(e11));
            throw e11;
        } catch (RemoteException e12) {
            a(e1.e(e12));
        } catch (RuntimeException e13) {
            this.f42508b.d(e13);
        }
    }

    protected abstract void i(d0 d0Var) throws RemoteException;
}
