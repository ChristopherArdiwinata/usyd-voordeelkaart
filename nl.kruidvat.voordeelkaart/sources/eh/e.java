package eh;

import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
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
import xg.j;
import z30.l;

/* JADX INFO: compiled from: GiftCardView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Leh/e;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "f", "(Landroid/content/Context;)V", "i", "Lnf/b;", "delegate", "Lf70/o0;", "coroutineScope", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "()V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lyg/a;", "a", "Lyg/a;", "binding", "b", "Landroid/content/Context;", "Lbh/c;", "c", "Lbh/c;", "giftCardDelegate", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e extends LinearLayout implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final yg.a binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private bh.c giftCardDelegate;

    /* JADX INFO: compiled from: GiftCardView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lch/c;", "Ll30/j0;", "a", "(Lch/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements l<GiftCardInputData, j0> {
        a() {
            super(1);
        }

        public final void a(GiftCardInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.d(e.this.binding.f90773b.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(GiftCardInputData giftCardInputData) {
            a(giftCardInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: GiftCardView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lch/c;", "Ll30/j0;", "a", "(Lch/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements l<GiftCardInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f26561b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Editable editable) {
            super(1);
            this.f26561b = editable;
        }

        public final void a(GiftCardInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.f(this.f26561b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(GiftCardInputData giftCardInputData) {
            a(giftCardInputData);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void f(final Context localizedContext) {
        TextInputLayout textInputLayoutGiftcardNumber = this.binding.f90775d;
        s.h(textInputLayoutGiftcardNumber, "textInputLayoutGiftcardNumber");
        m.i(textInputLayoutGiftcardNumber, j.f87413a, localizedContext);
        this.binding.f90773b.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: eh.a
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                e.g(this.f26551a, editable);
            }
        });
        this.binding.f90773b.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: eh.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                e.h(this.f26552a, localizedContext, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(e this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        bh.c cVar = this$0.giftCardDelegate;
        if (cVar == null) {
            s.y("giftCardDelegate");
            cVar = null;
        }
        cVar.a(this$0.new a());
        TextInputLayout textInputLayoutGiftcardNumber = this$0.binding.f90775d;
        s.h(textInputLayoutGiftcardNumber, "textInputLayoutGiftcardNumber");
        m.d(textInputLayoutGiftcardNumber);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(e this$0, Context localizedContext, View view, boolean z11) {
        s.i(this$0, "this$0");
        s.i(localizedContext, "$localizedContext");
        bh.c cVar = this$0.giftCardDelegate;
        if (cVar == null) {
            s.y("giftCardDelegate");
            cVar = null;
        }
        t validation = cVar.b().b().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutGiftcardNumber = this$0.binding.f90775d;
            s.h(textInputLayoutGiftcardNumber, "textInputLayoutGiftcardNumber");
            m.d(textInputLayoutGiftcardNumber);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutGiftcardNumber2 = this$0.binding.f90775d;
            s.h(textInputLayoutGiftcardNumber2, "textInputLayoutGiftcardNumber");
            String string = localizedContext.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            m.m(textInputLayoutGiftcardNumber2, string);
        }
    }

    private final void i(final Context localizedContext) {
        bh.c cVar = this.giftCardDelegate;
        if (cVar == null) {
            s.y("giftCardDelegate");
            cVar = null;
        }
        if (cVar.C()) {
            TextInputLayout textInputLayoutGiftcardPin = this.binding.f90776e;
            s.h(textInputLayoutGiftcardPin, "textInputLayoutGiftcardPin");
            m.i(textInputLayoutGiftcardPin, j.f87414b, localizedContext);
            this.binding.f90774c.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: eh.c
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    e.j(this.f26554a, editable);
                }
            });
            this.binding.f90774c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: eh.d
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z11) {
                    e.k(this.f26555a, localizedContext, view, z11);
                }
            });
            return;
        }
        TextInputLayout textInputLayoutGiftcardPin2 = this.binding.f90776e;
        s.h(textInputLayoutGiftcardPin2, "textInputLayoutGiftcardPin");
        textInputLayoutGiftcardPin2.setVisibility(8);
        EditText editText = textInputLayoutGiftcardPin2.getEditText();
        if (editText != null) {
            editText.setVisibility(8);
            editText.setFocusable(false);
            editText.setFocusableInTouchMode(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(e this$0, Editable editable) {
        s.i(this$0, "this$0");
        s.i(editable, "editable");
        bh.c cVar = this$0.giftCardDelegate;
        if (cVar == null) {
            s.y("giftCardDelegate");
            cVar = null;
        }
        cVar.a(new b(editable));
        TextInputLayout textInputLayoutGiftcardPin = this$0.binding.f90776e;
        s.h(textInputLayoutGiftcardPin, "textInputLayoutGiftcardPin");
        m.d(textInputLayoutGiftcardPin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(e this$0, Context localizedContext, View view, boolean z11) {
        s.i(this$0, "this$0");
        s.i(localizedContext, "$localizedContext");
        bh.c cVar = this$0.giftCardDelegate;
        if (cVar == null) {
            s.y("giftCardDelegate");
            cVar = null;
        }
        t validation = cVar.b().c().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutGiftcardPin = this$0.binding.f90776e;
            s.h(textInputLayoutGiftcardPin, "textInputLayoutGiftcardPin");
            m.d(textInputLayoutGiftcardPin);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutGiftcardPin2 = this$0.binding.f90776e;
            s.h(textInputLayoutGiftcardPin2, "textInputLayoutGiftcardPin");
            String string = localizedContext.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            m.m(textInputLayoutGiftcardPin2, string);
        }
    }

    @Override // ol.i
    public void p() {
        boolean z11;
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        Context context = null;
        if (companion.a().b(aVar)) {
            String name = e.class.getName();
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
            this.binding.f90775d.requestFocus();
            TextInputLayout textInputLayoutGiftcardNumber = this.binding.f90775d;
            s.h(textInputLayoutGiftcardNumber, "textInputLayoutGiftcardNumber");
            Context context2 = this.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
                context2 = null;
            }
            String string = context2.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            m.m(textInputLayoutGiftcardNumber, string);
            z11 = true;
        } else {
            z11 = false;
        }
        t validation2 = giftCardOutputDataB.c().getValidation();
        if (validation2 instanceof t.Invalid) {
            if (!z11) {
                this.binding.f90776e.requestFocus();
            }
            TextInputLayout textInputLayoutGiftcardPin = this.binding.f90776e;
            s.h(textInputLayoutGiftcardPin, "textInputLayoutGiftcardPin");
            Context context3 = this.localizedContext;
            if (context3 == null) {
                s.y("localizedContext");
            } else {
                context = context3;
            }
            String string2 = context.getString(((t.Invalid) validation2).getReason());
            s.h(string2, "getString(...)");
            m.m(textInputLayoutGiftcardPin, string2);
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
        f(localizedContext);
        i(localizedContext);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ e(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        yg.a aVarB = yg.a.b(LayoutInflater.from(context), this);
        s.h(aVarB, "inflate(...)");
        this.binding = aVarB;
        setOrientation(1);
        int dimension = (int) getResources().getDimension(kl.d.f44801b);
        setPadding(dimension, dimension, dimension, 0);
        if (Build.VERSION.SDK_INT >= 26) {
            aVarB.f90774c.setAutofillHints(new String[]{"giftCardPIN"});
        }
    }

    @Override // ol.i
    public View getView() {
        return this;
    }
}
