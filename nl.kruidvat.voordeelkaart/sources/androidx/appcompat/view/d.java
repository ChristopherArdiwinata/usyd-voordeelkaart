package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: StandaloneActionMode.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends ActionMode implements e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f2914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActionBarContextView f2915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ActionMode.Callback f2916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference<View> f2917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2918g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f2920i;

    public d(Context context, ActionBarContextView actionBarContextView, ActionMode.Callback callback, boolean z11) {
        this.f2914c = context;
        this.f2915d = actionBarContextView;
        this.f2916e = callback;
        androidx.appcompat.view.menu.e eVarT = new androidx.appcompat.view.menu.e(actionBarContextView.getContext()).T(1);
        this.f2920i = eVarT;
        eVarT.S(this);
        this.f2919h = z11;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(@NonNull androidx.appcompat.view.menu.e eVar, @NonNull MenuItem menuItem) {
        return this.f2916e.c(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(@NonNull androidx.appcompat.view.menu.e eVar) {
        k();
        this.f2915d.l();
    }

    @Override // androidx.appcompat.view.ActionMode
    public void c() {
        if (this.f2918g) {
            return;
        }
        this.f2918g = true;
        this.f2916e.a(this);
    }

    @Override // androidx.appcompat.view.ActionMode
    public View d() {
        WeakReference<View> weakReference = this.f2917f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.ActionMode
    public Menu e() {
        return this.f2920i;
    }

    @Override // androidx.appcompat.view.ActionMode
    public MenuInflater f() {
        return new f(this.f2915d.getContext());
    }

    @Override // androidx.appcompat.view.ActionMode
    public CharSequence g() {
        return this.f2915d.getSubtitle();
    }

    @Override // androidx.appcompat.view.ActionMode
    public CharSequence i() {
        return this.f2915d.getTitle();
    }

    @Override // androidx.appcompat.view.ActionMode
    public void k() {
        this.f2916e.d(this, this.f2920i);
    }

    @Override // androidx.appcompat.view.ActionMode
    public boolean l() {
        return this.f2915d.j();
    }

    @Override // androidx.appcompat.view.ActionMode
    public void m(View view) {
        this.f2915d.setCustomView(view);
        this.f2917f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // androidx.appcompat.view.ActionMode
    public void n(int i11) {
        o(this.f2914c.getString(i11));
    }

    @Override // androidx.appcompat.view.ActionMode
    public void o(CharSequence charSequence) {
        this.f2915d.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.ActionMode
    public void q(int i11) {
        r(this.f2914c.getString(i11));
    }

    @Override // androidx.appcompat.view.ActionMode
    public void r(CharSequence charSequence) {
        this.f2915d.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.ActionMode
    public void s(boolean z11) {
        super.s(z11);
        this.f2915d.setTitleOptional(z11);
    }
}
