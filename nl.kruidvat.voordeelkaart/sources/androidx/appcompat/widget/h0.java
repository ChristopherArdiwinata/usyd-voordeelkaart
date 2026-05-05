package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: MenuPopupWindow.java */
/* JADX INFO: loaded from: classes.dex */
public class h0 extends f0 implements g0 {

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private static Method f3589s1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private g0 f3590d1;

    /* JADX INFO: compiled from: MenuPopupWindow.java */
    static class a {
        static void a(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }

        static void b(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }
    }

    /* JADX INFO: compiled from: MenuPopupWindow.java */
    static class b {
        static void a(PopupWindow popupWindow, boolean z11) {
            popupWindow.setTouchModal(z11);
        }
    }

    /* JADX INFO: compiled from: MenuPopupWindow.java */
    public static class c extends c0 {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final int f3591n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final int f3592o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private g0 f3593p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private MenuItem f3594q;

        public c(Context context, boolean z11) {
            super(context, z11);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f3591n = 21;
                this.f3592o = 22;
            } else {
                this.f3591n = 22;
                this.f3592o = 21;
            }
        }

        @Override // androidx.appcompat.widget.c0
        public /* bridge */ /* synthetic */ int d(int i11, int i12, int i13, int i14, int i15) {
            return super.d(i11, i12, i13, i14, i15);
        }

        @Override // androidx.appcompat.widget.c0
        public /* bridge */ /* synthetic */ boolean e(MotionEvent motionEvent, int i11) {
            return super.e(motionEvent, i11);
        }

        @Override // androidx.appcompat.widget.c0, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.c0, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.c0, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.c0, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.c0, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            androidx.appcompat.view.menu.d dVar;
            int headersCount;
            int iPointToPosition;
            int i11;
            if (this.f3593p != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    dVar = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
                } else {
                    dVar = (androidx.appcompat.view.menu.d) adapter;
                    headersCount = 0;
                }
                androidx.appcompat.view.menu.g item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i11 = iPointToPosition - headersCount) < 0 || i11 >= dVar.getCount()) ? null : dVar.getItem(i11);
                MenuItem menuItem = this.f3594q;
                if (menuItem != item) {
                    androidx.appcompat.view.menu.e eVarB = dVar.b();
                    if (menuItem != null) {
                        this.f3593p.n(eVarB, menuItem);
                    }
                    this.f3594q = item;
                    if (item != null) {
                        this.f3593p.d(eVarB, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i11, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i11 == this.f3591n) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i11 != this.f3592o) {
                return super.onKeyDown(i11, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (androidx.appcompat.view.menu.d) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (androidx.appcompat.view.menu.d) adapter).b().e(false);
            return true;
        }

        @Override // androidx.appcompat.widget.c0, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(g0 g0Var) {
            this.f3593p = g0Var;
        }

        @Override // androidx.appcompat.widget.c0, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f3589s1 = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public h0(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
    }

    public void R(Object obj) {
        a.a(this.X, (Transition) obj);
    }

    public void S(Object obj) {
        a.b(this.X, (Transition) obj);
    }

    public void T(g0 g0Var) {
        this.f3590d1 = g0Var;
    }

    public void U(boolean z11) {
        if (Build.VERSION.SDK_INT > 28) {
            b.a(this.X, z11);
            return;
        }
        Method method = f3589s1;
        if (method != null) {
            try {
                method.invoke(this.X, Boolean.valueOf(z11));
            } catch (Exception unused) {
                Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
            }
        }
    }

    @Override // androidx.appcompat.widget.g0
    public void d(@NonNull androidx.appcompat.view.menu.e eVar, @NonNull MenuItem menuItem) {
        g0 g0Var = this.f3590d1;
        if (g0Var != null) {
            g0Var.d(eVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.g0
    public void n(@NonNull androidx.appcompat.view.menu.e eVar, @NonNull MenuItem menuItem) {
        g0 g0Var = this.f3590d1;
        if (g0Var != null) {
            g0Var.n(eVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.f0
    @NonNull
    c0 r(Context context, boolean z11) {
        c cVar = new c(context, z11);
        cVar.setHoverListener(this);
        return cVar;
    }
}
