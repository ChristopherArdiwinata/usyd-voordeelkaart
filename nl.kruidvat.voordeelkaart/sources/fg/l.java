package fg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: PaymentMethodsListHeaderBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f30400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f30401c;

    private l(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f30399a = linearLayout;
        this.f30400b = textView;
        this.f30401c = textView2;
    }

    @NonNull
    public static l a(@NonNull View view) {
        int i11 = eg.j.f26416l;
        TextView textView = (TextView) na.b.a(view, i11);
        if (textView != null) {
            i11 = eg.j.f26417m;
            TextView textView2 = (TextView) na.b.a(view, i11);
            if (textView2 != null) {
                return new l((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(eg.k.f26440m, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f30399a;
    }
}
