package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.g0;
import androidx.appcompat.widget.h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CascadingMenuPopup.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends h implements j, View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int L = h0.g.f33210e;
    private int A;
    private boolean C;
    private j.a D;
    ViewTreeObserver E;
    private PopupWindow.OnDismissListener F;
    boolean H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f3014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f3018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Handler f3019g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f3027o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f3028p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f3030r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f3031x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f3032y;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<e> f3020h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final List<d> f3021i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f3022j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f3023k = new ViewOnAttachStateChangeListenerC0030b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final g0 f3024l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f3025m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f3026n = 0;
    private boolean B = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3029q = C();

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!b.this.a() || b.this.f3021i.size() <= 0 || b.this.f3021i.get(0).f3040a.A()) {
                return;
            }
            View view = b.this.f3028p;
            if (view == null || !view.isShown()) {
                b.this.dismiss();
                return;
            }
            Iterator<d> it = b.this.f3021i.iterator();
            while (it.hasNext()) {
                it.next().f3040a.show();
            }
        }
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class c implements g0 {

        /* JADX INFO: compiled from: CascadingMenuPopup.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f3036a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MenuItem f3037b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e f3038c;

            a(d dVar, MenuItem menuItem, e eVar) {
                this.f3036a = dVar;
                this.f3037b = menuItem;
                this.f3038c = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f3036a;
                if (dVar != null) {
                    b.this.H = true;
                    dVar.f3041b.e(false);
                    b.this.H = false;
                }
                if (this.f3037b.isEnabled() && this.f3037b.hasSubMenu()) {
                    this.f3038c.M(this.f3037b, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.g0
        public void d(@NonNull e eVar, @NonNull MenuItem menuItem) {
            b.this.f3019g.removeCallbacksAndMessages(null);
            int size = b.this.f3021i.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                } else if (eVar == b.this.f3021i.get(i11).f3041b) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 == -1) {
                return;
            }
            int i12 = i11 + 1;
            b.this.f3019g.postAtTime(new a(i12 < b.this.f3021i.size() ? b.this.f3021i.get(i12) : null, menuItem, eVar), eVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.g0
        public void n(@NonNull e eVar, @NonNull MenuItem menuItem) {
            b.this.f3019g.removeCallbacksAndMessages(eVar);
        }
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h0 f3040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e f3041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3042c;

        public d(@NonNull h0 h0Var, @NonNull e eVar, int i11) {
            this.f3040a = h0Var;
            this.f3041b = eVar;
            this.f3042c = i11;
        }

        public ListView a() {
            return this.f3040a.o();
        }
    }

    public b(@NonNull Context context, @NonNull View view, int i11, int i12, boolean z11) {
        this.f3014b = context;
        this.f3027o = view;
        this.f3016d = i11;
        this.f3017e = i12;
        this.f3018f = z11;
        Resources resources = context.getResources();
        this.f3015c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(h0.d.f33142d));
        this.f3019g = new Handler();
    }

    private MenuItem A(@NonNull e eVar, @NonNull e eVar2) {
        int size = eVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = eVar.getItem(i11);
            if (item.hasSubMenu() && eVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View B(@NonNull d dVar, @NonNull e eVar) {
        androidx.appcompat.view.menu.d dVar2;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemA = A(dVar.f3041b, eVar);
        if (menuItemA == null) {
            return null;
        }
        ListView listViewA = dVar.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i11 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            dVar2 = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
        } else {
            dVar2 = (androidx.appcompat.view.menu.d) adapter;
            headersCount = 0;
        }
        int count = dVar2.getCount();
        while (true) {
            if (i11 >= count) {
                i11 = -1;
                break;
            }
            if (menuItemA == dVar2.getItem(i11)) {
                break;
            }
            i11++;
        }
        if (i11 != -1 && (firstVisiblePosition = (i11 + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int C() {
        return this.f3027o.getLayoutDirection() == 1 ? 0 : 1;
    }

    private int D(int i11) {
        List<d> list = this.f3021i;
        ListView listViewA = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f3028p.getWindowVisibleDisplayFrame(rect);
        return this.f3029q == 1 ? (iArr[0] + listViewA.getWidth()) + i11 > rect.right ? 0 : 1 : iArr[0] - i11 < 0 ? 1 : 0;
    }

    private void E(@NonNull e eVar) {
        d dVar;
        View viewB;
        int i11;
        int i12;
        int i13;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f3014b);
        androidx.appcompat.view.menu.d dVar2 = new androidx.appcompat.view.menu.d(eVar, layoutInflaterFrom, this.f3018f, L);
        if (!a() && this.B) {
            dVar2.d(true);
        } else if (a()) {
            dVar2.d(h.w(eVar));
        }
        int iM = h.m(dVar2, null, this.f3014b, this.f3015c);
        h0 h0VarY = y();
        h0VarY.m(dVar2);
        h0VarY.E(iM);
        h0VarY.F(this.f3026n);
        if (this.f3021i.size() > 0) {
            List<d> list = this.f3021i;
            dVar = list.get(list.size() - 1);
            viewB = B(dVar, eVar);
        } else {
            dVar = null;
            viewB = null;
        }
        if (viewB != null) {
            h0VarY.U(false);
            h0VarY.R(null);
            int iD = D(iM);
            boolean z11 = iD == 1;
            this.f3029q = iD;
            if (Build.VERSION.SDK_INT >= 26) {
                h0VarY.C(viewB);
                i12 = 0;
                i11 = 0;
            } else {
                int[] iArr = new int[2];
                this.f3027o.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewB.getLocationOnScreen(iArr2);
                if ((this.f3026n & 7) == 5) {
                    iArr[0] = iArr[0] + this.f3027o.getWidth();
                    iArr2[0] = iArr2[0] + viewB.getWidth();
                }
                i11 = iArr2[0] - iArr[0];
                i12 = iArr2[1] - iArr[1];
            }
            if ((this.f3026n & 5) == 5) {
                if (!z11) {
                    iM = viewB.getWidth();
                    i13 = i11 - iM;
                }
                i13 = i11 + iM;
            } else {
                if (z11) {
                    iM = viewB.getWidth();
                    i13 = i11 + iM;
                }
                i13 = i11 - iM;
            }
            h0VarY.e(i13);
            h0VarY.M(true);
            h0VarY.i(i12);
        } else {
            if (this.f3030r) {
                h0VarY.e(this.f3032y);
            }
            if (this.f3031x) {
                h0VarY.i(this.A);
            }
            h0VarY.G(l());
        }
        this.f3021i.add(new d(h0VarY, eVar, this.f3029q));
        h0VarY.show();
        ListView listViewO = h0VarY.o();
        listViewO.setOnKeyListener(this);
        if (dVar == null && this.C && eVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(h0.g.f33217l, (ViewGroup) listViewO, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(eVar.x());
            listViewO.addHeaderView(frameLayout, null, false);
            h0VarY.show();
        }
    }

    private h0 y() {
        h0 h0Var = new h0(this.f3014b, null, this.f3016d, this.f3017e);
        h0Var.T(this.f3024l);
        h0Var.K(this);
        h0Var.J(this);
        h0Var.C(this.f3027o);
        h0Var.F(this.f3026n);
        h0Var.I(true);
        h0Var.H(2);
        return h0Var;
    }

    private int z(@NonNull e eVar) {
        int size = this.f3021i.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (eVar == this.f3021i.get(i11).f3041b) {
                return i11;
            }
        }
        return -1;
    }

    @Override // m0.e
    public boolean a() {
        return this.f3021i.size() > 0 && this.f3021i.get(0).f3040a.a();
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(e eVar, boolean z11) {
        int iZ = z(eVar);
        if (iZ < 0) {
            return;
        }
        int i11 = iZ + 1;
        if (i11 < this.f3021i.size()) {
            this.f3021i.get(i11).f3041b.e(false);
        }
        d dVarRemove = this.f3021i.remove(iZ);
        dVarRemove.f3041b.P(this);
        if (this.H) {
            dVarRemove.f3040a.S(null);
            dVarRemove.f3040a.D(0);
        }
        dVarRemove.f3040a.dismiss();
        int size = this.f3021i.size();
        if (size > 0) {
            this.f3029q = this.f3021i.get(size - 1).f3042c;
        } else {
            this.f3029q = C();
        }
        if (size != 0) {
            if (z11) {
                this.f3021i.get(0).f3041b.e(false);
                return;
            }
            return;
        }
        dismiss();
        j.a aVar = this.D;
        if (aVar != null) {
            aVar.b(eVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.E;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.E.removeGlobalOnLayoutListener(this.f3022j);
            }
            this.E = null;
        }
        this.f3028p.removeOnAttachStateChangeListener(this.f3023k);
        this.F.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.j
    public void d(j.a aVar) {
        this.D = aVar;
    }

    @Override // m0.e
    public void dismiss() {
        int size = this.f3021i.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f3021i.toArray(new d[size]);
            for (int i11 = size - 1; i11 >= 0; i11--) {
                d dVar = dVarArr[i11];
                if (dVar.f3040a.a()) {
                    dVar.f3040a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e(m mVar) {
        for (d dVar : this.f3021i) {
            if (mVar == dVar.f3041b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        j(mVar);
        j.a aVar = this.D;
        if (aVar != null) {
            aVar.c(mVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(boolean z11) {
        Iterator<d> it = this.f3021i.iterator();
        while (it.hasNext()) {
            h.x(it.next().a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean g() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.h
    public void j(e eVar) {
        eVar.c(this, this.f3014b);
        if (a()) {
            E(eVar);
        } else {
            this.f3020h.add(eVar);
        }
    }

    @Override // androidx.appcompat.view.menu.h
    protected boolean k() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.h
    public void n(@NonNull View view) {
        if (this.f3027o != view) {
            this.f3027o = view;
            this.f3026n = androidx.core.view.l.b(this.f3025m, view.getLayoutDirection());
        }
    }

    @Override // m0.e
    public ListView o() {
        if (this.f3021i.isEmpty()) {
            return null;
        }
        return this.f3021i.get(r0.size() - 1).a();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f3021i.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                dVar = null;
                break;
            }
            dVar = this.f3021i.get(i11);
            if (!dVar.f3040a.a()) {
                break;
            } else {
                i11++;
            }
        }
        if (dVar != null) {
            dVar.f3041b.e(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i11, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i11 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.h
    public void q(boolean z11) {
        this.B = z11;
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(int i11) {
        if (this.f3025m != i11) {
            this.f3025m = i11;
            this.f3026n = androidx.core.view.l.b(i11, this.f3027o.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void s(int i11) {
        this.f3030r = true;
        this.f3032y = i11;
    }

    @Override // m0.e
    public void show() {
        if (a()) {
            return;
        }
        Iterator<e> it = this.f3020h.iterator();
        while (it.hasNext()) {
            E(it.next());
        }
        this.f3020h.clear();
        View view = this.f3027o;
        this.f3028p = view;
        if (view != null) {
            boolean z11 = this.E == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.E = viewTreeObserver;
            if (z11) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f3022j);
            }
            this.f3028p.addOnAttachStateChangeListener(this.f3023k);
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(PopupWindow.OnDismissListener onDismissListener) {
        this.F = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(boolean z11) {
        this.C = z11;
    }

    @Override // androidx.appcompat.view.menu.h
    public void v(int i11) {
        this.f3031x = true;
        this.A = i11;
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class ViewOnAttachStateChangeListenerC0030b implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC0030b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = b.this.E;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    b.this.E = view.getViewTreeObserver();
                }
                b bVar = b.this;
                bVar.E.removeGlobalOnLayoutListener(bVar.f3022j);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
