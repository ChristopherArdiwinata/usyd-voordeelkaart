package zl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: FullVoucherInformationFieldBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f93466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f93467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f93468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f93469d;

    private a(@NonNull LinearLayout linearLayout, @NonNull View view, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f93466a = linearLayout;
        this.f93467b = view;
        this.f93468c = textView;
        this.f93469d = textView2;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i11 = yl.a.f90855e;
        View viewA = na.b.a(view, i11);
        if (viewA != null) {
            i11 = yl.a.f90865o;
            TextView textView = (TextView) na.b.a(view, i11);
            if (textView != null) {
                i11 = yl.a.f90866p;
                TextView textView2 = (TextView) na.b.a(view, i11);
                if (textView2 != null) {
                    return new a((LinearLayout) view, viewA, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(yl.b.f90871a, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f93466a;
    }
}
