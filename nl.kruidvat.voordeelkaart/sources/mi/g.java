package mi;

import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import ch.GiftCardInputData;
import ch.GiftCardOutputData;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.adyen.threeds2.R;
import com.google.android.material.textfield.TextInputLayout;
import com.modiface.mfecommon.utils.h;
import f70.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import of.t;
import ol.i;
import rl.m;
import sf.b;
import x60.r;
import z30.l;

/* JADX INFO: compiled from: MealVoucherFRView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lmi/g;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "h", "(Landroid/content/Context;)V", "k", "n", "Lnf/b;", "delegate", "Lf70/o0;", "coroutineScope", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "()V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lhi/a;", "a", "Lhi/a;", "binding", "b", "Landroid/content/Context;", "Lbh/c;", "c", "Lbh/c;", "giftCardDelegate", "meal-voucher-fr_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g extends LinearLayout implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final hi.a binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private bh.c giftCardDelegate;

    /* JADX INFO: compiled from: MealVoucherFRView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lch/c;", "Ll30/j0;", "a", "(Lch/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements l<GiftCardInputData, j0> {
        a() {
            super(1);
        }

        public final void a(GiftCardInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.d(g.this.binding.f35287b.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(GiftCardInputData giftCardInputData) {
            a(giftCardInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MealVoucherFRView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lch/c;", "Ll30/j0;", "a", "(Lch/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements l<GiftCardInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f49886b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f49886b = str;
        }

        public final void a(GiftCardInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.e(this.f49886b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(GiftCardInputData giftCardInputData) {
            a(giftCardInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MealVoucherFRView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lch/c;", "Ll30/j0;", "a", "(Lch/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends u implements l<GiftCardInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f49887b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Editable editable) {
            super(1);
            this.f49887b = editable;
        }

        public final void a(GiftCardInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.f(this.f49887b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(GiftCardInputData giftCardInputData) {
            a(giftCardInputData);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void h(final Context localizedContext) {
        TextInputLayout textInputLayoutMealVoucherFRCardNumber = this.binding.f35290e;
        s.h(textInputLayoutMealVoucherFRCardNumber, "textInputLayoutMealVoucherFRCardNumber");
        m.i(textInputLayoutMealVoucherFRCardNumber, gi.g.f32503a, localizedContext);
        this.binding.f35287b.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: mi.e
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                g.i(this.f49879a, editable);
            }
        });
        this.binding.f35287b.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mi.f
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                g.j(this.f49880a, localizedContext, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(g this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        bh.c cVar = this$0.giftCardDelegate;
        if (cVar == null) {
            s.y("giftCardDelegate");
            cVar = null;
        }
        cVar.a(this$0.new a());
        TextInputLayout textInputLayoutMealVoucherFRCardNumber = this$0.binding.f35290e;
        s.h(textInputLayoutMealVoucherFRCardNumber, "textInputLayoutMealVoucherFRCardNumber");
        m.d(textInputLayoutMealVoucherFRCardNumber);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(g this$0, Context localizedContext, View view, boolean z11) {
        s.i(this$0, "this$0");
        s.i(localizedContext, "$localizedContext");
        bh.c cVar = this$0.giftCardDelegate;
        if (cVar == null) {
            s.y("giftCardDelegate");
            cVar = null;
        }
        t validation = cVar.b().b().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutMealVoucherFRCardNumber = this$0.binding.f35290e;
            s.h(textInputLayoutMealVoucherFRCardNumber, "textInputLayoutMealVoucherFRCardNumber");
            m.d(textInputLayoutMealVoucherFRCardNumber);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutMealVoucherFRCardNumber2 = this$0.binding.f35290e;
            s.h(textInputLayoutMealVoucherFRCardNumber2, "textInputLayoutMealVoucherFRCardNumber");
            String string = localizedContext.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            m.m(textInputLayoutMealVoucherFRCardNumber2, string);
        }
    }

    private final void k(final Context localizedContext) {
        TextInputLayout textInputLayoutMealVoucherFRExpiryDate = this.binding.f35291f;
        s.h(textInputLayoutMealVoucherFRExpiryDate, "textInputLayoutMealVoucherFRExpiryDate");
        m.i(textInputLayoutMealVoucherFRExpiryDate, gi.g.f32504b, localizedContext);
        this.binding.f35288c.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: mi.c
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                g.l(this.f49876a, editable);
            }
        });
        this.binding.f35288c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mi.d
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                g.m(this.f49877a, localizedContext, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(g this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        String rawValue = this$0.binding.f35288c.getRawValue();
        bh.c cVar = this$0.giftCardDelegate;
        if (cVar == null) {
            s.y("giftCardDelegate");
            cVar = null;
        }
        cVar.a(new b(rawValue));
        TextInputLayout textInputLayoutMealVoucherFRExpiryDate = this$0.binding.f35291f;
        s.h(textInputLayoutMealVoucherFRExpiryDate, "textInputLayoutMealVoucherFRExpiryDate");
        m.d(textInputLayoutMealVoucherFRExpiryDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(g this$0, Context localizedContext, View view, boolean z11) {
        s.i(this$0, "this$0");
        s.i(localizedContext, "$localizedContext");
        bh.c cVar = this$0.giftCardDelegate;
        if (cVar == null) {
            s.y("giftCardDelegate");
            cVar = null;
        }
        t validation = cVar.b().a().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutMealVoucherFRExpiryDate = this$0.binding.f35291f;
            s.h(textInputLayoutMealVoucherFRExpiryDate, "textInputLayoutMealVoucherFRExpiryDate");
            m.d(textInputLayoutMealVoucherFRExpiryDate);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutMealVoucherFRExpiryDate2 = this$0.binding.f35291f;
            s.h(textInputLayoutMealVoucherFRExpiryDate2, "textInputLayoutMealVoucherFRExpiryDate");
            String string = localizedContext.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            m.m(textInputLayoutMealVoucherFRExpiryDate2, string);
        }
    }

    private final void n(final Context localizedContext) {
        bh.c cVar = this.giftCardDelegate;
        if (cVar == null) {
            s.y("giftCardDelegate");
            cVar = null;
        }
        if (cVar.C()) {
            TextInputLayout textInputLayoutMealVoucherFRSecurityCode = this.binding.f35292g;
            s.h(textInputLayoutMealVoucherFRSecurityCode, "textInputLayoutMealVoucherFRSecurityCode");
            m.i(textInputLayoutMealVoucherFRSecurityCode, gi.g.f32505c, localizedContext);
            this.binding.f35289d.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: mi.a
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    g.o(this.f49873a, editable);
                }
            });
            this.binding.f35289d.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mi.b
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z11) {
                    g.r(this.f49874a, localizedContext, view, z11);
                }
            });
            return;
        }
        TextInputLayout textInputLayoutMealVoucherFRSecurityCode2 = this.binding.f35292g;
        s.h(textInputLayoutMealVoucherFRSecurityCode2, "textInputLayoutMealVoucherFRSecurityCode");
        textInputLayoutMealVoucherFRSecurityCode2.setVisibility(8);
        EditText editText = textInputLayoutMealVoucherFRSecurityCode2.getEditText();
        if (editText != null) {
            editText.setVisibility(8);
            editText.setFocusable(false);
            editText.setFocusableInTouchMode(false);
        }
        ViewGroup.LayoutParams layoutParams = this.binding.f35291f.getLayoutParams();
        s.g(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).setMarginEnd(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(g this$0, Editable editable) {
        s.i(this$0, "this$0");
        s.i(editable, "editable");
        bh.c cVar = this$0.giftCardDelegate;
        if (cVar == null) {
            s.y("giftCardDelegate");
            cVar = null;
        }
        cVar.a(new c(editable));
        TextInputLayout textInputLayoutMealVoucherFRSecurityCode = this$0.binding.f35292g;
        s.h(textInputLayoutMealVoucherFRSecurityCode, "textInputLayoutMealVoucherFRSecurityCode");
        m.d(textInputLayoutMealVoucherFRSecurityCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(g this$0, Context localizedContext, View view, boolean z11) {
        s.i(this$0, "this$0");
        s.i(localizedContext, "$localizedContext");
        bh.c cVar = this$0.giftCardDelegate;
        if (cVar == null) {
            s.y("giftCardDelegate");
            cVar = null;
        }
        t validation = cVar.b().c().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutMealVoucherFRSecurityCode = this$0.binding.f35292g;
            s.h(textInputLayoutMealVoucherFRSecurityCode, "textInputLayoutMealVoucherFRSecurityCode");
            m.d(textInputLayoutMealVoucherFRSecurityCode);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutMealVoucherFRSecurityCode2 = this$0.binding.f35292g;
            s.h(textInputLayoutMealVoucherFRSecurityCode2, "textInputLayoutMealVoucherFRSecurityCode");
            String string = localizedContext.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            m.m(textInputLayoutMealVoucherFRSecurityCode2, string);
        }
    }

    @Override // ol.i
    public void p() {
        boolean z11;
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        Context context = null;
        if (companion.a().b(aVar)) {
            String name = g.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "highlightValidationErrors", null);
        }
        bh.c cVar = this.giftCardDelegate;
        if (cVar == null) {
            s.y("giftCardDelegate");
            cVar = null;
        }
        GiftCardOutputData giftCardOutputDataB = cVar.b();
        t validation = giftCardOutputDataB.b().getValidation();
        if (validation instanceof t.Invalid) {
            this.binding.f35290e.requestFocus();
            TextInputLayout textInputLayoutMealVoucherFRCardNumber = this.binding.f35290e;
            s.h(textInputLayoutMealVoucherFRCardNumber, "textInputLayoutMealVoucherFRCardNumber");
            Context context2 = this.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
                context2 = null;
            }
            String string = context2.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            m.m(textInputLayoutMealVoucherFRCardNumber, string);
            z11 = true;
        } else {
            z11 = false;
        }
        t validation2 = giftCardOutputDataB.a().getValidation();
        if (validation2 instanceof t.Invalid) {
            if (!z11) {
                this.binding.f35291f.requestFocus();
            }
            TextInputLayout textInputLayoutMealVoucherFRExpiryDate = this.binding.f35291f;
            s.h(textInputLayoutMealVoucherFRExpiryDate, "textInputLayoutMealVoucherFRExpiryDate");
            Context context3 = this.localizedContext;
            if (context3 == null) {
                s.y("localizedContext");
                context3 = null;
            }
            String string2 = context3.getString(((t.Invalid) validation2).getReason());
            s.h(string2, "getString(...)");
            m.m(textInputLayoutMealVoucherFRExpiryDate, string2);
        }
        t validation3 = giftCardOutputDataB.c().getValidation();
        if (validation3 instanceof t.Invalid) {
            if (!z11) {
                this.binding.f35292g.requestFocus();
            }
            TextInputLayout textInputLayoutMealVoucherFRSecurityCode = this.binding.f35292g;
            s.h(textInputLayoutMealVoucherFRSecurityCode, "textInputLayoutMealVoucherFRSecurityCode");
            Context context4 = this.localizedContext;
            if (context4 == null) {
                s.y("localizedContext");
            } else {
                context = context4;
            }
            String string3 = context.getString(((t.Invalid) validation3).getReason());
            s.h(string3, "getString(...)");
            m.m(textInputLayoutMealVoucherFRSecurityCode, string3);
        }
    }

    @Override // ol.i
    public void q(nf.b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof bh.c)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        this.giftCardDelegate = (bh.c) delegate;
        this.localizedContext = localizedContext;
        h(localizedContext);
        k(localizedContext);
        n(localizedContext);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ g(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        hi.a aVarB = hi.a.b(LayoutInflater.from(context), this);
        s.h(aVarB, "inflate(...)");
        this.binding = aVarB;
        setOrientation(1);
        int dimension = (int) getResources().getDimension(kl.d.f44801b);
        setPadding(dimension, dimension, dimension, 0);
        if (Build.VERSION.SDK_INT >= 26) {
            aVarB.f35289d.setAutofillHints(new String[]{"giftCardPIN"});
        }
    }

    @Override // ol.i
    public View getView() {
        return this;
    }
}
