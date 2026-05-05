package y;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public final class c implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CoordinatorLayout f88462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final h f88463b;

    public c(@NonNull CoordinatorLayout coordinatorLayout, @NonNull h hVar) {
        this.f88462a = coordinatorLayout;
        this.f88463b = hVar;
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f88462a;
    }
}
