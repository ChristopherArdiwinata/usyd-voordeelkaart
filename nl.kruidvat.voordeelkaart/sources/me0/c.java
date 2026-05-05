package me0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.compose.ui.platform.ComposeView;
import nl.kruidvat.voordeelkaart.R;

/* JADX INFO: compiled from: FragmentGenericComposeBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class c implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final FrameLayout f49735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ComposeView f49736b;

    private c(@NonNull FrameLayout frameLayout, @NonNull ComposeView composeView) {
        this.f49735a = frameLayout;
        this.f49736b = composeView;
    }

    @NonNull
    public static c a(@NonNull View view) {
        ComposeView composeView = (ComposeView) na.b.a(view, R.id.composeView);
        if (composeView != null) {
            return new c((FrameLayout) view, composeView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.composeView)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_generic_compose, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f49735a;
    }
}
