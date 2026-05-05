package tl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: UpiViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f73884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final MaterialButton f73885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final MaterialButton f73886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f73887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f73888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f73889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f73890g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final TextView f73891h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f73892i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final TextView f73893j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final MaterialButtonToggleGroup f73894k;

    private c(@NonNull View view, @NonNull MaterialButton materialButton, @NonNull MaterialButton materialButton2, @NonNull AdyenTextInputEditText adyenTextInputEditText, @NonNull RecyclerView recyclerView, @NonNull TextInputLayout textInputLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull MaterialButtonToggleGroup materialButtonToggleGroup) {
        this.f73884a = view;
        this.f73885b = materialButton;
        this.f73886c = materialButton2;
        this.f73887d = adyenTextInputEditText;
        this.f73888e = recyclerView;
        this.f73889f = textInputLayout;
        this.f73890g = textView;
        this.f73891h = textView2;
        this.f73892i = textView3;
        this.f73893j = textView4;
        this.f73894k = materialButtonToggleGroup;
    }

    @NonNull
    public static c a(@NonNull View view) {
        int i11 = sl.a.f69215b;
        MaterialButton materialButton = (MaterialButton) na.b.a(view, i11);
        if (materialButton != null) {
            i11 = sl.a.f69216c;
            MaterialButton materialButton2 = (MaterialButton) na.b.a(view, i11);
            if (materialButton2 != null) {
                i11 = sl.a.f69218e;
                AdyenTextInputEditText adyenTextInputEditText = (AdyenTextInputEditText) na.b.a(view, i11);
                if (adyenTextInputEditText != null) {
                    i11 = sl.a.f69221h;
                    RecyclerView recyclerView = (RecyclerView) na.b.a(view, i11);
                    if (recyclerView != null) {
                        i11 = sl.a.f69222i;
                        TextInputLayout textInputLayout = (TextInputLayout) na.b.a(view, i11);
                        if (textInputLayout != null) {
                            i11 = sl.a.f69223j;
                            TextView textView = (TextView) na.b.a(view, i11);
                            if (textView != null) {
                                i11 = sl.a.f69224k;
                                TextView textView2 = (TextView) na.b.a(view, i11);
                                if (textView2 != null) {
                                    i11 = sl.a.f69225l;
                                    TextView textView3 = (TextView) na.b.a(view, i11);
                                    if (textView3 != null) {
                                        i11 = sl.a.f69227n;
                                        TextView textView4 = (TextView) na.b.a(view, i11);
                                        if (textView4 != null) {
                                            i11 = sl.a.f69228o;
                                            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) na.b.a(view, i11);
                                            if (materialButtonToggleGroup != null) {
                                                return new c(view, materialButton, materialButton2, adyenTextInputEditText, recyclerView, textInputLayout, textView, textView2, textView3, textView4, materialButtonToggleGroup);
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
    public static c b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(sl.b.f69231c, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f73884a;
    }
}
