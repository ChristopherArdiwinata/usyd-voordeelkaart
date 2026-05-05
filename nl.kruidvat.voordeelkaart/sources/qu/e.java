package qu;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CrashlyticsOriginAnalyticsEventLogger.java */
/* JADX INFO: loaded from: classes4.dex */
public class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final cu.a f63786a;

    public e(@NonNull cu.a aVar) {
        this.f63786a = aVar;
    }

    @Override // qu.a
    public void a(@NonNull String str, Bundle bundle) {
        this.f63786a.b("clx", str, bundle);
    }
}
