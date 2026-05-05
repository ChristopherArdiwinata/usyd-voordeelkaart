package jq;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f2.a f42563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f2.a f42564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final sr.k f42565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f42566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f42567e;

    public final Set a() {
        return this.f42563a.keySet();
    }

    public final void b(b bVar, ConnectionResult connectionResult, String str) {
        f2.a aVar = this.f42563a;
        aVar.put(bVar, connectionResult);
        f2.a aVar2 = this.f42564b;
        aVar2.put(bVar, str);
        this.f42566d--;
        if (!connectionResult.A()) {
            this.f42567e = true;
        }
        if (this.f42566d == 0) {
            if (!this.f42567e) {
                this.f42565c.c(aVar2);
            } else {
                this.f42565c.b(new AvailabilityException(aVar));
            }
        }
    }
}
