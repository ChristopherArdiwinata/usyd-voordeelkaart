package m0;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import f2.l1;

/* JADX INFO: compiled from: BaseMenuWrapper.java */
/* JADX INFO: loaded from: classes.dex */
abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f48906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l1<g7.b, MenuItem> f48907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l1<g7.c, SubMenu> f48908c;

    b(Context context) {
        this.f48906a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof g7.b)) {
            return menuItem;
        }
        g7.b bVar = (g7.b) menuItem;
        if (this.f48907b == null) {
            this.f48907b = new l1<>();
        }
        MenuItem menuItem2 = this.f48907b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        c cVar = new c(this.f48906a, bVar);
        this.f48907b.put(bVar, cVar);
        return cVar;
    }

    final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof g7.c)) {
            return subMenu;
        }
        g7.c cVar = (g7.c) subMenu;
        if (this.f48908c == null) {
            this.f48908c = new l1<>();
        }
        SubMenu subMenu2 = this.f48908c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        f fVar = new f(this.f48906a, cVar);
        this.f48908c.put(cVar, fVar);
        return fVar;
    }

    final void e() {
        l1<g7.b, MenuItem> l1Var = this.f48907b;
        if (l1Var != null) {
            l1Var.clear();
        }
        l1<g7.c, SubMenu> l1Var2 = this.f48908c;
        if (l1Var2 != null) {
            l1Var2.clear();
        }
    }

    final void f(int i11) {
        if (this.f48907b == null) {
            return;
        }
        int i12 = 0;
        while (i12 < this.f48907b.getSize()) {
            if (this.f48907b.g(i12).getGroupId() == i11) {
                this.f48907b.j(i12);
                i12--;
            }
            i12++;
        }
    }

    final void g(int i11) {
        if (this.f48907b == null) {
            return;
        }
        for (int i12 = 0; i12 < this.f48907b.getSize(); i12++) {
            if (this.f48907b.g(i12).getItemId() == i11) {
                this.f48907b.j(i12);
                return;
            }
        }
    }
}
