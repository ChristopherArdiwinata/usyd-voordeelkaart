package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.emoji2.text.e;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private static final Property<SwitchCompat, Float> f3359f2 = new a(Float.class, "thumbPos");

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private static final int[] f3360g2 = {R.attr.state_checked};
    private int A;
    private float B;
    private float C;
    private VelocityTracker D;
    private int E;
    float F;
    private int H;
    private int L;
    private int M;
    private int N;
    private int Q;
    private ColorStateList W1;
    private Layout X1;
    private Layout Y1;
    private TransformationMethod Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f3361a;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    ObjectAnimator f3362a2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f3363b;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private final w f3364b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f3365c;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    @NonNull
    private k f3366c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3367d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private int f3368d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private b f3369d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3370e;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private final Rect f3371e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f3372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ColorStateList f3373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private PorterDuff.Mode f3374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3375i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f3376j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3377k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f3378l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f3379m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f3380n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f3381o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f3382p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f3383q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f3384r;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private int f3385s1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f3386x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private boolean f3387x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f3388y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private final TextPaint f3389y1;

    class a extends Property<SwitchCompat, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.F);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(SwitchCompat switchCompat, Float f11) {
            switchCompat.setThumbPosition(f11.floatValue());
        }
    }

    static class b extends e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference<SwitchCompat> f3390a;

        b(SwitchCompat switchCompat) {
            this.f3390a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.e.f
        public void a(Throwable th2) {
            SwitchCompat switchCompat = this.f3390a.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }

        @Override // androidx.emoji2.text.e.f
        public void b() {
            SwitchCompat switchCompat = this.f3390a.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }
    }

    public SwitchCompat(@NonNull Context context) {
        this(context, null);
    }

    private void a(boolean z11) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f3359f2, z11 ? 1.0f : 0.0f);
        this.f3362a2 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.f3362a2.setAutoCancel(true);
        this.f3362a2.start();
    }

    private void b() {
        Drawable drawable = this.f3361a;
        if (drawable != null) {
            if (this.f3367d || this.f3370e) {
                Drawable drawableMutate = f7.a.r(drawable).mutate();
                this.f3361a = drawableMutate;
                if (this.f3367d) {
                    f7.a.o(drawableMutate, this.f3363b);
                }
                if (this.f3370e) {
                    f7.a.p(this.f3361a, this.f3365c);
                }
                if (this.f3361a.isStateful()) {
                    this.f3361a.setState(getDrawableState());
                }
            }
        }
    }

    private void c() {
        Drawable drawable = this.f3372f;
        if (drawable != null) {
            if (this.f3375i || this.f3376j) {
                Drawable drawableMutate = f7.a.r(drawable).mutate();
                this.f3372f = drawableMutate;
                if (this.f3375i) {
                    f7.a.o(drawableMutate, this.f3373g);
                }
                if (this.f3376j) {
                    f7.a.p(this.f3372f, this.f3374h);
                }
                if (this.f3372f.isStateful()) {
                    this.f3372f.setState(getDrawableState());
                }
            }
        }
    }

    private void d() {
        ObjectAnimator objectAnimator = this.f3362a2;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    private void e(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        super.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    private static float f(float f11, float f12, float f13) {
        return f11 < f12 ? f12 : f11 > f13 ? f13 : f11;
    }

    private CharSequence g(CharSequence charSequence) {
        TransformationMethod transformationMethodF = getEmojiTextViewHelper().f(this.Z1);
        return transformationMethodF != null ? transformationMethodF.getTransformation(charSequence, this) : charSequence;
    }

    @NonNull
    private k getEmojiTextViewHelper() {
        if (this.f3366c2 == null) {
            this.f3366c2 = new k(this);
        }
        return this.f3366c2;
    }

    private boolean getTargetCheckedState() {
        return this.F > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((d1.b(this) ? 1.0f - this.F : this.F) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f3372f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f3371e2;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f3361a;
        Rect rectD = drawable2 != null ? b0.d(drawable2) : b0.f3462c;
        return ((((this.H - this.M) - rect.left) - rect.right) - rectD.left) - rectD.right;
    }

    private boolean h(float f11, float f12) {
        if (this.f3361a == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f3361a.getPadding(this.f3371e2);
        int i11 = this.Q;
        int i12 = this.A;
        int i13 = i11 - i12;
        int i14 = (this.N + thumbOffset) - i12;
        int i15 = this.M + i14;
        Rect rect = this.f3371e2;
        return f11 > ((float) i14) && f11 < ((float) (((i15 + rect.left) + rect.right) + i12)) && f12 > ((float) i13) && f12 < ((float) (this.f3385s1 + i12));
    }

    private Layout i(CharSequence charSequence) {
        return new StaticLayout(charSequence, this.f3389y1, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, r2)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private void k() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f3383q;
            if (string == null) {
                string = getResources().getString(h0.h.f33227b);
            }
            ViewCompat.x0(this, string);
        }
    }

    private void l() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f3381o;
            if (string == null) {
                string = getResources().getString(h0.h.f33228c);
            }
            ViewCompat.x0(this, string);
        }
    }

    private void m(int i11, int i12) {
        setSwitchTypeface(i11 != 1 ? i11 != 2 ? i11 != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF, i12);
    }

    private void n() {
        if (this.f3369d2 == null && this.f3366c2.b() && androidx.emoji2.text.e.k()) {
            androidx.emoji2.text.e eVarC = androidx.emoji2.text.e.c();
            int iG = eVarC.g();
            if (iG == 3 || iG == 0) {
                b bVar = new b(this);
                this.f3369d2 = bVar;
                eVarC.v(bVar);
            }
        }
    }

    private void o(MotionEvent motionEvent) {
        this.f3388y = 0;
        boolean targetCheckedState = true;
        boolean z11 = motionEvent.getAction() == 1 && isEnabled();
        boolean zIsChecked = isChecked();
        if (z11) {
            this.D.computeCurrentVelocity(1000);
            float xVelocity = this.D.getXVelocity();
            if (Math.abs(xVelocity) <= this.E) {
                targetCheckedState = getTargetCheckedState();
            } else if (!d1.b(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                targetCheckedState = false;
            }
        } else {
            targetCheckedState = zIsChecked;
        }
        if (targetCheckedState != zIsChecked) {
            playSoundEffect(0);
        }
        setChecked(targetCheckedState);
        e(motionEvent);
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f3383q = charSequence;
        this.f3384r = g(charSequence);
        this.Y1 = null;
        if (this.f3386x) {
            n();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f3381o = charSequence;
        this.f3382p = g(charSequence);
        this.X1 = null;
        if (this.f3386x) {
            n();
        }
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        int i11;
        int i12;
        Rect rect = this.f3371e2;
        int i13 = this.N;
        int i14 = this.Q;
        int i15 = this.f3368d1;
        int i16 = this.f3385s1;
        int thumbOffset = getThumbOffset() + i13;
        Drawable drawable = this.f3361a;
        Rect rectD = drawable != null ? b0.d(drawable) : b0.f3462c;
        Drawable drawable2 = this.f3372f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i17 = rect.left;
            thumbOffset += i17;
            if (rectD != null) {
                int i18 = rectD.left;
                if (i18 > i17) {
                    i13 += i18 - i17;
                }
                int i19 = rectD.top;
                int i21 = rect.top;
                i11 = i19 > i21 ? (i19 - i21) + i14 : i14;
                int i22 = rectD.right;
                int i23 = rect.right;
                if (i22 > i23) {
                    i15 -= i22 - i23;
                }
                int i24 = rectD.bottom;
                int i25 = rect.bottom;
                if (i24 > i25) {
                    i12 = i16 - (i24 - i25);
                }
                this.f3372f.setBounds(i13, i11, i15, i12);
            } else {
                i11 = i14;
            }
            i12 = i16;
            this.f3372f.setBounds(i13, i11, i15, i12);
        }
        Drawable drawable3 = this.f3361a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i26 = thumbOffset - rect.left;
            int i27 = thumbOffset + this.M + rect.right;
            this.f3361a.setBounds(i26, i14, i27, i16);
            Drawable background = getBackground();
            if (background != null) {
                f7.a.l(background, i26, i14, i27, i16);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f11, float f12) {
        super.drawableHotspotChanged(f11, f12);
        Drawable drawable = this.f3361a;
        if (drawable != null) {
            f7.a.k(drawable, f11, f12);
        }
        Drawable drawable2 = this.f3372f;
        if (drawable2 != null) {
            f7.a.k(drawable2, f11, f12);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f3361a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f3372f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!d1.b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.H;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f3379m : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (d1.b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.H;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f3379m : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.m.o(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f3386x;
    }

    public boolean getSplitTrack() {
        return this.f3380n;
    }

    public int getSwitchMinWidth() {
        return this.f3378l;
    }

    public int getSwitchPadding() {
        return this.f3379m;
    }

    public CharSequence getTextOff() {
        return this.f3383q;
    }

    public CharSequence getTextOn() {
        return this.f3381o;
    }

    public Drawable getThumbDrawable() {
        return this.f3361a;
    }

    protected final float getThumbPosition() {
        return this.F;
    }

    public int getThumbTextPadding() {
        return this.f3377k;
    }

    public ColorStateList getThumbTintList() {
        return this.f3363b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f3365c;
    }

    public Drawable getTrackDrawable() {
        return this.f3372f;
    }

    public ColorStateList getTrackTintList() {
        return this.f3373g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f3374h;
    }

    void j() {
        setTextOnInternal(this.f3381o);
        setTextOffInternal(this.f3383q);
        requestLayout();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f3361a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f3372f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f3362a2;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f3362a2.end();
        this.f3362a2 = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3360g2);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.f3371e2;
        Drawable drawable = this.f3372f;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i11 = this.Q;
        int i12 = this.f3385s1;
        int i13 = i11 + rect.top;
        int i14 = i12 - rect.bottom;
        Drawable drawable2 = this.f3361a;
        if (drawable != null) {
            if (!this.f3380n || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectD = b0.d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectD.left;
                rect.right -= rectD.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.X1 : this.Y1;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.W1;
            if (colorStateList != null) {
                this.f3389y1.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f3389y1.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i13 + i14) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f3381o : this.f3383q;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(text);
            sb2.append(' ');
            sb2.append(charSequence);
            accessibilityNodeInfo.setText(sb2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int iMax;
        int width;
        int paddingLeft;
        int i15;
        int paddingTop;
        int height;
        super.onLayout(z11, i11, i12, i13, i14);
        int iMax2 = 0;
        if (this.f3361a != null) {
            Rect rect = this.f3371e2;
            Drawable drawable = this.f3372f;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectD = b0.d(this.f3361a);
            iMax = Math.max(0, rectD.left - rect.left);
            iMax2 = Math.max(0, rectD.right - rect.right);
        } else {
            iMax = 0;
        }
        if (d1.b(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.H + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.H) + iMax + iMax2;
        }
        int gravity = getGravity() & com.adyen.threeds2.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        if (gravity == 16) {
            int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
            i15 = this.L;
            paddingTop = paddingTop2 - (i15 / 2);
        } else {
            if (gravity == 80) {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.L;
                this.N = paddingLeft;
                this.Q = paddingTop;
                this.f3385s1 = height;
                this.f3368d1 = width;
            }
            paddingTop = getPaddingTop();
            i15 = this.L;
        }
        height = i15 + paddingTop;
        this.N = paddingLeft;
        this.Q = paddingTop;
        this.f3385s1 = height;
        this.f3368d1 = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i11, int i12) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.f3386x) {
            if (this.X1 == null) {
                this.X1 = i(this.f3382p);
            }
            if (this.Y1 == null) {
                this.Y1 = i(this.f3384r);
            }
        }
        Rect rect = this.f3371e2;
        Drawable drawable = this.f3361a;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f3361a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f3361a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.M = Math.max(this.f3386x ? Math.max(this.X1.getWidth(), this.Y1.getWidth()) + (this.f3377k * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.f3372f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f3372f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.f3361a;
        if (drawable3 != null) {
            Rect rectD = b0.d(drawable3);
            iMax = Math.max(iMax, rectD.left);
            iMax2 = Math.max(iMax2, rectD.right);
        }
        int iMax3 = this.f3387x1 ? Math.max(this.f3378l, (this.M * 2) + iMax + iMax2) : this.f3378l;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.H = iMax3;
        this.L = iMax4;
        super.onMeasure(i11, i12);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f3381o : this.f3383q;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            android.view.VelocityTracker r0 = r6.D
            r0.addMovement(r7)
            int r0 = r7.getActionMasked()
            r1 = 1
            if (r0 == 0) goto L9d
            r2 = 2
            if (r0 == r1) goto L89
            if (r0 == r2) goto L16
            r3 = 3
            if (r0 == r3) goto L89
            goto Lb7
        L16:
            int r0 = r6.f3388y
            if (r0 == r1) goto L55
            if (r0 == r2) goto L1e
            goto Lb7
        L1e:
            float r7 = r7.getX()
            int r0 = r6.getThumbScrollRange()
            float r2 = r6.B
            float r2 = r7 - r2
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            if (r0 == 0) goto L32
            float r0 = (float) r0
            float r2 = r2 / r0
            goto L3b
        L32:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L38
            r2 = r3
            goto L3b
        L38:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = r0
        L3b:
            boolean r0 = androidx.appcompat.widget.d1.b(r6)
            if (r0 == 0) goto L42
            float r2 = -r2
        L42:
            float r0 = r6.F
            float r0 = r0 + r2
            float r0 = f(r0, r4, r3)
            float r2 = r6.F
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L54
            r6.B = r7
            r6.setThumbPosition(r0)
        L54:
            return r1
        L55:
            float r0 = r7.getX()
            float r3 = r7.getY()
            float r4 = r6.B
            float r4 = r0 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.A
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 > 0) goto L7b
            float r4 = r6.C
            float r4 = r3 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.A
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto Lb7
        L7b:
            r6.f3388y = r2
            android.view.ViewParent r7 = r6.getParent()
            r7.requestDisallowInterceptTouchEvent(r1)
            r6.B = r0
            r6.C = r3
            return r1
        L89:
            int r0 = r6.f3388y
            if (r0 != r2) goto L94
            r6.o(r7)
            super.onTouchEvent(r7)
            return r1
        L94:
            r0 = 0
            r6.f3388y = r0
            android.view.VelocityTracker r0 = r6.D
            r0.clear()
            goto Lb7
        L9d:
            float r0 = r7.getX()
            float r2 = r7.getY()
            boolean r3 = r6.isEnabled()
            if (r3 == 0) goto Lb7
            boolean r3 = r6.h(r0, r2)
            if (r3 == 0) goto Lb7
            r6.f3388y = r1
            r6.B = r0
            r6.C = r2
        Lb7:
            boolean r7 = super.onTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z11) {
        super.setAllCaps(z11);
        getEmojiTextViewHelper().d(z11);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z11) {
        super.setChecked(z11);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            l();
        } else {
            k();
        }
        if (getWindowToken() != null && isLaidOut()) {
            a(zIsChecked);
        } else {
            d();
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.m.p(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z11) {
        getEmojiTextViewHelper().e(z11);
        setTextOnInternal(this.f3381o);
        setTextOffInternal(this.f3383q);
        requestLayout();
    }

    protected final void setEnforceSwitchWidth(boolean z11) {
        this.f3387x1 = z11;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z11) {
        if (this.f3386x != z11) {
            this.f3386x = z11;
            requestLayout();
            if (z11) {
                n();
            }
        }
    }

    public void setSplitTrack(boolean z11) {
        this.f3380n = z11;
        invalidate();
    }

    public void setSwitchMinWidth(int i11) {
        this.f3378l = i11;
        requestLayout();
    }

    public void setSwitchPadding(int i11) {
        this.f3379m = i11;
        requestLayout();
    }

    public void setSwitchTextAppearance(Context context, int i11) {
        s0 s0VarT = s0.t(context, i11, h0.j.f33251a3);
        ColorStateList colorStateListC = s0VarT.c(h0.j.f33275e3);
        if (colorStateListC != null) {
            this.W1 = colorStateListC;
        } else {
            this.W1 = getTextColors();
        }
        int iF = s0VarT.f(h0.j.f33257b3, 0);
        if (iF != 0) {
            float f11 = iF;
            if (f11 != this.f3389y1.getTextSize()) {
                this.f3389y1.setTextSize(f11);
                requestLayout();
            }
        }
        m(s0VarT.k(h0.j.f33263c3, -1), s0VarT.k(h0.j.f33269d3, -1));
        if (s0VarT.a(h0.j.f33332p3, false)) {
            this.Z1 = new l0.a(getContext());
        } else {
            this.Z1 = null;
        }
        setTextOnInternal(this.f3381o);
        setTextOffInternal(this.f3383q);
        s0VarT.x();
    }

    public void setSwitchTypeface(Typeface typeface, int i11) {
        if (i11 <= 0) {
            this.f3389y1.setFakeBoldText(false);
            this.f3389y1.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i11) : Typeface.create(typeface, i11);
            setSwitchTypeface(typefaceDefaultFromStyle);
            int i12 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i11;
            this.f3389y1.setFakeBoldText((i12 & 1) != 0);
            this.f3389y1.setTextSkewX((i12 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        k();
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            l();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f3361a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f3361a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    void setThumbPosition(float f11) {
        this.F = f11;
        invalidate();
    }

    public void setThumbResource(int i11) {
        setThumbDrawable(i0.a.b(getContext(), i11));
    }

    public void setThumbTextPadding(int i11) {
        this.f3377k = i11;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f3363b = colorStateList;
        this.f3367d = true;
        b();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f3365c = mode;
        this.f3370e = true;
        b();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f3372f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f3372f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i11) {
        setTrackDrawable(i0.a.b(getContext(), i11));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f3373g = colorStateList;
        this.f3375i = true;
        c();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f3374h = mode;
        this.f3376j = true;
        c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3361a || drawable == this.f3372f;
    }

    public SwitchCompat(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h0.a.P);
    }

    public SwitchCompat(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f3363b = null;
        this.f3365c = null;
        this.f3367d = false;
        this.f3370e = false;
        this.f3373g = null;
        this.f3374h = null;
        this.f3375i = false;
        this.f3376j = false;
        this.D = VelocityTracker.obtain();
        this.f3387x1 = true;
        this.f3371e2 = new Rect();
        n0.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f3389y1 = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = h0.j.L2;
        s0 s0VarV = s0.v(context, attributeSet, iArr, i11, 0);
        ViewCompat.h0(this, context, iArr, attributeSet, s0VarV.r(), i11, 0);
        Drawable drawableG = s0VarV.g(h0.j.O2);
        this.f3361a = drawableG;
        if (drawableG != null) {
            drawableG.setCallback(this);
        }
        Drawable drawableG2 = s0VarV.g(h0.j.X2);
        this.f3372f = drawableG2;
        if (drawableG2 != null) {
            drawableG2.setCallback(this);
        }
        setTextOnInternal(s0VarV.p(h0.j.M2));
        setTextOffInternal(s0VarV.p(h0.j.N2));
        this.f3386x = s0VarV.a(h0.j.P2, true);
        this.f3377k = s0VarV.f(h0.j.U2, 0);
        this.f3378l = s0VarV.f(h0.j.R2, 0);
        this.f3379m = s0VarV.f(h0.j.S2, 0);
        this.f3380n = s0VarV.a(h0.j.Q2, false);
        ColorStateList colorStateListC = s0VarV.c(h0.j.V2);
        if (colorStateListC != null) {
            this.f3363b = colorStateListC;
            this.f3367d = true;
        }
        PorterDuff.Mode modeE = b0.e(s0VarV.k(h0.j.W2, -1), null);
        if (this.f3365c != modeE) {
            this.f3365c = modeE;
            this.f3370e = true;
        }
        if (this.f3367d || this.f3370e) {
            b();
        }
        ColorStateList colorStateListC2 = s0VarV.c(h0.j.Y2);
        if (colorStateListC2 != null) {
            this.f3373g = colorStateListC2;
            this.f3375i = true;
        }
        PorterDuff.Mode modeE2 = b0.e(s0VarV.k(h0.j.Z2, -1), null);
        if (this.f3374h != modeE2) {
            this.f3374h = modeE2;
            this.f3376j = true;
        }
        if (this.f3375i || this.f3376j) {
            c();
        }
        int iN = s0VarV.n(h0.j.T2, 0);
        if (iN != 0) {
            setSwitchTextAppearance(context, iN);
        }
        w wVar = new w(this);
        this.f3364b2 = wVar;
        wVar.m(attributeSet, i11);
        s0VarV.x();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.A = viewConfiguration.getScaledTouchSlop();
        this.E = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().c(attributeSet, i11);
        refreshDrawableState();
        setChecked(isChecked());
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f3389y1.getTypeface() == null || this.f3389y1.getTypeface().equals(typeface)) && (this.f3389y1.getTypeface() != null || typeface == null)) {
            return;
        }
        this.f3389y1.setTypeface(typeface);
        requestLayout();
        invalidate();
    }
}
