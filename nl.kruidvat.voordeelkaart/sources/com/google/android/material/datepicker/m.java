package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.b0;
import androidx.fragment.app.p0;
import com.google.android.material.datepicker.a;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.z;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: MaterialDatePicker.java */
/* JADX INFO: loaded from: classes4.dex */
public class m<S> extends androidx.fragment.app.o {
    static final Object Q = "CONFIRM_BUTTON_TAG";
    static final Object X = "CANCEL_BUTTON_TAG";
    static final Object Y = "TOGGLE_BUTTON_TAG";
    private int A;
    private CharSequence B;
    private TextView C;
    private TextView D;
    private CheckableImageButton E;
    private qs.h F;
    private Button H;
    private boolean L;
    private CharSequence M;
    private CharSequence N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashSet<n<? super S>> f17601a = new LinkedHashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashSet<View.OnClickListener> f17602b = new LinkedHashSet<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinkedHashSet<DialogInterface.OnCancelListener> f17603c = new LinkedHashSet<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinkedHashSet<DialogInterface.OnDismissListener> f17604d = new LinkedHashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d<S> f17606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private t<S> f17607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.material.datepicker.a f17608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g f17609i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private i<S> f17610j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f17611k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private CharSequence f17612l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f17613m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f17614n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f17615o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f17616p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f17617q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f17618r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f17619x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CharSequence f17620y;

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    class a implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f17621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f17622b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f17623c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f17624d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f17625e;

        a(int i11, View view, int i12, int i13, int i14) {
            this.f17621a = i11;
            this.f17622b = view;
            this.f17623c = i12;
            this.f17624d = i13;
            this.f17625e = i14;
        }

        @Override // androidx.core.view.b0
        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            e7.d dVarF = windowInsetsCompat.f(WindowInsetsCompat.p.i());
            if (this.f17621a >= 0) {
                this.f17622b.getLayoutParams().height = this.f17621a + dVarF.f25007b;
                View view2 = this.f17622b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f17622b;
            view3.setPadding(this.f17623c + dVarF.f25006a, this.f17624d + dVarF.f25007b, this.f17625e + dVarF.f25008c, view3.getPaddingBottom());
            return windowInsetsCompat;
        }
    }

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    class b extends s<S> {
        b() {
        }

        @Override // com.google.android.material.datepicker.s
        public void a(S s11) {
            m mVar = m.this;
            mVar.N(mVar.B());
            m.this.H.setEnabled(m.this.y().T());
        }
    }

    private String A() {
        return y().p(requireContext());
    }

    private static int C(@NonNull Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(xr.e.X);
        int i11 = p.s().f17635d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(xr.e.Z) * i11) + ((i11 - 1) * resources.getDimensionPixelOffset(xr.e.f87881c0));
    }

    private int E(Context context) {
        int i11 = this.f17605e;
        return i11 != 0 ? i11 : y().r(context);
    }

    private void F(Context context) {
        this.E.setTag(Y);
        this.E.setImageDrawable(w(context));
        this.E.setChecked(this.f17614n != 0);
        ViewCompat.j0(this.E, null);
        P(this.E);
        this.E.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m.t(this.f17600a, view);
            }
        });
    }

    static boolean G(@NonNull Context context) {
        return L(context, R.attr.windowFullscreen);
    }

    private boolean H() {
        return getResources().getConfiguration().orientation == 2;
    }

    static boolean I(@NonNull Context context) {
        return L(context, xr.c.W);
    }

    static boolean L(@NonNull Context context, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(ns.b.f(context, xr.c.f87865z, i.class.getCanonicalName()), new int[]{i11});
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z11;
    }

    private void M() {
        int iE = E(requireContext());
        o oVarN = i.N(y(), iE, this.f17608h, this.f17609i);
        this.f17610j = oVarN;
        if (this.f17614n == 1) {
            oVarN = o.v(y(), iE, this.f17608h);
        }
        this.f17607g = oVarN;
        O();
        N(B());
        p0 p0VarQ = getChildFragmentManager().q();
        p0VarQ.o(xr.g.f87973z, this.f17607g);
        p0VarQ.j();
        this.f17607g.t(new b());
    }

    private void O() {
        this.C.setText((this.f17614n == 1 && H()) ? this.N : this.M);
    }

    private void P(@NonNull CheckableImageButton checkableImageButton) {
        this.E.setContentDescription(this.f17614n == 1 ? checkableImageButton.getContext().getString(xr.j.f88019r) : checkableImageButton.getContext().getString(xr.j.f88021t));
    }

    public static /* synthetic */ void t(m mVar, View view) {
        mVar.H.setEnabled(mVar.y().T());
        mVar.E.toggle();
        mVar.f17614n = mVar.f17614n == 1 ? 0 : 1;
        mVar.P(mVar.E);
        mVar.M();
    }

    @NonNull
    private static Drawable w(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, i0.a.b(context, xr.f.f87926e));
        stateListDrawable.addState(new int[0], i0.a.b(context, xr.f.f87927f));
        return stateListDrawable;
    }

    private void x(Window window) {
        if (this.L) {
            return;
        }
        View viewFindViewById = requireView().findViewById(xr.g.f87950i);
        com.google.android.material.internal.e.a(window, true, z.h(viewFindViewById), null);
        int paddingTop = viewFindViewById.getPaddingTop();
        ViewCompat.u0(viewFindViewById, new a(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingLeft(), paddingTop, viewFindViewById.getPaddingRight()));
        this.L = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d<S> y() {
        if (this.f17606f == null) {
            this.f17606f = (d) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f17606f;
    }

    private static CharSequence z(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), "\n");
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    public String B() {
        return y().F(getContext());
    }

    public final S D() {
        return y().W();
    }

    public void J(@NonNull View view) {
        Iterator<View.OnClickListener> it = this.f17602b.iterator();
        while (it.hasNext()) {
            it.next().onClick(view);
        }
        dismiss();
    }

    public void K(@NonNull View view) {
        Iterator<n<? super S>> it = this.f17601a.iterator();
        while (it.hasNext()) {
            it.next().a(D());
        }
        dismiss();
    }

    void N(String str) {
        this.D.setContentDescription(A());
        this.D.setText(str);
    }

    @Override // androidx.fragment.app.o, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f17603c.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f17605e = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f17606f = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f17608h = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f17609i = (g) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f17611k = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f17612l = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f17614n = bundle.getInt("INPUT_MODE_KEY");
        this.f17615o = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f17616p = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f17617q = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f17618r = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f17619x = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f17620y = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.A = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.B = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f17612l;
        if (text == null) {
            text = requireContext().getResources().getText(this.f17611k);
        }
        this.M = text;
        this.N = z(text);
    }

    @Override // androidx.fragment.app.o
    @NonNull
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), E(requireContext()));
        Context context = dialog.getContext();
        this.f17613m = G(context);
        int i11 = xr.c.f87865z;
        int i12 = xr.k.f88050x;
        this.F = new qs.h(context, null, i11, i12);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, xr.l.H3, i11, i12);
        int color = typedArrayObtainStyledAttributes.getColor(xr.l.I3, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.F.W(context);
        this.F.i0(ColorStateList.valueOf(color));
        this.F.h0(dialog.getWindow().getDecorView().getElevation());
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f17613m ? xr.i.f87999w : xr.i.f87998v, viewGroup);
        Context context = viewInflate.getContext();
        g gVar = this.f17609i;
        if (gVar != null) {
            gVar.u(context);
        }
        if (this.f17613m) {
            viewInflate.findViewById(xr.g.f87973z).setLayoutParams(new LinearLayout.LayoutParams(C(context), -2));
        } else {
            viewInflate.findViewById(xr.g.A).setLayoutParams(new LinearLayout.LayoutParams(C(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(xr.g.G);
        this.D = textView;
        textView.setAccessibilityLiveRegion(1);
        this.E = (CheckableImageButton) viewInflate.findViewById(xr.g.H);
        this.C = (TextView) viewInflate.findViewById(xr.g.I);
        F(context);
        this.H = (Button) viewInflate.findViewById(xr.g.f87940d);
        if (y().T()) {
            this.H.setEnabled(true);
        } else {
            this.H.setEnabled(false);
        }
        this.H.setTag(Q);
        CharSequence charSequence = this.f17616p;
        if (charSequence != null) {
            this.H.setText(charSequence);
        } else {
            int i11 = this.f17615o;
            if (i11 != 0) {
                this.H.setText(i11);
            }
        }
        CharSequence charSequence2 = this.f17618r;
        if (charSequence2 != null) {
            this.H.setContentDescription(charSequence2);
        } else if (this.f17617q != 0) {
            this.H.setContentDescription(getContext().getResources().getText(this.f17617q));
        }
        this.H.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f17598a.K(view);
            }
        });
        Button button = (Button) viewInflate.findViewById(xr.g.f87934a);
        button.setTag(X);
        CharSequence charSequence3 = this.f17620y;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i12 = this.f17619x;
            if (i12 != 0) {
                button.setText(i12);
            }
        }
        CharSequence charSequence4 = this.B;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.A != 0) {
            button.setContentDescription(getContext().getResources().getText(this.A));
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f17599a.J(view);
            }
        });
        return viewInflate;
    }

    @Override // androidx.fragment.app.o, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NonNull DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f17604d.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f17605e);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f17606f);
        a.b bVar = new a.b(this.f17608h);
        i<S> iVar = this.f17610j;
        p pVarI = iVar == null ? null : iVar.I();
        if (pVarI != null) {
            bVar.b(pVarI.f17637f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f17609i);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f17611k);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f17612l);
        bundle.putInt("INPUT_MODE_KEY", this.f17614n);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f17615o);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f17616p);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f17617q);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f17618r);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f17619x);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f17620y);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.A);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.B);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f17613m) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.F);
            x(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(xr.e.f87879b0);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.F, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new hs.a(requireDialog(), rect));
        }
        M();
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onStop() {
        this.f17607g.u();
        super.onStop();
    }
}
