package ll;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ProcessingPaymentViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f48511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ProgressBar f48512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f48513c;

    private g(@NonNull View view, @NonNull ProgressBar progressBar, @NonNull TextView textView) {
        this.f48511a = view;
        this.f48512b = progressBar;
        this.f48513c = textView;
    }

    @NonNull
    public static g a(@NonNull View view) {
        int i11 = kl.f.f44823u;
        ProgressBar progressBar = (ProgressBar) na.b.a(view, i11);
        if (progressBar != null) {
            i11 = kl.f.O;
            TextView textView = (TextView) na.b.a(view, i11);
            if (textView != null) {
                return new g(view, progressBar, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static g b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(kl.g.f44841m, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f48511a;
    }
}
