package ve;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.adyen.checkout.card.internal.data.model.DetectedCardType;
import com.adyen.checkout.card.internal.ui.view.CardNumberInput;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;
import com.adyen.checkout.ui.core.internal.ui.view.SecurityCodeInput;
import com.adyen.threeds2.R;
import com.google.android.material.textfield.TextInputLayout;
import f70.o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import of.t;
import ue.CardInputData;
import ue.CardOutputData;

/* JADX INFO: compiled from: StoredCardView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001c\u0010\u0016J\u000f\u0010\u001d\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001d\u0010\u0016J'\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\u0016J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lve/h0;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "d", "(Landroid/content/Context;)V", "Lte/c;", "delegate", "Lf70/o0;", "coroutineScope", "h", "(Lte/c;Lf70/o0;)V", "e", "()V", "Lue/h;", "cardOutputData", "i", "(Lue/h;)V", "setDetectedCardBrand", "onAttachedToWindow", "onDetachedFromWindow", "Lnf/b;", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Loe/f;", "a", "Loe/f;", "binding", "b", "Landroid/content/Context;", "c", "Lte/c;", "cardDelegate", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h0 extends LinearLayout implements ol.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final oe.f binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private te.c cardDelegate;

    /* JADX INFO: compiled from: StoredCardView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lue/f;", "Ll30/j0;", "a", "(Lue/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<CardInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f80586b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Editable editable) {
            super(1);
            this.f80586b = editable;
        }

        public final void a(CardInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.r(this.f80586b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CardInputData cardInputData) {
            a(cardInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoredCardView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.view.StoredCardView$observeDelegate$1", f = "StoredCardView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lue/h;", "it", "Ll30/j0;", "<anonymous>", "(Lue/h;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<CardOutputData, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f80587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f80588b;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CardOutputData hVar, Continuation<? super j0> continuation) {
            return ((b) create(hVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = h0.this.new b(continuation);
            bVar.f80588b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f80587a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            h0.this.i((CardOutputData) this.f80588b);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h0(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    private final void d(Context localizedContext) {
        TextInputLayout textInputLayoutCardNumber = this.binding.f57936h;
        kotlin.jvm.internal.s.h(textInputLayoutCardNumber, "textInputLayoutCardNumber");
        rl.m.i(textInputLayoutCardNumber, ne.n.f52595b, localizedContext);
        TextInputLayout textInputLayoutExpiryDate = this.binding.f57937i;
        kotlin.jvm.internal.s.h(textInputLayoutExpiryDate, "textInputLayoutExpiryDate");
        rl.m.i(textInputLayoutExpiryDate, ne.n.f52596c, localizedContext);
        TextInputLayout textInputLayoutSecurityCode = this.binding.f57938j;
        kotlin.jvm.internal.s.h(textInputLayoutSecurityCode, "textInputLayoutSecurityCode");
        rl.m.i(textInputLayoutSecurityCode, ne.n.f52600g, localizedContext);
    }

    private final void e() {
        EditText editText = this.binding.f57938j.getEditText();
        SecurityCodeInput securityCodeInput = editText instanceof SecurityCodeInput ? (SecurityCodeInput) editText : null;
        if (securityCodeInput != null) {
            securityCodeInput.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ve.f0
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    h0.f(this.f80579a, editable);
                }
            });
        }
        if (securityCodeInput != null) {
            securityCodeInput.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ve.g0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z11) {
                    h0.g(this.f80581a, view, z11);
                }
            });
        }
        TextInputLayout textInputLayout = getVisibility() == 0 ? this.binding.f57938j : null;
        if (textInputLayout != null) {
            textInputLayout.requestFocus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(h0 this$0, Editable editable) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(editable, "editable");
        te.c cVar = this$0.cardDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        cVar.a(new a(editable));
        TextInputLayout textInputLayoutSecurityCode = this$0.binding.f57938j;
        kotlin.jvm.internal.s.h(textInputLayoutSecurityCode, "textInputLayoutSecurityCode");
        rl.m.d(textInputLayoutSecurityCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(h0 this$0, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        te.c cVar = this$0.cardDelegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        of.t validation = cVar.b().q().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutSecurityCode = this$0.binding.f57938j;
            kotlin.jvm.internal.s.h(textInputLayoutSecurityCode, "textInputLayoutSecurityCode");
            rl.m.d(textInputLayoutSecurityCode);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutSecurityCode2 = this$0.binding.f57938j;
            kotlin.jvm.internal.s.h(textInputLayoutSecurityCode2, "textInputLayoutSecurityCode");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutSecurityCode2, string);
        }
    }

    private final void h(te.c delegate, o0 coroutineScope) {
        i70.i.K(i70.i.P(delegate.c(), new b(null)), coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(CardOutputData cardOutputData) {
        CardNumberInput cardNumberInput = this.binding.f57933e;
        Context context = this.localizedContext;
        if (context == null) {
            kotlin.jvm.internal.s.y("localizedContext");
            context = null;
        }
        cardNumberInput.setText(context.getString(ne.m.f52571a, cardOutputData.d().b()));
        this.binding.f57934f.setText(cardOutputData.h().b());
        setDetectedCardBrand(cardOutputData);
    }

    private final void setDetectedCardBrand(CardOutputData cardOutputData) {
        List<DetectedCardType> listF = cardOutputData.f();
        if (listF.isEmpty()) {
            return;
        }
        this.binding.f57932d.setStrokeWidth(4.0f);
        RoundCornerImageView cardBrandLogoImageViewPrimary = this.binding.f57932d;
        kotlin.jvm.internal.s.h(cardBrandLogoImageViewPrimary, "cardBrandLogoImageViewPrimary");
        te.c cVar = this.cardDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        Environment environment = cVar.getComponentParams().getEnvironment();
        String txVariant = listF.get(0).getCardBrand().getTxVariant();
        int i11 = ne.j.f52538a;
        ol.p.i(cardBrandLogoImageViewPrimary, environment, txVariant, null, null, null, i11, i11, 28, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a0.b(this, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a0.b(this, false);
    }

    @Override // ol.i
    public void p() {
        te.c cVar = this.cardDelegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        of.t validation = cVar.b().q().getValidation();
        if (validation instanceof t.Invalid) {
            this.binding.f57938j.requestFocus();
            TextInputLayout textInputLayoutSecurityCode = this.binding.f57938j;
            kotlin.jvm.internal.s.h(textInputLayoutSecurityCode, "textInputLayoutSecurityCode");
            Context context2 = this.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutSecurityCode, string);
        }
    }

    @Override // ol.i
    public void q(nf.b delegate, o0 coroutineScope, Context localizedContext) {
        kotlin.jvm.internal.s.i(delegate, "delegate");
        kotlin.jvm.internal.s.i(coroutineScope, "coroutineScope");
        kotlin.jvm.internal.s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof te.c)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        te.c cVar = (te.c) delegate;
        this.cardDelegate = cVar;
        this.localizedContext = localizedContext;
        d(localizedContext);
        h(cVar, coroutineScope);
        e();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    public /* synthetic */ h0(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.s.i(context, "context");
        oe.f fVarB = oe.f.b(LayoutInflater.from(context), this);
        kotlin.jvm.internal.s.h(fVarB, "inflate(...)");
        this.binding = fVarB;
        setOrientation(1);
        int dimension = (int) getResources().getDimension(kl.d.f44801b);
        setPadding(dimension, dimension, dimension, 0);
    }

    @Override // ol.i
    public View getView() {
        return this;
    }
}
