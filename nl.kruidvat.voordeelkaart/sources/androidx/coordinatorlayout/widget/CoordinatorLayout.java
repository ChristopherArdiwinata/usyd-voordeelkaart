package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.a0;
import androidx.core.view.b0;
import androidx.core.view.l;
import androidx.core.view.y;
import androidx.core.view.z;
import com.adyen.threeds2.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements y, z {
    static final String A;
    static final Class<?>[] B;
    static final ThreadLocal<Map<String, Constructor<c>>> C;
    static final Comparator<View> D;
    private static final n7.d<Rect> E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<View> f6240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.coordinatorlayout.widget.a<View> f6241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<View> f6242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<View> f6243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f6244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f6245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f6246g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6247h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6248i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f6249j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f6250k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f6251l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private g f6252m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f6253n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private WindowInsetsCompat f6254o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f6255p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f6256q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ViewGroup.OnHierarchyChangeListener f6257r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private b0 f6258x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final a0 f6259y;

    class a implements b0 {
        a() {
        }

        @Override // androidx.core.view.b0
        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            return CoordinatorLayout.this.W(windowInsetsCompat);
        }
    }

    public interface b {
        @NonNull
        c getBehavior();
    }

    public static abstract class c<V extends View> {
        public c() {
        }

        public boolean A(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull Rect rect, boolean z11) {
            return false;
        }

        public Parcelable C(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        public boolean D(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, @NonNull View view2, int i11) {
            return false;
        }

        public boolean E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, @NonNull View view2, int i11, int i12) {
            if (i12 == 0) {
                return D(coordinatorLayout, v11, view, view2, i11);
            }
            return false;
        }

        public void G(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, int i11) {
            if (i11 == 0) {
                F(coordinatorLayout, v11, view);
            }
        }

        public boolean H(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull MotionEvent motionEvent) {
            return false;
        }

        public boolean e(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11) {
            return h(coordinatorLayout, v11) > 0.0f;
        }

        public boolean f(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull Rect rect) {
            return false;
        }

        public int g(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11) {
            return -16777216;
        }

        public float h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11) {
            return 0.0f;
        }

        public boolean i(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view) {
            return false;
        }

        public boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view) {
            return false;
        }

        public boolean o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull MotionEvent motionEvent) {
            return false;
        }

        public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, int i11) {
            return false;
        }

        public boolean q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, int i11, int i12, int i13, int i14) {
            return false;
        }

        public boolean r(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, float f11, float f12, boolean z11) {
            return false;
        }

        public boolean s(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, float f11, float f12) {
            return false;
        }

        public void u(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, int i11, int i12, @NonNull int[] iArr, int i13) {
            if (i13 == 0) {
                t(coordinatorLayout, v11, view, i11, i12, iArr);
            }
        }

        @Deprecated
        public void w(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, int i11, int i12, int i13, int i14, int i15) {
            if (i15 == 0) {
                v(coordinatorLayout, v11, view, i11, i12, i13, i14);
            }
        }

        public void x(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, int i11, int i12, int i13, int i14, int i15, @NonNull int[] iArr) {
            iArr[0] = iArr[0] + i13;
            iArr[1] = iArr[1] + i14;
            w(coordinatorLayout, v11, view, i11, i12, i13, i14, i15);
        }

        public void z(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, @NonNull View view2, int i11, int i12) {
            if (i12 == 0) {
                y(coordinatorLayout, v11, view, view2, i11);
            }
        }

        public c(Context context, AttributeSet attributeSet) {
        }

        public void n() {
        }

        public void k(@NonNull f fVar) {
        }

        public void B(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull Parcelable parcelable) {
        }

        @Deprecated
        public void F(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view) {
        }

        @NonNull
        public WindowInsetsCompat j(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull WindowInsetsCompat windowInsetsCompat) {
            return windowInsetsCompat;
        }

        public void m(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view) {
        }

        @Deprecated
        public void y(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, @NonNull View view2, int i11) {
        }

        @Deprecated
        public void t(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, int i11, int i12, @NonNull int[] iArr) {
        }

        @Deprecated
        public void v(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v11, @NonNull View view, int i11, int i12, int i13, int i14) {
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface d {
        Class<? extends c> value();
    }

    private class e implements ViewGroup.OnHierarchyChangeListener {
        e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f6257r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.H(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f6257r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    class g implements ViewTreeObserver.OnPreDrawListener {
        g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.H(0);
            return true;
        }
    }

    static class i implements Comparator<View> {
        i() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fK = ViewCompat.K(view);
            float fK2 = ViewCompat.K(view2);
            if (fK > fK2) {
                return -1;
            }
            return fK < fK2 ? 1 : 0;
        }
    }

    static {
        Package r02 = CoordinatorLayout.class.getPackage();
        A = r02 != null ? r02.getName() : null;
        D = new i();
        B = new Class[]{Context.class, AttributeSet.class};
        C = new ThreadLocal<>();
        E = new n7.f(12);
    }

    public CoordinatorLayout(@NonNull Context context) {
        this(context, null);
    }

    private boolean A(View view) {
        return this.f6241b.j(view);
    }

    private void C(View view, int i11) {
        f fVar = (f) view.getLayoutParams();
        Rect rectA = a();
        rectA.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        if (this.f6254o != null && ViewCompat.v(this) && !ViewCompat.v(view)) {
            rectA.left += this.f6254o.j();
            rectA.top += this.f6254o.l();
            rectA.right -= this.f6254o.k();
            rectA.bottom -= this.f6254o.i();
        }
        Rect rectA2 = a();
        l.a(S(fVar.f6264c), view.getMeasuredWidth(), view.getMeasuredHeight(), rectA, rectA2, i11);
        view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
        O(rectA);
        O(rectA2);
    }

    private void D(View view, View view2, int i11) {
        Rect rectA = a();
        Rect rectA2 = a();
        try {
            t(view2, rectA);
            u(view, i11, rectA, rectA2);
            view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
        } finally {
            O(rectA);
            O(rectA2);
        }
    }

    private void E(View view, int i11, int i12) {
        f fVar = (f) view.getLayoutParams();
        int iB = l.b(T(fVar.f6264c), i12);
        int i13 = iB & 7;
        int i14 = iB & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i12 == 1) {
            i11 = width - i11;
        }
        int iW = w(i11) - measuredWidth;
        if (i13 == 1) {
            iW += measuredWidth / 2;
        } else if (i13 == 5) {
            iW += measuredWidth;
        }
        int i15 = i14 != 16 ? i14 != 80 ? 0 : measuredHeight : measuredHeight / 2;
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(iW, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(i15, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    private void F(View view, Rect rect, int i11) {
        boolean z11;
        boolean z12;
        int width;
        int i12;
        int i13;
        int i14;
        int height;
        int i15;
        int i16;
        int i17;
        if (ViewCompat.P(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            f fVar = (f) view.getLayoutParams();
            c cVarF = fVar.f();
            Rect rectA = a();
            Rect rectA2 = a();
            rectA2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (cVarF == null || !cVarF.f(this, view, rectA)) {
                rectA.set(rectA2);
            } else if (!rectA2.contains(rectA)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectA.toShortString() + " | Bounds:" + rectA2.toShortString());
            }
            O(rectA2);
            if (rectA.isEmpty()) {
                O(rectA);
                return;
            }
            int iB = l.b(fVar.f6269h, i11);
            boolean z13 = true;
            if ((iB & 48) != 48 || (i16 = (rectA.top - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - fVar.f6271j) >= (i17 = rect.top)) {
                z11 = false;
            } else {
                V(view, i17 - i16);
                z11 = true;
            }
            if ((iB & 80) == 80 && (height = ((getHeight() - rectA.bottom) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) + fVar.f6271j) < (i15 = rect.bottom)) {
                V(view, height - i15);
                z11 = true;
            }
            if (!z11) {
                V(view, 0);
            }
            if ((iB & 3) != 3 || (i13 = (rectA.left - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - fVar.f6270i) >= (i14 = rect.left)) {
                z12 = false;
            } else {
                U(view, i14 - i13);
                z12 = true;
            }
            if ((iB & 5) != 5 || (width = ((getWidth() - rectA.right) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin) + fVar.f6270i) >= (i12 = rect.right)) {
                z13 = z12;
            } else {
                U(view, width - i12);
            }
            if (!z13) {
                U(view, 0);
            }
            O(rectA);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static c K(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = A;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + com.modiface.mfecommon.utils.h.f20778d + str;
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<c>>> threadLocal = C;
            Map<String, Constructor<c>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Constructor<c> constructor = map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(B);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e11) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e11);
        }
    }

    private boolean L(MotionEvent motionEvent, int i11) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f6242c;
        z(list);
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zO = false;
        boolean z11 = false;
        for (int i12 = 0; i12 < size; i12++) {
            View view = list.get(i12);
            f fVar = (f) view.getLayoutParams();
            c cVarF = fVar.f();
            if (!(zO || z11) || actionMasked == 0) {
                if (!zO && cVarF != null) {
                    if (i11 == 0) {
                        zO = cVarF.o(this, view, motionEvent);
                    } else if (i11 == 1) {
                        zO = cVarF.H(this, view, motionEvent);
                    }
                    if (zO) {
                        this.f6250k = view;
                    }
                }
                boolean zC = fVar.c();
                boolean zI = fVar.i(this, view);
                z11 = zI && !zC;
                if (zI && !z11) {
                    break;
                }
            } else if (cVarF != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i11 == 0) {
                    cVarF.o(this, view, motionEventObtain);
                } else if (i11 == 1) {
                    cVarF.H(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zO;
    }

    private void M() {
        this.f6240a.clear();
        this.f6241b.c();
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            f fVarY = y(childAt);
            fVarY.d(this, childAt);
            this.f6241b.b(childAt);
            for (int i12 = 0; i12 < childCount; i12++) {
                if (i12 != i11) {
                    View childAt2 = getChildAt(i12);
                    if (fVarY.b(this, childAt, childAt2)) {
                        if (!this.f6241b.d(childAt2)) {
                            this.f6241b.b(childAt2);
                        }
                        this.f6241b.a(childAt2, childAt);
                    }
                }
            }
        }
        this.f6240a.addAll(this.f6241b.i());
        Collections.reverse(this.f6240a);
    }

    private static void O(@NonNull Rect rect) {
        rect.setEmpty();
        E.a(rect);
    }

    private void Q(boolean z11) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            c cVarF = ((f) childAt.getLayoutParams()).f();
            if (cVarF != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z11) {
                    cVarF.o(this, childAt, motionEventObtain);
                } else {
                    cVarF.H(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            ((f) getChildAt(i12).getLayoutParams()).m();
        }
        this.f6250k = null;
        this.f6247h = false;
    }

    private static int R(int i11) {
        if (i11 == 0) {
            return 17;
        }
        return i11;
    }

    private static int S(int i11) {
        if ((i11 & 7) == 0) {
            i11 |= 8388611;
        }
        return (i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0 ? i11 | 48 : i11;
    }

    private static int T(int i11) {
        if (i11 == 0) {
            return 8388661;
        }
        return i11;
    }

    private void U(View view, int i11) {
        f fVar = (f) view.getLayoutParams();
        int i12 = fVar.f6270i;
        if (i12 != i11) {
            ViewCompat.S(view, i11 - i12);
            fVar.f6270i = i11;
        }
    }

    private void V(View view, int i11) {
        f fVar = (f) view.getLayoutParams();
        int i12 = fVar.f6271j;
        if (i12 != i11) {
            ViewCompat.T(view, i11 - i12);
            fVar.f6271j = i11;
        }
    }

    private void X() {
        if (!ViewCompat.v(this)) {
            ViewCompat.u0(this, null);
            return;
        }
        if (this.f6258x == null) {
            this.f6258x = new a();
        }
        ViewCompat.u0(this, this.f6258x);
        setSystemUiVisibility(1280);
    }

    @NonNull
    private static Rect a() {
        Rect rectB = E.b();
        return rectB == null ? new Rect() : rectB;
    }

    private static int c(int i11, int i12, int i13) {
        return i11 < i12 ? i12 : i11 > i13 ? i13 : i11;
    }

    private void d(f fVar, Rect rect, int i11, int i12) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i11) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i12) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(iMax, iMax2, i11 + iMax, i12 + iMax2);
    }

    private WindowInsetsCompat e(WindowInsetsCompat windowInsetsCompat) {
        c cVarF;
        if (windowInsetsCompat.p()) {
            return windowInsetsCompat;
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (ViewCompat.v(childAt) && (cVarF = ((f) childAt.getLayoutParams()).f()) != null) {
                windowInsetsCompat = cVarF.j(this, childAt, windowInsetsCompat);
                if (windowInsetsCompat.p()) {
                    return windowInsetsCompat;
                }
            }
        }
        return windowInsetsCompat;
    }

    private void v(View view, int i11, Rect rect, Rect rect2, f fVar, int i12, int i13) {
        int iB = l.b(R(fVar.f6264c), i11);
        int iB2 = l.b(S(fVar.f6265d), i11);
        int i14 = iB & 7;
        int i15 = iB & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        int i16 = iB2 & 7;
        int i17 = iB2 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        int iWidth = i16 != 1 ? i16 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int iHeight = i17 != 16 ? i17 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i14 == 1) {
            iWidth -= i12 / 2;
        } else if (i14 != 5) {
            iWidth -= i12;
        }
        if (i15 == 16) {
            iHeight -= i13 / 2;
        } else if (i15 != 80) {
            iHeight -= i13;
        }
        rect2.set(iWidth, iHeight, i12 + iWidth, i13 + iHeight);
    }

    private int w(int i11) {
        int[] iArr = this.f6249j;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i11);
            return 0;
        }
        if (i11 >= 0 && i11 < iArr.length) {
            return iArr[i11];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i11 + " out of range for " + this);
        return 0;
    }

    private void z(List<View> list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i11 = childCount - 1; i11 >= 0; i11--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i11) : i11));
        }
        Comparator<View> comparator = D;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    public boolean B(@NonNull View view, int i11, int i12) {
        Rect rectA = a();
        t(view, rectA);
        try {
            return rectA.contains(i11, i12);
        } finally {
            O(rectA);
        }
    }

    void G(View view, int i11) {
        c cVarF;
        f fVar = (f) view.getLayoutParams();
        if (fVar.f6272k != null) {
            Rect rectA = a();
            Rect rectA2 = a();
            Rect rectA3 = a();
            t(fVar.f6272k, rectA);
            q(view, false, rectA2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            v(view, i11, rectA, rectA3, fVar, measuredWidth, measuredHeight);
            boolean z11 = (rectA3.left == rectA2.left && rectA3.top == rectA2.top) ? false : true;
            d(fVar, rectA3, measuredWidth, measuredHeight);
            int i12 = rectA3.left - rectA2.left;
            int i13 = rectA3.top - rectA2.top;
            if (i12 != 0) {
                ViewCompat.S(view, i12);
            }
            if (i13 != 0) {
                ViewCompat.T(view, i13);
            }
            if (z11 && (cVarF = fVar.f()) != null) {
                cVarF.l(this, view, fVar.f6272k);
            }
            O(rectA);
            O(rectA2);
            O(rectA3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void H(int r18) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.H(int):void");
    }

    public void I(@NonNull View view, int i11) {
        f fVar = (f) view.getLayoutParams();
        if (fVar.a()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = fVar.f6272k;
        if (view2 != null) {
            D(view, view2, i11);
            return;
        }
        int i12 = fVar.f6266e;
        if (i12 >= 0) {
            E(view, i12, i11);
        } else {
            C(view, i11);
        }
    }

    public void J(View view, int i11, int i12, int i13, int i14) {
        measureChildWithMargins(view, i11, i12, i13, i14);
    }

    void N(View view, Rect rect) {
        ((f) view.getLayoutParams()).q(rect);
    }

    void P() {
        if (this.f6248i && this.f6252m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f6252m);
        }
        this.f6253n = false;
    }

    final WindowInsetsCompat W(WindowInsetsCompat windowInsetsCompat) {
        if (n7.b.a(this.f6254o, windowInsetsCompat)) {
            return windowInsetsCompat;
        }
        this.f6254o = windowInsetsCompat;
        boolean z11 = false;
        boolean z12 = windowInsetsCompat != null && windowInsetsCompat.l() > 0;
        this.f6255p = z12;
        if (!z12 && getBackground() == null) {
            z11 = true;
        }
        setWillNotDraw(z11);
        WindowInsetsCompat windowInsetsCompatE = e(windowInsetsCompat);
        requestLayout();
        return windowInsetsCompatE;
    }

    void b() {
        if (this.f6248i) {
            if (this.f6252m == null) {
                this.f6252m = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f6252m);
        }
        this.f6253n = true;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008f  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected boolean drawChild(android.graphics.Canvas r17, android.view.View r18, long r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r2 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r2
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r3 = r2.f6262a
            if (r3 == 0) goto L8f
            float r3 = r3.h(r0, r1)
            r4 = 0
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 <= 0) goto L8f
            android.graphics.Paint r4 = r0.f6244e
            if (r4 != 0) goto L22
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>()
            r0.f6244e = r4
        L22:
            android.graphics.Paint r4 = r0.f6244e
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r2 = r2.f6262a
            int r2 = r2.g(r0, r1)
            r4.setColor(r2)
            android.graphics.Paint r2 = r0.f6244e
            r4 = 1132396544(0x437f0000, float:255.0)
            float r3 = r3 * r4
            int r3 = java.lang.Math.round(r3)
            r4 = 0
            r5 = 255(0xff, float:3.57E-43)
            int r3 = c(r3, r4, r5)
            r2.setAlpha(r3)
            int r2 = r17.save()
            boolean r3 = r1.isOpaque()
            if (r3 == 0) goto L65
            int r3 = r1.getLeft()
            float r5 = (float) r3
            int r3 = r1.getTop()
            float r6 = (float) r3
            int r3 = r1.getRight()
            float r7 = (float) r3
            int r3 = r1.getBottom()
            float r8 = (float) r3
            android.graphics.Region$Op r9 = android.graphics.Region.Op.DIFFERENCE
            r4 = r17
            r4.clipRect(r5, r6, r7, r8, r9)
        L65:
            int r3 = r0.getPaddingLeft()
            float r11 = (float) r3
            int r3 = r0.getPaddingTop()
            float r12 = (float) r3
            int r3 = r0.getWidth()
            int r4 = r0.getPaddingRight()
            int r3 = r3 - r4
            float r13 = (float) r3
            int r3 = r0.getHeight()
            int r4 = r0.getPaddingBottom()
            int r3 = r3 - r4
            float r14 = (float) r3
            android.graphics.Paint r15 = r0.f6244e
            r10 = r17
            r10.drawRect(r11, r12, r13, r14, r15)
            r4 = r10
            r4.restoreToCount(r2)
            goto L91
        L8f:
            r4 = r17
        L91:
            boolean r1 = super.drawChild(r17, r18, r19)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f6256q;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    public void f(@NonNull View view) {
        List listG = this.f6241b.g(view);
        if (listG == null || listG.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < listG.size(); i11++) {
            View view2 = (View) listG.get(i11);
            c cVarF = ((f) view2.getLayoutParams()).f();
            if (cVarF != null) {
                cVarF.l(this, view2, view);
            }
        }
    }

    void g() {
        int childCount = getChildCount();
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            if (A(getChildAt(i11))) {
                z11 = true;
                break;
            }
            i11++;
        }
        if (z11 != this.f6253n) {
            if (z11) {
                b();
            } else {
                P();
            }
        }
    }

    final List<View> getDependencySortedChildren() {
        M();
        return Collections.unmodifiableList(this.f6240a);
    }

    public final WindowInsetsCompat getLastWindowInsets() {
        return this.f6254o;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f6259y.a();
    }

    public Drawable getStatusBarBackground() {
        return this.f6256q;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    @Override // androidx.core.view.y
    public void h(View view, View view2, int i11, int i12) {
        c cVarF;
        View view3;
        View view4;
        int i13;
        int i14;
        this.f6259y.c(view, view2, i11, i12);
        this.f6251l = view2;
        int childCount = getChildCount();
        int i15 = 0;
        while (i15 < childCount) {
            View childAt = getChildAt(i15);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.j(i12) && (cVarF = fVar.f()) != null) {
                view3 = view;
                view4 = view2;
                i13 = i11;
                i14 = i12;
                cVarF.z(this, childAt, view3, view4, i13, i14);
            } else {
                view3 = view;
                view4 = view2;
                i13 = i11;
                i14 = i12;
            }
            i15++;
            view = view3;
            view2 = view4;
            i11 = i13;
            i12 = i14;
        }
    }

    @Override // androidx.core.view.y
    public void i(View view, int i11) {
        this.f6259y.d(view, i11);
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.j(i11)) {
                c cVarF = fVar.f();
                if (cVarF != null) {
                    cVarF.G(this, childAt, view, i11);
                }
                fVar.l(i11);
                fVar.k();
            }
        }
        this.f6251l = null;
    }

    @Override // androidx.core.view.y
    public void j(View view, int i11, int i12, int[] iArr, int i13) {
        c cVarF;
        int childCount = getChildCount();
        boolean z11 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(i13) && (cVarF = fVar.f()) != null) {
                    int[] iArr2 = this.f6245f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVarF.u(this, childAt, view, i11, i12, iArr2, i13);
                    int[] iArr3 = this.f6245f;
                    iMax = i11 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f6245f;
                    iMax2 = i12 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z11 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z11) {
            H(1);
        }
    }

    @Override // androidx.core.view.z
    public void k(@NonNull View view, int i11, int i12, int i13, int i14, int i15, @NonNull int[] iArr) {
        c cVarF;
        int childCount = getChildCount();
        boolean z11 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(i15) && (cVarF = fVar.f()) != null) {
                    int[] iArr2 = this.f6245f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVarF.x(this, childAt, view, i11, i12, i13, i14, i15, iArr2);
                    int[] iArr3 = this.f6245f;
                    iMax = i13 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f6245f;
                    iMax2 = i14 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z11 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z11) {
            H(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public f generateDefaultLayoutParams() {
        return new f(-2, -2);
    }

    @Override // androidx.core.view.y
    public void m(View view, int i11, int i12, int i13, int i14, int i15) {
        k(view, i11, i12, i13, i14, 0, this.f6246g);
    }

    @Override // androidx.core.view.y
    public boolean n(View view, View view2, int i11, int i12) {
        int childCount = getChildCount();
        boolean z11 = false;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c cVarF = fVar.f();
                if (cVarF != null) {
                    boolean zE = cVarF.E(this, childAt, view, view2, i11, i12);
                    z11 |= zE;
                    fVar.r(i12, zE);
                } else {
                    fVar.r(i12, false);
                }
            }
        }
        return z11;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public f generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Q(false);
        if (this.f6253n) {
            if (this.f6252m == null) {
                this.f6252m = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f6252m);
        }
        if (this.f6254o == null && ViewCompat.v(this)) {
            ViewCompat.g0(this);
        }
        this.f6248i = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Q(false);
        if (this.f6253n && this.f6252m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f6252m);
        }
        View view = this.f6251l;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f6248i = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f6255p || this.f6256q == null) {
            return;
        }
        WindowInsetsCompat windowInsetsCompat = this.f6254o;
        int iL = windowInsetsCompat != null ? windowInsetsCompat.l() : 0;
        if (iL > 0) {
            this.f6256q.setBounds(0, 0, getWidth(), iL);
            this.f6256q.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            Q(true);
        }
        boolean zL = L(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zL;
        }
        Q(true);
        return zL;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        c cVarF;
        int iY = ViewCompat.y(this);
        int size = this.f6240a.size();
        for (int i15 = 0; i15 < size; i15++) {
            View view = this.f6240a.get(i15);
            if (view.getVisibility() != 8 && ((cVarF = ((f) view.getLayoutParams()).f()) == null || !cVarF.p(this, view, iY))) {
                I(view, iY);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onMeasure(int r27, int r28) {
        /*
            Method dump skipped, instruction units count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onNestedFling(android.view.View r12, float r13, float r14, boolean r15) {
        /*
            r11 = this;
            int r0 = r11.getChildCount()
            r1 = 0
            r2 = r1
            r3 = r2
        L7:
            if (r2 >= r0) goto L3f
            android.view.View r6 = r11.getChildAt(r2)
            int r4 = r6.getVisibility()
            r5 = 8
            if (r4 != r5) goto L1b
        L15:
            r5 = r11
            r7 = r12
            r8 = r13
            r9 = r14
            r10 = r15
            goto L38
        L1b:
            android.view.ViewGroup$LayoutParams r4 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r4
            boolean r5 = r4.j(r1)
            if (r5 != 0) goto L28
            goto L15
        L28:
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r4 = r4.f()
            if (r4 == 0) goto L15
            r5 = r11
            r7 = r12
            r8 = r13
            r9 = r14
            r10 = r15
            boolean r12 = r4.r(r5, r6, r7, r8, r9, r10)
            r3 = r3 | r12
        L38:
            int r2 = r2 + 1
            r12 = r7
            r13 = r8
            r14 = r9
            r15 = r10
            goto L7
        L3f:
            r5 = r11
            if (r3 == 0) goto L46
            r12 = 1
            r11.H(r12)
        L46:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onNestedFling(android.view.View, float, float, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onNestedPreFling(android.view.View r11, float r12, float r13) {
        /*
            r10 = this;
            int r0 = r10.getChildCount()
            r1 = 0
            r2 = r1
            r3 = r2
        L7:
            if (r2 >= r0) goto L3b
            android.view.View r6 = r10.getChildAt(r2)
            int r4 = r6.getVisibility()
            r5 = 8
            if (r4 != r5) goto L19
        L15:
            r7 = r11
            r8 = r12
            r9 = r13
            goto L35
        L19:
            android.view.ViewGroup$LayoutParams r4 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r4
            boolean r5 = r4.j(r1)
            if (r5 != 0) goto L26
            goto L15
        L26:
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r4 = r4.f()
            if (r4 == 0) goto L15
            r5 = r10
            r7 = r11
            r8 = r12
            r9 = r13
            boolean r11 = r4.s(r5, r6, r7, r8, r9)
            r3 = r3 | r11
        L35:
            int r2 = r2 + 1
            r11 = r7
            r12 = r8
            r13 = r9
            goto L7
        L3b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onNestedPreFling(android.view.View, float, float):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i11, int i12, int[] iArr) {
        j(view, i11, i12, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i11, int i12, int i13, int i14) {
        m(view, i11, i12, i13, i14, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i11) {
        h(view, view2, i11, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.a());
        SparseArray<Parcelable> sparseArray = hVar.f6281c;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            int id2 = childAt.getId();
            c cVarF = y(childAt).f();
            if (id2 != -1 && cVarF != null && (parcelable2 = sparseArray.get(id2)) != null) {
                cVarF.B(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableC;
        h hVar = new h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            int id2 = childAt.getId();
            c cVarF = ((f) childAt.getLayoutParams()).f();
            if (id2 != -1 && cVarF != null && (parcelableC = cVarF.C(this, childAt)) != null) {
                sparseArray.append(id2, parcelableC);
            }
        }
        hVar.f6281c = sparseArray;
        return hVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i11) {
        return n(view, view2, i11, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        i(view, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015 A[PHI: r3
      0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0024, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r1.getActionMasked()
            android.view.View r3 = r0.f6250k
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L17
            boolean r3 = r0.L(r1, r4)
            if (r3 == 0) goto L15
            goto L18
        L15:
            r6 = r5
            goto L2c
        L17:
            r3 = r5
        L18:
            android.view.View r6 = r0.f6250k
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r6 = r6.f()
            if (r6 == 0) goto L15
            android.view.View r7 = r0.f6250k
            boolean r6 = r6.H(r0, r7, r1)
        L2c:
            android.view.View r7 = r0.f6250k
            r8 = 0
            if (r7 != 0) goto L37
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L4a
        L37:
            if (r3 == 0) goto L4a
            long r9 = android.os.SystemClock.uptimeMillis()
            r15 = 0
            r16 = 0
            r13 = 3
            r14 = 0
            r11 = r9
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L4a:
            if (r8 == 0) goto L4f
            r8.recycle()
        L4f:
            if (r2 == r4) goto L56
            r1 = 3
            if (r2 != r1) goto L55
            goto L56
        L55:
            return r6
        L56:
            r0.Q(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public f generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f ? new f((f) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    void q(View view, boolean z11, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z11) {
            t(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @NonNull
    public List<View> r(@NonNull View view) {
        List<View> listH = this.f6241b.h(view);
        this.f6243d.clear();
        if (listH != null) {
            this.f6243d.addAll(listH);
        }
        return this.f6243d;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z11) {
        c cVarF = ((f) view.getLayoutParams()).f();
        if (cVarF == null || !cVarF.A(this, view, rect, z11)) {
            return super.requestChildRectangleOnScreen(view, rect, z11);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z11) {
        super.requestDisallowInterceptTouchEvent(z11);
        if (!z11 || this.f6247h) {
            return;
        }
        Q(false);
        this.f6247h = true;
    }

    @NonNull
    public List<View> s(@NonNull View view) {
        List listG = this.f6241b.g(view);
        this.f6243d.clear();
        if (listG != null) {
            this.f6243d.addAll(listG);
        }
        return this.f6243d;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z11) {
        super.setFitsSystemWindows(z11);
        X();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f6257r = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f6256q;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f6256q = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f6256q.setState(getDrawableState());
                }
                f7.a.m(this.f6256q, ViewCompat.y(this));
                this.f6256q.setVisible(getVisibility() == 0, false);
                this.f6256q.setCallback(this);
            }
            ViewCompat.a0(this);
        }
    }

    public void setStatusBarBackgroundColor(int i11) {
        setStatusBarBackground(new ColorDrawable(i11));
    }

    public void setStatusBarBackgroundResource(int i11) {
        setStatusBarBackground(i11 != 0 ? b7.a.f(getContext(), i11) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        boolean z11 = i11 == 0;
        Drawable drawable = this.f6256q;
        if (drawable == null || drawable.isVisible() == z11) {
            return;
        }
        this.f6256q.setVisible(z11, false);
    }

    void t(View view, Rect rect) {
        androidx.coordinatorlayout.widget.b.a(this, view, rect);
    }

    void u(View view, int i11, Rect rect, Rect rect2) {
        f fVar = (f) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        v(view, i11, rect, rect2, fVar, measuredWidth, measuredHeight);
        d(fVar, rect2, measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f6256q;
    }

    void x(View view, Rect rect) {
        rect.set(((f) view.getLayoutParams()).h());
    }

    /* JADX WARN: Multi-variable type inference failed */
    f y(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f6263b) {
            if (view instanceof b) {
                c behavior = ((b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                fVar.o(behavior);
                fVar.f6263b = true;
                return fVar;
            }
            d dVar = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                dVar = (d) superclass.getAnnotation(d.class);
                if (dVar != null) {
                    break;
                }
            }
            if (dVar != null) {
                try {
                    fVar.o(dVar.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e11) {
                    Log.e("CoordinatorLayout", "Default behavior class " + dVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e11);
                }
            }
            fVar.f6263b = true;
        }
        return fVar;
    }

    public CoordinatorLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, z6.a.f91969a);
    }

    public CoordinatorLayout(@NonNull Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes;
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i11);
        this.f6240a = new ArrayList();
        this.f6241b = new androidx.coordinatorlayout.widget.a<>();
        this.f6242c = new ArrayList();
        this.f6243d = new ArrayList();
        this.f6245f = new int[2];
        this.f6246g = new int[2];
        this.f6259y = new a0(this);
        if (i11 == 0) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z6.c.f91972b, 0, z6.b.f91970a);
        } else {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z6.c.f91972b, i11, 0);
        }
        TypedArray typedArray = typedArrayObtainStyledAttributes;
        if (Build.VERSION.SDK_INT < 29) {
            coordinatorLayout = this;
            context2 = context;
        } else if (i11 == 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, z6.c.f91972b, attributeSet, typedArray, 0, z6.b.f91970a);
        } else {
            context2 = context;
            coordinatorLayout = this;
            coordinatorLayout.saveAttributeDataForStyleable(context2, z6.c.f91972b, attributeSet, typedArray, i11, 0);
        }
        int resourceId = typedArray.getResourceId(z6.c.f91973c, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            coordinatorLayout.f6249j = resources.getIntArray(resourceId);
            float f11 = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.f6249j.length;
            for (int i12 = 0; i12 < length; i12++) {
                coordinatorLayout.f6249j[i12] = (int) (r12[i12] * f11);
            }
        }
        coordinatorLayout.f6256q = typedArray.getDrawable(z6.c.f91974d);
        typedArray.recycle();
        X();
        super.setOnHierarchyChangeListener(new e());
        if (ViewCompat.w(this) == 0) {
            ViewCompat.q0(this, 1);
        }
    }

    protected static class h extends u7.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        SparseArray<Parcelable> f6281c;

        static class a implements Parcelable.ClassLoaderCreator<h> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public h[] newArray(int i11) {
                return new h[i11];
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i11 = parcel.readInt();
            int[] iArr = new int[i11];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f6281c = new SparseArray<>(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                this.f6281c.append(iArr[i12], parcelableArray[i12]);
            }
        }

        @Override // u7.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            SparseArray<Parcelable> sparseArray = this.f6281c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i12 = 0; i12 < size; i12++) {
                iArr[i12] = this.f6281c.keyAt(i12);
                parcelableArr[i12] = this.f6281c.valueAt(i12);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i11);
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f6262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f6263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f6265d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f6266e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f6267f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6268g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f6269h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f6270i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f6271j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        View f6272k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        View f6273l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f6274m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f6275n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f6276o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f6277p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Rect f6278q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f6279r;

        public f(int i11, int i12) {
            super(i11, i12);
            this.f6263b = false;
            this.f6264c = 0;
            this.f6265d = 0;
            this.f6266e = -1;
            this.f6267f = -1;
            this.f6268g = 0;
            this.f6269h = 0;
            this.f6278q = new Rect();
        }

        private void n(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.f6267f);
            this.f6272k = viewFindViewById;
            if (viewFindViewById == null) {
                if (coordinatorLayout.isInEditMode()) {
                    this.f6273l = null;
                    this.f6272k = null;
                    return;
                }
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f6267f) + " to anchor view " + view);
            }
            if (viewFindViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                this.f6273l = null;
                this.f6272k = null;
                return;
            }
            for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    this.f6273l = null;
                    this.f6272k = null;
                    return;
                }
                if (parent instanceof View) {
                    viewFindViewById = parent;
                }
            }
            this.f6273l = viewFindViewById;
        }

        private boolean s(View view, int i11) {
            int iB = l.b(((f) view.getLayoutParams()).f6268g, i11);
            return iB != 0 && (l.b(this.f6269h, i11) & iB) == iB;
        }

        private boolean t(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f6272k.getId() != this.f6267f) {
                return false;
            }
            View view2 = this.f6272k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f6273l = null;
                    this.f6272k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.f6273l = view2;
            return true;
        }

        boolean a() {
            return this.f6272k == null && this.f6267f != -1;
        }

        boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == this.f6273l || s(view2, ViewCompat.y(coordinatorLayout))) {
                return true;
            }
            c cVar = this.f6262a;
            return cVar != null && cVar.i(coordinatorLayout, view, view2);
        }

        boolean c() {
            if (this.f6262a == null) {
                this.f6274m = false;
            }
            return this.f6274m;
        }

        View d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f6267f == -1) {
                this.f6273l = null;
                this.f6272k = null;
                return null;
            }
            if (this.f6272k == null || !t(view, coordinatorLayout)) {
                n(view, coordinatorLayout);
            }
            return this.f6272k;
        }

        public int e() {
            return this.f6267f;
        }

        public c f() {
            return this.f6262a;
        }

        boolean g() {
            return this.f6277p;
        }

        Rect h() {
            return this.f6278q;
        }

        boolean i(CoordinatorLayout coordinatorLayout, View view) {
            boolean z11 = this.f6274m;
            if (z11) {
                return true;
            }
            c cVar = this.f6262a;
            boolean zE = (cVar != null ? cVar.e(coordinatorLayout, view) : false) | z11;
            this.f6274m = zE;
            return zE;
        }

        boolean j(int i11) {
            if (i11 == 0) {
                return this.f6275n;
            }
            if (i11 != 1) {
                return false;
            }
            return this.f6276o;
        }

        void k() {
            this.f6277p = false;
        }

        void l(int i11) {
            r(i11, false);
        }

        void m() {
            this.f6274m = false;
        }

        public void o(c cVar) {
            c cVar2 = this.f6262a;
            if (cVar2 != cVar) {
                if (cVar2 != null) {
                    cVar2.n();
                }
                this.f6262a = cVar;
                this.f6279r = null;
                this.f6263b = true;
                if (cVar != null) {
                    cVar.k(this);
                }
            }
        }

        void p(boolean z11) {
            this.f6277p = z11;
        }

        void q(Rect rect) {
            this.f6278q.set(rect);
        }

        void r(int i11, boolean z11) {
            if (i11 == 0) {
                this.f6275n = z11;
            } else {
                if (i11 != 1) {
                    return;
                }
                this.f6276o = z11;
            }
        }

        f(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6263b = false;
            this.f6264c = 0;
            this.f6265d = 0;
            this.f6266e = -1;
            this.f6267f = -1;
            this.f6268g = 0;
            this.f6269h = 0;
            this.f6278q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z6.c.f91975e);
            this.f6264c = typedArrayObtainStyledAttributes.getInteger(z6.c.f91976f, 0);
            this.f6267f = typedArrayObtainStyledAttributes.getResourceId(z6.c.f91977g, -1);
            this.f6265d = typedArrayObtainStyledAttributes.getInteger(z6.c.f91978h, 0);
            this.f6266e = typedArrayObtainStyledAttributes.getInteger(z6.c.f91982l, -1);
            this.f6268g = typedArrayObtainStyledAttributes.getInt(z6.c.f91981k, 0);
            this.f6269h = typedArrayObtainStyledAttributes.getInt(z6.c.f91980j, 0);
            int i11 = z6.c.f91979i;
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i11);
            this.f6263b = zHasValue;
            if (zHasValue) {
                this.f6262a = CoordinatorLayout.K(context, attributeSet, typedArrayObtainStyledAttributes.getString(i11));
            }
            typedArrayObtainStyledAttributes.recycle();
            c cVar = this.f6262a;
            if (cVar != null) {
                cVar.k(this);
            }
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f6263b = false;
            this.f6264c = 0;
            this.f6265d = 0;
            this.f6266e = -1;
            this.f6267f = -1;
            this.f6268g = 0;
            this.f6269h = 0;
            this.f6278q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f6263b = false;
            this.f6264c = 0;
            this.f6265d = 0;
            this.f6266e = -1;
            this.f6267f = -1;
            this.f6268g = 0;
            this.f6269h = 0;
            this.f6278q = new Rect();
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6263b = false;
            this.f6264c = 0;
            this.f6265d = 0;
            this.f6266e = -1;
            this.f6267f = -1;
            this.f6268g = 0;
            this.f6269h = 0;
            this.f6278q = new Rect();
        }
    }
}
