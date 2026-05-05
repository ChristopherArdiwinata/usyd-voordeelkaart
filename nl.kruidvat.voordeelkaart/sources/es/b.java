package es;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import es.d;

/* JADX INFO: compiled from: CircularRevealFrameLayout.java */
/* JADX INFO: loaded from: classes4.dex */
public class b extends FrameLayout implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final c f26705a;

    public b(@NonNull Context context) {
        this(context, null);
    }

    @Override // es.d
    public void a() {
        this.f26705a.a();
    }

    @Override // es.d
    public void b() {
        this.f26705a.b();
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
    public void draw(@NonNull Canvas canvas) {
        c cVar = this.f26705a;
        if (cVar != null) {
            cVar.c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.f26705a.e();
    }

    @Override // es.d
    public int getCircularRevealScrimColor() {
        return this.f26705a.f();
    }

    @Override // es.d
    public d.e getRevealInfo() {
        return this.f26705a.h();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        c cVar = this.f26705a;
        return cVar != null ? cVar.j() : super.isOpaque();
    }

    @Override // es.d
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f26705a.k(drawable);
    }

    @Override // es.d
    public void setCircularRevealScrimColor(int i11) {
        this.f26705a.l(i11);
    }

    @Override // es.d
    public void setRevealInfo(d.e eVar) {
        this.f26705a.m(eVar);
    }

    public b(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26705a = new c(this);
    }
}
