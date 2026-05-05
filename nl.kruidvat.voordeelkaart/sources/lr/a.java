package lr;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.u3;
import java.util.List;
import java.util.Map;
import mr.w;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u3 f48802a;

    /* JADX INFO: renamed from: lr.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
    public interface InterfaceC0714a extends w {
    }

    public a(u3 u3Var) {
        this.f48802a = u3Var;
    }

    public void a(@NonNull String str, String str2, Bundle bundle) {
        this.f48802a.x(str, str2, bundle);
    }

    @NonNull
    public List<Bundle> b(String str, String str2) {
        return this.f48802a.y(str, str2);
    }

    public int c(@NonNull String str) {
        return this.f48802a.e(str);
    }

    @NonNull
    public Map<String, Object> d(String str, String str2, boolean z11) {
        return this.f48802a.c(str, str2, z11);
    }

    public void e(@NonNull String str, @NonNull String str2, Bundle bundle) {
        this.f48802a.u(str, str2, bundle);
    }

    public void f(@NonNull InterfaceC0714a interfaceC0714a) {
        this.f48802a.s(interfaceC0714a);
    }

    public void g(@NonNull Bundle bundle) {
        this.f48802a.w(bundle);
    }

    public void h(@NonNull String str, @NonNull String str2, @NonNull Object obj) {
        this.f48802a.v(str, str2, obj, true);
    }

    public final void i(boolean z11) {
        this.f48802a.f(z11);
    }
}
