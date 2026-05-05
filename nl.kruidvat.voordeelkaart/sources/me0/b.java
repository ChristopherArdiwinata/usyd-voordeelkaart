package me0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import nl.kruidvat.voordeelkaart.R;

/* JADX INFO: compiled from: FragmentComposeBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class b implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f49733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ComposeView f49734b;

    private b(@NonNull ConstraintLayout constraintLayout, @NonNull ComposeView composeView) {
        this.f49733a = constraintLayout;
        this.f49734b = composeView;
    }

    @NonNull
    public static b a(@NonNull View view) {
        ComposeView composeView = (ComposeView) na.b.a(view, R.id.composableContainer);
        if (composeView != null) {
            return new b((ConstraintLayout) view, composeView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.composableContainer)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_compose, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f49733a;
    }
}
