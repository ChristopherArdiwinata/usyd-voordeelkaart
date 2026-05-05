package fg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.checkout.dropin.internal.ui.DropInBottomSheetToolbar;

/* JADX INFO: compiled from: FragmentPaymentMethodsListBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DropInBottomSheetToolbar f30391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f30392c;

    private j(@NonNull LinearLayout linearLayout, @NonNull DropInBottomSheetToolbar dropInBottomSheetToolbar, @NonNull RecyclerView recyclerView) {
        this.f30390a = linearLayout;
        this.f30391b = dropInBottomSheetToolbar;
        this.f30392c = recyclerView;
    }

    @NonNull
    public static j a(@NonNull View view) {
        int i11 = eg.j.f26406b;
        DropInBottomSheetToolbar dropInBottomSheetToolbar = (DropInBottomSheetToolbar) na.b.a(view, i11);
        if (dropInBottomSheetToolbar != null) {
            i11 = eg.j.f26422r;
            RecyclerView recyclerView = (RecyclerView) na.b.a(view, i11);
            if (recyclerView != null) {
                return new j((LinearLayout) view, dropInBottomSheetToolbar, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(eg.k.f26437j, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f30390a;
    }
}
