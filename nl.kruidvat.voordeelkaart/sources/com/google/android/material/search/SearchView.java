package com.google.android.material.search;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.b0;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.x;
import com.google.android.material.internal.z;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.b, ls.b {
    private static final int Q = xr.k.f88037k;
    private SearchBar A;
    private int B;
    private boolean C;
    private boolean D;
    private boolean E;
    private final int F;
    private boolean H;
    private boolean L;

    @NonNull
    private d M;
    private Map<View, Integer> N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final View f18149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ClippableRoundedCornerLayout f18150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final View f18151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final View f18152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final FrameLayout f18153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final FrameLayout f18154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final MaterialToolbar f18155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Toolbar f18156h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final TextView f18157i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final LinearLayout f18158j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final EditText f18159k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final ImageButton f18160l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final View f18161m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final TouchObserverFrameLayout f18162n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f18163o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final w f18164p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final ls.c f18165q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f18166r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final is.a f18167x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Set<c> f18168y;

    public static class Behavior extends CoordinatorLayout.c<SearchView> {
        public Behavior() {
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull SearchView searchView, @NonNull View view) {
            if (searchView.x() || !(view instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view);
            return false;
        }

        public Behavior(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    static class b extends u7.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f18170c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f18171d;

        class a implements Parcelable.ClassLoaderCreator<b> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i11) {
                return new b[i11];
            }
        }

        public b(Parcel parcel) {
            this(parcel, null);
        }

        @Override // u7.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeString(this.f18170c);
            parcel.writeInt(this.f18171d);
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f18170c = parcel.readString();
            this.f18171d = parcel.readInt();
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public interface c {
        void a(@NonNull SearchView searchView, @NonNull d dVar, @NonNull d dVar2);
    }

    public enum d {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    public SearchView(@NonNull Context context) {
        this(context, null);
    }

    private void A(@NonNull d dVar, boolean z11) {
        if (this.M.equals(dVar)) {
            return;
        }
        if (z11) {
            O(dVar);
        }
        d dVar2 = this.M;
        this.M = dVar;
        Iterator it = new LinkedHashSet(this.f18168y).iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(this, dVar2, dVar);
        }
        N(dVar);
        SearchBar searchBar = this.A;
        if (searchBar == null || dVar != d.HIDDEN) {
            return;
        }
        searchBar.sendAccessibilityEvent(8);
    }

    private void B(boolean z11, boolean z12) {
        if (z12) {
            this.f18155g.setNavigationIcon((Drawable) null);
            return;
        }
        this.f18155g.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.search.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f18189a.r();
            }
        });
        if (z11) {
            j0.b bVar = new j0.b(getContext());
            bVar.c(gs.a.d(this, xr.c.f87842h));
            this.f18155g.setNavigationIcon(bVar);
        }
    }

    private void C() {
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
    }

    private void D() {
        this.f18160l.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.search.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchView.j(this.f18182a, view);
            }
        });
        this.f18159k.addTextChangedListener(new a());
    }

    private void E() {
        this.f18162n.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.search.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchView.g(this.f18188a, view, motionEvent);
            }
        });
    }

    private void F() {
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f18161m.getLayoutParams();
        final int i11 = marginLayoutParams.leftMargin;
        final int i12 = marginLayoutParams.rightMargin;
        ViewCompat.u0(this.f18161m, new b0() { // from class: com.google.android.material.search.b
            @Override // androidx.core.view.b0
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return SearchView.f(marginLayoutParams, i11, i12, view, windowInsetsCompat);
            }
        });
    }

    private void G(int i11, String str, String str2) {
        if (i11 != -1) {
            androidx.core.widget.m.m(this.f18159k, i11);
        }
        this.f18159k.setText(str);
        this.f18159k.setHint(str2);
    }

    private void H() {
        K();
        F();
        J();
    }

    private void I() {
        this.f18150b.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.search.i
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchView.m(view, motionEvent);
            }
        });
    }

    private void J() {
        setUpStatusBarSpacer(getStatusBarHeight());
        ViewCompat.u0(this.f18152d, new b0() { // from class: com.google.android.material.search.f
            @Override // androidx.core.view.b0
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return SearchView.l(this.f18185a, view, windowInsetsCompat);
            }
        });
    }

    private void K() {
        z.f(this.f18155g, new z.d() { // from class: com.google.android.material.search.e
            @Override // com.google.android.material.internal.z.d
            public final WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat, z.e eVar) {
                return SearchView.k(this.f18184a, view, windowInsetsCompat, eVar);
            }
        });
    }

    private void M(ViewGroup viewGroup, boolean z11) {
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt != this) {
                if (childAt.findViewById(this.f18150b.getId()) != null) {
                    M((ViewGroup) childAt, z11);
                } else if (z11) {
                    this.N.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    childAt.setImportantForAccessibility(4);
                } else {
                    Map<View, Integer> map = this.N;
                    if (map != null && map.containsKey(childAt)) {
                        childAt.setImportantForAccessibility(this.N.get(childAt).intValue());
                    }
                }
            }
        }
    }

    private void N(@NonNull d dVar) {
        if (this.A == null || !this.f18166r) {
            return;
        }
        if (dVar.equals(d.SHOWN)) {
            this.f18165q.b();
        } else if (dVar.equals(d.HIDDEN)) {
            this.f18165q.d();
        }
    }

    private void O(@NonNull d dVar) {
        if (dVar == d.SHOWN) {
            setModalForAccessibility(true);
        } else if (dVar == d.HIDDEN) {
            setModalForAccessibility(false);
        }
    }

    private void P() {
        MaterialToolbar materialToolbar = this.f18155g;
        if (materialToolbar == null || w(materialToolbar)) {
            return;
        }
        int defaultNavigationIconResource = getDefaultNavigationIconResource();
        if (this.A == null) {
            this.f18155g.setNavigationIcon(defaultNavigationIconResource);
            return;
        }
        Drawable drawableR = f7.a.r(i0.a.b(getContext(), defaultNavigationIconResource).mutate());
        if (this.f18155g.getNavigationIconTint() != null) {
            drawableR.setTint(this.f18155g.getNavigationIconTint().intValue());
        }
        f7.a.m(drawableR, getLayoutDirection());
        this.f18155g.setNavigationIcon(new com.google.android.material.internal.f(this.A.getNavigationIcon(), drawableR));
        Q();
    }

    private void Q() {
        ImageButton imageButtonD = x.d(this.f18155g);
        if (imageButtonD == null) {
            return;
        }
        int i11 = this.f18150b.getVisibility() == 0 ? 1 : 0;
        Drawable drawableQ = f7.a.q(imageButtonD.getDrawable());
        if (drawableQ instanceof j0.b) {
            ((j0.b) drawableQ).setProgress(i11);
        }
        if (drawableQ instanceof com.google.android.material.internal.f) {
            ((com.google.android.material.internal.f) drawableQ).a(i11);
        }
    }

    public static /* synthetic */ WindowInsetsCompat f(ViewGroup.MarginLayoutParams marginLayoutParams, int i11, int i12, View view, WindowInsetsCompat windowInsetsCompat) {
        e7.d dVarF = windowInsetsCompat.f(WindowInsetsCompat.p.i() | WindowInsetsCompat.p.c());
        marginLayoutParams.leftMargin = i11 + dVarF.f25006a;
        marginLayoutParams.rightMargin = i12 + dVarF.f25008c;
        return windowInsetsCompat;
    }

    public static /* synthetic */ boolean g(SearchView searchView, View view, MotionEvent motionEvent) {
        if (!searchView.s()) {
            return false;
        }
        searchView.p();
        return false;
    }

    private Window getActivityWindow() {
        Activity activityA = com.google.android.material.internal.c.a(getContext());
        if (activityA == null) {
            return null;
        }
        return activityA.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.A;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(xr.e.f87920y);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static /* synthetic */ void h(SearchView searchView) {
        searchView.f18159k.clearFocus();
        z.k(searchView.f18159k, searchView.H);
    }

    public static /* synthetic */ void i(SearchView searchView) {
        if (searchView.f18159k.requestFocus()) {
            searchView.f18159k.sendAccessibilityEvent(8);
        }
        z.p(searchView.f18159k, searchView.H);
    }

    public static /* synthetic */ void j(SearchView searchView, View view) {
        searchView.q();
        searchView.z();
    }

    public static /* synthetic */ WindowInsetsCompat k(SearchView searchView, View view, WindowInsetsCompat windowInsetsCompat, z.e eVar) {
        boolean zL = z.l(searchView.f18155g);
        int i11 = zL ? eVar.f17954c : eVar.f17952a;
        int i12 = zL ? eVar.f17952a : eVar.f17954c;
        e7.d dVarF = windowInsetsCompat.f(WindowInsetsCompat.p.i() | WindowInsetsCompat.p.c());
        searchView.f18155g.setPadding(i11 + dVarF.f25006a, eVar.f17953b, i12 + dVarF.f25008c, eVar.f17955d);
        return windowInsetsCompat;
    }

    public static /* synthetic */ WindowInsetsCompat l(SearchView searchView, View view, WindowInsetsCompat windowInsetsCompat) {
        searchView.getClass();
        int i11 = windowInsetsCompat.f(WindowInsetsCompat.p.i() | WindowInsetsCompat.p.c()).f25007b;
        searchView.setUpStatusBarSpacer(i11);
        if (!searchView.L) {
            searchView.setStatusBarSpacerEnabledInternal(i11 > 0);
        }
        return windowInsetsCompat;
    }

    public static /* synthetic */ boolean m(View view, MotionEvent motionEvent) {
        return true;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z11) {
        this.f18152d.setVisibility(z11 ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f11) {
        is.a aVar = this.f18167x;
        if (aVar == null || this.f18151c == null) {
            return;
        }
        this.f18151c.setBackgroundColor(aVar.c(this.F, f11));
    }

    private void setUpHeaderLayout(int i11) {
        if (i11 != -1) {
            o(LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) this.f18153e, false));
        }
    }

    private void setUpStatusBarSpacer(int i11) {
        if (this.f18152d.getLayoutParams().height != i11) {
            this.f18152d.getLayoutParams().height = i11;
            this.f18152d.requestLayout();
        }
    }

    private boolean u() {
        return this.M.equals(d.HIDDEN) || this.M.equals(d.HIDING);
    }

    private boolean w(@NonNull Toolbar toolbar) {
        return f7.a.q(toolbar.getNavigationIcon()) instanceof j0.b;
    }

    public void L() {
        if (this.M.equals(d.SHOWN) || this.M.equals(d.SHOWING)) {
            return;
        }
        this.f18164p.i0();
    }

    public void R() {
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.B = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // ls.b
    public void a() {
        if (u() || this.A == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.f18164p.w();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (this.f18163o) {
            this.f18162n.addView(view, i11, layoutParams);
        } else {
            super.addView(view, i11, layoutParams);
        }
    }

    @Override // ls.b
    public void b(@NonNull androidx.view.b bVar) {
        SearchBar searchBar;
        if (u() || (searchBar = this.A) == null) {
            return;
        }
        if (searchBar != null) {
            searchBar.setPlaceholderText(this.f18159k.getText().toString());
        }
        this.f18164p.j0(bVar);
    }

    @Override // ls.b
    public void c(@NonNull androidx.view.b bVar) {
        if (u() || this.A == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.f18164p.o0(bVar);
    }

    @Override // ls.b
    public void d() {
        if (u()) {
            return;
        }
        androidx.view.b bVarB0 = this.f18164p.b0();
        if (Build.VERSION.SDK_INT < 34 || this.A == null || bVarB0 == null) {
            r();
        } else {
            this.f18164p.x();
        }
    }

    ls.h getBackHelper() {
        return this.f18164p.z();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @NonNull
    public CoordinatorLayout.c<SearchView> getBehavior() {
        return new Behavior();
    }

    @NonNull
    public d getCurrentTransitionState() {
        return this.M;
    }

    protected int getDefaultNavigationIconResource() {
        return xr.f.f87923b;
    }

    @NonNull
    public EditText getEditText() {
        return this.f18159k;
    }

    public CharSequence getHint() {
        return this.f18159k.getHint();
    }

    @NonNull
    public TextView getSearchPrefix() {
        return this.f18157i;
    }

    public CharSequence getSearchPrefixText() {
        return this.f18157i.getText();
    }

    public int getSoftInputMode() {
        return this.B;
    }

    @NonNull
    public Editable getText() {
        return this.f18159k.getText();
    }

    @NonNull
    public Toolbar getToolbar() {
        return this.f18155g;
    }

    public void o(@NonNull View view) {
        this.f18153e.addView(view);
        this.f18153e.setVisibility(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        qs.i.e(this);
        d currentTransitionState = getCurrentTransitionState();
        O(currentTransitionState);
        N(currentTransitionState);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setModalForAccessibility(false);
        this.f18165q.d();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        R();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.a());
        setText(bVar.f18170c);
        setVisible(bVar.f18171d == 0);
    }

    @Override // android.view.View
    @NonNull
    protected Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        Editable text = getText();
        bVar.f18170c = text == null ? null : text.toString();
        bVar.f18171d = this.f18150b.getVisibility();
        return bVar;
    }

    public void p() {
        this.f18159k.post(new Runnable() { // from class: com.google.android.material.search.l
            @Override // java.lang.Runnable
            public final void run() {
                SearchView.h(this.f18190a);
            }
        });
    }

    public void q() {
        this.f18159k.setText("");
    }

    public void r() {
        if (this.M.equals(d.HIDDEN) || this.M.equals(d.HIDING)) {
            return;
        }
        SearchBar searchBar = this.A;
        if (searchBar == null || !searchBar.isAttachedToWindow()) {
            this.f18164p.Y();
            return;
        }
        this.A.setPlaceholderText(this.f18159k.getText().toString());
        SearchBar searchBar2 = this.A;
        final w wVar = this.f18164p;
        Objects.requireNonNull(wVar);
        searchBar2.post(new Runnable() { // from class: com.google.android.material.search.m
            @Override // java.lang.Runnable
            public final void run() {
                wVar.Y();
            }
        });
    }

    boolean s() {
        return this.B == 48;
    }

    public void setAnimatedNavigationIcon(boolean z11) {
        this.C = z11;
    }

    public void setAutoShowKeyboard(boolean z11) {
        this.E = z11;
    }

    @Override // android.view.View
    public void setElevation(float f11) {
        super.setElevation(f11);
        setUpBackgroundViewElevationOverlay(f11);
    }

    public void setHint(CharSequence charSequence) {
        this.f18159k.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z11) {
        this.D = z11;
    }

    public void setModalForAccessibility(boolean z11) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z11) {
            this.N = new HashMap(viewGroup.getChildCount());
        }
        M(viewGroup, z11);
        if (z11) {
            return;
        }
        this.N = null;
    }

    public void setOnMenuItemClickListener(Toolbar.h hVar) {
        this.f18155g.setOnMenuItemClickListener(hVar);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        this.f18157i.setText(charSequence);
        this.f18157i.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public void setStatusBarSpacerEnabled(boolean z11) {
        this.L = true;
        setStatusBarSpacerEnabledInternal(z11);
    }

    public void setText(CharSequence charSequence) {
        this.f18159k.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z11) {
        this.f18155g.setTouchscreenBlocksFocus(z11);
    }

    void setTransitionState(@NonNull d dVar) {
        A(dVar, true);
    }

    public void setUseWindowInsetsController(boolean z11) {
        this.H = z11;
    }

    public void setVisible(boolean z11) {
        boolean z12 = this.f18150b.getVisibility() == 0;
        this.f18150b.setVisibility(z11 ? 0 : 8);
        Q();
        A(z11 ? d.SHOWN : d.HIDDEN, z12 != z11);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.A = searchBar;
        this.f18164p.g0(searchBar);
        if (searchBar != null) {
            searchBar.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.search.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f18186a.L();
                }
            });
            if (Build.VERSION.SDK_INT >= 34) {
                try {
                    searchBar.setHandwritingDelegatorCallback(new Runnable() { // from class: com.google.android.material.search.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f18187a.L();
                        }
                    });
                    this.f18159k.setIsHandwritingDelegate(true);
                } catch (LinkageError unused) {
                }
            }
        }
        P();
        C();
        N(getCurrentTransitionState());
    }

    public boolean t() {
        return this.C;
    }

    public boolean v() {
        return this.D;
    }

    public boolean x() {
        return this.A != null;
    }

    public void y() {
        this.f18159k.postDelayed(new Runnable() { // from class: com.google.android.material.search.d
            @Override // java.lang.Runnable
            public final void run() {
                SearchView.i(this.f18183a);
            }
        }, 100L);
    }

    void z() {
        if (this.E) {
            y();
        }
    }

    public SearchView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.E);
    }

    public void setHint(int i11) {
        this.f18159k.setHint(i11);
    }

    public void setText(int i11) {
        this.f18159k.setText(i11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchView(@NonNull Context context, AttributeSet attributeSet, int i11) {
        int i12 = Q;
        super(ts.a.d(context, attributeSet, i11, i12), attributeSet, i11);
        this.f18165q = new ls.c(this);
        this.f18168y = new LinkedHashSet();
        this.B = 16;
        this.M = d.HIDDEN;
        Context context2 = getContext();
        TypedArray typedArrayI = com.google.android.material.internal.w.i(context2, attributeSet, xr.l.H5, i11, i12, new int[0]);
        this.F = typedArrayI.getColor(xr.l.P5, 0);
        int resourceId = typedArrayI.getResourceId(xr.l.Q5, -1);
        int resourceId2 = typedArrayI.getResourceId(xr.l.I5, -1);
        String string = typedArrayI.getString(xr.l.J5);
        String string2 = typedArrayI.getString(xr.l.K5);
        String string3 = typedArrayI.getString(xr.l.S5);
        boolean z11 = typedArrayI.getBoolean(xr.l.T5, false);
        this.C = typedArrayI.getBoolean(xr.l.M5, true);
        this.D = typedArrayI.getBoolean(xr.l.L5, true);
        boolean z12 = typedArrayI.getBoolean(xr.l.R5, false);
        this.E = typedArrayI.getBoolean(xr.l.N5, true);
        this.f18166r = typedArrayI.getBoolean(xr.l.O5, true);
        typedArrayI.recycle();
        LayoutInflater.from(context2).inflate(xr.i.f88001y, this);
        this.f18163o = true;
        this.f18149a = findViewById(xr.g.U);
        this.f18150b = (ClippableRoundedCornerLayout) findViewById(xr.g.T);
        this.f18151c = findViewById(xr.g.M);
        this.f18152d = findViewById(xr.g.W);
        this.f18153e = (FrameLayout) findViewById(xr.g.S);
        this.f18154f = (FrameLayout) findViewById(xr.g.Z);
        this.f18155g = (MaterialToolbar) findViewById(xr.g.Y);
        this.f18156h = (Toolbar) findViewById(xr.g.Q);
        this.f18157i = (TextView) findViewById(xr.g.V);
        this.f18158j = (LinearLayout) findViewById(xr.g.X);
        this.f18159k = (EditText) findViewById(xr.g.R);
        this.f18160l = (ImageButton) findViewById(xr.g.N);
        this.f18161m = findViewById(xr.g.P);
        this.f18162n = (TouchObserverFrameLayout) findViewById(xr.g.O);
        this.f18164p = new w(this);
        this.f18167x = new is.a(context2);
        I();
        C();
        setUpHeaderLayout(resourceId);
        setSearchPrefixText(string3);
        G(resourceId2, string, string2);
        B(z11, z12);
        D();
        E();
        H();
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            SearchView.this.f18160l.setVisibility(charSequence.length() > 0 ? 0 : 8);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
