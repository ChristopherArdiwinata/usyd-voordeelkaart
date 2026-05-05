package fs;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import es.c;
import es.d;

/* JADX INFO: compiled from: CircularRevealCardView.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends com.google.android.material.card.a implements d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final c f30639r;

    public a(Context context) {
        this(context, null);
    }

    @Override // es.d
    public void a() {
        this.f30639r.a();
    }

    @Override // es.d
    public void b() {
        this.f30639r.b();
    }

    @Override // es.c.a
    public void c(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // es.c.a
    public boolean d() {
        return super.isOpaque();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        c cVar = this.f30639r;
        if (cVar != null) {
            cVar.c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.f30639r.e();
    }

    @Override // es.d
    public int getCircularRevealScrimColor() {
        return this.f30639r.f();
    }

    @Override // es.d
    public d.e getRevealInfo() {
        return this.f30639r.h();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        c cVar = this.f30639r;
        return cVar != null ? cVar.j() : super.isOpaque();
    }

    @Override // es.d
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f30639r.k(drawable);
    }

    @Override // es.d
    public void setCircularRevealScrimColor(int i11) {
        this.f30639r.l(i11);
    }

    @Override // es.d
    public void setRevealInfo(d.e eVar) {
        this.f30639r.m(eVar);
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30639r = new c(this);
    }
}
