package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import com.adjust.sdk.network.ErrorCodes;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ListPopupWindow.java */
/* JADX INFO: loaded from: classes.dex */
public class f0 implements m0.e {
    private static Method Y;
    private static Method Z;
    private AdapterView.OnItemClickListener A;
    private AdapterView.OnItemSelectedListener B;
    final i C;
    private final h D;
    private final g E;
    private final e F;
    private Runnable H;
    final Handler L;
    private final Rect M;
    private Rect N;
    private boolean Q;
    PopupWindow X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ListAdapter f3548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    c0 f3549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f3556j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3557k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f3558l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f3559m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f3560n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f3561o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f3562p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3563q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DataSetObserver f3564r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f3565x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f3566y;

    /* JADX INFO: compiled from: ListPopupWindow.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewS = f0.this.s();
            if (viewS == null || viewS.getWindowToken() == null) {
                return;
            }
            f0.this.show();
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    static class c {
        static int a(PopupWindow popupWindow, View view, int i11, boolean z11) {
            return popupWindow.getMaxAvailableHeight(view, i11, z11);
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    static class d {
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void b(PopupWindow popupWindow, boolean z11) {
            popupWindow.setIsClippedToScreen(z11);
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f0.this.q();
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class f extends DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (f0.this.a()) {
                f0.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            f0.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class h implements View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x11 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = f0.this.X) != null && popupWindow.isShowing() && x11 >= 0 && x11 < f0.this.X.getWidth() && y11 >= 0 && y11 < f0.this.X.getHeight()) {
                f0 f0Var = f0.this;
                f0Var.L.postDelayed(f0Var.C, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            f0 f0Var2 = f0.this;
            f0Var2.L.removeCallbacks(f0Var2.C);
            return false;
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c0 c0Var = f0.this.f3549c;
            if (c0Var == null || !c0Var.isAttachedToWindow() || f0.this.f3549c.getCount() <= f0.this.f3549c.getChildCount()) {
                return;
            }
            int childCount = f0.this.f3549c.getChildCount();
            f0 f0Var = f0.this;
            if (childCount <= f0Var.f3561o) {
                f0Var.X.setInputMethodMode(2);
                f0.this.show();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                Y = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                Z = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public f0(@NonNull Context context) {
        this(context, null, h0.a.I);
    }

    private void B() {
        View view = this.f3562p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f3562p);
            }
        }
    }

    private void N(boolean z11) {
        if (Build.VERSION.SDK_INT > 28) {
            d.b(this.X, z11);
            return;
        }
        Method method = Y;
        if (method != null) {
            try {
                method.invoke(this.X, Boolean.valueOf(z11));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    private int p() {
        int measuredHeight;
        int i11;
        int iMakeMeasureSpec;
        View view;
        int i12;
        if (this.f3549c == null) {
            Context context = this.f3547a;
            this.H = new a();
            c0 c0VarR = r(context, !this.Q);
            this.f3549c = c0VarR;
            Drawable drawable = this.f3566y;
            if (drawable != null) {
                c0VarR.setSelector(drawable);
            }
            this.f3549c.setAdapter(this.f3548b);
            this.f3549c.setOnItemClickListener(this.A);
            this.f3549c.setFocusable(true);
            this.f3549c.setFocusableInTouchMode(true);
            this.f3549c.setOnItemSelectedListener(new b());
            this.f3549c.setOnScrollListener(this.E);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.B;
            if (onItemSelectedListener != null) {
                this.f3549c.setOnItemSelectedListener(onItemSelectedListener);
            }
            c0 c0Var = this.f3549c;
            View view2 = this.f3562p;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i13 = this.f3563q;
                if (i13 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(c0Var, layoutParams);
                } else if (i13 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f3563q);
                } else {
                    linearLayout.addView(c0Var, layoutParams);
                    linearLayout.addView(view2);
                }
                int i14 = this.f3551e;
                if (i14 >= 0) {
                    i12 = Integer.MIN_VALUE;
                } else {
                    i14 = 0;
                    i12 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i14, i12), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = c0Var;
            }
            this.X.setContentView(view);
        } else {
            View view3 = this.f3562p;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.X.getBackground();
        if (background != null) {
            background.getPadding(this.M);
            Rect rect = this.M;
            int i15 = rect.top;
            i11 = rect.bottom + i15;
            if (!this.f3555i) {
                this.f3553g = -i15;
            }
        } else {
            this.M.setEmpty();
            i11 = 0;
        }
        int iT = t(s(), this.f3553g, this.X.getInputMethodMode() == 2);
        if (this.f3559m || this.f3550d == -1) {
            return iT + i11;
        }
        int i16 = this.f3551e;
        if (i16 == -2) {
            int i17 = this.f3547a.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.M;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i16 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, WXVideoFileObject.FILE_SIZE_LIMIT);
        } else {
            int i18 = this.f3547a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.M;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i18 - (rect3.left + rect3.right), WXVideoFileObject.FILE_SIZE_LIMIT);
        }
        int iD = this.f3549c.d(iMakeMeasureSpec, 0, -1, iT - measuredHeight, -1);
        if (iD > 0) {
            measuredHeight += i11 + this.f3549c.getPaddingTop() + this.f3549c.getPaddingBottom();
        }
        return iD + measuredHeight;
    }

    private int t(View view, int i11, boolean z11) {
        return c.a(this.X, view, i11, z11);
    }

    public boolean A() {
        return this.Q;
    }

    public void C(View view) {
        this.f3565x = view;
    }

    public void D(int i11) {
        this.X.setAnimationStyle(i11);
    }

    public void E(int i11) {
        Drawable background = this.X.getBackground();
        if (background == null) {
            Q(i11);
            return;
        }
        background.getPadding(this.M);
        Rect rect = this.M;
        this.f3551e = rect.left + rect.right + i11;
    }

    public void F(int i11) {
        this.f3558l = i11;
    }

    public void G(Rect rect) {
        this.N = rect != null ? new Rect(rect) : null;
    }

    public void H(int i11) {
        this.X.setInputMethodMode(i11);
    }

    public void I(boolean z11) {
        this.Q = z11;
        this.X.setFocusable(z11);
    }

    public void J(PopupWindow.OnDismissListener onDismissListener) {
        this.X.setOnDismissListener(onDismissListener);
    }

    public void K(AdapterView.OnItemClickListener onItemClickListener) {
        this.A = onItemClickListener;
    }

    public void L(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.B = onItemSelectedListener;
    }

    public void M(boolean z11) {
        this.f3557k = true;
        this.f3556j = z11;
    }

    public void O(int i11) {
        this.f3563q = i11;
    }

    public void P(int i11) {
        c0 c0Var = this.f3549c;
        if (!a() || c0Var == null) {
            return;
        }
        c0Var.setListSelectionHidden(false);
        c0Var.setSelection(i11);
        if (c0Var.getChoiceMode() != 0) {
            c0Var.setItemChecked(i11, true);
        }
    }

    public void Q(int i11) {
        this.f3551e = i11;
    }

    @Override // m0.e
    public boolean a() {
        return this.X.isShowing();
    }

    public void b(Drawable drawable) {
        this.X.setBackgroundDrawable(drawable);
    }

    public int c() {
        return this.f3552f;
    }

    @Override // m0.e
    public void dismiss() {
        this.X.dismiss();
        B();
        this.X.setContentView(null);
        this.f3549c = null;
        this.L.removeCallbacks(this.C);
    }

    public void e(int i11) {
        this.f3552f = i11;
    }

    public Drawable g() {
        return this.X.getBackground();
    }

    public void i(int i11) {
        this.f3553g = i11;
        this.f3555i = true;
    }

    public int l() {
        if (this.f3555i) {
            return this.f3553g;
        }
        return 0;
    }

    public void m(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f3564r;
        if (dataSetObserver == null) {
            this.f3564r = new f();
        } else {
            ListAdapter listAdapter2 = this.f3548b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f3548b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f3564r);
        }
        c0 c0Var = this.f3549c;
        if (c0Var != null) {
            c0Var.setAdapter(this.f3548b);
        }
    }

    @Override // m0.e
    public ListView o() {
        return this.f3549c;
    }

    public void q() {
        c0 c0Var = this.f3549c;
        if (c0Var != null) {
            c0Var.setListSelectionHidden(true);
            c0Var.requestLayout();
        }
    }

    @NonNull
    c0 r(Context context, boolean z11) {
        return new c0(context, z11);
    }

    public View s() {
        return this.f3565x;
    }

    @Override // m0.e
    public void show() {
        int iP = p();
        boolean z11 = z();
        androidx.core.widget.k.b(this.X, this.f3554h);
        if (this.X.isShowing()) {
            if (s().isAttachedToWindow()) {
                int width = this.f3551e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = s().getWidth();
                }
                int i11 = this.f3550d;
                if (i11 == -1) {
                    if (!z11) {
                        iP = -1;
                    }
                    if (z11) {
                        this.X.setWidth(this.f3551e == -1 ? -1 : 0);
                        this.X.setHeight(0);
                    } else {
                        this.X.setWidth(this.f3551e == -1 ? -1 : 0);
                        this.X.setHeight(-1);
                    }
                } else if (i11 != -2) {
                    iP = i11;
                }
                this.X.setOutsideTouchable((this.f3560n || this.f3559m) ? false : true);
                this.X.update(s(), this.f3552f, this.f3553g, width < 0 ? -1 : width, iP < 0 ? -1 : iP);
                return;
            }
            return;
        }
        int width2 = this.f3551e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = s().getWidth();
        }
        int i12 = this.f3550d;
        if (i12 == -1) {
            iP = -1;
        } else if (i12 != -2) {
            iP = i12;
        }
        this.X.setWidth(width2);
        this.X.setHeight(iP);
        N(true);
        this.X.setOutsideTouchable((this.f3560n || this.f3559m) ? false : true);
        this.X.setTouchInterceptor(this.D);
        if (this.f3557k) {
            androidx.core.widget.k.a(this.X, this.f3556j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = Z;
            if (method != null) {
                try {
                    method.invoke(this.X, this.N);
                } catch (Exception e11) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e11);
                }
            }
        } else {
            d.a(this.X, this.N);
        }
        androidx.core.widget.k.c(this.X, s(), this.f3552f, this.f3553g, this.f3558l);
        this.f3549c.setSelection(-1);
        if (!this.Q || this.f3549c.isInTouchMode()) {
            q();
        }
        if (this.Q) {
            return;
        }
        this.L.post(this.F);
    }

    public Object u() {
        if (a()) {
            return this.f3549c.getSelectedItem();
        }
        return null;
    }

    public long v() {
        if (a()) {
            return this.f3549c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int w() {
        if (a()) {
            return this.f3549c.getSelectedItemPosition();
        }
        return -1;
    }

    public View x() {
        if (a()) {
            return this.f3549c.getSelectedView();
        }
        return null;
    }

    public int y() {
        return this.f3551e;
    }

    public boolean z() {
        return this.X.getInputMethodMode() == 2;
    }

    public f0(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h0.a.I);
    }

    public f0(@NonNull Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public f0(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        this.f3550d = -2;
        this.f3551e = -2;
        this.f3554h = ErrorCodes.UNSUPPORTED_ENCODING_EXCEPTION;
        this.f3558l = 0;
        this.f3559m = false;
        this.f3560n = false;
        this.f3561o = Integer.MAX_VALUE;
        this.f3563q = 0;
        this.C = new i();
        this.D = new h();
        this.E = new g();
        this.F = new e();
        this.M = new Rect();
        this.f3547a = context;
        this.L = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h0.j.f33350t1, i11, i12);
        this.f3552f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(h0.j.f33355u1, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(h0.j.f33360v1, 0);
        this.f3553g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f3555i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        o oVar = new o(context, attributeSet, i11, i12);
        this.X = oVar;
        oVar.setInputMethodMode(1);
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i11, long j11) {
            c0 c0Var;
            if (i11 == -1 || (c0Var = f0.this.f3549c) == null) {
                return;
            }
            c0Var.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class g implements AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) {
            if (i11 != 1 || f0.this.z() || f0.this.X.getContentView() == null) {
                return;
            }
            f0 f0Var = f0.this;
            f0Var.L.removeCallbacks(f0Var.C);
            f0.this.C.run();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i13) {
        }
    }
}
