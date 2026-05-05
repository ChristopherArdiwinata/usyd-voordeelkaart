package ll;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AdyenComponentViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f48501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f48502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f48503c;

    private c(@NonNull View view, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2) {
        this.f48501a = view;
        this.f48502b = frameLayout;
        this.f48503c = frameLayout2;
    }

    @NonNull
    public static c a(@NonNull View view) {
        int i11 = kl.f.f44816n;
        FrameLayout frameLayout = (FrameLayout) na.b.a(view, i11);
        if (frameLayout != null) {
            i11 = kl.f.f44817o;
            FrameLayout frameLayout2 = (FrameLayout) na.b.a(view, i11);
            if (frameLayout2 != null) {
                return new c(view, frameLayout, frameLayout2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static c b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(kl.g.f44837i, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f48501a;
    }
}
