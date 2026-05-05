package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.core.view.ViewPropertyAnimatorCompat;

/* JADX INFO: compiled from: DecorToolbar.java */
/* JADX INFO: loaded from: classes.dex */
public interface a0 {
    boolean a();

    boolean b();

    boolean c();

    void collapseActionView();

    boolean d();

    boolean e();

    boolean f();

    void g(int i11);

    Context getContext();

    CharSequence getTitle();

    Menu h();

    int i();

    ViewPropertyAnimatorCompat j(int i11, long j11);

    ViewGroup k();

    void l(boolean z11);

    void m();

    void n(boolean z11);

    void o();

    void p(l0 l0Var);

    void q(int i11);

    void r(j.a aVar, e.a aVar2);

    void s(int i11);

    void setIcon(int i11);

    void setIcon(Drawable drawable);

    void setMenu(Menu menu, j.a aVar);

    void setMenuPrepared();

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    int t();

    void u();
}
