package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import d7.k;
import e7.f;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: VectorDrawableCompat.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends androidx.vectordrawable.graphics.drawable.f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f8549k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f8550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuffColorFilter f8551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ColorFilter f8552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f8553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f8554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable.ConstantState f8555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f8556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Matrix f8557i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Rect f8558j;

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class b extends f {
        b() {
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f8585b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f8584a = e7.f.d(string2);
            }
            this.f8586c = k.k(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.f
        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (k.r(xmlPullParser, "pathData")) {
                TypedArray typedArrayS = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8522d);
                f(typedArrayS, xmlPullParser);
                typedArrayS.recycle();
            }
        }

        b(b bVar) {
            super(bVar);
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        C0122g f8606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ColorStateList f8607c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        PorterDuff.Mode f8608d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f8609e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Bitmap f8610f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ColorStateList f8611g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PorterDuff.Mode f8612h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f8613i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f8614j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f8615k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Paint f8616l;

        public h(h hVar) {
            this.f8607c = null;
            this.f8608d = g.f8549k;
            if (hVar != null) {
                this.f8605a = hVar.f8605a;
                C0122g c0122g = new C0122g(hVar.f8606b);
                this.f8606b = c0122g;
                if (hVar.f8606b.f8593e != null) {
                    c0122g.f8593e = new Paint(hVar.f8606b.f8593e);
                }
                if (hVar.f8606b.f8592d != null) {
                    this.f8606b.f8592d = new Paint(hVar.f8606b.f8592d);
                }
                this.f8607c = hVar.f8607c;
                this.f8608d = hVar.f8608d;
                this.f8609e = hVar.f8609e;
            }
        }

        public boolean a(int i11, int i12) {
            return i11 == this.f8610f.getWidth() && i12 == this.f8610f.getHeight();
        }

        public boolean b() {
            return !this.f8615k && this.f8611g == this.f8607c && this.f8612h == this.f8608d && this.f8614j == this.f8609e && this.f8613i == this.f8606b.getRootAlpha();
        }

        public void c(int i11, int i12) {
            if (this.f8610f == null || !a(i11, i12)) {
                this.f8610f = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
                this.f8615k = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f8610f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f8616l == null) {
                Paint paint = new Paint();
                this.f8616l = paint;
                paint.setFilterBitmap(true);
            }
            this.f8616l.setAlpha(this.f8606b.getRootAlpha());
            this.f8616l.setColorFilter(colorFilter);
            return this.f8616l;
        }

        public boolean f() {
            return this.f8606b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f8606b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f8605a;
        }

        public boolean h(int[] iArr) {
            boolean zG = this.f8606b.g(iArr);
            this.f8615k |= zG;
            return zG;
        }

        public void i() {
            this.f8611g = this.f8607c;
            this.f8612h = this.f8608d;
            this.f8613i = this.f8606b.getRootAlpha();
            this.f8614j = this.f8609e;
            this.f8615k = false;
        }

        public void j(int i11, int i12) {
            this.f8610f.eraseColor(0);
            this.f8606b.b(new Canvas(this.f8610f), i11, i12, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new g(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new g(this);
        }

        public h() {
            this.f8607c = null;
            this.f8608d = g.f8549k;
            this.f8606b = new C0122g();
        }
    }

    g() {
        this.f8554f = true;
        this.f8556h = new float[9];
        this.f8557i = new Matrix();
        this.f8558j = new Rect();
        this.f8550b = new h();
    }

    static int a(int i11, float f11) {
        return (i11 & 16777215) | (((int) (Color.alpha(i11) * f11)) << 24);
    }

    public static g b(@NonNull Resources resources, int i11, Resources.Theme theme) {
        g gVar = new g();
        gVar.f8548a = d7.h.f(resources, i11, theme);
        gVar.f8555g = new i(gVar.f8548a.getConstantState());
        return gVar;
    }

    private void d(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = this.f8550b;
        C0122g c0122g = hVar.f8606b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c0122g.f8596h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z11 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f8572b.add(cVar);
                    if (cVar.getPathName() != null) {
                        c0122g.f8604p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f8605a = cVar.f8587d | hVar.f8605a;
                    z11 = false;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f8572b.add(bVar);
                    if (bVar.getPathName() != null) {
                        c0122g.f8604p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f8605a = bVar.f8587d | hVar.f8605a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f8572b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        c0122g.f8604p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f8605a = dVar2.f8581k | hVar.f8605a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z11) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean e() {
        return isAutoMirrored() && f7.a.f(this) == 1;
    }

    private static PorterDuff.Mode f(int i11, PorterDuff.Mode mode) {
        if (i11 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i11 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i11 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i11) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.f8550b;
        C0122g c0122g = hVar.f8606b;
        hVar.f8608d = f(k.k(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListG = k.g(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListG != null) {
            hVar.f8607c = colorStateListG;
        }
        hVar.f8609e = k.e(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f8609e);
        c0122g.f8599k = k.j(typedArray, xmlPullParser, "viewportWidth", 7, c0122g.f8599k);
        float fJ = k.j(typedArray, xmlPullParser, "viewportHeight", 8, c0122g.f8600l);
        c0122g.f8600l = fJ;
        if (c0122g.f8599k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fJ <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        c0122g.f8597i = typedArray.getDimension(3, c0122g.f8597i);
        float dimension = typedArray.getDimension(2, c0122g.f8598j);
        c0122g.f8598j = dimension;
        if (c0122g.f8597i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        c0122g.setAlpha(k.j(typedArray, xmlPullParser, "alpha", 4, c0122g.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            c0122g.f8602n = string;
            c0122g.f8604p.put(string, c0122g);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    Object c(String str) {
        return this.f8550b.f8606b.f8604p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f8548a;
        if (drawable == null) {
            return false;
        }
        f7.a.b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f8558j);
        if (this.f8558j.width() <= 0 || this.f8558j.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f8552d;
        if (colorFilter == null) {
            colorFilter = this.f8551c;
        }
        canvas.getMatrix(this.f8557i);
        this.f8557i.getValues(this.f8556h);
        float fAbs = Math.abs(this.f8556h[0]);
        float fAbs2 = Math.abs(this.f8556h[4]);
        float fAbs3 = Math.abs(this.f8556h[1]);
        float fAbs4 = Math.abs(this.f8556h[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iMin = Math.min(2048, (int) (this.f8558j.width() * fAbs));
        int iMin2 = Math.min(2048, (int) (this.f8558j.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f8558j;
        canvas.translate(rect.left, rect.top);
        if (e()) {
            canvas.translate(this.f8558j.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f8558j.offsetTo(0, 0);
        this.f8550b.c(iMin, iMin2);
        if (!this.f8554f) {
            this.f8550b.j(iMin, iMin2);
        } else if (!this.f8550b.b()) {
            this.f8550b.j(iMin, iMin2);
            this.f8550b.i();
        }
        this.f8550b.d(canvas, colorFilter, this.f8558j);
        canvas.restoreToCount(iSave);
    }

    void g(boolean z11) {
        this.f8554f = z11;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f8548a;
        return drawable != null ? f7.a.d(drawable) : this.f8550b.f8606b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f8548a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f8550b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f8548a;
        return drawable != null ? f7.a.e(drawable) : this.f8552d;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f8548a != null) {
            return new i(this.f8548a.getConstantState());
        }
        this.f8550b.f8605a = getChangingConfigurations();
        return this.f8550b;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f8548a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f8550b.f8606b.f8598j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f8548a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f8550b.f8606b.f8597i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    PorterDuffColorFilter i(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f8548a;
        return drawable != null ? f7.a.h(drawable) : this.f8550b.f8609e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        h hVar = this.f8550b;
        if (hVar == null) {
            return false;
        }
        if (hVar.g()) {
            return true;
        }
        ColorStateList colorStateList = this.f8550b.f8607c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f8553e && super.mutate() == this) {
            this.f8550b = new h(this.f8550b);
            this.f8553e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z11;
        PorterDuff.Mode mode;
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f8550b;
        ColorStateList colorStateList = hVar.f8607c;
        if (colorStateList == null || (mode = hVar.f8608d) == null) {
            z11 = false;
        } else {
            this.f8551c = i(this.f8551c, colorStateList, mode);
            invalidateSelf();
            z11 = true;
        }
        if (!hVar.g() || !hVar.h(iArr)) {
            return z11;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j11) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j11);
        } else {
            super.scheduleSelf(runnable, j11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            drawable.setAlpha(i11);
        } else if (this.f8550b.f8606b.getRootAlpha() != i11) {
            this.f8550b.f8606b.setRootAlpha(i11);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z11) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            f7.a.j(drawable, z11);
        } else {
            this.f8550b.f8609e = z11;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i11) {
        super.setChangingConfigurations(i11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i11, PorterDuff.Mode mode) {
        super.setColorFilter(i11, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z11) {
        super.setFilterBitmap(z11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f11, float f12) {
        super.setHotspot(f11, f12);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i11, int i12, int i13, int i14) {
        super.setHotspotBounds(i11, i12, i13, i14);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i11) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            f7.a.n(drawable, i11);
        } else {
            setTintList(ColorStateList.valueOf(i11));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            f7.a.o(drawable, colorStateList);
            return;
        }
        h hVar = this.f8550b;
        if (hVar.f8607c != colorStateList) {
            hVar.f8607c = colorStateList;
            this.f8551c = i(this.f8551c, colorStateList, hVar.f8608d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            f7.a.p(drawable, mode);
            return;
        }
        h hVar = this.f8550b;
        if (hVar.f8608d != mode) {
            hVar.f8608d = mode;
            this.f8551c = i(this.f8551c, hVar.f8607c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) {
        Drawable drawable = this.f8548a;
        return drawable != null ? drawable.setVisible(z11, z12) : super.setVisible(z11, z12);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f8617a;

        public i(Drawable.ConstantState constantState) {
            this.f8617a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f8617a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f8617a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g();
            gVar.f8548a = (VectorDrawable) this.f8617a.newDrawable();
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            g gVar = new g();
            gVar.f8548a = (VectorDrawable) this.f8617a.newDrawable(resources);
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            g gVar = new g();
            gVar.f8548a = (VectorDrawable) this.f8617a.newDrawable(resources, theme);
            return gVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f8552d = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static abstract class f extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected f.b[] f8584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f8585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8587d;

        public f() {
            super();
            this.f8584a = null;
            this.f8586c = 0;
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            f.b[] bVarArr = this.f8584a;
            if (bVarArr != null) {
                f.b.h(bVarArr, path);
            }
        }

        public f.b[] getPathData() {
            return this.f8584a;
        }

        public String getPathName() {
            return this.f8585b;
        }

        public void setPathData(f.b[] bVarArr) {
            if (e7.f.b(this.f8584a, bVarArr)) {
                e7.f.k(this.f8584a, bVarArr);
            } else {
                this.f8584a = e7.f.f(bVarArr);
            }
        }

        public f(f fVar) {
            super();
            this.f8584a = null;
            this.f8586c = 0;
            this.f8585b = fVar.f8585b;
            this.f8587d = fVar.f8587d;
            this.f8584a = e7.f.f(fVar.f8584a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            f7.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f8550b;
        hVar.f8606b = new C0122g();
        TypedArray typedArrayS = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8519a);
        h(typedArrayS, xmlPullParser, theme);
        typedArrayS.recycle();
        hVar.f8605a = getChangingConfigurations();
        hVar.f8615k = true;
        d(resources, xmlPullParser, attributeSet, theme);
        this.f8551c = i(this.f8551c, hVar.f8607c, hVar.f8608d);
    }

    g(@NonNull h hVar) {
        this.f8554f = true;
        this.f8556h = new float[9];
        this.f8557i = new Matrix();
        this.f8558j = new Rect();
        this.f8550b = hVar;
        this.f8551c = i(this.f8551c, hVar.f8607c, hVar.f8608d);
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f8559e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        d7.d f8560f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f8561g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        d7.d f8562h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f8563i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f8564j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f8565k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f8566l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f8567m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Paint.Cap f8568n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Paint.Join f8569o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f8570p;

        c() {
            this.f8561g = 0.0f;
            this.f8563i = 1.0f;
            this.f8564j = 1.0f;
            this.f8565k = 0.0f;
            this.f8566l = 1.0f;
            this.f8567m = 0.0f;
            this.f8568n = Paint.Cap.BUTT;
            this.f8569o = Paint.Join.MITER;
            this.f8570p = 4.0f;
        }

        private Paint.Cap e(int i11, Paint.Cap cap) {
            return i11 != 0 ? i11 != 1 ? i11 != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        private Paint.Join f(int i11, Paint.Join join) {
            return i11 != 0 ? i11 != 1 ? i11 != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f8559e = null;
            if (k.r(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f8585b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f8584a = e7.f.d(string2);
                }
                this.f8562h = k.i(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f8564j = k.j(typedArray, xmlPullParser, "fillAlpha", 12, this.f8564j);
                this.f8568n = e(k.k(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f8568n);
                this.f8569o = f(k.k(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f8569o);
                this.f8570p = k.j(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f8570p);
                this.f8560f = k.i(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f8563i = k.j(typedArray, xmlPullParser, "strokeAlpha", 11, this.f8563i);
                this.f8561g = k.j(typedArray, xmlPullParser, "strokeWidth", 4, this.f8561g);
                this.f8566l = k.j(typedArray, xmlPullParser, "trimPathEnd", 6, this.f8566l);
                this.f8567m = k.j(typedArray, xmlPullParser, "trimPathOffset", 7, this.f8567m);
                this.f8565k = k.j(typedArray, xmlPullParser, "trimPathStart", 5, this.f8565k);
                this.f8586c = k.k(typedArray, xmlPullParser, "fillType", 13, this.f8586c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean a() {
            return this.f8562h.i() || this.f8560f.i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean b(int[] iArr) {
            return this.f8560f.j(iArr) | this.f8562h.j(iArr);
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayS = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8521c);
            h(typedArrayS, xmlPullParser, theme);
            typedArrayS.recycle();
        }

        float getFillAlpha() {
            return this.f8564j;
        }

        int getFillColor() {
            return this.f8562h.e();
        }

        float getStrokeAlpha() {
            return this.f8563i;
        }

        int getStrokeColor() {
            return this.f8560f.e();
        }

        float getStrokeWidth() {
            return this.f8561g;
        }

        float getTrimPathEnd() {
            return this.f8566l;
        }

        float getTrimPathOffset() {
            return this.f8567m;
        }

        float getTrimPathStart() {
            return this.f8565k;
        }

        void setFillAlpha(float f11) {
            this.f8564j = f11;
        }

        void setFillColor(int i11) {
            this.f8562h.k(i11);
        }

        void setStrokeAlpha(float f11) {
            this.f8563i = f11;
        }

        void setStrokeColor(int i11) {
            this.f8560f.k(i11);
        }

        void setStrokeWidth(float f11) {
            this.f8561g = f11;
        }

        void setTrimPathEnd(float f11) {
            this.f8566l = f11;
        }

        void setTrimPathOffset(float f11) {
            this.f8567m = f11;
        }

        void setTrimPathStart(float f11) {
            this.f8565k = f11;
        }

        c(c cVar) {
            super(cVar);
            this.f8561g = 0.0f;
            this.f8563i = 1.0f;
            this.f8564j = 1.0f;
            this.f8565k = 0.0f;
            this.f8566l = 1.0f;
            this.f8567m = 0.0f;
            this.f8568n = Paint.Cap.BUTT;
            this.f8569o = Paint.Join.MITER;
            this.f8570p = 4.0f;
            this.f8559e = cVar.f8559e;
            this.f8560f = cVar.f8560f;
            this.f8561g = cVar.f8561g;
            this.f8563i = cVar.f8563i;
            this.f8562h = cVar.f8562h;
            this.f8586c = cVar.f8586c;
            this.f8564j = cVar.f8564j;
            this.f8565k = cVar.f8565k;
            this.f8566l = cVar.f8566l;
            this.f8567m = cVar.f8567m;
            this.f8568n = cVar.f8568n;
            this.f8569o = cVar.f8569o;
            this.f8570p = cVar.f8570p;
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class C0122g {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final Matrix f8588q = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Path f8589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Path f8590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Matrix f8591c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Paint f8592d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Paint f8593e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private PathMeasure f8594f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f8595g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final d f8596h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f8597i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f8598j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f8599k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f8600l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f8601m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        String f8602n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Boolean f8603o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final f2.a<String, Object> f8604p;

        public C0122g() {
            this.f8591c = new Matrix();
            this.f8597i = 0.0f;
            this.f8598j = 0.0f;
            this.f8599k = 0.0f;
            this.f8600l = 0.0f;
            this.f8601m = 255;
            this.f8602n = null;
            this.f8603o = null;
            this.f8604p = new f2.a<>();
            this.f8596h = new d();
            this.f8589a = new Path();
            this.f8590b = new Path();
        }

        private static float a(float f11, float f12, float f13, float f14) {
            return (f11 * f14) - (f12 * f13);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i11, int i12, ColorFilter colorFilter) {
            d dVar2 = dVar;
            dVar2.f8571a.set(matrix);
            dVar2.f8571a.preConcat(dVar2.f8580j);
            canvas.save();
            int i13 = 0;
            while (i13 < dVar2.f8572b.size()) {
                e eVar = dVar2.f8572b.get(i13);
                if (eVar instanceof d) {
                    c((d) eVar, dVar2.f8571a, canvas, i11, i12, colorFilter);
                } else if (eVar instanceof f) {
                    d(dVar2, (f) eVar, canvas, i11, i12, colorFilter);
                }
                i13++;
                dVar2 = dVar;
            }
            canvas.restore();
        }

        private void d(d dVar, f fVar, Canvas canvas, int i11, int i12, ColorFilter colorFilter) {
            float f11 = i11 / this.f8599k;
            float f12 = i12 / this.f8600l;
            float fMin = Math.min(f11, f12);
            Matrix matrix = dVar.f8571a;
            this.f8591c.set(matrix);
            this.f8591c.postScale(f11, f12);
            float fE = e(matrix);
            if (fE == 0.0f) {
                return;
            }
            fVar.d(this.f8589a);
            Path path = this.f8589a;
            this.f8590b.reset();
            if (fVar.c()) {
                this.f8590b.setFillType(fVar.f8586c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f8590b.addPath(path, this.f8591c);
                canvas.clipPath(this.f8590b);
                return;
            }
            c cVar = (c) fVar;
            float f13 = cVar.f8565k;
            if (f13 != 0.0f || cVar.f8566l != 1.0f) {
                float f14 = cVar.f8567m;
                float f15 = (f13 + f14) % 1.0f;
                float f16 = (cVar.f8566l + f14) % 1.0f;
                if (this.f8594f == null) {
                    this.f8594f = new PathMeasure();
                }
                this.f8594f.setPath(this.f8589a, false);
                float length = this.f8594f.getLength();
                float f17 = f15 * length;
                float f18 = f16 * length;
                path.reset();
                if (f17 > f18) {
                    this.f8594f.getSegment(f17, length, path, true);
                    this.f8594f.getSegment(0.0f, f18, path, true);
                } else {
                    this.f8594f.getSegment(f17, f18, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f8590b.addPath(path, this.f8591c);
            if (cVar.f8562h.l()) {
                d7.d dVar2 = cVar.f8562h;
                if (this.f8593e == null) {
                    Paint paint = new Paint(1);
                    this.f8593e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f8593e;
                if (dVar2.h()) {
                    Shader shaderF = dVar2.f();
                    shaderF.setLocalMatrix(this.f8591c);
                    paint2.setShader(shaderF);
                    paint2.setAlpha(Math.round(cVar.f8564j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(g.a(dVar2.e(), cVar.f8564j));
                }
                paint2.setColorFilter(colorFilter);
                this.f8590b.setFillType(cVar.f8586c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f8590b, paint2);
            }
            if (cVar.f8560f.l()) {
                d7.d dVar3 = cVar.f8560f;
                if (this.f8592d == null) {
                    Paint paint3 = new Paint(1);
                    this.f8592d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f8592d;
                Paint.Join join = cVar.f8569o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f8568n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f8570p);
                if (dVar3.h()) {
                    Shader shaderF2 = dVar3.f();
                    shaderF2.setLocalMatrix(this.f8591c);
                    paint4.setShader(shaderF2);
                    paint4.setAlpha(Math.round(cVar.f8563i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(g.a(dVar3.e(), cVar.f8563i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f8561g * fMin * fE);
                canvas.drawPath(this.f8590b, paint4);
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fA = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fA) / fMax;
            }
            return 0.0f;
        }

        public void b(Canvas canvas, int i11, int i12, ColorFilter colorFilter) {
            c(this.f8596h, f8588q, canvas, i11, i12, colorFilter);
        }

        public boolean f() {
            if (this.f8603o == null) {
                this.f8603o = Boolean.valueOf(this.f8596h.a());
            }
            return this.f8603o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f8596h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f8601m;
        }

        public void setAlpha(float f11) {
            setRootAlpha((int) (f11 * 255.0f));
        }

        public void setRootAlpha(int i11) {
            this.f8601m = i11;
        }

        public C0122g(C0122g c0122g) {
            this.f8591c = new Matrix();
            this.f8597i = 0.0f;
            this.f8598j = 0.0f;
            this.f8599k = 0.0f;
            this.f8600l = 0.0f;
            this.f8601m = 255;
            this.f8602n = null;
            this.f8603o = null;
            f2.a<String, Object> aVar = new f2.a<>();
            this.f8604p = aVar;
            this.f8596h = new d(c0122g.f8596h, aVar);
            this.f8589a = new Path(c0122g.f8589a);
            this.f8590b = new Path(c0122g.f8590b);
            this.f8597i = c0122g.f8597i;
            this.f8598j = c0122g.f8598j;
            this.f8599k = c0122g.f8599k;
            this.f8600l = c0122g.f8600l;
            this.f8595g = c0122g.f8595g;
            this.f8601m = c0122g.f8601m;
            this.f8602n = c0122g.f8602n;
            String str = c0122g.f8602n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f8603o = c0122g.f8603o;
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matrix f8571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList<e> f8572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f8573c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f8574d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f8575e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f8576f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f8577g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f8578h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f8579i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final Matrix f8580j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f8581k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int[] f8582l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f8583m;

        public d(d dVar, f2.a<String, Object> aVar) {
            f bVar;
            super();
            this.f8571a = new Matrix();
            this.f8572b = new ArrayList<>();
            this.f8573c = 0.0f;
            this.f8574d = 0.0f;
            this.f8575e = 0.0f;
            this.f8576f = 1.0f;
            this.f8577g = 1.0f;
            this.f8578h = 0.0f;
            this.f8579i = 0.0f;
            Matrix matrix = new Matrix();
            this.f8580j = matrix;
            this.f8583m = null;
            this.f8573c = dVar.f8573c;
            this.f8574d = dVar.f8574d;
            this.f8575e = dVar.f8575e;
            this.f8576f = dVar.f8576f;
            this.f8577g = dVar.f8577g;
            this.f8578h = dVar.f8578h;
            this.f8579i = dVar.f8579i;
            this.f8582l = dVar.f8582l;
            String str = dVar.f8583m;
            this.f8583m = str;
            this.f8581k = dVar.f8581k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f8580j);
            ArrayList<e> arrayList = dVar.f8572b;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                e eVar = arrayList.get(i11);
                if (eVar instanceof d) {
                    this.f8572b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        bVar = new c((c) eVar);
                    } else {
                        if (!(eVar instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) eVar);
                    }
                    this.f8572b.add(bVar);
                    String str2 = bVar.f8585b;
                    if (str2 != null) {
                        aVar.put(str2, bVar);
                    }
                }
            }
        }

        private void d() {
            this.f8580j.reset();
            this.f8580j.postTranslate(-this.f8574d, -this.f8575e);
            this.f8580j.postScale(this.f8576f, this.f8577g);
            this.f8580j.postRotate(this.f8573c, 0.0f, 0.0f);
            this.f8580j.postTranslate(this.f8578h + this.f8574d, this.f8579i + this.f8575e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f8582l = null;
            this.f8573c = k.j(typedArray, xmlPullParser, "rotation", 5, this.f8573c);
            this.f8574d = typedArray.getFloat(1, this.f8574d);
            this.f8575e = typedArray.getFloat(2, this.f8575e);
            this.f8576f = k.j(typedArray, xmlPullParser, "scaleX", 3, this.f8576f);
            this.f8577g = k.j(typedArray, xmlPullParser, "scaleY", 4, this.f8577g);
            this.f8578h = k.j(typedArray, xmlPullParser, "translateX", 6, this.f8578h);
            this.f8579i = k.j(typedArray, xmlPullParser, "translateY", 7, this.f8579i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f8583m = string;
            }
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean a() {
            for (int i11 = 0; i11 < this.f8572b.size(); i11++) {
                if (this.f8572b.get(i11).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean b(int[] iArr) {
            boolean zB = false;
            for (int i11 = 0; i11 < this.f8572b.size(); i11++) {
                zB |= this.f8572b.get(i11).b(iArr);
            }
            return zB;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayS = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8520b);
            e(typedArrayS, xmlPullParser);
            typedArrayS.recycle();
        }

        public String getGroupName() {
            return this.f8583m;
        }

        public Matrix getLocalMatrix() {
            return this.f8580j;
        }

        public float getPivotX() {
            return this.f8574d;
        }

        public float getPivotY() {
            return this.f8575e;
        }

        public float getRotation() {
            return this.f8573c;
        }

        public float getScaleX() {
            return this.f8576f;
        }

        public float getScaleY() {
            return this.f8577g;
        }

        public float getTranslateX() {
            return this.f8578h;
        }

        public float getTranslateY() {
            return this.f8579i;
        }

        public void setPivotX(float f11) {
            if (f11 != this.f8574d) {
                this.f8574d = f11;
                d();
            }
        }

        public void setPivotY(float f11) {
            if (f11 != this.f8575e) {
                this.f8575e = f11;
                d();
            }
        }

        public void setRotation(float f11) {
            if (f11 != this.f8573c) {
                this.f8573c = f11;
                d();
            }
        }

        public void setScaleX(float f11) {
            if (f11 != this.f8576f) {
                this.f8576f = f11;
                d();
            }
        }

        public void setScaleY(float f11) {
            if (f11 != this.f8577g) {
                this.f8577g = f11;
                d();
            }
        }

        public void setTranslateX(float f11) {
            if (f11 != this.f8578h) {
                this.f8578h = f11;
                d();
            }
        }

        public void setTranslateY(float f11) {
            if (f11 != this.f8579i) {
                this.f8579i = f11;
                d();
            }
        }

        public d() {
            super();
            this.f8571a = new Matrix();
            this.f8572b = new ArrayList<>();
            this.f8573c = 0.0f;
            this.f8574d = 0.0f;
            this.f8575e = 0.0f;
            this.f8576f = 1.0f;
            this.f8577g = 1.0f;
            this.f8578h = 0.0f;
            this.f8579i = 0.0f;
            this.f8580j = new Matrix();
            this.f8583m = null;
        }
    }
}
