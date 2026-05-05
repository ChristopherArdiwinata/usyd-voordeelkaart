package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: FragmentController.java */
/* JADX INFO: loaded from: classes3.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z<?> f7244a;

    private x(z<?> zVar) {
        this.f7244a = zVar;
    }

    @NonNull
    public static x b(@NonNull z<?> zVar) {
        return new x((z) n7.g.h(zVar, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        FragmentManager fragmentManager = this.f7244a.getFragmentManager();
        z<?> zVar = this.f7244a;
        fragmentManager.o(zVar, zVar, fragment);
    }

    public void c() {
        this.f7244a.getFragmentManager().A();
    }

    public boolean d(@NonNull MenuItem menuItem) {
        return this.f7244a.getFragmentManager().D(menuItem);
    }

    public void e() {
        this.f7244a.getFragmentManager().E();
    }

    public void f() {
        this.f7244a.getFragmentManager().G();
    }

    public void g() {
        this.f7244a.getFragmentManager().P();
    }

    public void h() {
        this.f7244a.getFragmentManager().T();
    }

    public void i() {
        this.f7244a.getFragmentManager().U();
    }

    public void j() {
        this.f7244a.getFragmentManager().W();
    }

    public boolean k() {
        return this.f7244a.getFragmentManager().d0(true);
    }

    @NonNull
    public FragmentManager l() {
        return this.f7244a.getFragmentManager();
    }

    public void m() {
        this.f7244a.getFragmentManager().Y0();
    }

    public View n(View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return this.f7244a.getFragmentManager().A0().onCreateView(view, str, context, attributeSet);
    }
}
