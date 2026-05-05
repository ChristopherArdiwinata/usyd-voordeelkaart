package fg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;

/* JADX INFO: compiled from: PaymentMethodsListItemBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RoundCornerImageView f30403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f30404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f30405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f30406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f30407f;

    private m(@NonNull LinearLayout linearLayout, @NonNull RoundCornerImageView roundCornerImageView, @NonNull RecyclerView recyclerView, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatTextView appCompatTextView3) {
        this.f30402a = linearLayout;
        this.f30403b = roundCornerImageView;
        this.f30404c = recyclerView;
        this.f30405d = appCompatTextView;
        this.f30406e = appCompatTextView2;
        this.f30407f = appCompatTextView3;
    }

    @NonNull
    public static m a(@NonNull View view) {
        int i11 = eg.j.f26414j;
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) na.b.a(view, i11);
        if (roundCornerImageView != null) {
            i11 = eg.j.f26420p;
            RecyclerView recyclerView = (RecyclerView) na.b.a(view, i11);
            if (recyclerView != null) {
                i11 = eg.j.f26424t;
                AppCompatTextView appCompatTextView = (AppCompatTextView) na.b.a(view, i11);
                if (appCompatTextView != null) {
                    i11 = eg.j.f26425u;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) na.b.a(view, i11);
                    if (appCompatTextView2 != null) {
                        i11 = eg.j.f26427w;
                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) na.b.a(view, i11);
                        if (appCompatTextView3 != null) {
                            return new m((LinearLayout) view, roundCornerImageView, recyclerView, appCompatTextView, appCompatTextView2, appCompatTextView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static m c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(eg.k.f26441n, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f30402a;
    }
}
