package androidx.core.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.a;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ViewCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakHashMap<View, ViewPropertyAnimatorCompat> f6471a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Field f6472b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f6473c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f6474d = {a7.e.f918b, a7.e.f919c, a7.e.f930n, a7.e.f941y, a7.e.B, a7.e.C, a7.e.D, a7.e.E, a7.e.F, a7.e.G, a7.e.f920d, a7.e.f921e, a7.e.f922f, a7.e.f923g, a7.e.f924h, a7.e.f925i, a7.e.f926j, a7.e.f927k, a7.e.f928l, a7.e.f929m, a7.e.f931o, a7.e.f932p, a7.e.f933q, a7.e.f934r, a7.e.f935s, a7.e.f936t, a7.e.f937u, a7.e.f938v, a7.e.f939w, a7.e.f940x, a7.e.f942z, a7.e.A};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final d0 f6475e = new d0() { // from class: androidx.core.view.m0
        @Override // androidx.core.view.d0
        public final d a(d dVar) {
            return ViewCompat.a(dVar);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final e f6476f = new e();

    public interface OnUnhandledKeyEventListenerCompat {
        boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent);
    }

    class a extends f<Boolean> {
        a(int i11, Class cls, int i12) {
            super(i11, cls, i12);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(k.c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            k.f(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    class b extends f<CharSequence> {
        b(int i11, Class cls, int i12, int i13) {
            super(i11, cls, i12, i13);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return k.a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            k.e(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    class c extends f<CharSequence> {
        c(int i11, Class cls, int i12, int i13) {
            super(i11, cls, i12, i13);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return m.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            m.d(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    class d extends f<Boolean> {
        d(int i11, Class cls, int i12) {
            super(i11, cls, i12);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(k.b(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            k.d(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    static abstract class f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f6478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<T> f6479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f6480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f6481d;

        f(int i11, Class<T> cls, int i12) {
            this(i11, cls, 0, i12);
        }

        private boolean b() {
            return Build.VERSION.SDK_INT >= this.f6480c;
        }

        boolean a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        abstract T c(View view);

        abstract void d(View view, T t11);

        T e(View view) {
            if (b()) {
                return c(view);
            }
            T t11 = (T) view.getTag(this.f6478a);
            if (this.f6479b.isInstance(t11)) {
                return t11;
            }
            return null;
        }

        void f(View view, T t11) {
            if (b()) {
                d(view, t11);
            } else if (g(e(view), t11)) {
                ViewCompat.k(view);
                view.setTag(this.f6478a, t11);
                ViewCompat.R(view, this.f6481d);
            }
        }

        abstract boolean g(T t11, T t12);

        f(int i11, Class<T> cls, int i12, int i13) {
            this.f6478a = i11;
            this.f6479b = cls;
            this.f6481d = i12;
            this.f6480c = i13;
        }
    }

    static class g {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return r0.f6668b ? r0.b(view, windowInsets) : view.dispatchApplyWindowInsets(windowInsets);
        }

        static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        static void c(View view) {
            view.requestApplyInsets();
        }
    }

    private static class h {

        class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            WindowInsetsCompat f6482a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f6483b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b0 f6484c;

            a(View view, b0 b0Var) {
                this.f6483b = view;
                this.f6484c = b0Var;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                WindowInsetsCompat windowInsetsCompatZ = WindowInsetsCompat.z(windowInsets, view);
                int i11 = Build.VERSION.SDK_INT;
                if (i11 < 30) {
                    h.a(windowInsets, this.f6483b);
                    if (windowInsetsCompatZ.equals(this.f6482a)) {
                        return this.f6484c.onApplyWindowInsets(view, windowInsetsCompatZ).x();
                    }
                }
                this.f6482a = windowInsetsCompatZ;
                WindowInsetsCompat windowInsetsCompatOnApplyWindowInsets = this.f6484c.onApplyWindowInsets(view, windowInsetsCompatZ);
                if (i11 >= 30) {
                    return windowInsetsCompatOnApplyWindowInsets.x();
                }
                ViewCompat.g0(view);
                return windowInsetsCompatOnApplyWindowInsets.x();
            }
        }

        static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(a7.e.T);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static WindowInsetsCompat b(View view, WindowInsetsCompat windowInsetsCompat, Rect rect) {
            WindowInsets windowInsetsX = windowInsetsCompat.x();
            if (windowInsetsX != null) {
                return WindowInsetsCompat.z(view.computeSystemWindowInsets(windowInsetsX, rect), view);
            }
            rect.setEmpty();
            return windowInsetsCompat;
        }

        static ColorStateList c(View view) {
            return view.getBackgroundTintList();
        }

        static PorterDuff.Mode d(View view) {
            return view.getBackgroundTintMode();
        }

        static String e(View view) {
            return view.getTransitionName();
        }

        static float f(View view) {
            return view.getTranslationZ();
        }

        static float g(View view) {
            return view.getZ();
        }

        static void h(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        static void i(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        static void j(View view, float f11) {
            view.setElevation(f11);
        }

        static void k(View view, b0 b0Var) {
            a aVar = b0Var != null ? new a(view, b0Var) : null;
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(a7.e.M, aVar);
            }
            if (view.getTag(a7.e.L) != null) {
                return;
            }
            if (aVar != null) {
                view.setOnApplyWindowInsetsListener(aVar);
            } else {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(a7.e.T));
            }
        }

        static void l(View view, String str) {
            view.setTransitionName(str);
        }

        static void m(View view, float f11) {
            view.setTranslationZ(f11);
        }

        static void n(View view, float f11) {
            view.setZ(f11);
        }

        static void o(View view) {
            view.stopNestedScroll();
        }
    }

    private static class i {
        public static WindowInsetsCompat a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            WindowInsetsCompat windowInsetsCompatY = WindowInsetsCompat.y(rootWindowInsets);
            windowInsetsCompatY.u(windowInsetsCompatY);
            windowInsetsCompatY.d(view.getRootView());
            return windowInsetsCompatY;
        }

        static void b(View view, int i11, int i12) {
            view.setScrollIndicators(i11, i12);
        }
    }

    static class j {
        static int a(View view) {
            return view.getImportantForAutofill();
        }

        static void b(View view, int i11) {
            view.setImportantForAutofill(i11);
        }
    }

    static class k {
        static CharSequence a(View view) {
            return view.getAccessibilityPaneTitle();
        }

        static boolean b(View view) {
            return view.isAccessibilityHeading();
        }

        static boolean c(View view) {
            return view.isScreenReaderFocusable();
        }

        static void d(View view, boolean z11) {
            view.setAccessibilityHeading(z11);
        }

        static void e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        static void f(View view, boolean z11) {
            view.setScreenReaderFocusable(z11);
        }
    }

    private static class l {
        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        static void b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i11, int i12) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i11, i12);
        }
    }

    private static class m {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        static CharSequence b(View view) {
            return view.getStateDescription();
        }

        public static WindowInsetsControllerCompat c(View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return WindowInsetsControllerCompat.f(windowInsetsController);
            }
            return null;
        }

        static void d(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    private static final class n {
        public static String[] a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static androidx.core.view.d b(View view, androidx.core.view.d dVar) {
            ContentInfo contentInfoF = dVar.f();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoF);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoF ? dVar : androidx.core.view.d.g(contentInfoPerformReceiveContent);
        }
    }

    static class o {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ArrayList<WeakReference<View>> f6485d = new ArrayList<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakHashMap<View, Boolean> f6486a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SparseArray<WeakReference<View>> f6487b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WeakReference<KeyEvent> f6488c = null;

        o() {
        }

        static o a(View view) {
            int i11 = a7.e.R;
            o oVar = (o) view.getTag(i11);
            if (oVar != null) {
                return oVar;
            }
            o oVar2 = new o();
            view.setTag(i11, oVar2);
            return oVar2;
        }

        private View c(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f6486a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewC = c(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewC != null) {
                            return viewC;
                        }
                    }
                }
                if (e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        private SparseArray<WeakReference<View>> d() {
            if (this.f6487b == null) {
                this.f6487b = new SparseArray<>();
            }
            return this.f6487b;
        }

        private boolean e(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(a7.e.S);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((OnUnhandledKeyEventListenerCompat) arrayList.get(size)).onUnhandledKeyEvent(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        private void g() {
            WeakHashMap<View, Boolean> weakHashMap = this.f6486a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = f6485d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.f6486a == null) {
                        this.f6486a = new WeakHashMap<>();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList<WeakReference<View>> arrayList2 = f6485d;
                        View view = arrayList2.get(size).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f6486a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f6486a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        boolean b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                g();
            }
            View viewC = c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewC != null && !KeyEvent.isModifierKey(keyCode)) {
                    d().put(keyCode, new WeakReference<>(viewC));
                }
            }
            return viewC != null;
        }

        boolean f(KeyEvent keyEvent) {
            WeakReference<View> weakReferenceValueAt;
            int iIndexOfKey;
            WeakReference<KeyEvent> weakReference = this.f6488c;
            if (weakReference != null && weakReference.get() == keyEvent) {
                return false;
            }
            this.f6488c = new WeakReference<>(keyEvent);
            SparseArray<WeakReference<View>> sparseArrayD = d();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArrayD.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReferenceValueAt = null;
            } else {
                weakReferenceValueAt = sparseArrayD.valueAt(iIndexOfKey);
                sparseArrayD.removeAt(iIndexOfKey);
            }
            if (weakReferenceValueAt == null) {
                weakReferenceValueAt = sparseArrayD.get(keyEvent.getKeyCode());
            }
            if (weakReferenceValueAt == null) {
                return false;
            }
            View view = weakReferenceValueAt.get();
            if (view != null && view.isAttachedToWindow()) {
                e(view, keyEvent);
            }
            return true;
        }
    }

    @Deprecated
    protected ViewCompat() {
    }

    @Deprecated
    public static int A(View view) {
        return view.getMinimumWidth();
    }

    public static void A0(View view, WindowInsetsAnimationCompat.Callback callback) {
        WindowInsetsAnimationCompat.e(view, callback);
    }

    public static String[] B(View view) {
        return Build.VERSION.SDK_INT >= 31 ? n.a(view) : (String[]) view.getTag(a7.e.O);
    }

    public static void B0(View view, float f11) {
        h.n(view, f11);
    }

    @Deprecated
    public static int C(View view) {
        return view.getPaddingEnd();
    }

    private static f<CharSequence> C0() {
        return new c(a7.e.Q, CharSequence.class, 64, 30);
    }

    @Deprecated
    public static int D(View view) {
        return view.getPaddingStart();
    }

    public static void D0(View view) {
        h.o(view);
    }

    public static WindowInsetsCompat E(View view) {
        return i.a(view);
    }

    public static CharSequence F(View view) {
        return C0().e(view);
    }

    public static String G(View view) {
        return h.e(view);
    }

    public static float H(View view) {
        return h.f(view);
    }

    @Deprecated
    public static WindowInsetsControllerCompat I(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return m.c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return z0.a(window, view);
                }
                return null;
            }
        }
        return null;
    }

    @Deprecated
    public static int J(View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static float K(View view) {
        return h.g(view);
    }

    public static boolean L(View view) {
        return m(view) != null;
    }

    @Deprecated
    public static boolean M(View view) {
        return view.hasTransientState();
    }

    public static boolean N(View view) {
        Boolean boolE = b().e(view);
        return boolE != null && boolE.booleanValue();
    }

    @Deprecated
    public static boolean O(View view) {
        return view.isAttachedToWindow();
    }

    @Deprecated
    public static boolean P(View view) {
        return view.isLaidOut();
    }

    public static boolean Q(View view) {
        Boolean boolE = i0().e(view);
        return boolE != null && boolE.booleanValue();
    }

    static void R(View view, int i11) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z11 = o(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z11) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z11 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i11);
                if (z11) {
                    accessibilityEventObtain.getText().add(o(view));
                    r0(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i11 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i11);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(o(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i11);
                } catch (AbstractMethodError e11) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e11);
                }
            }
        }
    }

    public static void S(View view, int i11) {
        view.offsetLeftAndRight(i11);
    }

    public static void T(View view, int i11) {
        view.offsetTopAndBottom(i11);
    }

    public static WindowInsetsCompat U(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsets windowInsetsX = windowInsetsCompat.x();
        if (windowInsetsX != null) {
            WindowInsets windowInsetsB = g.b(view, windowInsetsX);
            if (!windowInsetsB.equals(windowInsetsX)) {
                return WindowInsetsCompat.z(windowInsetsB, view);
            }
        }
        return windowInsetsCompat;
    }

    @Deprecated
    public static void V(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoCompat.k1());
    }

    private static f<CharSequence> W() {
        return new b(a7.e.K, CharSequence.class, 8, 28);
    }

    @Deprecated
    public static boolean X(View view, int i11, Bundle bundle) {
        return view.performAccessibilityAction(i11, bundle);
    }

    public static boolean Y(View view, int i11) {
        int iA = androidx.core.view.m.a(i11);
        if (iA == -1) {
            return false;
        }
        return view.performHapticFeedback(iA);
    }

    public static androidx.core.view.d Z(View view, androidx.core.view.d dVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + dVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return n.b(view, dVar);
        }
        c0 c0Var = (c0) view.getTag(a7.e.N);
        if (c0Var == null) {
            return u(view).a(dVar);
        }
        androidx.core.view.d dVarA = c0Var.a(view, dVar);
        if (dVarA == null) {
            return null;
        }
        return u(view).a(dVarA);
    }

    @Deprecated
    public static void a0(View view) {
        view.postInvalidateOnAnimation();
    }

    private static f<Boolean> b() {
        return new d(a7.e.J, Boolean.class, 28);
    }

    @Deprecated
    public static void b0(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    public static int c(View view, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
        int iQ = q(view, charSequence);
        if (iQ != -1) {
            d(view, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(iQ, charSequence, accessibilityViewCommand));
        }
        return iQ;
    }

    @Deprecated
    public static void c0(View view, Runnable runnable, long j11) {
        view.postOnAnimationDelayed(runnable, j11);
    }

    private static void d(View view, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat) {
        k(view);
        e0(accessibilityActionCompat.b(), view);
        p(view).add(accessibilityActionCompat);
        R(view, 0);
    }

    public static void d0(View view, int i11) {
        e0(i11, view);
        R(view, 0);
    }

    public static void e(ViewGroup viewGroup, View view) {
        viewGroup.getOverlay().add(view);
        r7.b.b((View) view.getParent(), viewGroup);
    }

    private static void e0(int i11, View view) {
        List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> listP = p(view);
        for (int i12 = 0; i12 < listP.size(); i12++) {
            if (listP.get(i12).b() == i11) {
                listP.remove(i12);
                return;
            }
        }
    }

    @Deprecated
    public static ViewPropertyAnimatorCompat f(View view) {
        if (f6471a == null) {
            f6471a = new WeakHashMap<>();
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = f6471a.get(view);
        if (viewPropertyAnimatorCompat != null) {
            return viewPropertyAnimatorCompat;
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2 = new ViewPropertyAnimatorCompat(view);
        f6471a.put(view, viewPropertyAnimatorCompat2);
        return viewPropertyAnimatorCompat2;
    }

    public static void f0(View view, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
        if (accessibilityViewCommand == null && charSequence == null) {
            d0(view, accessibilityActionCompat.b());
        } else {
            d(view, accessibilityActionCompat.a(charSequence, accessibilityViewCommand));
        }
    }

    public static WindowInsetsCompat g(View view, WindowInsetsCompat windowInsetsCompat, Rect rect) {
        return h.b(view, windowInsetsCompat, rect);
    }

    public static void g0(View view) {
        g.c(view);
    }

    public static WindowInsetsCompat h(View view, WindowInsetsCompat windowInsetsCompat) {
        int i11 = Build.VERSION.SDK_INT;
        WindowInsets windowInsetsX = windowInsetsCompat.x();
        if (windowInsetsX != null) {
            WindowInsets windowInsetsA = i11 >= 30 ? m.a(view, windowInsetsX) : g.a(view, windowInsetsX);
            if (!windowInsetsA.equals(windowInsetsX)) {
                return WindowInsetsCompat.z(windowInsetsA, view);
            }
        }
        return windowInsetsCompat;
    }

    public static void h0(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i11, int i12) {
        if (Build.VERSION.SDK_INT >= 29) {
            l.b(view, context, iArr, attributeSet, typedArray, i11, i12);
        }
    }

    static boolean i(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return o.a(view).b(view, keyEvent);
    }

    private static f<Boolean> i0() {
        return new a(a7.e.P, Boolean.class, 28);
    }

    static boolean j(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return o.a(view).f(keyEvent);
    }

    public static void j0(View view, androidx.core.view.a aVar) {
        if (aVar == null && (m(view) instanceof a.C0072a)) {
            aVar = new androidx.core.view.a();
        }
        r0(view);
        view.setAccessibilityDelegate(aVar == null ? null : aVar.getBridge());
    }

    static void k(View view) {
        androidx.core.view.a aVarL = l(view);
        if (aVarL == null) {
            aVarL = new androidx.core.view.a();
        }
        j0(view, aVarL);
    }

    public static void k0(View view, boolean z11) {
        b().f(view, Boolean.valueOf(z11));
    }

    public static androidx.core.view.a l(View view) {
        View.AccessibilityDelegate accessibilityDelegateM = m(view);
        if (accessibilityDelegateM == null) {
            return null;
        }
        return accessibilityDelegateM instanceof a.C0072a ? ((a.C0072a) accessibilityDelegateM).f6567a : new androidx.core.view.a(accessibilityDelegateM);
    }

    public static void l0(View view, CharSequence charSequence) {
        W().f(view, charSequence);
        if (charSequence != null) {
            f6476f.a(view);
        } else {
            f6476f.d(view);
        }
    }

    private static View.AccessibilityDelegate m(View view) {
        return Build.VERSION.SDK_INT >= 29 ? l.a(view) : n(view);
    }

    @Deprecated
    public static void m0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    private static View.AccessibilityDelegate n(View view) {
        if (f6473c) {
            return null;
        }
        if (f6472b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f6472b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f6473c = true;
                return null;
            }
        }
        try {
            Object obj = f6472b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f6473c = true;
            return null;
        }
    }

    public static void n0(View view, ColorStateList colorStateList) {
        h.h(view, colorStateList);
    }

    public static CharSequence o(View view) {
        return W().e(view);
    }

    public static void o0(View view, PorterDuff.Mode mode) {
        h.i(view, mode);
    }

    private static List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> p(View view) {
        int i11 = a7.e.H;
        ArrayList arrayList = (ArrayList) view.getTag(i11);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(i11, arrayList2);
        return arrayList2;
    }

    public static void p0(View view, float f11) {
        h.j(view, f11);
    }

    private static int q(View view, CharSequence charSequence) {
        List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> listP = p(view);
        for (int i11 = 0; i11 < listP.size(); i11++) {
            if (TextUtils.equals(charSequence, listP.get(i11).c())) {
                return listP.get(i11).b();
            }
        }
        int i12 = -1;
        int i13 = 0;
        while (true) {
            int[] iArr = f6474d;
            if (i13 >= iArr.length || i12 != -1) {
                break;
            }
            int i14 = iArr[i13];
            boolean z11 = true;
            for (int i15 = 0; i15 < listP.size(); i15++) {
                z11 &= listP.get(i15).b() != i14;
            }
            if (z11) {
                i12 = i14;
            }
            i13++;
        }
        return i12;
    }

    @Deprecated
    public static void q0(View view, int i11) {
        view.setImportantForAccessibility(i11);
    }

    public static ColorStateList r(View view) {
        return h.c(view);
    }

    private static void r0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public static PorterDuff.Mode s(View view) {
        return h.d(view);
    }

    public static void s0(View view, int i11) {
        if (Build.VERSION.SDK_INT >= 26) {
            j.b(view, i11);
        }
    }

    @Deprecated
    public static Display t(View view) {
        return view.getDisplay();
    }

    @Deprecated
    public static void t0(View view, int i11) {
        view.setLabelFor(i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static d0 u(View view) {
        return view instanceof d0 ? (d0) view : f6475e;
    }

    public static void u0(View view, b0 b0Var) {
        h.k(view, b0Var);
    }

    @Deprecated
    public static boolean v(View view) {
        return view.getFitsSystemWindows();
    }

    public static void v0(View view, boolean z11) {
        i0().f(view, Boolean.valueOf(z11));
    }

    @Deprecated
    public static int w(View view) {
        return view.getImportantForAccessibility();
    }

    public static void w0(View view, int i11, int i12) {
        i.b(view, i11, i12);
    }

    public static int x(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return j.a(view);
        }
        return 0;
    }

    public static void x0(View view, CharSequence charSequence) {
        C0().f(view, charSequence);
    }

    @Deprecated
    public static int y(View view) {
        return view.getLayoutDirection();
    }

    public static void y0(View view, String str) {
        h.l(view, str);
    }

    @Deprecated
    public static int z(View view) {
        return view.getMinimumHeight();
    }

    public static void z0(View view, float f11) {
        h.m(view, f11);
    }

    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakHashMap<View, Boolean> f6477a = new WeakHashMap<>();

        e() {
        }

        private void b(Map.Entry<View, Boolean> entry) {
            View key = entry.getKey();
            boolean zBooleanValue = entry.getValue().booleanValue();
            boolean z11 = key.isShown() && key.getWindowVisibility() == 0;
            if (zBooleanValue != z11) {
                ViewCompat.R(key, z11 ? 16 : 32);
                entry.setValue(Boolean.valueOf(z11));
            }
        }

        private void c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void e(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        void a(View view) {
            this.f6477a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                c(view);
            }
        }

        void d(View view) {
            this.f6477a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            e(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                Iterator<Map.Entry<View, Boolean>> it = this.f6477a.entrySet().iterator();
                while (it.hasNext()) {
                    b(it.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public static /* synthetic */ androidx.core.view.d a(androidx.core.view.d dVar) {
        return dVar;
    }
}
