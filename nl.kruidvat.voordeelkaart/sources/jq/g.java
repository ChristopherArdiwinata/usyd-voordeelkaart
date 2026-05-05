package jq;

import android.app.Activity;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f42568a;

    public g(@NonNull Activity activity) {
        kq.q.m(activity, "Activity must not be null");
        this.f42568a = activity;
    }

    public final boolean a() {
        return this.f42568a instanceof androidx.fragment.app.u;
    }

    public final boolean b() {
        return this.f42568a instanceof Activity;
    }

    @NonNull
    public final Activity c() {
        return (Activity) this.f42568a;
    }

    @NonNull
    public final androidx.fragment.app.u d() {
        return (androidx.fragment.app.u) this.f42568a;
    }
}
