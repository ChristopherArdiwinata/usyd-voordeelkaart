package es;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import es.d;

/* JADX INFO: compiled from: CircularRevealHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f26706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final View f26707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final Path f26708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final Paint f26709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final Paint f26710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d.e f26711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f26712g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f26713h;

    /* JADX INFO: compiled from: CircularRevealHelper.java */
    public interface a {
        void c(Canvas canvas);

        boolean d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(a aVar) {
        this.f26706a = aVar;
        View view = (View) aVar;
        this.f26707b = view;
        view.setWillNotDraw(false);
        this.f26708c = new Path();
        this.f26709d = new Paint(7);
        Paint paint = new Paint(1);
        this.f26710e = paint;
        paint.setColor(0);
    }

    private void d(@NonNull Canvas canvas) {
        if (o()) {
            Rect bounds = this.f26712g.getBounds();
            float fWidth = this.f26711f.f26718a - (bounds.width() / 2.0f);
            float fHeight = this.f26711f.f26719b - (bounds.height() / 2.0f);
            canvas.translate(fWidth, fHeight);
            this.f26712g.draw(canvas);
            canvas.translate(-fWidth, -fHeight);
        }
    }

    private float g(@NonNull d.e eVar) {
        return ks.a.c(eVar.f26718a, eVar.f26719b, 0.0f, 0.0f, this.f26707b.getWidth(), this.f26707b.getHeight());
    }

    private void i() {
        this.f26707b.invalidate();
    }

    private boolean n() {
        d.e eVar = this.f26711f;
        return !(eVar == null || eVar.a());
    }

    private boolean o() {
        return (this.f26713h || this.f26712g == null || this.f26711f == null) ? false : true;
    }

    private boolean p() {
        return (this.f26713h || Color.alpha(this.f26710e.getColor()) == 0) ? false : true;
    }

    public void c(@NonNull Canvas canvas) {
        Canvas canvas2;
        if (n()) {
            this.f26706a.c(canvas);
            if (p()) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, this.f26707b.getWidth(), this.f26707b.getHeight(), this.f26710e);
            } else {
                canvas2 = canvas;
            }
        } else {
            canvas2 = canvas;
            this.f26706a.c(canvas2);
            if (p()) {
                canvas2.drawRect(0.0f, 0.0f, this.f26707b.getWidth(), this.f26707b.getHeight(), this.f26710e);
            }
        }
        d(canvas2);
    }

    public Drawable e() {
        return this.f26712g;
    }

    public int f() {
        return this.f26710e.getColor();
    }

    public d.e h() {
        d.e eVar = this.f26711f;
        if (eVar == null) {
            return null;
        }
        d.e eVar2 = new d.e(eVar);
        if (eVar2.a()) {
            eVar2.f26720c = g(eVar2);
        }
        return eVar2;
    }

    public boolean j() {
        return this.f26706a.d() && !n();
    }

    public void k(Drawable drawable) {
        this.f26712g = drawable;
        this.f26707b.invalidate();
    }

    public void l(int i11) {
        this.f26710e.setColor(i11);
        this.f26707b.invalidate();
    }

    public void m(d.e eVar) {
        if (eVar == null) {
            this.f26711f = null;
        } else {
            d.e eVar2 = this.f26711f;
            if (eVar2 == null) {
                this.f26711f = new d.e(eVar);
            } else {
                eVar2.c(eVar);
            }
            if (ks.a.d(eVar.f26720c, g(eVar), 1.0E-4f)) {
                this.f26711f.f26720c = Float.MAX_VALUE;
            }
        }
        i();
    }

    public void a() {
    }

    public void b() {
    }
}
