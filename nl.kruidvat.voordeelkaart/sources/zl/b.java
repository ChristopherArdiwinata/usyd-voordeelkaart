package zl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: FullVoucherViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f93470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final MaterialButton f93471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final MaterialButton f93472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final MaterialButton f93473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RoundCornerImageView f93474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Flow f93475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f93476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final View f93477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RecyclerView f93478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final Space f93479j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final Space f93480k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final TextView f93481l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    public final TextView f93482m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    public final TextView f93483n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f93484o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f93485p;

    private b(@NonNull View view, @NonNull MaterialButton materialButton, @NonNull MaterialButton materialButton2, @NonNull MaterialButton materialButton3, @NonNull RoundCornerImageView roundCornerImageView, @NonNull Flow flow, @NonNull View view2, @NonNull View view3, @NonNull RecyclerView recyclerView, @NonNull Space space, @NonNull Space space2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.f93470a = view;
        this.f93471b = materialButton;
        this.f93472c = materialButton2;
        this.f93473d = materialButton3;
        this.f93474e = roundCornerImageView;
        this.f93475f = flow;
        this.f93476g = view2;
        this.f93477h = view3;
        this.f93478i = recyclerView;
        this.f93479j = space;
        this.f93480k = space2;
        this.f93481l = textView;
        this.f93482m = textView2;
        this.f93483n = textView3;
        this.f93484o = textView4;
        this.f93485p = textView5;
    }

    @NonNull
    public static b a(@NonNull View view) {
        View viewA;
        View viewA2;
        int i11 = yl.a.f90851a;
        MaterialButton materialButton = (MaterialButton) na.b.a(view, i11);
        if (materialButton != null) {
            i11 = yl.a.f90852b;
            MaterialButton materialButton2 = (MaterialButton) na.b.a(view, i11);
            if (materialButton2 != null) {
                i11 = yl.a.f90853c;
                MaterialButton materialButton3 = (MaterialButton) na.b.a(view, i11);
                if (materialButton3 != null) {
                    i11 = yl.a.f90854d;
                    RoundCornerImageView roundCornerImageView = (RoundCornerImageView) na.b.a(view, i11);
                    if (roundCornerImageView != null) {
                        i11 = yl.a.f90856f;
                        Flow flow = (Flow) na.b.a(view, i11);
                        if (flow != null && (viewA = na.b.a(view, (i11 = yl.a.f90857g))) != null && (viewA2 = na.b.a(view, (i11 = yl.a.f90858h))) != null) {
                            i11 = yl.a.f90859i;
                            RecyclerView recyclerView = (RecyclerView) na.b.a(view, i11);
                            if (recyclerView != null) {
                                i11 = yl.a.f90860j;
                                Space space = (Space) na.b.a(view, i11);
                                if (space != null) {
                                    i11 = yl.a.f90861k;
                                    Space space2 = (Space) na.b.a(view, i11);
                                    if (space2 != null) {
                                        i11 = yl.a.f90862l;
                                        TextView textView = (TextView) na.b.a(view, i11);
                                        if (textView != null) {
                                            i11 = yl.a.f90867q;
                                            TextView textView2 = (TextView) na.b.a(view, i11);
                                            if (textView2 != null) {
                                                i11 = yl.a.f90868r;
                                                TextView textView3 = (TextView) na.b.a(view, i11);
                                                if (textView3 != null) {
                                                    i11 = yl.a.f90869s;
                                                    TextView textView4 = (TextView) na.b.a(view, i11);
                                                    if (textView4 != null) {
                                                        i11 = yl.a.f90870t;
                                                        TextView textView5 = (TextView) na.b.a(view, i11);
                                                        if (textView5 != null) {
                                                            return new b(view, materialButton, materialButton2, materialButton3, roundCornerImageView, flow, viewA, viewA2, recyclerView, space, space2, textView, textView2, textView3, textView4, textView5);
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
    public static b b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(yl.b.f90872b, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f93470a;
    }
}
