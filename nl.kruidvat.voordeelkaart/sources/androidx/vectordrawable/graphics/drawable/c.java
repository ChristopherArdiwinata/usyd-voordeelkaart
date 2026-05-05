package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import d7.h;
import d7.k;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: AnimatedVectorDrawableCompat.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends f implements Animatable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0121c f8533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f8534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArgbEvaluator f8535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f8536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Animator.AnimatorListener f8537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList<androidx.vectordrawable.graphics.drawable.b> f8538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Drawable.Callback f8539h;

    /* JADX INFO: compiled from: AnimatedVectorDrawableCompat.java */
    class a implements Drawable.Callback {
        a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            c.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j11) {
            c.this.scheduleSelf(runnable, j11);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            c.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: compiled from: AnimatedVectorDrawableCompat.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(c.this.f8538g);
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((androidx.vectordrawable.graphics.drawable.b) arrayList.get(i11)).b(c.this);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(c.this.f8538g);
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((androidx.vectordrawable.graphics.drawable.b) arrayList.get(i11)).c(c.this);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimatedVectorDrawableCompat.java */
    private static class C0121c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f8543b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        AnimatorSet f8544c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ArrayList<Animator> f8545d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        f2.a<Animator, String> f8546e;

        public C0121c(Context context, C0121c c0121c, Drawable.Callback callback, Resources resources) {
            if (c0121c != null) {
                this.f8542a = c0121c.f8542a;
                g gVar = c0121c.f8543b;
                if (gVar != null) {
                    Drawable.ConstantState constantState = gVar.getConstantState();
                    if (resources != null) {
                        this.f8543b = (g) constantState.newDrawable(resources);
                    } else {
                        this.f8543b = (g) constantState.newDrawable();
                    }
                    g gVar2 = (g) this.f8543b.mutate();
                    this.f8543b = gVar2;
                    gVar2.setCallback(callback);
                    this.f8543b.setBounds(c0121c.f8543b.getBounds());
                    this.f8543b.g(false);
                }
                ArrayList<Animator> arrayList = c0121c.f8545d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f8545d = new ArrayList<>(size);
                    this.f8546e = new f2.a<>(size);
                    for (int i11 = 0; i11 < size; i11++) {
                        Animator animator = c0121c.f8545d.get(i11);
                        Animator animatorClone = animator.clone();
                        String str = c0121c.f8546e.get(animator);
                        animatorClone.setTarget(this.f8543b.c(str));
                        this.f8545d.add(animatorClone);
                        this.f8546e.put(animatorClone, str);
                    }
                    a();
                }
            }
        }

        public void a() {
            if (this.f8544c == null) {
                this.f8544c = new AnimatorSet();
            }
            this.f8544c.playTogether(this.f8545d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f8542a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    c() {
        this(null, null, null);
    }

    public static c a(@NonNull Context context, int i11) {
        c cVar = new c(context);
        Drawable drawableF = h.f(context.getResources(), i11, context.getTheme());
        cVar.f8548a = drawableF;
        drawableF.setCallback(cVar.f8539h);
        cVar.f8536e = new d(cVar.f8548a.getConstantState());
        return cVar;
    }

    private static void c(@NonNull AnimatedVectorDrawable animatedVectorDrawable, @NonNull androidx.vectordrawable.graphics.drawable.b bVar) {
        animatedVectorDrawable.registerAnimationCallback(bVar.a());
    }

    private void d() {
        Animator.AnimatorListener animatorListener = this.f8537f;
        if (animatorListener != null) {
            this.f8533b.f8544c.removeListener(animatorListener);
            this.f8537f = null;
        }
    }

    private void e(String str, Animator animator) {
        animator.setTarget(this.f8533b.f8543b.c(str));
        C0121c c0121c = this.f8533b;
        if (c0121c.f8545d == null) {
            c0121c.f8545d = new ArrayList<>();
            this.f8533b.f8546e = new f2.a<>();
        }
        this.f8533b.f8545d.add(animator);
        this.f8533b.f8546e.put(animator, str);
    }

    private static boolean g(AnimatedVectorDrawable animatedVectorDrawable, androidx.vectordrawable.graphics.drawable.b bVar) {
        return animatedVectorDrawable.unregisterAnimationCallback(bVar.a());
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            f7.a.a(drawable, theme);
        }
    }

    public void b(@NonNull androidx.vectordrawable.graphics.drawable.b bVar) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            c((AnimatedVectorDrawable) drawable, bVar);
            return;
        }
        if (bVar == null) {
            return;
        }
        if (this.f8538g == null) {
            this.f8538g = new ArrayList<>();
        }
        if (this.f8538g.contains(bVar)) {
            return;
        }
        this.f8538g.add(bVar);
        if (this.f8537f == null) {
            this.f8537f = new b();
        }
        this.f8533b.f8544c.addListener(this.f8537f);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            return f7.a.b(drawable);
        }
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
        this.f8533b.f8543b.draw(canvas);
        if (this.f8533b.f8544c.isStarted()) {
            invalidateSelf();
        }
    }

    public boolean f(@NonNull androidx.vectordrawable.graphics.drawable.b bVar) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            g((AnimatedVectorDrawable) drawable, bVar);
        }
        ArrayList<androidx.vectordrawable.graphics.drawable.b> arrayList = this.f8538g;
        if (arrayList == null || bVar == null) {
            return false;
        }
        boolean zRemove = arrayList.remove(bVar);
        if (this.f8538g.size() == 0) {
            d();
        }
        return zRemove;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f8548a;
        return drawable != null ? f7.a.d(drawable) : this.f8533b.f8543b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f8548a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f8533b.f8542a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f8548a;
        return drawable != null ? f7.a.e(drawable) : this.f8533b.f8543b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f8548a != null) {
            return new d(this.f8548a.getConstantState());
        }
        return null;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f8548a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f8533b.f8543b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f8548a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f8533b.f8543b.getIntrinsicWidth();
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
        return drawable != null ? drawable.getOpacity() : this.f8533b.f8543b.getOpacity();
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

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            f7.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayS = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8523e);
                    int resourceId = typedArrayS.getResourceId(0, 0);
                    if (resourceId != 0) {
                        g gVarB = g.b(resources, resourceId, theme);
                        gVarB.g(false);
                        gVarB.setCallback(this.f8539h);
                        g gVar = this.f8533b.f8543b;
                        if (gVar != null) {
                            gVar.setCallback(null);
                        }
                        this.f8533b.f8543b = gVarB;
                    }
                    typedArrayS.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, androidx.vectordrawable.graphics.drawable.a.f8524f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f8534c;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        e(string, e.a(context, resourceId2));
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f8533b.a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f8548a;
        return drawable != null ? f7.a.h(drawable) : this.f8533b.f8543b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f8548a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f8533b.f8544c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f8548a;
        return drawable != null ? drawable.isStateful() : this.f8533b.f8543b.isStateful();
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
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f8533b.f8543b.setBounds(rect);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i11) {
        Drawable drawable = this.f8548a;
        return drawable != null ? drawable.setLevel(i11) : this.f8533b.f8543b.setLevel(i11);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f8548a;
        return drawable != null ? drawable.setState(iArr) : this.f8533b.f8543b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            drawable.setAlpha(i11);
        } else {
            this.f8533b.f8543b.setAlpha(i11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z11) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            f7.a.j(drawable, z11);
        } else {
            this.f8533b.f8543b.setAutoMirrored(z11);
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
            this.f8533b.f8543b.setTint(i11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            f7.a.o(drawable, colorStateList);
        } else {
            this.f8533b.f8543b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            f7.a.p(drawable, mode);
        } else {
            this.f8533b.f8543b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            return drawable.setVisible(z11, z12);
        }
        this.f8533b.f8543b.setVisible(z11, z12);
        return super.setVisible(z11, z12);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f8533b.f8544c.isStarted()) {
                return;
            }
            this.f8533b.f8544c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f8533b.f8544c.end();
        }
    }

    private c(Context context) {
        this(context, null, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f8548a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f8533b.f8543b.setColorFilter(colorFilter);
        }
    }

    /* JADX INFO: compiled from: AnimatedVectorDrawableCompat.java */
    private static class d extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f8547a;

        public d(Drawable.ConstantState constantState) {
            this.f8547a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f8547a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f8547a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            c cVar = new c();
            Drawable drawableNewDrawable = this.f8547a.newDrawable();
            cVar.f8548a = drawableNewDrawable;
            drawableNewDrawable.setCallback(cVar.f8539h);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            c cVar = new c();
            Drawable drawableNewDrawable = this.f8547a.newDrawable(resources);
            cVar.f8548a = drawableNewDrawable;
            drawableNewDrawable.setCallback(cVar.f8539h);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            c cVar = new c();
            Drawable drawableNewDrawable = this.f8547a.newDrawable(resources, theme);
            cVar.f8548a = drawableNewDrawable;
            drawableNewDrawable.setCallback(cVar.f8539h);
            return cVar;
        }
    }

    private c(Context context, C0121c c0121c, Resources resources) {
        this.f8535d = null;
        this.f8537f = null;
        this.f8538g = null;
        a aVar = new a();
        this.f8539h = aVar;
        this.f8534c = context;
        if (c0121c != null) {
            this.f8533b = c0121c;
        } else {
            this.f8533b = new C0121c(context, c0121c, aVar, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
