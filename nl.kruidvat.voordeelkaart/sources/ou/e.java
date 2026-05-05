package ou;

import android.os.Bundle;
import androidx.annotation.NonNull;
import cu.a;
import java.util.Locale;

/* JADX INFO: compiled from: CrashlyticsAnalyticsListener.java */
/* JADX INFO: loaded from: classes4.dex */
class e implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private qu.b f59027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private qu.b f59028b;

    e() {
    }

    private static void b(qu.b bVar, @NonNull String str, @NonNull Bundle bundle) {
        if (bVar == null) {
            return;
        }
        bVar.onEvent(str, bundle);
    }

    private void c(@NonNull String str, @NonNull Bundle bundle) {
        b("clx".equals(bundle.getString("_o")) ? this.f59027a : this.f59028b, str, bundle);
    }

    @Override // cu.a.b
    public void a(int i11, Bundle bundle) {
        String string;
        pu.g.f().i(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i11), bundle));
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("params");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        c(string, bundle2);
    }

    public void d(qu.b bVar) {
        this.f59028b = bVar;
    }

    public void e(qu.b bVar) {
        this.f59027a = bVar;
    }
}
