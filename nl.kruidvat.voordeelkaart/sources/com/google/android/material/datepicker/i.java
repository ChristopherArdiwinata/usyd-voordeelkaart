package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i<S> extends t<S> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final Object f17561q = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final Object f17562r = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final Object f17563x = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final Object f17564y = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.material.datepicker.d<S> f17566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.material.datepicker.a f17567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.material.datepicker.g f17568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p f17569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l f17570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.material.datepicker.c f17571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RecyclerView f17572i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private RecyclerView f17573j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f17574k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f17575l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f17576m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View f17577n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MaterialButton f17578o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AccessibilityManager f17579p;

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f17580a;

        a(r rVar) {
            this.f17580a = rVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i.this.Q(this.f17580a.C(i.this.M().o2() - 1));
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f17582a;

        b(int i11) {
            this.f17582a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.f17573j.B1(this.f17582a);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class c extends androidx.core.view.a {
        c() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.v0(null);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class d extends u {

        /* JADX INFO: renamed from: d1, reason: collision with root package name */
        final /* synthetic */ int f17585d1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i11, boolean z11, int i12) {
            super(context, i11, z11);
            this.f17585d1 = i12;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void Z1(@NonNull RecyclerView.c0 c0Var, @NonNull int[] iArr) {
            if (this.f17585d1 == 0) {
                iArr[0] = i.this.f17573j.getWidth();
                iArr[1] = i.this.f17573j.getWidth();
            } else {
                iArr[0] = i.this.f17573j.getHeight();
                iArr[1] = i.this.f17573j.getHeight();
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class e implements m {
        e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.datepicker.i.m
        public void a(long j11) {
            if (i.this.f17567d.s().t(j11)) {
                i.this.f17566c.c0(j11);
                Iterator<s<S>> it = i.this.f17656a.iterator();
                while (it.hasNext()) {
                    it.next().a(i.this.f17566c.W());
                }
                i.this.f17573j.getAdapter().j();
                if (i.this.f17572i != null) {
                    i.this.f17572i.getAdapter().j();
                }
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class f extends androidx.core.view.a {
        f() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.X0(false);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class g extends RecyclerView.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Calendar f17589a = w.i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Calendar f17590b = w.i();

        g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void g(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.c0 c0Var) {
            if ((recyclerView.getAdapter() instanceof x) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                x xVar = (x) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (n7.c<Long, Long> cVar : i.this.f17566c.G()) {
                    Long l11 = cVar.f51498a;
                    if (l11 != null && cVar.f51499b != null) {
                        this.f17589a.setTimeInMillis(l11.longValue());
                        this.f17590b.setTimeInMillis(cVar.f51499b.longValue());
                        int iD = xVar.D(this.f17589a.get(1));
                        int iD2 = xVar.D(this.f17590b.get(1));
                        View viewR = gridLayoutManager.R(iD);
                        View viewR2 = gridLayoutManager.R(iD2);
                        int iV3 = iD / gridLayoutManager.v3();
                        int iV32 = iD2 / gridLayoutManager.v3();
                        int i11 = iV3;
                        while (i11 <= iV32) {
                            if (gridLayoutManager.R(gridLayoutManager.v3() * i11) != null) {
                                canvas.drawRect((i11 != iV3 || viewR == null) ? 0 : viewR.getLeft() + (viewR.getWidth() / 2), r9.getTop() + i.this.f17571h.f17551d.c(), (i11 != iV32 || viewR2 == null) ? recyclerView.getWidth() : viewR2.getLeft() + (viewR2.getWidth() / 2), r9.getBottom() - i.this.f17571h.f17551d.b(), i.this.f17571h.f17555h);
                            }
                            i11++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class h extends androidx.core.view.a {
        h() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, i.this.f17577n.getVisibility() == 0 ? i.this.getString(xr.j.f88022u) : i.this.getString(xr.j.f88020s)));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$i, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialCalendar.java */
    class C0255i extends RecyclerView.v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f17593a;

        C0255i(r rVar) {
            this.f17593a = rVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.v
        public void b(@NonNull RecyclerView recyclerView, int i11, int i12) {
            int iM2 = i11 < 0 ? i.this.M().m2() : i.this.M().o2();
            p pVarC = this.f17593a.C(iM2);
            i.this.f17569f = pVarC;
            i.this.f17578o.setText(this.f17593a.D(iM2));
            i.this.U(this.f17593a.E(pVarC));
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i.this.T();
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class k implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f17596a;

        k(r rVar) {
            this.f17596a = rVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i.this.Q(this.f17596a.C(i.this.M().m2() + 1));
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    enum l {
        DAY,
        YEAR
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    interface m {
        void a(long j11);
    }

    private void E(@NonNull View view, @NonNull r rVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(xr.g.f87967t);
        this.f17578o = materialButton;
        materialButton.setTag(f17564y);
        ViewCompat.j0(this.f17578o, new h());
        View viewFindViewById = view.findViewById(xr.g.f87969v);
        this.f17574k = viewFindViewById;
        viewFindViewById.setTag(f17562r);
        View viewFindViewById2 = view.findViewById(xr.g.f87968u);
        this.f17575l = viewFindViewById2;
        viewFindViewById2.setTag(f17563x);
        this.f17576m = view.findViewById(xr.g.C);
        this.f17577n = view.findViewById(xr.g.f87971x);
        R(l.DAY);
        this.f17578o.setText(this.f17569f.z());
        this.f17573j.m(new C0255i(rVar));
        this.f17578o.setOnClickListener(new j());
        this.f17575l.setOnClickListener(new k(rVar));
        this.f17574k.setOnClickListener(new a(rVar));
        U(rVar.E(this.f17569f));
    }

    @NonNull
    private RecyclerView.p F() {
        return new g();
    }

    static int K(@NonNull Context context) {
        return context.getResources().getDimensionPixelSize(xr.e.Y);
    }

    private static int L(@NonNull Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(xr.e.f87887f0) + resources.getDimensionPixelOffset(xr.e.f87889g0) + resources.getDimensionPixelOffset(xr.e.f87885e0);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(xr.e.f87877a0);
        int i11 = q.f17639g;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(xr.e.Y) * i11) + ((i11 - 1) * resources.getDimensionPixelOffset(xr.e.f87883d0)) + resources.getDimensionPixelOffset(xr.e.W);
    }

    @NonNull
    public static <T> i<T> N(@NonNull com.google.android.material.datepicker.d<T> dVar, int i11, @NonNull com.google.android.material.datepicker.a aVar, com.google.android.material.datepicker.g gVar) {
        i<T> iVar = new i<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i11);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", gVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.z());
        iVar.setArguments(bundle);
        return iVar;
    }

    private void O(int i11) {
        this.f17573j.post(new b(i11));
    }

    private void S() {
        ViewCompat.j0(this.f17573j, new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(int i11) {
        this.f17575l.setEnabled(i11 + 1 < this.f17573j.getAdapter().e());
        this.f17574k.setEnabled(i11 - 1 >= 0);
    }

    com.google.android.material.datepicker.a G() {
        return this.f17567d;
    }

    com.google.android.material.datepicker.c H() {
        return this.f17571h;
    }

    p I() {
        return this.f17569f;
    }

    public com.google.android.material.datepicker.d<S> J() {
        return this.f17566c;
    }

    @NonNull
    LinearLayoutManager M() {
        return (LinearLayoutManager) this.f17573j.getLayoutManager();
    }

    void P() {
        MaterialButton materialButton = this.f17578o;
        if (materialButton != null) {
            materialButton.sendAccessibilityEvent(8);
        }
    }

    void Q(p pVar) {
        r rVar = (r) this.f17573j.getAdapter();
        int iE = rVar.E(pVar);
        AccessibilityManager accessibilityManager = this.f17579p;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            int iE2 = iE - rVar.E(this.f17569f);
            boolean z11 = Math.abs(iE2) > 3;
            boolean z12 = iE2 > 0;
            this.f17569f = pVar;
            if (z11 && z12) {
                this.f17573j.s1(iE - 3);
                O(iE);
            } else if (z11) {
                this.f17573j.s1(iE + 3);
                O(iE);
            } else {
                O(iE);
            }
        } else {
            this.f17569f = pVar;
            this.f17573j.s1(iE);
        }
        U(iE);
    }

    void R(l lVar) {
        this.f17570g = lVar;
        if (lVar == l.YEAR) {
            this.f17572i.getLayoutManager().K1(((x) this.f17572i.getAdapter()).D(this.f17569f.f17634c));
            this.f17576m.setVisibility(0);
            this.f17577n.setVisibility(8);
            this.f17574k.setVisibility(8);
            this.f17575l.setVisibility(8);
            return;
        }
        if (lVar == l.DAY) {
            this.f17576m.setVisibility(8);
            this.f17577n.setVisibility(0);
            this.f17574k.setVisibility(0);
            this.f17575l.setVisibility(0);
            Q(this.f17569f);
        }
    }

    void T() {
        l lVar = this.f17570g;
        l lVar2 = l.YEAR;
        if (lVar == lVar2) {
            R(l.DAY);
            this.f17573j.announceForAccessibility(getString(xr.j.f88023v));
        } else if (lVar == l.DAY) {
            R(lVar2);
            this.f17572i.announceForAccessibility(getString(xr.j.f88024w));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f17565b = bundle.getInt("THEME_RES_ID_KEY");
        this.f17566c = (com.google.android.material.datepicker.d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f17567d = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f17568e = (com.google.android.material.datepicker.g) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f17569f = (p) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i11;
        int i12;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f17565b);
        this.f17571h = new com.google.android.material.datepicker.c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        this.f17579p = (AccessibilityManager) requireContext().getSystemService("accessibility");
        p pVarA = this.f17567d.A();
        if (com.google.android.material.datepicker.m.G(contextThemeWrapper)) {
            i11 = xr.i.f87994r;
            i12 = 1;
        } else {
            i11 = xr.i.f87992p;
            i12 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i11, viewGroup, false);
        viewInflate.setMinimumHeight(L(requireContext()));
        GridView gridView = (GridView) viewInflate.findViewById(xr.g.f87972y);
        ViewCompat.j0(gridView, new c());
        int iW = this.f17567d.w();
        gridView.setAdapter((ListAdapter) (iW > 0 ? new com.google.android.material.datepicker.h(iW) : new com.google.android.material.datepicker.h()));
        gridView.setNumColumns(pVarA.f17635d);
        gridView.setEnabled(false);
        this.f17573j = (RecyclerView) viewInflate.findViewById(xr.g.B);
        this.f17573j.setLayoutManager(new d(getContext(), i12, false, i12));
        this.f17573j.setTag(f17561q);
        r rVar = new r(contextThemeWrapper, this.f17566c, this.f17567d, this.f17568e, new e());
        this.f17573j.setAdapter(rVar);
        int integer = contextThemeWrapper.getResources().getInteger(xr.h.f87976c);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(xr.g.C);
        this.f17572i = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f17572i.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f17572i.setAdapter(new x(this));
            this.f17572i.j(F());
        }
        if (viewInflate.findViewById(xr.g.f87967t) != null) {
            E(viewInflate, rVar);
        }
        if (!com.google.android.material.datepicker.m.G(contextThemeWrapper)) {
            new androidx.recyclerview.widget.r().b(this.f17573j);
        }
        this.f17573j.s1(rVar.E(this.f17569f));
        S();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f17565b);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f17566c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f17567d);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f17568e);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f17569f);
    }

    @Override // com.google.android.material.datepicker.t
    public boolean t(@NonNull s<S> sVar) {
        return super.t(sVar);
    }
}
