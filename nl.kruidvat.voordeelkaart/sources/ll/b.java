package ll;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.SearchView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.checkout.ui.core.internal.ui.view.AddressFormInput;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: AddressLookupViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f48489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AddressFormInput f48490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f48491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final MaterialButton f48492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f48493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ProgressBar f48494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RecyclerView f48495g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final SearchView f48496h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f48497i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final TextView f48498j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f48499k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final TextView f48500l;

    private b(@NonNull View view, @NonNull AddressFormInput addressFormInput, @NonNull Button button, @NonNull MaterialButton materialButton, @NonNull View view2, @NonNull ProgressBar progressBar, @NonNull RecyclerView recyclerView, @NonNull SearchView searchView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f48489a = view;
        this.f48490b = addressFormInput;
        this.f48491c = button;
        this.f48492d = materialButton;
        this.f48493e = view2;
        this.f48494f = progressBar;
        this.f48495g = recyclerView;
        this.f48496h = searchView;
        this.f48497i = textView;
        this.f48498j = textView2;
        this.f48499k = textView3;
        this.f48500l = textView4;
    }

    @NonNull
    public static b a(@NonNull View view) {
        View viewA;
        int i11 = kl.f.f44803a;
        AddressFormInput addressFormInput = (AddressFormInput) na.b.a(view, i11);
        if (addressFormInput != null) {
            i11 = kl.f.f44806d;
            Button button = (Button) na.b.a(view, i11);
            if (button != null) {
                i11 = kl.f.f44808f;
                MaterialButton materialButton = (MaterialButton) na.b.a(view, i11);
                if (materialButton != null && (viewA = na.b.a(view, (i11 = kl.f.f44809g))) != null) {
                    i11 = kl.f.f44822t;
                    ProgressBar progressBar = (ProgressBar) na.b.a(view, i11);
                    if (progressBar != null) {
                        i11 = kl.f.f44824v;
                        RecyclerView recyclerView = (RecyclerView) na.b.a(view, i11);
                        if (recyclerView != null) {
                            i11 = kl.f.f44825w;
                            SearchView searchView = (SearchView) na.b.a(view, i11);
                            if (searchView != null) {
                                i11 = kl.f.J;
                                TextView textView = (TextView) na.b.a(view, i11);
                                if (textView != null) {
                                    i11 = kl.f.L;
                                    TextView textView2 = (TextView) na.b.a(view, i11);
                                    if (textView2 != null) {
                                        i11 = kl.f.M;
                                        TextView textView3 = (TextView) na.b.a(view, i11);
                                        if (textView3 != null) {
                                            i11 = kl.f.N;
                                            TextView textView4 = (TextView) na.b.a(view, i11);
                                            if (textView4 != null) {
                                                return new b(view, addressFormInput, button, materialButton, viewA, progressBar, recyclerView, searchView, textView, textView2, textView3, textView4);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static b b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(kl.g.f44836h, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f48489a;
    }
}
