package is;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.internal.z;
import ns.b;
import xr.c;

/* JADX INFO: compiled from: ElevationOverlayProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f40052f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f40053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f40054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f40055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f40056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f40057e;

    public a(@NonNull Context context) {
        this(b.b(context, c.f87854o, false), gs.a.b(context, c.f87853n, 0), gs.a.b(context, c.f87852m, 0), gs.a.b(context, c.f87848k, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean g(int i11) {
        return e7.c.k(i11, 255) == this.f40056d;
    }

    public float a(float f11) {
        if (this.f40057e <= 0.0f || f11 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f11 / r0)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i11, float f11) {
        int i12;
        float fA = a(f11);
        int iAlpha = Color.alpha(i11);
        int iJ = gs.a.j(e7.c.k(i11, 255), this.f40054b, fA);
        if (fA > 0.0f && (i12 = this.f40055c) != 0) {
            iJ = gs.a.i(iJ, e7.c.k(i12, f40052f));
        }
        return e7.c.k(iJ, iAlpha);
    }

    public int c(int i11, float f11) {
        return (this.f40053a && g(i11)) ? b(i11, f11) : i11;
    }

    public int d(float f11) {
        return c(this.f40056d, f11);
    }

    public float e(@NonNull View view) {
        return z.j(view);
    }

    public boolean f() {
        return this.f40053a;
    }

    public a(boolean z11, int i11, int i12, int i13, float f11) {
        this.f40053a = z11;
        this.f40054b = i11;
        this.f40055c = i12;
        this.f40056d = i13;
        this.f40057e = f11;
    }
}
