package uh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatSpinner;
import th.c;

/* JADX INFO: compiled from: IssuerListSpinnerViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f76173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatSpinner f76174b;

    private b(@NonNull View view, @NonNull AppCompatSpinner appCompatSpinner) {
        this.f76173a = view;
        this.f76174b = appCompatSpinner;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i11 = th.b.f73780b;
        AppCompatSpinner appCompatSpinner = (AppCompatSpinner) na.b.a(view, i11);
        if (appCompatSpinner != null) {
            return new b(view, appCompatSpinner);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static b b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(c.f73782b, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f76173a;
    }
}
