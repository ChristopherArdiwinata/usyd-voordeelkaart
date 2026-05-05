package y;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: loaded from: classes.dex */
public final class d implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f88464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f88465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f88466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f88467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f88468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f88469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f88470g;

    public d(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull SwitchCompat switchCompat, @NonNull TextView textView, @NonNull View view, @NonNull TextView textView2, @NonNull RelativeLayout relativeLayout2) {
        this.f88464a = relativeLayout;
        this.f88465b = imageView;
        this.f88466c = switchCompat;
        this.f88467d = textView;
        this.f88468e = view;
        this.f88469f = textView2;
        this.f88470g = relativeLayout2;
    }

    @NonNull
    public static d b(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewFindViewById;
        View viewInflate = layoutInflater.inflate(ry.e.f66666l, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        int i11 = ry.d.V1;
        ImageView imageView = (ImageView) viewInflate.findViewById(i11);
        if (imageView != null) {
            i11 = ry.d.F4;
            SwitchCompat switchCompat = (SwitchCompat) viewInflate.findViewById(i11);
            if (switchCompat != null) {
                i11 = ry.d.f66614u6;
                TextView textView = (TextView) viewInflate.findViewById(i11);
                if (textView != null && (viewFindViewById = viewInflate.findViewById((i11 = ry.d.G6))) != null) {
                    i11 = ry.d.O6;
                    TextView textView2 = (TextView) viewInflate.findViewById(i11);
                    if (textView2 != null) {
                        i11 = ry.d.P6;
                        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(i11);
                        if (relativeLayout != null) {
                            return new d((RelativeLayout) viewInflate, imageView, switchCompat, textView, viewFindViewById, textView2, relativeLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
    }

    @NonNull
    public RelativeLayout a() {
        return this.f88464a;
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f88464a;
    }
}
