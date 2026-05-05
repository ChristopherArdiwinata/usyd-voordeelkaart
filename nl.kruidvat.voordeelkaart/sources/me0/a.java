package me0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import nl.kruidvat.voordeelkaart.R;

/* JADX INFO: compiled from: ActivityMainTabBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f49730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ComposeView f49731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FragmentContainerView f49732c;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull ComposeView composeView, @NonNull FragmentContainerView fragmentContainerView) {
        this.f49730a = constraintLayout;
        this.f49731b = composeView;
        this.f49732c = fragmentContainerView;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i11 = R.id.compose_view;
        ComposeView composeView = (ComposeView) na.b.a(view, R.id.compose_view);
        if (composeView != null) {
            i11 = R.id.nav_host_container;
            FragmentContainerView fragmentContainerView = (FragmentContainerView) na.b.a(view, R.id.nav_host_container);
            if (fragmentContainerView != null) {
                return new a((ConstraintLayout) view, composeView, fragmentContainerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_main_tab, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f49730a;
    }
}
