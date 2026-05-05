package cl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: compiled from: ViewTwintActionBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f13108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FragmentContainerView f13109b;

    private b(@NonNull View view, @NonNull FragmentContainerView fragmentContainerView) {
        this.f13108a = view;
        this.f13109b = fragmentContainerView;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i11 = bl.a.f10565a;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) na.b.a(view, i11);
        if (fragmentContainerView != null) {
            return new b(view, fragmentContainerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static b b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(bl.b.f10568b, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f13108a;
    }
}
