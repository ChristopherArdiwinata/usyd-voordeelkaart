package y;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public final class b implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CoordinatorLayout f88459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final f f88460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CoordinatorLayout f88461c;

    public b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull f fVar, @NonNull CoordinatorLayout coordinatorLayout2) {
        this.f88459a = coordinatorLayout;
        this.f88460b = fVar;
        this.f88461c = coordinatorLayout2;
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f88459a;
    }
}
