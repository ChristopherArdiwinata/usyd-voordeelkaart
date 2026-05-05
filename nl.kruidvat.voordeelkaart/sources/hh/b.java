package hh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentContainerView;
import com.adyen.checkout.ui.core.internal.ui.view.ProcessingPaymentView;
import gh.k;
import gh.l;

/* JADX INFO: compiled from: ViewGooglePayBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f35232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FragmentContainerView f35233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ProcessingPaymentView f35234c;

    private b(@NonNull View view, @NonNull FragmentContainerView fragmentContainerView, @NonNull ProcessingPaymentView processingPaymentView) {
        this.f35232a = view;
        this.f35233b = fragmentContainerView;
        this.f35234c = processingPaymentView;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i11 = k.f32426a;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) na.b.a(view, i11);
        if (fragmentContainerView != null) {
            i11 = k.f32428c;
            ProcessingPaymentView processingPaymentView = (ProcessingPaymentView) na.b.a(view, i11);
            if (processingPaymentView != null) {
                return new b(view, fragmentContainerView, processingPaymentView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static b b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(l.f32430b, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f35232a;
    }
}
