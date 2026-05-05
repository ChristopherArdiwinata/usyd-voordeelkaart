package ps;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import e7.c;

/* JADX INFO: compiled from: ShadowRenderer.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f61896i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float[] f61897j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f61898k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f61899l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final Paint f61900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final Paint f61901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final Paint f61902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f61903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f61904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f61905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f61906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f61907h;

    public a() {
        this(-16777216);
    }

    public void a(@NonNull Canvas canvas, Matrix matrix, @NonNull RectF rectF, int i11, float f11, float f12) {
        float f13;
        boolean z11 = f12 < 0.0f;
        Path path = this.f61906g;
        if (z11) {
            int[] iArr = f61898k;
            iArr[0] = 0;
            iArr[1] = this.f61905f;
            iArr[2] = this.f61904e;
            iArr[3] = this.f61903d;
            f13 = f11;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f13 = f11;
            path.arcTo(rectF, f13, f12);
            path.close();
            float f14 = -i11;
            rectF.inset(f14, f14);
            int[] iArr2 = f61898k;
            iArr2[0] = 0;
            iArr2[1] = this.f61903d;
            iArr2[2] = this.f61904e;
            iArr2[3] = this.f61905f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f15 = 1.0f - (i11 / fWidth);
        float[] fArr = f61899l;
        fArr[1] = f15;
        fArr[2] = ((1.0f - f15) / 2.0f) + f15;
        this.f61901b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f61898k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z11) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f61907h);
        }
        canvas.drawArc(rectF, f13, f12, true, this.f61901b);
        canvas.restore();
    }

    public void b(@NonNull Canvas canvas, Matrix matrix, @NonNull RectF rectF, int i11) {
        rectF.bottom += i11;
        rectF.offset(0.0f, -i11);
        int[] iArr = f61896i;
        iArr[0] = this.f61905f;
        iArr[1] = this.f61904e;
        iArr[2] = this.f61903d;
        Paint paint = this.f61902c;
        float f11 = rectF.left;
        paint.setShader(new LinearGradient(f11, rectF.top, f11, rectF.bottom, iArr, f61897j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f61902c);
        canvas.restore();
    }

    @NonNull
    public Paint c() {
        return this.f61900a;
    }

    public void d(int i11) {
        this.f61903d = c.k(i11, 68);
        this.f61904e = c.k(i11, 20);
        this.f61905f = c.k(i11, 0);
        this.f61900a.setColor(this.f61903d);
    }

    public a(int i11) {
        this.f61906g = new Path();
        Paint paint = new Paint();
        this.f61907h = paint;
        this.f61900a = new Paint();
        d(i11);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f61901b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f61902c = new Paint(paint2);
    }
}
