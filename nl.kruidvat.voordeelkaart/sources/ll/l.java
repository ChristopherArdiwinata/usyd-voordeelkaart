package ll;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: ViewPaymentInProgressBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f48524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final MaterialButton f48525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ProgressBar f48526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f48527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f48528e;

    private l(@NonNull View view, @NonNull MaterialButton materialButton, @NonNull ProgressBar progressBar, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f48524a = view;
        this.f48525b = materialButton;
        this.f48526c = progressBar;
        this.f48527d = textView;
        this.f48528e = textView2;
    }

    @NonNull
    public static l a(@NonNull View view) {
        int i11 = kl.f.f44807e;
        MaterialButton materialButton = (MaterialButton) na.b.a(view, i11);
        if (materialButton != null) {
            i11 = kl.f.f44823u;
            ProgressBar progressBar = (ProgressBar) na.b.a(view, i11);
            if (progressBar != null) {
                i11 = kl.f.O;
                TextView textView = (TextView) na.b.a(view, i11);
                if (textView != null) {
                    i11 = kl.f.P;
                    TextView textView2 = (TextView) na.b.a(view, i11);
                    if (textView2 != null) {
                        return new l(view, materialButton, progressBar, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static l b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(kl.g.f44846r, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f48524a;
    }
}
