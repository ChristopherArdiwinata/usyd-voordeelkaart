package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.google.android.material.progressindicator.b;

/* JADX INFO: compiled from: IndeterminateDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
public final class l<S extends b> extends i {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private j<S> f18080r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private k<ObjectAnimator> f18081x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f18082y;

    l(@NonNull Context context, @NonNull b bVar, @NonNull j<S> jVar, @NonNull k<ObjectAnimator> kVar) {
        super(context, bVar);
        B(jVar);
        A(kVar);
    }

    @NonNull
    static l<g> v(@NonNull Context context, @NonNull g gVar, @NonNull c cVar) {
        l<g> lVar = new l<>(context, gVar, cVar, gVar.f18034o == 1 ? new e(context, gVar) : new d(gVar));
        lVar.C(androidx.vectordrawable.graphics.drawable.g.b(context.getResources(), xr.f.f87924c, null));
        return lVar;
    }

    @NonNull
    static l<p> w(@NonNull Context context, @NonNull p pVar, @NonNull m mVar) {
        return new l<>(context, pVar, mVar, pVar.f18114o == 0 ? new n(pVar) : new o(context, pVar));
    }

    private boolean z() {
        ms.a aVar = this.f18045c;
        return aVar != null && aVar.a(this.f18043a.getContentResolver()) == 0.0f;
    }

    void A(@NonNull k<ObjectAnimator> kVar) {
        this.f18081x = kVar;
        kVar.e(this);
    }

    void B(@NonNull j<S> jVar) {
        this.f18080r = jVar;
    }

    public void C(Drawable drawable) {
        this.f18082y = drawable;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0109  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(@androidx.annotation.NonNull android.graphics.Canvas r15) {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.l.draw(android.graphics.Canvas):void");
    }

    @Override // com.google.android.material.progressindicator.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f18080r.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f18080r.f();
    }

    @Override // com.google.android.material.progressindicator.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.google.android.material.progressindicator.i, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.google.android.material.progressindicator.i
    public /* bridge */ /* synthetic */ boolean j() {
        return super.j();
    }

    @Override // com.google.android.material.progressindicator.i
    public /* bridge */ /* synthetic */ boolean l() {
        return super.l();
    }

    @Override // com.google.android.material.progressindicator.i
    public /* bridge */ /* synthetic */ boolean m() {
        return super.m();
    }

    @Override // com.google.android.material.progressindicator.i
    public /* bridge */ /* synthetic */ void o(@NonNull androidx.vectordrawable.graphics.drawable.b bVar) {
        super.o(bVar);
    }

    @Override // com.google.android.material.progressindicator.i
    public /* bridge */ /* synthetic */ boolean s(boolean z11, boolean z12, boolean z13) {
        return super.s(z11, z12, z13);
    }

    @Override // com.google.android.material.progressindicator.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i11) {
        super.setAlpha(i11);
    }

    @Override // com.google.android.material.progressindicator.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.google.android.material.progressindicator.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z11, boolean z12) {
        return super.setVisible(z11, z12);
    }

    @Override // com.google.android.material.progressindicator.i, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.i, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    @Override // com.google.android.material.progressindicator.i
    boolean t(boolean z11, boolean z12, boolean z13) {
        Drawable drawable;
        boolean zT = super.t(z11, z12, z13);
        if (z() && (drawable = this.f18082y) != null) {
            return drawable.setVisible(z11, z12);
        }
        if (!isRunning()) {
            this.f18081x.a();
        }
        if (!z11 || !z13) {
            return zT;
        }
        this.f18081x.g();
        return zT;
    }

    @Override // com.google.android.material.progressindicator.i
    public /* bridge */ /* synthetic */ boolean u(@NonNull androidx.vectordrawable.graphics.drawable.b bVar) {
        return super.u(bVar);
    }

    @NonNull
    k<ObjectAnimator> x() {
        return this.f18081x;
    }

    @NonNull
    j<S> y() {
        return this.f18080r;
    }
}
