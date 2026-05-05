package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.ActionMode;
import f2.l1;
import java.util.ArrayList;

/* JADX INFO: compiled from: SupportActionModeWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends android.view.ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f2921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ActionMode f2922b;

    /* JADX INFO: compiled from: SupportActionModeWrapper.java */
    public static class a implements ActionMode.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f2923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Context f2924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList<e> f2925c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final l1<Menu, Menu> f2926d = new l1<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f2924b = context;
            this.f2923a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = this.f2926d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            m0.d dVar = new m0.d(this.f2924b, (g7.a) menu);
            this.f2926d.put(menu, dVar);
            return dVar;
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public void a(ActionMode actionMode) {
            this.f2923a.onDestroyActionMode(e(actionMode));
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean b(ActionMode actionMode, Menu menu) {
            return this.f2923a.onCreateActionMode(e(actionMode), f(menu));
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean c(ActionMode actionMode, MenuItem menuItem) {
            return this.f2923a.onActionItemClicked(e(actionMode), new m0.c(this.f2924b, (g7.b) menuItem));
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean d(ActionMode actionMode, Menu menu) {
            return this.f2923a.onPrepareActionMode(e(actionMode), f(menu));
        }

        public android.view.ActionMode e(ActionMode actionMode) {
            int size = this.f2925c.size();
            for (int i11 = 0; i11 < size; i11++) {
                e eVar = this.f2925c.get(i11);
                if (eVar != null && eVar.f2922b == actionMode) {
                    return eVar;
                }
            }
            e eVar2 = new e(this.f2924b, actionMode);
            this.f2925c.add(eVar2);
            return eVar2;
        }
    }

    public e(Context context, ActionMode actionMode) {
        this.f2921a = context;
        this.f2922b = actionMode;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f2922b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f2922b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new m0.d(this.f2921a, (g7.a) this.f2922b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f2922b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f2922b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f2922b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f2922b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f2922b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f2922b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f2922b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f2922b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f2922b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f2922b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f2922b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z11) {
        this.f2922b.s(z11);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i11) {
        this.f2922b.n(i11);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i11) {
        this.f2922b.q(i11);
    }
}
