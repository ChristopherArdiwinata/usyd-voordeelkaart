package sk;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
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
import rk.SepaInputData;
import rl.m;
import sf.b;
import x60.r;
import z30.l;

/* JADX INFO: compiled from: SepaView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lsk/d;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "e", "(Landroid/content/Context;)V", "Lrk/c;", "outputData", "i", "(Lrk/c;)V", "Lnf/b;", "delegate", "Lf70/o0;", "coroutineScope", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "()V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lok/a;", "a", "Lok/a;", "binding", "b", "Landroid/content/Context;", "Lqk/c;", "c", "Lqk/c;", "sepaDelegate", "sepa_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d extends LinearLayout implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ok.a binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private qk.c sepaDelegate;

    /* JADX INFO: compiled from: SepaView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrk/b;", "Ll30/j0;", "a", "(Lrk/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements l<SepaInputData, j0> {
        a() {
            super(1);
        }

        public final void a(SepaInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.d(d.this.binding.f58152b.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(SepaInputData sepaInputData) {
            a(sepaInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SepaView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrk/b;", "Ll30/j0;", "a", "(Lrk/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements l<SepaInputData, j0> {
        b() {
            super(1);
        }

        public final void a(SepaInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.c(d.this.binding.f58153c.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(SepaInputData sepaInputData) {
            a(sepaInputData);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void e(Context localizedContext) {
        TextInputLayout textInputLayoutHolderName = this.binding.f58154d;
        s.h(textInputLayoutHolderName, "textInputLayoutHolderName");
        m.i(textInputLayoutHolderName, nk.d.f52789b, localizedContext);
        TextInputLayout textInputLayoutIbanNumber = this.binding.f58155e;
        s.h(textInputLayoutIbanNumber, "textInputLayoutIbanNumber");
        m.i(textInputLayoutIbanNumber, nk.d.f52788a, localizedContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(d this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        qk.c cVar = this$0.sepaDelegate;
        if (cVar == null) {
            s.y("sepaDelegate");
            cVar = null;
        }
        cVar.a(this$0.new a());
        TextInputLayout textInputLayoutHolderName = this$0.binding.f58154d;
        s.h(textInputLayoutHolderName, "textInputLayoutHolderName");
        m.d(textInputLayoutHolderName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(d this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        qk.c cVar = this$0.sepaDelegate;
        if (cVar == null) {
            s.y("sepaDelegate");
            cVar = null;
        }
        cVar.a(this$0.new b());
        TextInputLayout textInputLayoutIbanNumber = this$0.binding.f58155e;
        s.h(textInputLayoutIbanNumber, "textInputLayoutIbanNumber");
        m.d(textInputLayoutIbanNumber);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(d this$0, Context localizedContext, View view, boolean z11) {
        s.i(this$0, "this$0");
        s.i(localizedContext, "$localizedContext");
        qk.c cVar = this$0.sepaDelegate;
        if (cVar == null) {
            s.y("sepaDelegate");
            cVar = null;
        }
        t validation = cVar.b().a().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutIbanNumber = this$0.binding.f58155e;
            s.h(textInputLayoutIbanNumber, "textInputLayoutIbanNumber");
            m.d(textInputLayoutIbanNumber);
        } else {
            if (validation.a()) {
                return;
            }
            s.g(validation, "null cannot be cast to non-null type com.adyen.checkout.components.core.internal.ui.model.Validation.Invalid");
            int reason = ((t.Invalid) validation).getReason();
            TextInputLayout textInputLayoutIbanNumber2 = this$0.binding.f58155e;
            s.h(textInputLayoutIbanNumber2, "textInputLayoutIbanNumber");
            String string = localizedContext.getString(reason);
            s.h(string, "getString(...)");
            m.m(textInputLayoutIbanNumber2, string);
        }
    }

    private final void i(rk.c outputData) {
        this.binding.f58152b.setText(outputData.b().b());
        this.binding.f58153c.setText(outputData.a().b());
    }

    @Override // ol.i
    public void p() {
        boolean z11;
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        Context context = null;
        if (companion.a().b(aVar)) {
            String name = d.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "highlightValidationErrors", null);
        }
        qk.c cVar = this.sepaDelegate;
        if (cVar == null) {
            s.y("sepaDelegate");
            cVar = null;
        }
        rk.c cVarB = cVar.b();
        t validation = cVarB.b().getValidation();
        if (validation.a()) {
            z11 = false;
        } else {
            this.binding.f58154d.requestFocus();
            s.g(validation, "null cannot be cast to non-null type com.adyen.checkout.components.core.internal.ui.model.Validation.Invalid");
            int reason = ((t.Invalid) validation).getReason();
            TextInputLayout textInputLayoutHolderName = this.binding.f58154d;
            s.h(textInputLayoutHolderName, "textInputLayoutHolderName");
            Context context2 = this.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
                context2 = null;
            }
            String string = context2.getString(reason);
            s.h(string, "getString(...)");
            m.m(textInputLayoutHolderName, string);
            z11 = true;
        }
        t validation2 = cVarB.a().getValidation();
        if (validation2.a()) {
            return;
        }
        if (!z11) {
            this.binding.f58155e.requestFocus();
        }
        s.g(validation2, "null cannot be cast to non-null type com.adyen.checkout.components.core.internal.ui.model.Validation.Invalid");
        int reason2 = ((t.Invalid) validation2).getReason();
        TextInputLayout textInputLayoutIbanNumber = this.binding.f58155e;
        s.h(textInputLayoutIbanNumber, "textInputLayoutIbanNumber");
        Context context3 = this.localizedContext;
        if (context3 == null) {
            s.y("localizedContext");
        } else {
            context = context3;
        }
        String string2 = context.getString(reason2);
        s.h(string2, "getString(...)");
        m.m(textInputLayoutIbanNumber, string2);
    }

    @Override // ol.i
    public void q(nf.b delegate, o0 coroutineScope, final Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof qk.c)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        this.sepaDelegate = (qk.c) delegate;
        this.localizedContext = localizedContext;
        e(localizedContext);
        qk.c cVar = this.sepaDelegate;
        if (cVar == null) {
            s.y("sepaDelegate");
            cVar = null;
        }
        i(cVar.b());
        this.binding.f58152b.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: sk.a
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                d.f(this.f69205a, editable);
            }
        });
        this.binding.f58153c.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: sk.b
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                d.g(this.f69206a, editable);
            }
        });
        this.binding.f58153c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: sk.c
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                d.h(this.f69207a, localizedContext, view, z11);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ d(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        ok.a aVarB = ok.a.b(LayoutInflater.from(context), this);
        s.h(aVarB, "inflate(...)");
        this.binding = aVarB;
        setOrientation(1);
        int dimension = (int) getResources().getDimension(kl.d.f44801b);
        setPadding(dimension, dimension, dimension, 0);
    }

    @Override // ol.i
    public View getView() {
        return this;
    }
}
