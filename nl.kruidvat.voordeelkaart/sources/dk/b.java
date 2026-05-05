package dk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import ck.c;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;

/* JADX INFO: compiled from: SimpleQrcodeViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f24356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final MaterialButton f24357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f24358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f24359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearProgressIndicator f24360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f24361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f24362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final TextView f24363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f24364i;

    private b(@NonNull View view, @NonNull MaterialButton materialButton, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull LinearProgressIndicator linearProgressIndicator, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f24356a = view;
        this.f24357b = materialButton;
        this.f24358c = imageView;
        this.f24359d = imageView2;
        this.f24360e = linearProgressIndicator;
        this.f24361f = textView;
        this.f24362g = textView2;
        this.f24363h = textView3;
        this.f24364i = textView4;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i11 = ck.b.f13079b;
        MaterialButton materialButton = (MaterialButton) na.b.a(view, i11);
        if (materialButton != null) {
            i11 = ck.b.f13080c;
            ImageView imageView = (ImageView) na.b.a(view, i11);
            if (imageView != null) {
                i11 = ck.b.f13081d;
                ImageView imageView2 = (ImageView) na.b.a(view, i11);
                if (imageView2 != null) {
                    i11 = ck.b.f13082e;
                    LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) na.b.a(view, i11);
                    if (linearProgressIndicator != null) {
                        i11 = ck.b.f13083f;
                        TextView textView = (TextView) na.b.a(view, i11);
                        if (textView != null) {
                            i11 = ck.b.f13084g;
                            TextView textView2 = (TextView) na.b.a(view, i11);
                            if (textView2 != null) {
                                i11 = ck.b.f13085h;
                                TextView textView3 = (TextView) na.b.a(view, i11);
                                if (textView3 != null) {
                                    i11 = ck.b.f13086i;
                                    TextView textView4 = (TextView) na.b.a(view, i11);
                                    if (textView4 != null) {
                                        return new b(view, materialButton, imageView, imageView2, linearProgressIndicator, textView, textView2, textView3, textView4);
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
        layoutInflater.inflate(c.f13088b, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f24356a;
    }
}
