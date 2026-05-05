package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.e0;
import androidx.appcompat.widget.x0;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements k.a, View.OnClickListener, ActionMenuView.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    g f2972h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f2973i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f2974j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    e.b f2975k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private e0 f2976l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    b f2977m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2978n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f2979o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2980p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2981q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2982r;

    private class a extends e0 {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.e0
        public m0.e b() {
            b bVar = ActionMenuItemView.this.f2977m;
            if (bVar != null) {
                return bVar.a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.e0
        protected boolean c() {
            m0.e eVarB;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            e.b bVar = actionMenuItemView.f2975k;
            return bVar != null && bVar.b(actionMenuItemView.f2972h) && (eVarB = b()) != null && eVarB.a();
        }
    }

    public static abstract class b {
        public abstract m0.e a();
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    private boolean t() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i11 = configuration.screenWidthDp;
        int i12 = configuration.screenHeightDp;
        if (i11 < 480) {
            return (i11 >= 640 && i12 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    private void u() {
        boolean z11 = true;
        boolean z12 = !TextUtils.isEmpty(this.f2973i);
        if (this.f2974j != null && (!this.f2972h.B() || (!this.f2978n && !this.f2979o))) {
            z11 = false;
        }
        boolean z13 = z12 & z11;
        setText(z13 ? this.f2973i : null);
        CharSequence contentDescription = this.f2972h.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z13 ? null : this.f2972h.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f2972h.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            x0.a(this, z13 ? null : this.f2972h.getTitle());
        } else {
            x0.a(this, tooltipText);
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean a() {
        return s();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean b() {
        return s() && this.f2972h.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void c(g gVar, int i11) {
        this.f2972h = gVar;
        setIcon(gVar.getIcon());
        setTitle(gVar.i(this));
        setId(gVar.getItemId());
        setVisibility(gVar.isVisible() ? 0 : 8);
        setEnabled(gVar.isEnabled());
        if (gVar.hasSubMenu() && this.f2976l == null) {
            this.f2976l = new a();
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean d() {
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.f2972h;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        e.b bVar = this.f2975k;
        if (bVar != null) {
            bVar.b(this.f2972h);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f2978n = t();
        u();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int i11, int i12) {
        int i13;
        boolean zS = s();
        if (zS && (i13 = this.f2981q) >= 0) {
            super.setPadding(i13, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.f2980p) : this.f2980p;
        if (mode != 1073741824 && this.f2980p > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, WXVideoFileObject.FILE_SIZE_LIMIT), i12);
        }
        if (zS || this.f2974j == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f2974j.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        e0 e0Var;
        if (this.f2972h.hasSubMenu() && (e0Var = this.f2976l) != null && e0Var.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public boolean s() {
        return !TextUtils.isEmpty(getText());
    }

    public void setExpandedFormat(boolean z11) {
        if (this.f2979o != z11) {
            this.f2979o = z11;
            g gVar = this.f2972h;
            if (gVar != null) {
                gVar.c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f2974j = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i11 = this.f2982r;
            if (intrinsicWidth > i11) {
                intrinsicHeight = (int) (intrinsicHeight * (i11 / intrinsicWidth));
                intrinsicWidth = i11;
            }
            if (intrinsicHeight > i11) {
                intrinsicWidth = (int) (intrinsicWidth * (i11 / intrinsicHeight));
            } else {
                i11 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i11);
        }
        setCompoundDrawables(drawable, null, null, null);
        u();
    }

    public void setItemInvoker(e.b bVar) {
        this.f2975k = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i11, int i12, int i13, int i14) {
        this.f2981q = i11;
        super.setPadding(i11, i12, i13, i14);
    }

    public void setPopupCallback(b bVar) {
        this.f2977m = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f2973i = charSequence;
        u();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Resources resources = context.getResources();
        this.f2978n = t();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h0.j.f33358v, i11, 0);
        this.f2980p = typedArrayObtainStyledAttributes.getDimensionPixelSize(h0.j.f33363w, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f2982r = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f2981q = -1;
        setSaveEnabled(false);
    }

    public void setCheckable(boolean z11) {
    }

    public void setChecked(boolean z11) {
    }

    public void setShortcut(boolean z11, char c11) {
    }
}
