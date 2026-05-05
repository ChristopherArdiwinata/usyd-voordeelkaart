package me0;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textfield.TextInputEditText;
import nl.kruidvat.voordeelkaart.R;

/* JADX INFO: compiled from: LayoutCartButtonsMiniBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class m implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f49775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f49776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f49777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f49778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextInputEditText f49779e;

    private m(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull TextInputEditText textInputEditText) {
        this.f49775a = constraintLayout;
        this.f49776b = imageView;
        this.f49777c = imageView2;
        this.f49778d = imageView3;
        this.f49779e = textInputEditText;
    }

    @NonNull
    public static m a(@NonNull View view) {
        int i11 = R.id.button_add;
        ImageView imageView = (ImageView) na.b.a(view, R.id.button_add);
        if (imageView != null) {
            i11 = R.id.button_minus;
            ImageView imageView2 = (ImageView) na.b.a(view, R.id.button_minus);
            if (imageView2 != null) {
                i11 = R.id.button_plus;
                ImageView imageView3 = (ImageView) na.b.a(view, R.id.button_plus);
                if (imageView3 != null) {
                    i11 = R.id.edit_number;
                    TextInputEditText textInputEditText = (TextInputEditText) na.b.a(view, R.id.edit_number);
                    if (textInputEditText != null) {
                        return new m((ConstraintLayout) view, imageView, imageView2, imageView3, textInputEditText);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f49775a;
    }
}
