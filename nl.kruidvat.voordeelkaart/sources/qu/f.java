package qu;

import android.os.Bundle;
import androidx.annotation.NonNull;
import pu.g;

/* JADX INFO: compiled from: UnavailableAnalyticsEventLogger.java */
/* JADX INFO: loaded from: classes4.dex */
public class f implements a {
    @Override // qu.a
    public void a(@NonNull String str, Bundle bundle) {
        g.f().b("Skipping logging Crashlytics event to Firebase, no Firebase Analytics");
    }
}
