package ll;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CountryViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f48504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f48505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f48506c;

    private d(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f48504a = linearLayout;
        this.f48505b = textView;
        this.f48506c = textView2;
    }

    @NonNull
    public static d a(@NonNull View view) {
        int i11 = kl.f.H;
        TextView textView = (TextView) na.b.a(view, i11);
        if (textView != null) {
            i11 = kl.f.I;
            TextView textView2 = (TextView) na.b.a(view, i11);
            if (textView2 != null) {
                return new d((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(kl.g.f44838j, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f48504a;
    }
}
