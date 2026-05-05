package jq;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import jq.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class n<A extends a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f42604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final hq.c[] f42605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f42606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f42607d;

    protected n(@NonNull j<L> jVar, hq.c[] cVarArr, boolean z11, int i11) {
        this.f42604a = jVar;
        this.f42605b = cVarArr;
        this.f42606c = z11;
        this.f42607d = i11;
    }

    public void a() {
        this.f42604a.a();
    }

    public j.a<L> b() {
        return this.f42604a.b();
    }

    public hq.c[] c() {
        return this.f42605b;
    }

    protected abstract void d(@NonNull A a11, @NonNull sr.k<Void> kVar) throws RemoteException;

    public final boolean e() {
        return this.f42606c;
    }

    public final int f() {
        return this.f42607d;
    }
}
