package jq;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import jq.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class t<A extends a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j.a f42646a;

    protected t(@NonNull j.a<L> aVar) {
        this.f42646a = aVar;
    }

    @NonNull
    public j.a<L> a() {
        return this.f42646a;
    }

    protected abstract void b(@NonNull A a11, @NonNull sr.k<Boolean> kVar) throws RemoteException;
}
