package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.g;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a0;
import androidx.appcompat.widget.w0;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

/* JADX INFO: compiled from: ToolbarActionBar.java */
/* JADX INFO: loaded from: classes.dex */
class u extends ActionBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a0 f2846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Window.Callback f2847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final g.InterfaceC0029g f2848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f2849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<ActionBar.b> f2852g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f2853h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Toolbar.h f2854i;

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u.this.v();
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    class b implements Toolbar.h {
        b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.h
        public boolean onMenuItemClick(MenuItem menuItem) {
            return u.this.f2847b.onMenuItemSelected(0, menuItem);
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private final class c implements j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f2857a;

        c() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(@NonNull androidx.appcompat.view.menu.e eVar, boolean z11) {
            if (this.f2857a) {
                return;
            }
            this.f2857a = true;
            u.this.f2846a.o();
            u.this.f2847b.onPanelClosed(108, eVar);
            this.f2857a = false;
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(@NonNull androidx.appcompat.view.menu.e eVar) {
            u.this.f2847b.onMenuOpened(108, eVar);
            return true;
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private final class d implements e.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(@NonNull androidx.appcompat.view.menu.e eVar, @NonNull MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(@NonNull androidx.appcompat.view.menu.e eVar) {
            if (u.this.f2846a.d()) {
                u.this.f2847b.onPanelClosed(108, eVar);
            } else if (u.this.f2847b.onPreparePanel(0, null, eVar)) {
                u.this.f2847b.onMenuOpened(108, eVar);
            }
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private class e implements g.InterfaceC0029g {
        e() {
        }

        @Override // androidx.appcompat.app.g.InterfaceC0029g
        public boolean a(int i11) {
            if (i11 != 0) {
                return false;
            }
            u uVar = u.this;
            if (uVar.f2849d) {
                return false;
            }
            uVar.f2846a.setMenuPrepared();
            u.this.f2849d = true;
            return false;
        }

        @Override // androidx.appcompat.app.g.InterfaceC0029g
        public View onCreatePanelView(int i11) {
            if (i11 == 0) {
                return new View(u.this.f2846a.getContext());
            }
            return null;
        }
    }

    u(@NonNull Toolbar toolbar, CharSequence charSequence, @NonNull Window.Callback callback) {
        b bVar = new b();
        this.f2854i = bVar;
        n7.g.g(toolbar);
        w0 w0Var = new w0(toolbar, false);
        this.f2846a = w0Var;
        this.f2847b = (Window.Callback) n7.g.g(callback);
        w0Var.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        w0Var.setWindowTitle(charSequence);
        this.f2848c = new e();
    }

    private Menu u() {
        if (!this.f2850e) {
            this.f2846a.r(new c(), new d());
            this.f2850e = true;
        }
        return this.f2846a.h();
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean f() {
        return this.f2846a.b();
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean g() {
        if (!this.f2846a.f()) {
            return false;
        }
        this.f2846a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void h(boolean z11) {
        if (z11 == this.f2851f) {
            return;
        }
        this.f2851f = z11;
        int size = this.f2852g.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f2852g.get(i11).onMenuVisibilityChanged(z11);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public int i() {
        return this.f2846a.t();
    }

    @Override // androidx.appcompat.app.ActionBar
    public Context j() {
        return this.f2846a.getContext();
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean k() {
        this.f2846a.k().removeCallbacks(this.f2853h);
        ViewCompat.b0(this.f2846a.k(), this.f2853h);
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void l(Configuration configuration) {
        super.l(configuration);
    }

    @Override // androidx.appcompat.app.ActionBar
    void m() {
        this.f2846a.k().removeCallbacks(this.f2853h);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean n(int i11, KeyEvent keyEvent) {
        Menu menuU = u();
        if (menuU == null) {
            return false;
        }
        menuU.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuU.performShortcut(i11, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean o(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            p();
        }
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean p() {
        return this.f2846a.c();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void s(CharSequence charSequence) {
        this.f2846a.setWindowTitle(charSequence);
    }

    void v() {
        Menu menuU = u();
        androidx.appcompat.view.menu.e eVar = menuU instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menuU : null;
        if (eVar != null) {
            eVar.e0();
        }
        try {
            menuU.clear();
            if (!this.f2847b.onCreatePanelMenu(0, menuU) || !this.f2847b.onPreparePanel(0, null, menuU)) {
                menuU.clear();
            }
            if (eVar != null) {
                eVar.d0();
            }
        } catch (Throwable th2) {
            if (eVar != null) {
                eVar.d0();
            }
            throw th2;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void q(boolean z11) {
    }

    @Override // androidx.appcompat.app.ActionBar
    public void r(boolean z11) {
    }
}
