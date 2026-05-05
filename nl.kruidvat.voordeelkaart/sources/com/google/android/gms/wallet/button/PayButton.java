package com.google.android.gms.wallet.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.l;
import com.google.android.gms.wallet.button.ButtonOptions;
import tr.n;
import tr.o;
import tr.p;
import tr.q;
import tr.r;
import tr.s;
import ur.e;
import ur.f;
import ur.g;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class PayButton extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View.OnClickListener f16996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ButtonOptions.a f16997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f16998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f16999d;

    public PayButton(@NonNull Context context) {
        this(context, null);
    }

    private final void b(ButtonOptions buttonOptions) {
        Drawable rippleDrawable;
        removeAllViews();
        f fVar = new f(new ContextThemeWrapper(getContext(), buttonOptions.g() == 2 ? r.f74149b : r.f74148a), null);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(fVar.getContext()).inflate(p.f74137a, (ViewGroup) fVar, true).findViewById(o.f74136a);
        Context context = fVar.getContext();
        int iW = buttonOptions.w();
        GradientDrawable gradientDrawable = (GradientDrawable) g.a(context, n.f74133a).mutate();
        float f11 = iW;
        gradientDrawable.setCornerRadius(f11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().data, new int[]{n.f74134b});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(color);
        if (l.b()) {
            rippleDrawable = new RippleDrawable(colorStateListValueOf, gradientDrawable, null);
        } else {
            GradientDrawable gradientDrawable2 = (GradientDrawable) g.a(context, n.f74135c).mutate();
            gradientDrawable2.setCornerRadius(f11);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, layerDrawable);
            stateListDrawable.addState(new int[0], gradientDrawable);
            rippleDrawable = stateListDrawable;
        }
        linearLayout.setBackground(rippleDrawable);
        fVar.setContentDescription(fVar.getContext().getString(q.f74147a));
        this.f16998c = fVar;
        addView(fVar);
        this.f16998c.setOnClickListener(this);
    }

    public void a(@NonNull ButtonOptions buttonOptions) {
        ButtonOptions.a aVar = this.f16997b;
        if (buttonOptions.i() != 0) {
            ButtonOptions.this.f16990a = buttonOptions.i();
        }
        if (buttonOptions.g() != 0) {
            ButtonOptions.this.f16991b = buttonOptions.g();
        }
        if (buttonOptions.f16994e) {
            aVar.e(buttonOptions.w());
        }
        if (buttonOptions.f() != null) {
            ButtonOptions.this.f16993d = buttonOptions.f();
        }
        if (isInEditMode()) {
            b(this.f16997b.a());
            return;
        }
        removeAllViews();
        ButtonOptions buttonOptionsA = this.f16997b.a();
        if (com.google.android.gms.common.a.n().h(getContext(), 232100000) != 0) {
            b(buttonOptionsA);
            Log.e("PayButton", "Failed to create latest buttonView: Google Play Services version is outdated.");
        } else {
            if (TextUtils.isEmpty(buttonOptionsA.f())) {
                Log.e("PayButton", "Failed to create buttonView: allowedPaymentMethods cannot be empty.");
                return;
            }
            View viewA = e.a((Context) kq.q.l(getContext()), buttonOptionsA);
            this.f16998c = viewA;
            if (viewA == null) {
                Log.e("PayButton", "Failed to create buttonView");
            } else {
                addView(viewA);
                this.f16998c.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NonNull View view) {
        View.OnClickListener onClickListener = this.f16996a;
        if (onClickListener == null || view != this.f16998c) {
            return;
        }
        onClickListener.onClick(this);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f16996a = onClickListener;
    }

    public PayButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PayButton(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        ButtonOptions.a aVarY = ButtonOptions.y();
        this.f16997b = aVarY;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.f74151b);
        int i12 = typedArrayObtainStyledAttributes.getInt(s.f74152c, 1);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 100.0f, Resources.getSystem().getDisplayMetrics());
        int i13 = s.f74153d;
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(i13, iApplyDimension);
        ButtonOptions buttonOptions = ButtonOptions.this;
        buttonOptions.f16991b = i12;
        buttonOptions.f16992c = dimensionPixelSize;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            ButtonOptions.this.f16994e = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        aVarY.d(1);
        this.f16999d = new e();
        if (isInEditMode()) {
            b(this.f16997b.a());
        }
    }
}
