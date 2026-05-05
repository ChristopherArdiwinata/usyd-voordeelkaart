package j0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import h0.i;
import h0.j;

/* JADX INFO: compiled from: DrawerArrowDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f40828m = (float) Math.toRadians(45.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f40829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f40830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f40831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f40832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f40833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f40834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f40835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f40836h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f40837i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f40838j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f40839k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f40840l;

    public b(Context context) {
        Paint paint = new Paint();
        this.f40829a = paint;
        this.f40835g = new Path();
        this.f40837i = false;
        this.f40840l = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, j.Z0, h0.a.D, i.f33241b);
        c(typedArrayObtainStyledAttributes.getColor(j.f33267d1, 0));
        b(typedArrayObtainStyledAttributes.getDimension(j.f33290h1, 0.0f));
        e(typedArrayObtainStyledAttributes.getBoolean(j.f33285g1, true));
        d(Math.round(typedArrayObtainStyledAttributes.getDimension(j.f33279f1, 0.0f)));
        this.f40836h = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.f33273e1, 0);
        this.f40831c = Math.round(typedArrayObtainStyledAttributes.getDimension(j.f33261c1, 0.0f));
        this.f40830b = Math.round(typedArrayObtainStyledAttributes.getDimension(j.f33249a1, 0.0f));
        this.f40832d = typedArrayObtainStyledAttributes.getDimension(j.f33255b1, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    private static float a(float f11, float f12, float f13) {
        return f11 + ((f12 - f11) * f13);
    }

    public void b(float f11) {
        if (this.f40829a.getStrokeWidth() != f11) {
            this.f40829a.setStrokeWidth(f11);
            this.f40839k = (float) (((double) (f11 / 2.0f)) * Math.cos(f40828m));
            invalidateSelf();
        }
    }

    public void c(int i11) {
        if (i11 != this.f40829a.getColor()) {
            this.f40829a.setColor(i11);
            invalidateSelf();
        }
    }

    public void d(float f11) {
        if (f11 != this.f40833e) {
            this.f40833e = f11;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int i11 = this.f40840l;
        boolean z11 = false;
        if (i11 != 0 && (i11 == 1 || (i11 == 3 ? f7.a.f(this) == 0 : f7.a.f(this) == 1))) {
            z11 = true;
        }
        float f11 = this.f40830b;
        float fA = a(this.f40831c, (float) Math.sqrt(f11 * f11 * 2.0f), this.f40838j);
        float fA2 = a(this.f40831c, this.f40832d, this.f40838j);
        float fRound = Math.round(a(0.0f, this.f40839k, this.f40838j));
        float fA3 = a(0.0f, f40828m, this.f40838j);
        float fA4 = a(z11 ? 0.0f : -180.0f, z11 ? 180.0f : 0.0f, this.f40838j);
        double d11 = fA;
        double d12 = fA3;
        boolean z12 = z11;
        float fRound2 = Math.round(Math.cos(d12) * d11);
        float fRound3 = Math.round(d11 * Math.sin(d12));
        this.f40835g.rewind();
        float fA5 = a(this.f40833e + this.f40829a.getStrokeWidth(), -this.f40839k, this.f40838j);
        float f12 = (-fA2) / 2.0f;
        this.f40835g.moveTo(f12 + fRound, 0.0f);
        this.f40835g.rLineTo(fA2 - (fRound * 2.0f), 0.0f);
        this.f40835g.moveTo(f12, fA5);
        this.f40835g.rLineTo(fRound2, fRound3);
        this.f40835g.moveTo(f12, -fA5);
        this.f40835g.rLineTo(fRound2, -fRound3);
        this.f40835g.close();
        canvas.save();
        float strokeWidth = this.f40829a.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), ((((int) (fHeight - (r5 * 2.0f))) / 4) * 2) + (strokeWidth * 1.5f) + this.f40833e);
        if (this.f40834f) {
            canvas.rotate(fA4 * (this.f40837i ^ z12 ? -1 : 1));
        } else if (z12) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f40835g, this.f40829a);
        canvas.restore();
    }

    public void e(boolean z11) {
        if (this.f40834f != z11) {
            this.f40834f = z11;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f40836h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f40836h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        if (i11 != this.f40829a.getAlpha()) {
            this.f40829a.setAlpha(i11);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f40829a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setProgress(float f11) {
        if (this.f40838j != f11) {
            this.f40838j = f11;
            invalidateSelf();
        }
    }
}
