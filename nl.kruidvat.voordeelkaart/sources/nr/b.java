package nr;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-pay@@16.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final a.g f55075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final a.g f55076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final a.AbstractC0243a f55077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final a.AbstractC0243a f55078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public static final com.google.android.gms.common.api.a f55079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public static final com.google.android.gms.common.api.a f55080f;

    static {
        a.g gVar = new a.g();
        f55075a = gVar;
        a.g gVar2 = new a.g();
        f55076b = gVar2;
        d0 d0Var = new d0();
        f55077c = d0Var;
        e0 e0Var = new e0();
        f55078d = e0Var;
        f55079e = new com.google.android.gms.common.api.a("Pay.API", d0Var, gVar);
        f55080f = new com.google.android.gms.common.api.a("Pay.THIRD_PARTY_API", e0Var, gVar2);
    }

    @NonNull
    public static c a(@NonNull Activity activity) {
        return new dr.l(activity);
    }
}
