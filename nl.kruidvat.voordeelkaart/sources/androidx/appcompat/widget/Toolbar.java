package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.MenuProvider;
import androidx.core.view.ViewCompat;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements androidx.core.view.q {
    private int A;
    private int B;
    private int C;
    private CharSequence D;
    private CharSequence E;
    private ColorStateList F;
    private ColorStateList H;
    private boolean L;
    private boolean M;
    private final ArrayList<View> N;
    private final ArrayList<View> Q;
    private final ActionMenuView.e W1;
    private w0 X1;
    private androidx.appcompat.widget.c Y1;
    private f Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ActionMenuView f3391a;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private j.a f3392a2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f3393b;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    e.a f3394b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f3395c;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private boolean f3396c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageButton f3397d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private final int[] f3398d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private OnBackInvokedCallback f3399d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f3400e;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private OnBackInvokedDispatcher f3401e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f3402f;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private boolean f3403f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CharSequence f3404g;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private final Runnable f3405g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ImageButton f3406h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    View f3407i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Context f3408j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3409k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f3410l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f3411m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f3412n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f3413o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3414p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3415q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3416r;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    final androidx.core.view.t f3417s1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f3418x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private ArrayList<MenuItem> f3419x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private k0 f3420y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    h f3421y1;

    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.f3417s1.h(menuItem)) {
                return true;
            }
            h hVar = Toolbar.this.f3421y1;
            if (hVar != null) {
                return hVar.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.L();
        }
    }

    class c implements e.a {
        c() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(@NonNull androidx.appcompat.view.menu.e eVar, @NonNull MenuItem menuItem) {
            e.a aVar = Toolbar.this.f3394b2;
            return aVar != null && aVar.a(eVar, menuItem);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(@NonNull androidx.appcompat.view.menu.e eVar) {
            if (!Toolbar.this.f3391a.H()) {
                Toolbar.this.f3417s1.i(eVar);
            }
            e.a aVar = Toolbar.this.f3394b2;
            if (aVar != null) {
                aVar.b(eVar);
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.e();
        }
    }

    static class e {
        static OnBackInvokedDispatcher a(@NonNull View view) {
            return view.findOnBackInvokedDispatcher();
        }

        @NonNull
        static OnBackInvokedCallback b(@NonNull final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.v0
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        static void c(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        static void d(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    public interface h {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(@NonNull Context context) {
        this(context, null);
    }

    private int C(View view, int i11, int[] iArr, int i12) {
        g gVar = (g) view.getLayoutParams();
        int i13 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int iMax = i11 + Math.max(0, i13);
        iArr[0] = Math.max(0, -i13);
        int iQ = q(view, i12);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iQ, iMax + measuredWidth, view.getMeasuredHeight() + iQ);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
    }

    private int D(View view, int i11, int[] iArr, int i12) {
        g gVar = (g) view.getLayoutParams();
        int i13 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int iMax = i11 - Math.max(0, i13);
        iArr[1] = Math.max(0, -i13);
        int iQ = q(view, i12);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iQ, iMax, view.getMeasuredHeight() + iQ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    private int E(View view, int i11, int i12, int i13, int i14, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i15 = marginLayoutParams.leftMargin - iArr[0];
        int i16 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i15) + Math.max(0, i16);
        iArr[0] = Math.max(0, -i15);
        iArr[1] = Math.max(0, -i16);
        view.measure(ViewGroup.getChildMeasureSpec(i11, getPaddingLeft() + getPaddingRight() + iMax + i12, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i13, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i14, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private void F(View view, int i11, int i12, int i13, int i14, int i15) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i12, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i13, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i14, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i15 >= 0) {
            if (mode != 0) {
                i15 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i15);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i15, WXVideoFileObject.FILE_SIZE_LIMIT);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void G() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f3417s1.f(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f3419x1 = currentMenuItems2;
    }

    private void H() {
        removeCallbacks(this.f3405g2);
        post(this.f3405g2);
    }

    private boolean J() {
        if (!this.f3396c2) {
            return false;
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (K(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean K(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List<View> list, int i11) {
        boolean z11 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int iB = androidx.core.view.l.b(i11, getLayoutDirection());
        list.clear();
        if (!z11) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f3429b == 0 && K(childAt) && p(gVar.f2649a) == iB) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i13 = childCount - 1; i13 >= 0; i13--) {
            View childAt2 = getChildAt(i13);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f3429b == 0 && K(childAt2) && p(gVar2.f2649a) == iB) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z11) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        g gVarGenerateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (g) layoutParams;
        gVarGenerateDefaultLayoutParams.f3429b = 1;
        if (!z11 || this.f3407i == null) {
            addView(view, gVarGenerateDefaultLayoutParams);
        } else {
            view.setLayoutParams(gVarGenerateDefaultLayoutParams);
            this.Q.add(view);
        }
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i11 = 0; i11 < menu.size(); i11++) {
            arrayList.add(menu.getItem(i11));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.f(getContext());
    }

    private void h() {
        if (this.f3420y == null) {
            this.f3420y = new k0();
        }
    }

    private void i() {
        if (this.f3400e == null) {
            this.f3400e = new AppCompatImageView(getContext());
        }
    }

    private void j() {
        k();
        if (this.f3391a.L() == null) {
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) this.f3391a.getMenu();
            if (this.Z1 == null) {
                this.Z1 = new f();
            }
            this.f3391a.setExpandedActionViewsExclusive(true);
            eVar.c(this.Z1, this.f3408j);
            M();
        }
    }

    private void k() {
        if (this.f3391a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f3391a = actionMenuView;
            actionMenuView.setPopupTheme(this.f3409k);
            this.f3391a.setOnMenuItemClickListener(this.W1);
            this.f3391a.setMenuCallbacks(this.f3392a2, new c());
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f2649a = (this.f3412n & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 8388613;
            this.f3391a.setLayoutParams(gVarGenerateDefaultLayoutParams);
            c(this.f3391a, false);
        }
    }

    private void l() {
        if (this.f3397d == null) {
            this.f3397d = new AppCompatImageButton(getContext(), null, h0.a.S);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f2649a = (this.f3412n & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 8388611;
            this.f3397d.setLayoutParams(gVarGenerateDefaultLayoutParams);
        }
    }

    private int p(int i11) {
        int layoutDirection = getLayoutDirection();
        int iB = androidx.core.view.l.b(i11, layoutDirection) & 7;
        return (iB == 1 || iB == 3 || iB == 5) ? iB : layoutDirection == 1 ? 5 : 3;
    }

    private int q(View view, int i11) {
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i12 = i11 > 0 ? (measuredHeight - i11) / 2 : 0;
        int iR = r(gVar.f2649a);
        if (iR == 48) {
            return getPaddingTop() - i12;
        }
        if (iR == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i12;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i13 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        if (iMax < i13) {
            iMax = i13;
        } else {
            int i14 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i15 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            if (i14 < i15) {
                iMax = Math.max(0, iMax - (i15 - i14));
            }
        }
        return paddingTop + iMax;
    }

    private int r(int i11) {
        int i12 = i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        return (i12 == 16 || i12 == 48 || i12 == 80) ? i12 : this.C & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
    }

    private int s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int u(List<View> list, int[] iArr) {
        int i11 = iArr[0];
        int i12 = iArr[1];
        int size = list.size();
        int i13 = 0;
        int measuredWidth = 0;
        while (i13 < size) {
            View view = list.get(i13);
            g gVar = (g) view.getLayoutParams();
            int i14 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - i11;
            int i15 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - i12;
            int iMax = Math.max(0, i14);
            int iMax2 = Math.max(0, i15);
            int iMax3 = Math.max(0, -i14);
            int iMax4 = Math.max(0, -i15);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i13++;
            i12 = iMax4;
            i11 = iMax3;
        }
        return measuredWidth;
    }

    private boolean z(View view) {
        return view.getParent() == this || this.Q.contains(view);
    }

    public boolean A() {
        ActionMenuView actionMenuView = this.f3391a;
        return actionMenuView != null && actionMenuView.G();
    }

    public boolean B() {
        ActionMenuView actionMenuView = this.f3391a;
        return actionMenuView != null && actionMenuView.H();
    }

    void I() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((g) childAt.getLayoutParams()).f3429b != 2 && childAt != this.f3391a) {
                removeViewAt(childCount);
                this.Q.add(childAt);
            }
        }
    }

    public boolean L() {
        ActionMenuView actionMenuView = this.f3391a;
        return actionMenuView != null && actionMenuView.M();
    }

    void M() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = e.a(this);
            boolean z11 = v() && onBackInvokedDispatcherA != null && isAttachedToWindow() && this.f3403f2;
            if (z11 && this.f3401e2 == null) {
                if (this.f3399d2 == null) {
                    this.f3399d2 = e.b(new Runnable() { // from class: androidx.appcompat.widget.t0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f3706a.e();
                        }
                    });
                }
                e.c(onBackInvokedDispatcherA, this.f3399d2);
                this.f3401e2 = onBackInvokedDispatcherA;
                return;
            }
            if (z11 || (onBackInvokedDispatcher = this.f3401e2) == null) {
                return;
            }
            e.d(onBackInvokedDispatcher, this.f3399d2);
            this.f3401e2 = null;
        }
    }

    void a() {
        for (int size = this.Q.size() - 1; size >= 0; size--) {
            addView(this.Q.get(size));
        }
        this.Q.clear();
    }

    @Override // androidx.core.view.q
    public void addMenuProvider(@NonNull MenuProvider menuProvider) {
        this.f3417s1.c(menuProvider);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof g);
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f3391a) != null && actionMenuView.I();
    }

    public void e() {
        f fVar = this.Z1;
        androidx.appcompat.view.menu.g gVar = fVar == null ? null : fVar.f3427b;
        if (gVar != null) {
            gVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f3391a;
        if (actionMenuView != null) {
            actionMenuView.z();
        }
    }

    void g() {
        if (this.f3406h == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, h0.a.S);
            this.f3406h = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f3402f);
            this.f3406h.setContentDescription(this.f3404g);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f2649a = (this.f3412n & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 8388611;
            gVarGenerateDefaultLayoutParams.f3429b = 2;
            this.f3406h.setLayoutParams(gVarGenerateDefaultLayoutParams);
            this.f3406h.setOnClickListener(new d());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f3406h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f3406h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        k0 k0Var = this.f3420y;
        if (k0Var != null) {
            return k0Var.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i11 = this.B;
        return i11 != Integer.MIN_VALUE ? i11 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        k0 k0Var = this.f3420y;
        if (k0Var != null) {
            return k0Var.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        k0 k0Var = this.f3420y;
        if (k0Var != null) {
            return k0Var.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        k0 k0Var = this.f3420y;
        if (k0Var != null) {
            return k0Var.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i11 = this.A;
        return i11 != Integer.MIN_VALUE ? i11 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.e eVarL;
        ActionMenuView actionMenuView = this.f3391a;
        return (actionMenuView == null || (eVarL = actionMenuView.L()) == null || !eVarL.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.B, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.A, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f3400e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f3400e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f3391a.getMenu();
    }

    View getNavButtonView() {
        return this.f3397d;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f3397d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f3397d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    androidx.appcompat.widget.c getOuterActionMenuPresenter() {
        return this.Y1;
    }

    public Drawable getOverflowIcon() {
        j();
        return this.f3391a.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f3408j;
    }

    public int getPopupTheme() {
        return this.f3409k;
    }

    public CharSequence getSubtitle() {
        return this.E;
    }

    final TextView getSubtitleTextView() {
        return this.f3395c;
    }

    public CharSequence getTitle() {
        return this.D;
    }

    public int getTitleMarginBottom() {
        return this.f3418x;
    }

    public int getTitleMarginEnd() {
        return this.f3415q;
    }

    public int getTitleMarginStart() {
        return this.f3414p;
    }

    public int getTitleMarginTop() {
        return this.f3416r;
    }

    final TextView getTitleTextView() {
        return this.f3393b;
    }

    public a0 getWrapper() {
        if (this.X1 == null) {
            this.X1 = new w0(this, true);
        }
        return this.X1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public g generateDefaultLayoutParams() {
        return new g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof g ? new g((g) layoutParams) : layoutParams instanceof ActionBar.a ? new g((ActionBar.a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new g((ViewGroup.MarginLayoutParams) layoutParams) : new g(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        M();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f3405g2);
        M();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.M = false;
        }
        if (!this.M) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.M = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.M = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0297 A[LOOP:0: B:104:0x0295->B:105:0x0297, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02b5 A[LOOP:1: B:107:0x02b3->B:108:0x02b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02ec A[LOOP:2: B:116:0x02ea->B:117:0x02ec, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instruction units count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int[] iArr;
        int iMax2;
        int iCombineMeasuredStates2;
        int measuredHeight;
        int[] iArr2 = this.f3398d1;
        boolean zB = d1.b(this);
        int i13 = !zB ? 1 : 0;
        if (K(this.f3397d)) {
            F(this.f3397d, i11, 0, i12, 0, this.f3413o);
            measuredWidth = this.f3397d.getMeasuredWidth() + s(this.f3397d);
            iMax = Math.max(0, this.f3397d.getMeasuredHeight() + t(this.f3397d));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f3397d.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (K(this.f3406h)) {
            F(this.f3406h, i11, 0, i12, 0, this.f3413o);
            measuredWidth = this.f3406h.getMeasuredWidth() + s(this.f3406h);
            iMax = Math.max(iMax, this.f3406h.getMeasuredHeight() + t(this.f3406h));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f3406h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr2[zB ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (K(this.f3391a)) {
            F(this.f3391a, i11, iMax3, i12, 0, this.f3413o);
            measuredWidth2 = this.f3391a.getMeasuredWidth() + s(this.f3391a);
            iMax = Math.max(iMax, this.f3391a.getMeasuredHeight() + t(this.f3391a));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f3391a.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr2[i13] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (K(this.f3407i)) {
            iArr = iArr2;
            iMax4 += E(this.f3407i, i11, iMax4, i12, 0, iArr);
            iMax = Math.max(iMax, this.f3407i.getMeasuredHeight() + t(this.f3407i));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f3407i.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (K(this.f3400e)) {
            iMax4 += E(this.f3400e, i11, iMax4, i12, 0, iArr);
            iMax = Math.max(iMax, this.f3400e.getMeasuredHeight() + t(this.f3400e));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f3400e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (((g) childAt.getLayoutParams()).f3429b == 0 && K(childAt)) {
                iMax4 += E(childAt, i11, iMax4, i12, 0, iArr);
                int iMax5 = Math.max(iMax, childAt.getMeasuredHeight() + t(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax5;
            } else {
                iMax4 = iMax4;
            }
        }
        int i15 = iMax4;
        int i16 = this.f3416r + this.f3418x;
        int i17 = this.f3414p + this.f3415q;
        if (K(this.f3393b)) {
            E(this.f3393b, i11, i15 + i17, i12, i16, iArr);
            int measuredWidth3 = this.f3393b.getMeasuredWidth() + s(this.f3393b);
            int measuredHeight2 = this.f3393b.getMeasuredHeight() + t(this.f3393b);
            iMax2 = measuredWidth3;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f3393b.getMeasuredState());
            measuredHeight = measuredHeight2;
        } else {
            iMax2 = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            measuredHeight = 0;
        }
        if (K(this.f3395c)) {
            iMax2 = Math.max(iMax2, E(this.f3395c, i11, i15 + i17, i12, i16 + measuredHeight, iArr));
            measuredHeight += this.f3395c.getMeasuredHeight() + t(this.f3395c);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f3395c.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i15 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i11, (-16777216) & iCombineMeasuredStates2), J() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i12, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.a());
        ActionMenuView actionMenuView = this.f3391a;
        androidx.appcompat.view.menu.e eVarL = actionMenuView != null ? actionMenuView.L() : null;
        int i11 = iVar.f3430c;
        if (i11 != 0 && this.Z1 != null && eVarL != null && (menuItemFindItem = eVarL.findItem(i11)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (iVar.f3431d) {
            H();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i11) {
        super.onRtlPropertiesChanged(i11);
        h();
        this.f3420y.f(i11 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.g gVar;
        i iVar = new i(super.onSaveInstanceState());
        f fVar = this.Z1;
        if (fVar != null && (gVar = fVar.f3427b) != null) {
            iVar.f3430c = gVar.getItemId();
        }
        iVar.f3431d = B();
        return iVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.L = false;
        }
        if (!this.L) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.L = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.L = false;
        }
        return true;
    }

    @Override // androidx.core.view.q
    public void removeMenuProvider(@NonNull MenuProvider menuProvider) {
        this.f3417s1.j(menuProvider);
    }

    public void setBackInvokedCallbackEnabled(boolean z11) {
        if (this.f3403f2 != z11) {
            this.f3403f2 = z11;
            M();
        }
    }

    public void setCollapseContentDescription(int i11) {
        setCollapseContentDescription(i11 != 0 ? getContext().getText(i11) : null);
    }

    public void setCollapseIcon(int i11) {
        setCollapseIcon(i0.a.b(getContext(), i11));
    }

    public void setCollapsible(boolean z11) {
        this.f3396c2 = z11;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i11) {
        if (i11 < 0) {
            i11 = Integer.MIN_VALUE;
        }
        if (i11 != this.B) {
            this.B = i11;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i11) {
        if (i11 < 0) {
            i11 = Integer.MIN_VALUE;
        }
        if (i11 != this.A) {
            this.A = i11;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetsAbsolute(int i11, int i12) {
        h();
        this.f3420y.e(i11, i12);
    }

    public void setContentInsetsRelative(int i11, int i12) {
        h();
        this.f3420y.g(i11, i12);
    }

    public void setLogo(int i11) {
        setLogo(i0.a.b(getContext(), i11));
    }

    public void setLogoDescription(int i11) {
        setLogoDescription(getContext().getText(i11));
    }

    public void setMenu(androidx.appcompat.view.menu.e eVar, androidx.appcompat.widget.c cVar) {
        if (eVar == null && this.f3391a == null) {
            return;
        }
        k();
        androidx.appcompat.view.menu.e eVarL = this.f3391a.L();
        if (eVarL == eVar) {
            return;
        }
        if (eVarL != null) {
            eVarL.P(this.Y1);
            eVarL.P(this.Z1);
        }
        if (this.Z1 == null) {
            this.Z1 = new f();
        }
        cVar.G(true);
        if (eVar != null) {
            eVar.c(cVar, this.f3408j);
            eVar.c(this.Z1, this.f3408j);
        } else {
            cVar.i(this.f3408j, null);
            this.Z1.i(this.f3408j, null);
            cVar.f(true);
            this.Z1.f(true);
        }
        this.f3391a.setPopupTheme(this.f3409k);
        this.f3391a.setPresenter(cVar);
        this.Y1 = cVar;
        M();
    }

    public void setMenuCallbacks(j.a aVar, e.a aVar2) {
        this.f3392a2 = aVar;
        this.f3394b2 = aVar2;
        ActionMenuView actionMenuView = this.f3391a;
        if (actionMenuView != null) {
            actionMenuView.setMenuCallbacks(aVar, aVar2);
        }
    }

    public void setNavigationContentDescription(int i11) {
        setNavigationContentDescription(i11 != 0 ? getContext().getText(i11) : null);
    }

    public void setNavigationIcon(int i11) {
        setNavigationIcon(i0.a.b(getContext(), i11));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f3397d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
        this.f3421y1 = hVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        j();
        this.f3391a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i11) {
        if (this.f3409k != i11) {
            this.f3409k = i11;
            if (i11 == 0) {
                this.f3408j = getContext();
            } else {
                this.f3408j = new ContextThemeWrapper(getContext(), i11);
            }
        }
    }

    public void setSubtitle(int i11) {
        setSubtitle(getContext().getText(i11));
    }

    public void setSubtitleTextAppearance(Context context, int i11) {
        this.f3411m = i11;
        TextView textView = this.f3395c;
        if (textView != null) {
            textView.setTextAppearance(context, i11);
        }
    }

    public void setSubtitleTextColor(int i11) {
        setSubtitleTextColor(ColorStateList.valueOf(i11));
    }

    public void setTitle(int i11) {
        setTitle(getContext().getText(i11));
    }

    public void setTitleMargin(int i11, int i12, int i13, int i14) {
        this.f3414p = i11;
        this.f3416r = i12;
        this.f3415q = i13;
        this.f3418x = i14;
        requestLayout();
    }

    public void setTitleMarginBottom(int i11) {
        this.f3418x = i11;
        requestLayout();
    }

    public void setTitleMarginEnd(int i11) {
        this.f3415q = i11;
        requestLayout();
    }

    public void setTitleMarginStart(int i11) {
        this.f3414p = i11;
        requestLayout();
    }

    public void setTitleMarginTop(int i11) {
        this.f3416r = i11;
        requestLayout();
    }

    public void setTitleTextAppearance(Context context, int i11) {
        this.f3410l = i11;
        TextView textView = this.f3393b;
        if (textView != null) {
            textView.setTextAppearance(context, i11);
        }
    }

    public void setTitleTextColor(int i11) {
        setTitleTextColor(ColorStateList.valueOf(i11));
    }

    public boolean v() {
        f fVar = this.Z1;
        return (fVar == null || fVar.f3427b == null) ? false : true;
    }

    public boolean w() {
        ActionMenuView actionMenuView = this.f3391a;
        return actionMenuView != null && actionMenuView.F();
    }

    public void x(int i11) {
        getMenuInflater().inflate(i11, getMenu());
    }

    public void y() {
        Iterator<MenuItem> it = this.f3419x1.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        G();
    }

    public static class g extends ActionBar.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3429b;

        public g(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3429b = 0;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(int i11, int i12) {
            super(i11, i12);
            this.f3429b = 0;
            this.f2649a = 8388627;
        }

        public g(g gVar) {
            super((ActionBar.a) gVar);
            this.f3429b = 0;
            this.f3429b = gVar.f3429b;
        }

        public g(ActionBar.a aVar) {
            super(aVar);
            this.f3429b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3429b = 0;
            a(marginLayoutParams);
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3429b = 0;
        }
    }

    public Toolbar(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h0.a.T);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f3406h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            this.f3406h.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f3406h;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f3402f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!z(this.f3400e)) {
                c(this.f3400e, true);
            }
        } else {
            ImageView imageView = this.f3400e;
            if (imageView != null && z(imageView)) {
                removeView(this.f3400e);
                this.Q.remove(this.f3400e);
            }
        }
        ImageView imageView2 = this.f3400e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f3400e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f3397d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            x0.a(this.f3397d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            l();
            if (!z(this.f3397d)) {
                c(this.f3397d, true);
            }
        } else {
            ImageButton imageButton = this.f3397d;
            if (imageButton != null && z(imageButton)) {
                removeView(this.f3397d);
                this.Q.remove(this.f3397d);
            }
        }
        ImageButton imageButton2 = this.f3397d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f3395c;
            if (textView != null && z(textView)) {
                removeView(this.f3395c);
                this.Q.remove(this.f3395c);
            }
        } else {
            if (this.f3395c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f3395c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f3395c.setEllipsize(TextUtils.TruncateAt.END);
                int i11 = this.f3411m;
                if (i11 != 0) {
                    this.f3395c.setTextAppearance(context, i11);
                }
                ColorStateList colorStateList = this.H;
                if (colorStateList != null) {
                    this.f3395c.setTextColor(colorStateList);
                }
            }
            if (!z(this.f3395c)) {
                c(this.f3395c, true);
            }
        }
        TextView textView2 = this.f3395c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.E = charSequence;
    }

    public void setSubtitleTextColor(@NonNull ColorStateList colorStateList) {
        this.H = colorStateList;
        TextView textView = this.f3395c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f3393b;
            if (textView != null && z(textView)) {
                removeView(this.f3393b);
                this.Q.remove(this.f3393b);
            }
        } else {
            if (this.f3393b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f3393b = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f3393b.setEllipsize(TextUtils.TruncateAt.END);
                int i11 = this.f3410l;
                if (i11 != 0) {
                    this.f3393b.setTextAppearance(context, i11);
                }
                ColorStateList colorStateList = this.F;
                if (colorStateList != null) {
                    this.f3393b.setTextColor(colorStateList);
                }
            }
            if (!z(this.f3393b)) {
                c(this.f3393b, true);
            }
        }
        TextView textView2 = this.f3393b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.D = charSequence;
    }

    public void setTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.F = colorStateList;
        TextView textView = this.f3393b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public static class i extends u7.a {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f3430c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f3431d;

        class a implements Parcelable.ClassLoaderCreator<i> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public i[] newArray(int i11) {
                return new i[i11];
            }
        }

        public i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3430c = parcel.readInt();
            this.f3431d = parcel.readInt() != 0;
        }

        @Override // u7.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f3430c);
            parcel.writeInt(this.f3431d ? 1 : 0);
        }

        public i(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public Toolbar(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.C = 8388627;
        this.N = new ArrayList<>();
        this.Q = new ArrayList<>();
        this.f3398d1 = new int[2];
        this.f3417s1 = new androidx.core.view.t(new Runnable() { // from class: androidx.appcompat.widget.u0
            @Override // java.lang.Runnable
            public final void run() {
                this.f3713a.y();
            }
        });
        this.f3419x1 = new ArrayList<>();
        this.W1 = new a();
        this.f3405g2 = new b();
        Context context2 = getContext();
        int[] iArr = h0.j.f33342r3;
        s0 s0VarV = s0.v(context2, attributeSet, iArr, i11, 0);
        ViewCompat.h0(this, context, iArr, attributeSet, s0VarV.r(), i11, 0);
        this.f3410l = s0VarV.n(h0.j.T3, 0);
        this.f3411m = s0VarV.n(h0.j.K3, 0);
        this.C = s0VarV.l(h0.j.f33347s3, this.C);
        this.f3412n = s0VarV.l(h0.j.f33352t3, 48);
        int iE = s0VarV.e(h0.j.N3, 0);
        int i12 = h0.j.S3;
        iE = s0VarV.s(i12) ? s0VarV.e(i12, iE) : iE;
        this.f3418x = iE;
        this.f3416r = iE;
        this.f3415q = iE;
        this.f3414p = iE;
        int iE2 = s0VarV.e(h0.j.Q3, -1);
        if (iE2 >= 0) {
            this.f3414p = iE2;
        }
        int iE3 = s0VarV.e(h0.j.P3, -1);
        if (iE3 >= 0) {
            this.f3415q = iE3;
        }
        int iE4 = s0VarV.e(h0.j.R3, -1);
        if (iE4 >= 0) {
            this.f3416r = iE4;
        }
        int iE5 = s0VarV.e(h0.j.O3, -1);
        if (iE5 >= 0) {
            this.f3418x = iE5;
        }
        this.f3413o = s0VarV.f(h0.j.E3, -1);
        int iE6 = s0VarV.e(h0.j.A3, Integer.MIN_VALUE);
        int iE7 = s0VarV.e(h0.j.f33367w3, Integer.MIN_VALUE);
        int iF = s0VarV.f(h0.j.f33377y3, 0);
        int iF2 = s0VarV.f(h0.j.f33382z3, 0);
        h();
        this.f3420y.e(iF, iF2);
        if (iE6 != Integer.MIN_VALUE || iE7 != Integer.MIN_VALUE) {
            this.f3420y.g(iE6, iE7);
        }
        this.A = s0VarV.e(h0.j.B3, Integer.MIN_VALUE);
        this.B = s0VarV.e(h0.j.f33372x3, Integer.MIN_VALUE);
        this.f3402f = s0VarV.g(h0.j.f33362v3);
        this.f3404g = s0VarV.p(h0.j.f33357u3);
        CharSequence charSequenceP = s0VarV.p(h0.j.M3);
        if (!TextUtils.isEmpty(charSequenceP)) {
            setTitle(charSequenceP);
        }
        CharSequence charSequenceP2 = s0VarV.p(h0.j.J3);
        if (!TextUtils.isEmpty(charSequenceP2)) {
            setSubtitle(charSequenceP2);
        }
        this.f3408j = getContext();
        setPopupTheme(s0VarV.n(h0.j.I3, 0));
        Drawable drawableG = s0VarV.g(h0.j.H3);
        if (drawableG != null) {
            setNavigationIcon(drawableG);
        }
        CharSequence charSequenceP3 = s0VarV.p(h0.j.G3);
        if (!TextUtils.isEmpty(charSequenceP3)) {
            setNavigationContentDescription(charSequenceP3);
        }
        Drawable drawableG2 = s0VarV.g(h0.j.C3);
        if (drawableG2 != null) {
            setLogo(drawableG2);
        }
        CharSequence charSequenceP4 = s0VarV.p(h0.j.D3);
        if (!TextUtils.isEmpty(charSequenceP4)) {
            setLogoDescription(charSequenceP4);
        }
        int i13 = h0.j.U3;
        if (s0VarV.s(i13)) {
            setTitleTextColor(s0VarV.c(i13));
        }
        int i14 = h0.j.L3;
        if (s0VarV.s(i14)) {
            setSubtitleTextColor(s0VarV.c(i14));
        }
        int i15 = h0.j.F3;
        if (s0VarV.s(i15)) {
            x(s0VarV.n(i15, 0));
        }
        s0VarV.x();
    }

    private class f implements androidx.appcompat.view.menu.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.appcompat.view.menu.e f3426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.appcompat.view.menu.g f3427b;

        f() {
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean c(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f3406h.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f3406h);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f3406h);
            }
            Toolbar.this.f3407i = gVar.getActionView();
            this.f3427b = gVar;
            ViewParent parent2 = Toolbar.this.f3407i.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f3407i);
                }
                g gVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                gVarGenerateDefaultLayoutParams.f2649a = (toolbar4.f3412n & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 8388611;
                gVarGenerateDefaultLayoutParams.f3429b = 2;
                toolbar4.f3407i.setLayoutParams(gVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f3407i);
            }
            Toolbar.this.I();
            Toolbar.this.requestLayout();
            gVar.r(true);
            KeyEvent.Callback callback = Toolbar.this.f3407i;
            if (callback instanceof androidx.appcompat.view.b) {
                ((androidx.appcompat.view.b) callback).onActionViewExpanded();
            }
            Toolbar.this.M();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean e(androidx.appcompat.view.menu.m mVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public void f(boolean z11) {
            if (this.f3427b != null) {
                androidx.appcompat.view.menu.e eVar = this.f3426a;
                if (eVar != null) {
                    int size = eVar.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        if (this.f3426a.getItem(i11) == this.f3427b) {
                            return;
                        }
                    }
                }
                h(this.f3426a, this.f3427b);
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean g() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean h(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            KeyEvent.Callback callback = Toolbar.this.f3407i;
            if (callback instanceof androidx.appcompat.view.b) {
                ((androidx.appcompat.view.b) callback).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f3407i);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f3406h);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f3407i = null;
            toolbar3.a();
            this.f3427b = null;
            Toolbar.this.requestLayout();
            gVar.r(false);
            Toolbar.this.M();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public void i(Context context, androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.g gVar;
            androidx.appcompat.view.menu.e eVar2 = this.f3426a;
            if (eVar2 != null && (gVar = this.f3427b) != null) {
                eVar2.f(gVar);
            }
            this.f3426a = eVar;
        }

        @Override // androidx.appcompat.view.menu.j
        public void b(androidx.appcompat.view.menu.e eVar, boolean z11) {
        }
    }
}
