package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.s0;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements k.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f2987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f2988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RadioButton f2989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f2990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CheckBox f2991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f2992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f2993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f2994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinearLayout f2995i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f2996j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2997k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f2998l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2999m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Drawable f3000n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f3001o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LayoutInflater f3002p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f3003q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h0.a.H);
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i11) {
        LinearLayout linearLayout = this.f2995i;
        if (linearLayout != null) {
            linearLayout.addView(view, i11);
        } else {
            addView(view, i11);
        }
    }

    private void e() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(h0.g.f33213h, (ViewGroup) this, false);
        this.f2991e = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(h0.g.f33214i, (ViewGroup) this, false);
        this.f2988b = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(h0.g.f33216k, (ViewGroup) this, false);
        this.f2989c = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f3002p == null) {
            this.f3002p = LayoutInflater.from(getContext());
        }
        return this.f3002p;
    }

    private void setSubMenuArrowVisible(boolean z11) {
        ImageView imageView = this.f2993g;
        if (imageView != null) {
            imageView.setVisibility(z11 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f2994h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2994h.getLayoutParams();
        rect.top += this.f2994h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void c(g gVar, int i11) {
        this.f2987a = gVar;
        setVisibility(gVar.isVisible() ? 0 : 8);
        setTitle(gVar.i(this));
        setCheckable(gVar.isCheckable());
        setShortcut(gVar.A(), gVar.g());
        setIcon(gVar.getIcon());
        setEnabled(gVar.isEnabled());
        setSubMenuArrowVisible(gVar.hasSubMenu());
        setContentDescription(gVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.f2987a;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f2996j);
        TextView textView = (TextView) findViewById(h0.f.M);
        this.f2990d = textView;
        int i11 = this.f2997k;
        if (i11 != -1) {
            textView.setTextAppearance(this.f2998l, i11);
        }
        this.f2992f = (TextView) findViewById(h0.f.F);
        ImageView imageView = (ImageView) findViewById(h0.f.I);
        this.f2993g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f3000n);
        }
        this.f2994h = (ImageView) findViewById(h0.f.f33197r);
        this.f2995i = (LinearLayout) findViewById(h0.f.f33191l);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        if (this.f2988b != null && this.f2999m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f2988b.getLayoutParams();
            int i13 = layoutParams.height;
            if (i13 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i13;
            }
        }
        super.onMeasure(i11, i12);
    }

    public void setCheckable(boolean z11) {
        CompoundButton compoundButton;
        View view;
        if (!z11 && this.f2989c == null && this.f2991e == null) {
            return;
        }
        if (this.f2987a.m()) {
            if (this.f2989c == null) {
                g();
            }
            compoundButton = this.f2989c;
            view = this.f2991e;
        } else {
            if (this.f2991e == null) {
                e();
            }
            compoundButton = this.f2991e;
            view = this.f2989c;
        }
        if (z11) {
            compoundButton.setChecked(this.f2987a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f2991e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f2989c;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z11) {
        CompoundButton compoundButton;
        if (this.f2987a.m()) {
            if (this.f2989c == null) {
                g();
            }
            compoundButton = this.f2989c;
        } else {
            if (this.f2991e == null) {
                e();
            }
            compoundButton = this.f2991e;
        }
        compoundButton.setChecked(z11);
    }

    public void setForceShowIcon(boolean z11) {
        this.f3003q = z11;
        this.f2999m = z11;
    }

    public void setGroupDividerEnabled(boolean z11) {
        ImageView imageView = this.f2994h;
        if (imageView != null) {
            imageView.setVisibility((this.f3001o || !z11) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z11 = this.f2987a.z() || this.f3003q;
        if (z11 || this.f2999m) {
            ImageView imageView = this.f2988b;
            if (imageView == null && drawable == null && !this.f2999m) {
                return;
            }
            if (imageView == null) {
                f();
            }
            if (drawable == null && !this.f2999m) {
                this.f2988b.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f2988b;
            if (!z11) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f2988b.getVisibility() != 0) {
                this.f2988b.setVisibility(0);
            }
        }
    }

    public void setShortcut(boolean z11, char c11) {
        int i11 = (z11 && this.f2987a.A()) ? 0 : 8;
        if (i11 == 0) {
            this.f2992f.setText(this.f2987a.h());
        }
        if (this.f2992f.getVisibility() != i11) {
            this.f2992f.setVisibility(i11);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f2990d.getVisibility() != 8) {
                this.f2990d.setVisibility(8);
            }
        } else {
            this.f2990d.setText(charSequence);
            if (this.f2990d.getVisibility() != 0) {
                this.f2990d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet);
        s0 s0VarV = s0.v(getContext(), attributeSet, h0.j.f33256b2, i11, 0);
        this.f2996j = s0VarV.g(h0.j.f33268d2);
        this.f2997k = s0VarV.n(h0.j.f33262c2, -1);
        this.f2999m = s0VarV.a(h0.j.f33274e2, false);
        this.f2998l = context;
        this.f3000n = s0VarV.g(h0.j.f33280f2);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, h0.a.E, 0);
        this.f3001o = typedArrayObtainStyledAttributes.hasValue(0);
        s0VarV.x();
        typedArrayObtainStyledAttributes.recycle();
    }
}
