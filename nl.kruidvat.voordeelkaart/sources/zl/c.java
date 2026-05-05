package zl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: SimpleVoucherViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f93486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f93487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f93488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f93489d;

    private c(@NonNull View view, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f93486a = view;
        this.f93487b = imageView;
        this.f93488c = textView;
        this.f93489d = textView2;
    }

    @NonNull
    public static c a(@NonNull View view) {
        int i11 = yl.a.f90854d;
        ImageView imageView = (ImageView) na.b.a(view, i11);
        if (imageView != null) {
            i11 = yl.a.f90863m;
            TextView textView = (TextView) na.b.a(view, i11);
            if (textView != null) {
                i11 = yl.a.f90864n;
                TextView textView2 = (TextView) na.b.a(view, i11);
                if (textView2 != null) {
                    return new c(view, imageView, textView, textView2);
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
        layoutInflater.inflate(yl.b.f90873c, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f93486a;
    }
}
