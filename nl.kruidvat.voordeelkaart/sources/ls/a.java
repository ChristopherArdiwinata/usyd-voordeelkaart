package ls;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: MaterialBackAnimationHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<V extends View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final TimeInterpolator f48803a = new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    protected final V f48804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f48805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f48806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f48807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.view.b f48808f;

    public a(@NonNull V v11) {
        this.f48804b = v11;
        Context context = v11.getContext();
        this.f48805c = j.f(context, xr.c.K, 300);
        this.f48806d = j.f(context, xr.c.O, 150);
        this.f48807e = j.f(context, xr.c.N, 100);
    }

    public float a(float f11) {
        return this.f48803a.getInterpolation(f11);
    }

    protected androidx.view.b b() {
        if (this.f48808f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        androidx.view.b bVar = this.f48808f;
        this.f48808f = null;
        return bVar;
    }

    public androidx.view.b c() {
        androidx.view.b bVar = this.f48808f;
        this.f48808f = null;
        return bVar;
    }

    protected void d(@NonNull androidx.view.b bVar) {
        this.f48808f = bVar;
    }

    protected androidx.view.b e(@NonNull androidx.view.b bVar) {
        if (this.f48808f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        androidx.view.b bVar2 = this.f48808f;
        this.f48808f = bVar;
        return bVar2;
    }
}
