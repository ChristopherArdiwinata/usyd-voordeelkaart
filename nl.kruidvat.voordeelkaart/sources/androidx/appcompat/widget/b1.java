package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.adjust.sdk.network.ErrorCodes;

/* JADX INFO: compiled from: TooltipPopup.java */
/* JADX INFO: loaded from: classes.dex */
class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f3470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TextView f3471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WindowManager.LayoutParams f3472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f3473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f3474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f3475g;

    b1(@NonNull Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f3472d = layoutParams;
        this.f3473e = new Rect();
        this.f3474f = new int[2];
        this.f3475g = new int[2];
        this.f3469a = context;
        View viewInflate = LayoutInflater.from(context).inflate(h0.g.f33224s, (ViewGroup) null);
        this.f3470b = viewInflate;
        this.f3471c = (TextView) viewInflate.findViewById(h0.f.f33198s);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = ErrorCodes.UNSUPPORTED_ENCODING_EXCEPTION;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = h0.i.f33240a;
        layoutParams.flags = 24;
    }

    private void a(View view, int i11, int i12, boolean z11, WindowManager.LayoutParams layoutParams) {
        int height;
        int i13;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f3469a.getResources().getDimensionPixelOffset(h0.d.f33151m);
        if (view.getWidth() < dimensionPixelOffset) {
            i11 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f3469a.getResources().getDimensionPixelOffset(h0.d.f33150l);
            height = i12 + dimensionPixelOffset2;
            i13 = i12 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i13 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f3469a.getResources().getDimensionPixelOffset(z11 ? h0.d.f33153o : h0.d.f33152n);
        View viewB = b(view);
        if (viewB == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        viewB.getWindowVisibleDisplayFrame(this.f3473e);
        Rect rect = this.f3473e;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.f3469a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f3473e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        viewB.getLocationOnScreen(this.f3475g);
        view.getLocationOnScreen(this.f3474f);
        int[] iArr = this.f3474f;
        int i14 = iArr[0];
        int[] iArr2 = this.f3475g;
        int i15 = i14 - iArr2[0];
        iArr[0] = i15;
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (i15 + i11) - (viewB.getWidth() / 2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f3470b.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredHeight = this.f3470b.getMeasuredHeight();
        int i16 = this.f3474f[1];
        int i17 = ((i13 + i16) - dimensionPixelOffset3) - measuredHeight;
        int i18 = i16 + height + dimensionPixelOffset3;
        if (z11) {
            if (i17 >= 0) {
                layoutParams.y = i17;
                return;
            } else {
                layoutParams.y = i18;
                return;
            }
        }
        if (measuredHeight + i18 <= this.f3473e.height()) {
            layoutParams.y = i18;
        } else {
            layoutParams.y = i17;
        }
    }

    private static View b(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if (!(layoutParams instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams).type != 2) {
            for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    return ((Activity) context).getWindow().getDecorView();
                }
            }
        }
        return rootView;
    }

    void c() {
        if (d()) {
            ((WindowManager) this.f3469a.getSystemService("window")).removeView(this.f3470b);
        }
    }

    boolean d() {
        return this.f3470b.getParent() != null;
    }

    void e(View view, int i11, int i12, boolean z11, CharSequence charSequence) {
        if (d()) {
            c();
        }
        this.f3471c.setText(charSequence);
        a(view, i11, i12, z11, this.f3472d);
        ((WindowManager) this.f3469a.getSystemService("window")).addView(this.f3470b, this.f3472d);
    }
}
