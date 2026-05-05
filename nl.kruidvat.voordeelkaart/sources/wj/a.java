package wj;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.textfield.TextInputLayout;
import na.b;
import vj.e;
import vj.f;

/* JADX INFO: compiled from: PaytoViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    @NonNull
    public final MaterialButtonToggleGroup A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f84265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatAutoCompleteTextView f84266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final MaterialButton f84267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final MaterialButton f84268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f84269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f84270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f84271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f84272h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f84273i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f84274j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f84275k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f84276l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    public final LinearLayout f84277m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    public final LinearLayout f84278n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f84279o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f84280p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f84281q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f84282r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f84283s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f84284t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f84285u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f84286v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f84287w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f84288x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f84289y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f84290z;

    private a(@NonNull View view, @NonNull AppCompatAutoCompleteTextView appCompatAutoCompleteTextView, @NonNull MaterialButton materialButton, @NonNull MaterialButton materialButton2, @NonNull AdyenTextInputEditText adyenTextInputEditText, @NonNull AdyenTextInputEditText adyenTextInputEditText2, @NonNull AdyenTextInputEditText adyenTextInputEditText3, @NonNull AdyenTextInputEditText adyenTextInputEditText4, @NonNull AdyenTextInputEditText adyenTextInputEditText5, @NonNull AdyenTextInputEditText adyenTextInputEditText6, @NonNull AdyenTextInputEditText adyenTextInputEditText7, @NonNull AdyenTextInputEditText adyenTextInputEditText8, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2, @NonNull TextInputLayout textInputLayout3, @NonNull TextInputLayout textInputLayout4, @NonNull TextInputLayout textInputLayout5, @NonNull TextInputLayout textInputLayout6, @NonNull TextInputLayout textInputLayout7, @NonNull TextInputLayout textInputLayout8, @NonNull TextInputLayout textInputLayout9, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull MaterialButtonToggleGroup materialButtonToggleGroup) {
        this.f84265a = view;
        this.f84266b = appCompatAutoCompleteTextView;
        this.f84267c = materialButton;
        this.f84268d = materialButton2;
        this.f84269e = adyenTextInputEditText;
        this.f84270f = adyenTextInputEditText2;
        this.f84271g = adyenTextInputEditText3;
        this.f84272h = adyenTextInputEditText4;
        this.f84273i = adyenTextInputEditText5;
        this.f84274j = adyenTextInputEditText6;
        this.f84275k = adyenTextInputEditText7;
        this.f84276l = adyenTextInputEditText8;
        this.f84277m = linearLayout;
        this.f84278n = linearLayout2;
        this.f84279o = textInputLayout;
        this.f84280p = textInputLayout2;
        this.f84281q = textInputLayout3;
        this.f84282r = textInputLayout4;
        this.f84283s = textInputLayout5;
        this.f84284t = textInputLayout6;
        this.f84285u = textInputLayout7;
        this.f84286v = textInputLayout8;
        this.f84287w = textInputLayout9;
        this.f84288x = textView;
        this.f84289y = textView2;
        this.f84290z = textView3;
        this.A = materialButtonToggleGroup;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i11 = e.f81122a;
        AppCompatAutoCompleteTextView appCompatAutoCompleteTextView = (AppCompatAutoCompleteTextView) b.a(view, i11);
        if (appCompatAutoCompleteTextView != null) {
            i11 = e.f81123b;
            MaterialButton materialButton = (MaterialButton) b.a(view, i11);
            if (materialButton != null) {
                i11 = e.f81124c;
                MaterialButton materialButton2 = (MaterialButton) b.a(view, i11);
                if (materialButton2 != null) {
                    i11 = e.f81125d;
                    AdyenTextInputEditText adyenTextInputEditText = (AdyenTextInputEditText) b.a(view, i11);
                    if (adyenTextInputEditText != null) {
                        i11 = e.f81126e;
                        AdyenTextInputEditText adyenTextInputEditText2 = (AdyenTextInputEditText) b.a(view, i11);
                        if (adyenTextInputEditText2 != null) {
                            i11 = e.f81127f;
                            AdyenTextInputEditText adyenTextInputEditText3 = (AdyenTextInputEditText) b.a(view, i11);
                            if (adyenTextInputEditText3 != null) {
                                i11 = e.f81128g;
                                AdyenTextInputEditText adyenTextInputEditText4 = (AdyenTextInputEditText) b.a(view, i11);
                                if (adyenTextInputEditText4 != null) {
                                    i11 = e.f81131j;
                                    AdyenTextInputEditText adyenTextInputEditText5 = (AdyenTextInputEditText) b.a(view, i11);
                                    if (adyenTextInputEditText5 != null) {
                                        i11 = e.f81132k;
                                        AdyenTextInputEditText adyenTextInputEditText6 = (AdyenTextInputEditText) b.a(view, i11);
                                        if (adyenTextInputEditText6 != null) {
                                            i11 = e.f81129h;
                                            AdyenTextInputEditText adyenTextInputEditText7 = (AdyenTextInputEditText) b.a(view, i11);
                                            if (adyenTextInputEditText7 != null) {
                                                i11 = e.f81130i;
                                                AdyenTextInputEditText adyenTextInputEditText8 = (AdyenTextInputEditText) b.a(view, i11);
                                                if (adyenTextInputEditText8 != null) {
                                                    i11 = e.f81133l;
                                                    LinearLayout linearLayout = (LinearLayout) b.a(view, i11);
                                                    if (linearLayout != null) {
                                                        i11 = e.f81134m;
                                                        LinearLayout linearLayout2 = (LinearLayout) b.a(view, i11);
                                                        if (linearLayout2 != null) {
                                                            i11 = e.f81135n;
                                                            TextInputLayout textInputLayout = (TextInputLayout) b.a(view, i11);
                                                            if (textInputLayout != null) {
                                                                i11 = e.f81136o;
                                                                TextInputLayout textInputLayout2 = (TextInputLayout) b.a(view, i11);
                                                                if (textInputLayout2 != null) {
                                                                    i11 = e.f81137p;
                                                                    TextInputLayout textInputLayout3 = (TextInputLayout) b.a(view, i11);
                                                                    if (textInputLayout3 != null) {
                                                                        i11 = e.f81138q;
                                                                        TextInputLayout textInputLayout4 = (TextInputLayout) b.a(view, i11);
                                                                        if (textInputLayout4 != null) {
                                                                            i11 = e.f81145x;
                                                                            TextInputLayout textInputLayout5 = (TextInputLayout) b.a(view, i11);
                                                                            if (textInputLayout5 != null) {
                                                                                i11 = e.f81146y;
                                                                                TextInputLayout textInputLayout6 = (TextInputLayout) b.a(view, i11);
                                                                                if (textInputLayout6 != null) {
                                                                                    i11 = e.f81139r;
                                                                                    TextInputLayout textInputLayout7 = (TextInputLayout) b.a(view, i11);
                                                                                    if (textInputLayout7 != null) {
                                                                                        i11 = e.f81140s;
                                                                                        TextInputLayout textInputLayout8 = (TextInputLayout) b.a(view, i11);
                                                                                        if (textInputLayout8 != null) {
                                                                                            i11 = e.f81141t;
                                                                                            TextInputLayout textInputLayout9 = (TextInputLayout) b.a(view, i11);
                                                                                            if (textInputLayout9 != null) {
                                                                                                i11 = e.f81142u;
                                                                                                TextView textView = (TextView) b.a(view, i11);
                                                                                                if (textView != null) {
                                                                                                    i11 = e.f81143v;
                                                                                                    TextView textView2 = (TextView) b.a(view, i11);
                                                                                                    if (textView2 != null) {
                                                                                                        i11 = e.f81144w;
                                                                                                        TextView textView3 = (TextView) b.a(view, i11);
                                                                                                        if (textView3 != null) {
                                                                                                            i11 = e.f81147z;
                                                                                                            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) b.a(view, i11);
                                                                                                            if (materialButtonToggleGroup != null) {
                                                                                                                return new a(view, appCompatAutoCompleteTextView, materialButton, materialButton2, adyenTextInputEditText, adyenTextInputEditText2, adyenTextInputEditText3, adyenTextInputEditText4, adyenTextInputEditText5, adyenTextInputEditText6, adyenTextInputEditText7, adyenTextInputEditText8, linearLayout, linearLayout2, textInputLayout, textInputLayout2, textInputLayout3, textInputLayout4, textInputLayout5, textInputLayout6, textInputLayout7, textInputLayout8, textInputLayout9, textView, textView2, textView3, materialButtonToggleGroup);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(f.f81148a, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f84265a;
    }
}
