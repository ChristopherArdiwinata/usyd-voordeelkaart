package y;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: loaded from: classes.dex */
public final class g implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f88490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f88491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f88492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f88493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f88494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final View f88495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f88496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f88497h;

    public g(@NonNull RelativeLayout relativeLayout, @NonNull SwitchCompat switchCompat, @NonNull ImageView imageView, @NonNull SwitchCompat switchCompat2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull View view, @NonNull TextView textView3, @NonNull RelativeLayout relativeLayout2) {
        this.f88490a = relativeLayout;
        this.f88491b = switchCompat;
        this.f88492c = imageView;
        this.f88493d = switchCompat2;
        this.f88494e = textView;
        this.f88495f = view;
        this.f88496g = textView3;
        this.f88497h = relativeLayout2;
    }

    @NonNull
    public RelativeLayout a() {
        return this.f88490a;
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f88490a;
    }
}
