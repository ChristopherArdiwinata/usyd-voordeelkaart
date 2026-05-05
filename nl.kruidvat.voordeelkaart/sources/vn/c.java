package vn;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.annotation.NonNull;
import com.adyen.threeds2.R;
import java.nio.ByteBuffer;
import java.util.List;
import jn.k;
import vn.g;

/* JADX INFO: compiled from: GifDrawable.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends Drawable implements g.b, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f81349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f81350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f81351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f81352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f81353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f81354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f81355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f81356h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f81357i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f81358j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<androidx.vectordrawable.graphics.drawable.b> f81359k;

    /* JADX INFO: compiled from: GifDrawable.java */
    static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g f81360a;

        a(g gVar) {
            this.f81360a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new c(this);
        }
    }

    public c(Context context, hn.a aVar, k<Bitmap> kVar, int i11, int i12, Bitmap bitmap) {
        this(new a(new g(com.bumptech.glide.b.c(context), aVar, i11, i12, kVar, bitmap)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable.Callback b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    private Rect d() {
        if (this.f81358j == null) {
            this.f81358j = new Rect();
        }
        return this.f81358j;
    }

    private Paint h() {
        if (this.f81357i == null) {
            this.f81357i = new Paint(2);
        }
        return this.f81357i;
    }

    private void j() {
        List<androidx.vectordrawable.graphics.drawable.b> list = this.f81359k;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.f81359k.get(i11).b(this);
            }
        }
    }

    private void l() {
        this.f81354f = 0;
    }

    private void n() {
        fo.k.b(!this.f81352d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f81349a.f81360a.f() == 1) {
            invalidateSelf();
        } else {
            if (this.f81350b) {
                return;
            }
            this.f81350b = true;
            this.f81349a.f81360a.r(this);
            invalidateSelf();
        }
    }

    private void o() {
        this.f81350b = false;
        this.f81349a.f81360a.s(this);
    }

    @Override // vn.g.b
    public void a() {
        if (b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (g() == f() - 1) {
            this.f81354f++;
        }
        int i11 = this.f81355g;
        if (i11 == -1 || this.f81354f < i11) {
            return;
        }
        stop();
        j();
    }

    public ByteBuffer c() {
        return this.f81349a.f81360a.b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (this.f81352d) {
            return;
        }
        if (this.f81356h) {
            Gravity.apply(R.styleable.AppCompatTheme_windowActionModeOverlay, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), d());
            this.f81356h = false;
        }
        canvas.drawBitmap(this.f81349a.f81360a.c(), (Rect) null, d(), h());
    }

    public Bitmap e() {
        return this.f81349a.f81360a.e();
    }

    public int f() {
        return this.f81349a.f81360a.f();
    }

    public int g() {
        return this.f81349a.f81360a.d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f81349a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f81349a.f81360a.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f81349a.f81360a.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int i() {
        return this.f81349a.f81360a.j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f81350b;
    }

    public void k() {
        this.f81352d = true;
        this.f81349a.f81360a.a();
    }

    public void m(k<Bitmap> kVar, Bitmap bitmap) {
        this.f81349a.f81360a.o(kVar, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f81356h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        h().setAlpha(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) {
        fo.k.b(!this.f81352d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f81353e = z11;
        if (!z11) {
            o();
        } else if (this.f81351c) {
            n();
        }
        return super.setVisible(z11, z12);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f81351c = true;
        l();
        if (this.f81353e) {
            n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f81351c = false;
        o();
    }

    c(a aVar) {
        this.f81353e = true;
        this.f81355g = -1;
        this.f81349a = (a) fo.k.e(aVar);
    }
}
