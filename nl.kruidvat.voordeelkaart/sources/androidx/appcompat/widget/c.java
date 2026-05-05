package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.b;
import java.util.ArrayList;

/* JADX INFO: compiled from: ActionMenuPresenter.java */
/* JADX INFO: loaded from: classes.dex */
class c extends androidx.appcompat.view.menu.a implements b.a {
    private boolean A;
    private boolean B;
    private int C;
    private final SparseBooleanArray D;
    e E;
    a F;
    RunnableC0032c H;
    private b L;
    final f M;
    int N;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    d f3476k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f3477l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f3478m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f3479n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f3480o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3481p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3482q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3483r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f3484x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f3485y;

    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class a extends androidx.appcompat.view.menu.i {
        public a(Context context, androidx.appcompat.view.menu.m mVar, View view) {
            super(context, mVar, view, false, h0.a.f33116m);
            if (!((androidx.appcompat.view.menu.g) mVar.getItem()).l()) {
                View view2 = c.this.f3476k;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.a) c.this).f3012i : view2);
            }
            j(c.this.M);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            c cVar = c.this;
            cVar.F = null;
            cVar.N = 0;
            super.e();
        }
    }

    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public m0.e a() {
            a aVar = c.this.F;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class RunnableC0032c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f3488a;

        public RunnableC0032c(e eVar) {
            this.f3488a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.a) c.this).f3006c != null) {
                ((androidx.appcompat.view.menu.a) c.this).f3006c.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.a) c.this).f3012i;
            if (view != null && view.getWindowToken() != null && this.f3488a.m()) {
                c.this.E = this.f3488a;
            }
            c.this.H = null;
        }
    }

    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class d extends AppCompatImageView implements ActionMenuView.a {

        /* JADX INFO: compiled from: ActionMenuPresenter.java */
        class a extends e0 {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ c f3491j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, c cVar) {
                super(view);
                this.f3491j = cVar;
            }

            @Override // androidx.appcompat.widget.e0
            public m0.e b() {
                e eVar = c.this.E;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.e0
            public boolean c() {
                c.this.K();
                return true;
            }

            @Override // androidx.appcompat.widget.e0
            public boolean d() {
                c cVar = c.this;
                if (cVar.H != null) {
                    return false;
                }
                cVar.B();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, h0.a.f33115l);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            x0.a(this, getContentDescription());
            setOnTouchListener(new a(this, c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.K();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i11, int i12, int i13, int i14) {
            boolean frame = super.setFrame(i11, i12, i13, i14);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                f7.a.l(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class e extends androidx.appcompat.view.menu.i {
        public e(Context context, androidx.appcompat.view.menu.e eVar, View view, boolean z11) {
            super(context, eVar, view, z11, h0.a.f33116m);
            h(8388613);
            j(c.this.M);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            if (((androidx.appcompat.view.menu.a) c.this).f3006c != null) {
                ((androidx.appcompat.view.menu.a) c.this).f3006c.close();
            }
            c.this.E = null;
            super.e();
        }
    }

    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class f implements j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(@NonNull androidx.appcompat.view.menu.e eVar, boolean z11) {
            if (eVar instanceof androidx.appcompat.view.menu.m) {
                eVar.D().e(false);
            }
            j.a aVarM = c.this.m();
            if (aVarM != null) {
                aVarM.b(eVar, z11);
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(@NonNull androidx.appcompat.view.menu.e eVar) {
            if (eVar == ((androidx.appcompat.view.menu.a) c.this).f3006c) {
                return false;
            }
            c.this.N = ((androidx.appcompat.view.menu.m) eVar).getItem().getItemId();
            j.a aVarM = c.this.m();
            if (aVarM != null) {
                return aVarM.c(eVar);
            }
            return false;
        }
    }

    public c(Context context) {
        super(context, h0.g.f33208c, h0.g.f33207b);
        this.D = new SparseBooleanArray();
        this.M = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View z(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f3012i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof k.a) && ((k.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public Drawable A() {
        d dVar = this.f3476k;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f3478m) {
            return this.f3477l;
        }
        return null;
    }

    public boolean B() {
        Object obj;
        RunnableC0032c runnableC0032c = this.H;
        if (runnableC0032c != null && (obj = this.f3012i) != null) {
            ((View) obj).removeCallbacks(runnableC0032c);
            this.H = null;
            return true;
        }
        e eVar = this.E;
        if (eVar == null) {
            return false;
        }
        eVar.b();
        return true;
    }

    public boolean C() {
        a aVar = this.F;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean D() {
        return this.H != null || E();
    }

    public boolean E() {
        e eVar = this.E;
        return eVar != null && eVar.d();
    }

    public void F(Configuration configuration) {
        if (!this.f3484x) {
            this.f3483r = androidx.appcompat.view.a.b(this.f3005b).d();
        }
        androidx.appcompat.view.menu.e eVar = this.f3006c;
        if (eVar != null) {
            eVar.L(true);
        }
    }

    public void G(boolean z11) {
        this.B = z11;
    }

    public void H(ActionMenuView actionMenuView) {
        this.f3012i = actionMenuView;
        actionMenuView.a(this.f3006c);
    }

    public void I(Drawable drawable) {
        d dVar = this.f3476k;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f3478m = true;
            this.f3477l = drawable;
        }
    }

    public void J(boolean z11) {
        this.f3479n = z11;
        this.f3480o = true;
    }

    public boolean K() {
        androidx.appcompat.view.menu.e eVar;
        if (!this.f3479n || E() || (eVar = this.f3006c) == null || this.f3012i == null || this.H != null || eVar.z().isEmpty()) {
            return false;
        }
        RunnableC0032c runnableC0032c = new RunnableC0032c(new e(this.f3005b, this.f3006c, this.f3476k, true));
        this.H = runnableC0032c;
        ((View) this.f3012i).post(runnableC0032c);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void b(androidx.appcompat.view.menu.e eVar, boolean z11) {
        y();
        super.b(eVar, z11);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public boolean e(androidx.appcompat.view.menu.m mVar) {
        boolean z11 = false;
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.m mVar2 = mVar;
        while (mVar2.f0() != this.f3006c) {
            mVar2 = (androidx.appcompat.view.menu.m) mVar2.f0();
        }
        View viewZ = z(mVar2.getItem());
        if (viewZ == null) {
            return false;
        }
        this.N = mVar.getItem().getItemId();
        int size = mVar.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                break;
            }
            MenuItem item = mVar.getItem(i11);
            if (item.isVisible() && item.getIcon() != null) {
                z11 = true;
                break;
            }
            i11++;
        }
        a aVar = new a(this.f3005b, mVar, viewZ);
        this.F = aVar;
        aVar.g(z11);
        this.F.k();
        super.e(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void f(boolean z11) {
        super.f(z11);
        ((View) this.f3012i).requestLayout();
        androidx.appcompat.view.menu.e eVar = this.f3006c;
        boolean z12 = false;
        if (eVar != null) {
            ArrayList<androidx.appcompat.view.menu.g> arrayListS = eVar.s();
            int size = arrayListS.size();
            for (int i11 = 0; i11 < size; i11++) {
                androidx.core.view.b bVarA = arrayListS.get(i11).a();
                if (bVarA != null) {
                    bVarA.i(this);
                }
            }
        }
        androidx.appcompat.view.menu.e eVar2 = this.f3006c;
        ArrayList<androidx.appcompat.view.menu.g> arrayListZ = eVar2 != null ? eVar2.z() : null;
        if (this.f3479n && arrayListZ != null) {
            int size2 = arrayListZ.size();
            if (size2 == 1) {
                z12 = !arrayListZ.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z12 = true;
            }
        }
        if (z12) {
            if (this.f3476k == null) {
                this.f3476k = new d(this.f3004a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f3476k.getParent();
            if (viewGroup != this.f3012i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f3476k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f3012i;
                actionMenuView.addView(this.f3476k, actionMenuView.D());
            }
        } else {
            d dVar = this.f3476k;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f3012i;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f3476k);
                }
            }
        }
        ((ActionMenuView) this.f3012i).setOverflowReserved(this.f3479n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.c] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.appcompat.view.menu.g] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.j
    public boolean g() {
        ArrayList<androidx.appcompat.view.menu.g> arrayListE;
        int size;
        int i11;
        int iJ;
        ?? r02;
        int i12;
        c cVar = this;
        androidx.appcompat.view.menu.e eVar = cVar.f3006c;
        View view = null;
        ?? r32 = 0;
        if (eVar != null) {
            arrayListE = eVar.E();
            size = arrayListE.size();
        } else {
            arrayListE = null;
            size = 0;
        }
        int i13 = cVar.f3483r;
        int i14 = cVar.f3482q;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) cVar.f3012i;
        boolean z11 = false;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < size; i17++) {
            androidx.appcompat.view.menu.g gVar = arrayListE.get(i17);
            if (gVar.o()) {
                i15++;
            } else if (gVar.n()) {
                i16++;
            } else {
                z11 = true;
            }
            if (cVar.B && gVar.isActionViewExpanded()) {
                i13 = 0;
            }
        }
        if (cVar.f3479n && (z11 || i16 + i15 > i13)) {
            i13--;
        }
        int i18 = i13 - i15;
        SparseBooleanArray sparseBooleanArray = cVar.D;
        sparseBooleanArray.clear();
        if (cVar.f3485y) {
            int i19 = cVar.C;
            iJ = i14 / i19;
            i11 = i19 + ((i14 % i19) / iJ);
        } else {
            i11 = 0;
            iJ = 0;
        }
        int i21 = 0;
        int i22 = 0;
        ?? r03 = cVar;
        while (i21 < size) {
            androidx.appcompat.view.menu.g gVar2 = arrayListE.get(i21);
            if (gVar2.o()) {
                View viewN = r03.n(gVar2, view, viewGroup);
                if (r03.f3485y) {
                    iJ -= ActionMenuView.J(viewN, i11, iJ, iMakeMeasureSpec, r32);
                } else {
                    viewN.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewN.getMeasuredWidth();
                i14 -= measuredWidth;
                if (i22 == 0) {
                    i22 = measuredWidth;
                }
                int groupId = gVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                gVar2.u(true);
                r02 = r32;
                i12 = size;
            } else if (gVar2.n()) {
                int groupId2 = gVar2.getGroupId();
                boolean z12 = sparseBooleanArray.get(groupId2);
                boolean z13 = (i18 > 0 || z12) && i14 > 0 && (!r03.f3485y || iJ > 0);
                boolean z14 = z13;
                i12 = size;
                if (z13) {
                    View viewN2 = r03.n(gVar2, null, viewGroup);
                    if (r03.f3485y) {
                        int iJ2 = ActionMenuView.J(viewN2, i11, iJ, iMakeMeasureSpec, 0);
                        iJ -= iJ2;
                        if (iJ2 == 0) {
                            z14 = false;
                        }
                    } else {
                        viewN2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z15 = z14;
                    int measuredWidth2 = viewN2.getMeasuredWidth();
                    i14 -= measuredWidth2;
                    if (i22 == 0) {
                        i22 = measuredWidth2;
                    }
                    z13 = z15 & (!r03.f3485y ? i14 + i22 <= 0 : i14 < 0);
                }
                if (z13 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z12) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i23 = 0; i23 < i21; i23++) {
                        androidx.appcompat.view.menu.g gVar3 = arrayListE.get(i23);
                        if (gVar3.getGroupId() == groupId2) {
                            if (gVar3.l()) {
                                i18++;
                            }
                            gVar3.u(false);
                        }
                    }
                }
                if (z13) {
                    i18--;
                }
                gVar2.u(z13);
                r02 = 0;
            } else {
                r02 = r32;
                i12 = size;
                gVar2.u(r02);
            }
            i21++;
            r32 = r02;
            size = i12;
            view = null;
            r03 = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void i(@NonNull Context context, androidx.appcompat.view.menu.e eVar) {
        super.i(context, eVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(context);
        if (!this.f3480o) {
            this.f3479n = aVarB.h();
        }
        if (!this.A) {
            this.f3481p = aVarB.c();
        }
        if (!this.f3484x) {
            this.f3483r = aVarB.d();
        }
        int measuredWidth = this.f3481p;
        if (this.f3479n) {
            if (this.f3476k == null) {
                d dVar = new d(this.f3004a);
                this.f3476k = dVar;
                if (this.f3478m) {
                    dVar.setImageDrawable(this.f3477l);
                    this.f3477l = null;
                    this.f3478m = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f3476k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f3476k.getMeasuredWidth();
        } else {
            this.f3476k = null;
        }
        this.f3482q = measuredWidth;
        this.C = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.a
    public void j(androidx.appcompat.view.menu.g gVar, k.a aVar) {
        aVar.c(gVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f3012i);
        if (this.L == null) {
            this.L = new b();
        }
        actionMenuItemView.setPopupCallback(this.L);
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean l(ViewGroup viewGroup, int i11) {
        if (viewGroup.getChildAt(i11) == this.f3476k) {
            return false;
        }
        return super.l(viewGroup, i11);
    }

    @Override // androidx.appcompat.view.menu.a
    public View n(androidx.appcompat.view.menu.g gVar, View view, ViewGroup viewGroup) {
        View actionView = gVar.getActionView();
        if (actionView == null || gVar.j()) {
            actionView = super.n(gVar, view, viewGroup);
        }
        actionView.setVisibility(gVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.a
    public androidx.appcompat.view.menu.k o(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.k kVar = this.f3012i;
        androidx.appcompat.view.menu.k kVarO = super.o(viewGroup);
        if (kVar != kVarO) {
            ((ActionMenuView) kVarO).setPresenter(this);
        }
        return kVarO;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean q(int i11, androidx.appcompat.view.menu.g gVar) {
        return gVar.l();
    }

    public boolean y() {
        return B() | C();
    }
}
