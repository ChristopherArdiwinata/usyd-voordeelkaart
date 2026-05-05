package md;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import ld.b;
import ld.c;

/* JADX INFO: compiled from: AwaitViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f49717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f49718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f49719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f49720d;

    private a(@NonNull View view, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f49717a = view;
        this.f49718b = imageView;
        this.f49719c = textView;
        this.f49720d = textView2;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i11 = b.f48030a;
        ImageView imageView = (ImageView) na.b.a(view, i11);
        if (imageView != null) {
            i11 = b.f48031b;
            TextView textView = (TextView) na.b.a(view, i11);
            if (textView != null) {
                i11 = b.f48032c;
                TextView textView2 = (TextView) na.b.a(view, i11);
                if (textView2 != null) {
                    return new a(view, imageView, textView, textView2);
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
        layoutInflater.inflate(c.f48033a, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f49717a;
    }
}
