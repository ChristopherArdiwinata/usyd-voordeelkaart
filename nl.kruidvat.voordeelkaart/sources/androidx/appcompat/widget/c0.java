package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewPropertyAnimatorCompat;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: DropDownListView.java */
/* JADX INFO: loaded from: classes.dex */
class c0 extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f3495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f3501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3503i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f3504j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ViewPropertyAnimatorCompat f3505k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.core.widget.j f3506l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    f f3507m;

    /* JADX INFO: compiled from: DropDownListView.java */
    static class a {
        static void a(View view, float f11, float f12) {
            view.drawableHotspotChanged(f11, f12);
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Method f3508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f3509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Method f3510c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static boolean f3511d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Boolean.TYPE;
                Class cls3 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
                f3508a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f3509b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f3510c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f3511d = true;
            } catch (NoSuchMethodException e11) {
                e11.printStackTrace();
            }
        }

        static boolean a() {
            return f3511d;
        }

        static void b(c0 c0Var, int i11, View view) {
            try {
                f3508a.invoke(c0Var, Integer.valueOf(i11), view, Boolean.FALSE, -1, -1);
                f3509b.invoke(c0Var, Integer.valueOf(i11));
                f3510c.invoke(c0Var, Integer.valueOf(i11));
            } catch (IllegalAccessException e11) {
                e11.printStackTrace();
            } catch (InvocationTargetException e12) {
                e12.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    static class c {
        static boolean a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        static void b(AbsListView absListView, boolean z11) {
            absListView.setSelectedChildViewEnabled(z11);
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    private static class d extends j0.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3512b;

        d(Drawable drawable) {
            super(drawable);
            this.f3512b = true;
        }

        void b(boolean z11) {
            this.f3512b = z11;
        }

        @Override // j0.a, android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            if (this.f3512b) {
                super.draw(canvas);
            }
        }

        @Override // j0.a, android.graphics.drawable.Drawable
        public void setHotspot(float f11, float f12) {
            if (this.f3512b) {
                super.setHotspot(f11, f12);
            }
        }

        @Override // j0.a, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i11, int i12, int i13, int i14) {
            if (this.f3512b) {
                super.setHotspotBounds(i11, i12, i13, i14);
            }
        }

        @Override // j0.a, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f3512b) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // j0.a, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z11, boolean z12) {
            if (this.f3512b) {
                return super.setVisible(z11, z12);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Field f3513a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e11) {
                e11.printStackTrace();
            }
            f3513a = declaredField;
        }

        static boolean a(AbsListView absListView) {
            Field field = f3513a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e11) {
                e11.printStackTrace();
                return false;
            }
        }

        static void b(AbsListView absListView, boolean z11) {
            Field field = f3513a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z11));
                } catch (IllegalAccessException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    private class f implements Runnable {
        f() {
        }

        public void a() {
            c0 c0Var = c0.this;
            c0Var.f3507m = null;
            c0Var.removeCallbacks(this);
        }

        public void b() {
            c0.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            c0 c0Var = c0.this;
            c0Var.f3507m = null;
            c0Var.drawableStateChanged();
        }
    }

    c0(@NonNull Context context, boolean z11) {
        super(context, null, h0.a.E);
        this.f3495a = new Rect();
        this.f3496b = 0;
        this.f3497c = 0;
        this.f3498d = 0;
        this.f3499e = 0;
        this.f3503i = z11;
        setCacheColorHint(0);
    }

    private void a() {
        this.f3504j = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f3500f - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.f3505k;
        if (viewPropertyAnimatorCompat != null) {
            viewPropertyAnimatorCompat.c();
            this.f3505k = null;
        }
    }

    private void b(View view, int i11) {
        performItemClick(view, i11, getItemIdAtPosition(i11));
    }

    private void c(Canvas canvas) {
        Drawable selector;
        if (this.f3495a.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f3495a);
        selector.draw(canvas);
    }

    private void f(int i11, View view) {
        Rect rect = this.f3495a;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f3496b;
        rect.top -= this.f3497c;
        rect.right += this.f3498d;
        rect.bottom += this.f3499e;
        boolean zJ = j();
        if (view.isEnabled() != zJ) {
            k(!zJ);
            if (i11 != -1) {
                refreshDrawableState();
            }
        }
    }

    private void g(int i11, View view) {
        Drawable selector = getSelector();
        boolean z11 = (selector == null || i11 == -1) ? false : true;
        if (z11) {
            selector.setVisible(false, false);
        }
        f(i11, view);
        if (z11) {
            Rect rect = this.f3495a;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            f7.a.k(selector, fExactCenterX, fExactCenterY);
        }
    }

    private void h(int i11, View view, float f11, float f12) {
        g(i11, view);
        Drawable selector = getSelector();
        if (selector == null || i11 == -1) {
            return;
        }
        f7.a.k(selector, f11, f12);
    }

    private void i(View view, int i11, float f11, float f12) {
        View childAt;
        this.f3504j = true;
        a.a(this, f11, f12);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i12 = this.f3500f;
        if (i12 != -1 && (childAt = getChildAt(i12 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f3500f = i11;
        a.a(view, f11 - view.getLeft(), f12 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        h(i11, view, f11, f12);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    private boolean j() {
        return Build.VERSION.SDK_INT >= 33 ? c.a(this) : e.a(this);
    }

    private void k(boolean z11) {
        if (Build.VERSION.SDK_INT >= 33) {
            c.b(this, z11);
        } else {
            e.b(this, z11);
        }
    }

    private boolean l() {
        return this.f3504j;
    }

    private void m() {
        Drawable selector = getSelector();
        if (selector != null && l() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    private void setSelectorEnabled(boolean z11) {
        d dVar = this.f3501g;
        if (dVar != null) {
            dVar.b(z11);
        }
    }

    public int d(int i11, int i12, int i13, int i14, int i15) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        View view = null;
        while (i16 < count) {
            int itemViewType = adapter.getItemViewType(i16);
            if (itemViewType != i17) {
                view = null;
                i17 = itemViewType;
            }
            view = adapter.getView(i16, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i19 = layoutParams.height;
            view.measure(i11, i19 > 0 ? View.MeasureSpec.makeMeasureSpec(i19, WXVideoFileObject.FILE_SIZE_LIMIT) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i16 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i14) {
                return (i15 < 0 || i16 <= i15 || i18 <= 0 || measuredHeight == i14) ? i14 : i18;
            }
            if (i15 >= 0 && i16 >= i15) {
                i18 = measuredHeight;
            }
            i16++;
        }
        return measuredHeight;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f3507m != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        m();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean e(android.view.MotionEvent r8, int r9) {
        /*
            r7 = this;
            int r0 = r8.getActionMasked()
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L16
            r3 = 2
            if (r0 == r3) goto L14
            r9 = 3
            if (r0 == r9) goto L11
        Le:
            r3 = r1
            r9 = r2
            goto L46
        L11:
            r9 = r2
            r3 = r9
            goto L46
        L14:
            r3 = r1
            goto L17
        L16:
            r3 = r2
        L17:
            int r9 = r8.findPointerIndex(r9)
            if (r9 >= 0) goto L1e
            goto L11
        L1e:
            float r4 = r8.getX(r9)
            int r4 = (int) r4
            float r9 = r8.getY(r9)
            int r9 = (int) r9
            int r5 = r7.pointToPosition(r4, r9)
            r6 = -1
            if (r5 != r6) goto L31
            r9 = r1
            goto L46
        L31:
            int r3 = r7.getFirstVisiblePosition()
            int r3 = r5 - r3
            android.view.View r3 = r7.getChildAt(r3)
            float r4 = (float) r4
            float r9 = (float) r9
            r7.i(r3, r5, r4, r9)
            if (r0 != r1) goto Le
            r7.b(r3, r5)
            goto Le
        L46:
            if (r3 == 0) goto L4a
            if (r9 == 0) goto L4d
        L4a:
            r7.a()
        L4d:
            if (r3 == 0) goto L65
            androidx.core.widget.j r9 = r7.f3506l
            if (r9 != 0) goto L5a
            androidx.core.widget.j r9 = new androidx.core.widget.j
            r9.<init>(r7)
            r7.f3506l = r9
        L5a:
            androidx.core.widget.j r9 = r7.f3506l
            r9.m(r1)
            androidx.core.widget.j r9 = r7.f3506l
            r9.onTouch(r7, r8)
            return r3
        L65:
            androidx.core.widget.j r8 = r7.f3506l
            if (r8 == 0) goto L6c
            r8.m(r2)
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.c0.e(android.view.MotionEvent, int):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f3503i || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f3503i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f3503i || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f3503i && this.f3502h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f3507m = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(@NonNull MotionEvent motionEvent) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f3507m == null) {
            f fVar = new f();
            this.f3507m = fVar;
            fVar.b();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i11 < 30 || !b.a()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    b.b(this, iPointToPosition, childAt);
                }
            }
            m();
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f3500f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f3507m;
        if (fVar != null) {
            fVar.a();
        }
        return super.onTouchEvent(motionEvent);
    }

    void setListSelectionHidden(boolean z11) {
        this.f3502h = z11;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar = drawable != null ? new d(drawable) : null;
        this.f3501g = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f3496b = rect.left;
        this.f3497c = rect.top;
        this.f3498d = rect.right;
        this.f3499e = rect.bottom;
    }
}
