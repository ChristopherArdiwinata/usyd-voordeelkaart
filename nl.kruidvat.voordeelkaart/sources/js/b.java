package js;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: ExpandableWidgetHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f42674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f42675b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42676c = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public b(a aVar) {
        this.f42674a = (View) aVar;
    }

    private void a() {
        ViewParent parent = this.f42674a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).f(this.f42674a);
        }
    }

    public int b() {
        return this.f42676c;
    }

    public boolean c() {
        return this.f42675b;
    }

    public void d(@NonNull Bundle bundle) {
        this.f42675b = bundle.getBoolean("expanded", false);
        this.f42676c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f42675b) {
            a();
        }
    }

    @NonNull
    public Bundle e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f42675b);
        bundle.putInt("expandedComponentIdHint", this.f42676c);
        return bundle;
    }

    public void f(int i11) {
        this.f42676c = i11;
    }
}
