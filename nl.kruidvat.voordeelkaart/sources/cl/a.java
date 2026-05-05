package cl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.adyen.checkout.ui.core.internal.ui.view.PaymentInProgressView;

/* JADX INFO: compiled from: FragmentTwintActionBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final FrameLayout f13106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final PaymentInProgressView f13107b;

    private a(@NonNull FrameLayout frameLayout, @NonNull PaymentInProgressView paymentInProgressView) {
        this.f13106a = frameLayout;
        this.f13107b = paymentInProgressView;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i11 = bl.a.f10566b;
        PaymentInProgressView paymentInProgressView = (PaymentInProgressView) na.b.a(view, i11);
        if (paymentInProgressView != null) {
            return new a((FrameLayout) view, paymentInProgressView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(bl.b.f10567a, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f13106a;
    }
}
