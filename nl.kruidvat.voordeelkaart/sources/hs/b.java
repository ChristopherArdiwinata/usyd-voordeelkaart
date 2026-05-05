package hs;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.appcompat.app.b;
import qs.h;
import xr.k;
import xr.l;

/* JADX INFO: compiled from: MaterialAlertDialogBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
public class b extends b.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f35696e = h0.a.f33118o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f35697f = k.f88027a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f35698g = xr.c.f87861v;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f35699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final Rect f35700d;

    public b(@NonNull Context context) {
        this(context, 0);
    }

    private static Context t(@NonNull Context context) {
        int iU = u(context);
        Context contextD = ts.a.d(context, null, f35696e, f35697f);
        return iU == 0 ? contextD : new androidx.appcompat.view.c(contextD, iU);
    }

    private static int u(@NonNull Context context) {
        TypedValue typedValueA = ns.b.a(context, f35698g);
        if (typedValueA == null) {
            return 0;
        }
        return typedValueA.data;
    }

    private static int v(@NonNull Context context, int i11) {
        return i11 == 0 ? u(context) : i11;
    }

    @Override // androidx.appcompat.app.b.a
    @NonNull
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b g(Drawable drawable) {
        return (b) super.g(drawable);
    }

    @Override // androidx.appcompat.app.b.a
    @NonNull
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b h(int i11) {
        return (b) super.h(i11);
    }

    @Override // androidx.appcompat.app.b.a
    @NonNull
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public b i(CharSequence charSequence) {
        return (b) super.i(charSequence);
    }

    @Override // androidx.appcompat.app.b.a
    @NonNull
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public b j(int i11, DialogInterface.OnClickListener onClickListener) {
        return (b) super.j(i11, onClickListener);
    }

    @Override // androidx.appcompat.app.b.a
    @NonNull
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public b k(DialogInterface.OnDismissListener onDismissListener) {
        return (b) super.k(onDismissListener);
    }

    @Override // androidx.appcompat.app.b.a
    @NonNull
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public b l(DialogInterface.OnKeyListener onKeyListener) {
        return (b) super.l(onKeyListener);
    }

    @Override // androidx.appcompat.app.b.a
    @NonNull
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public b m(int i11, DialogInterface.OnClickListener onClickListener) {
        return (b) super.m(i11, onClickListener);
    }

    @Override // androidx.appcompat.app.b.a
    @NonNull
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public b n(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (b) super.n(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.b.a
    @NonNull
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public b o(ListAdapter listAdapter, int i11, DialogInterface.OnClickListener onClickListener) {
        return (b) super.o(listAdapter, i11, onClickListener);
    }

    @Override // androidx.appcompat.app.b.a
    @NonNull
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public b p(int i11) {
        return (b) super.p(i11);
    }

    @Override // androidx.appcompat.app.b.a
    @NonNull
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public b q(CharSequence charSequence) {
        return (b) super.q(charSequence);
    }

    @Override // androidx.appcompat.app.b.a
    @NonNull
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public b r(View view) {
        return (b) super.r(view);
    }

    @Override // androidx.appcompat.app.b.a
    @NonNull
    public androidx.appcompat.app.b a() {
        androidx.appcompat.app.b bVarA = super.a();
        Window window = bVarA.getWindow();
        View decorView = window.getDecorView();
        Drawable drawable = this.f35699c;
        if (drawable instanceof h) {
            ((h) drawable).h0(decorView.getElevation());
        }
        window.setBackgroundDrawable(c.b(this.f35699c, this.f35700d));
        decorView.setOnTouchListener(new a(bVarA, this.f35700d));
        return bVarA;
    }

    @Override // androidx.appcompat.app.b.a
    @NonNull
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public b c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        return (b) super.c(listAdapter, onClickListener);
    }

    @Override // androidx.appcompat.app.b.a
    @NonNull
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public b d(boolean z11) {
        return (b) super.d(z11);
    }

    @Override // androidx.appcompat.app.b.a
    @NonNull
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public b e(View view) {
        return (b) super.e(view);
    }

    @Override // androidx.appcompat.app.b.a
    @NonNull
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public b f(int i11) {
        return (b) super.f(i11);
    }

    public b(@NonNull Context context, int i11) {
        super(t(context), v(context, i11));
        Context contextB = b();
        Resources.Theme theme = contextB.getTheme();
        int i12 = f35696e;
        int i13 = f35697f;
        this.f35700d = c.a(contextB, i12, i13);
        int iC = gs.a.c(contextB, xr.c.f87848k, getClass().getCanonicalName());
        TypedArray typedArrayObtainStyledAttributes = contextB.obtainStyledAttributes(null, l.I2, i12, i13);
        int color = typedArrayObtainStyledAttributes.getColor(l.N2, iC);
        typedArrayObtainStyledAttributes.recycle();
        h hVar = new h(contextB, null, i12, i13);
        hVar.W(contextB);
        hVar.i0(ColorStateList.valueOf(color));
        if (Build.VERSION.SDK_INT >= 28) {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(R.attr.dialogCornerRadius, typedValue, true);
            float dimension = typedValue.getDimension(b().getResources().getDisplayMetrics());
            if (typedValue.type == 5 && dimension >= 0.0f) {
                hVar.e0(dimension);
            }
        }
        this.f35699c = hVar;
    }
}
