package y;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: loaded from: classes.dex */
public final class e implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f88471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f88472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f88473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f88474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f88475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f88476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f88477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final View f88478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f88479i;

    public e(@NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull RelativeLayout relativeLayout, @NonNull SwitchCompat switchCompat, @NonNull TextView textView2, @NonNull FrameLayout frameLayout2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull SwitchCompat switchCompat2, @NonNull View view, @NonNull TextView textView4) {
        this.f88471a = frameLayout;
        this.f88472b = textView;
        this.f88473c = relativeLayout;
        this.f88474d = switchCompat;
        this.f88475e = textView2;
        this.f88476f = textView3;
        this.f88477g = switchCompat2;
        this.f88478h = view;
        this.f88479i = textView4;
    }

    @NonNull
    public FrameLayout a() {
        return this.f88471a;
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f88471a;
    }
}
