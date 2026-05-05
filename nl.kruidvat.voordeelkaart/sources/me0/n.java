package me0;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import nl.kruidvat.voordeelkaart.R;

/* JADX INFO: compiled from: LayoutComponentHeaderBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class n implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f49780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f49781b;

    private n(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView) {
        this.f49780a = constraintLayout;
        this.f49781b = textView;
    }

    @NonNull
    public static n a(@NonNull View view) {
        TextView textView = (TextView) na.b.a(view, R.id.componentHeader);
        if (textView != null) {
            return new n((ConstraintLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.componentHeader)));
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f49780a;
    }
}
