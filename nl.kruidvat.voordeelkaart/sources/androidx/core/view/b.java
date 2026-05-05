package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: ActionProvider.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f6607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0073b f6608c;

    /* JADX INFO: compiled from: ActionProvider.java */
    public interface a {
    }

    /* JADX INFO: renamed from: androidx.core.view.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionProvider.java */
    public interface InterfaceC0073b {
        void onActionProviderVisibilityChanged(boolean z11);
    }

    public b(Context context) {
        this.f6606a = context;
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return true;
    }

    public abstract View c();

    public View d(MenuItem menuItem) {
        return c();
    }

    public boolean e() {
        return false;
    }

    public boolean g() {
        return false;
    }

    public void h() {
        this.f6608c = null;
        this.f6607b = null;
    }

    public void i(a aVar) {
        this.f6607b = aVar;
    }

    public void j(InterfaceC0073b interfaceC0073b) {
        if (this.f6608c != null && interfaceC0073b != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f6608c = interfaceC0073b;
    }

    public void f(SubMenu subMenu) {
    }
}
