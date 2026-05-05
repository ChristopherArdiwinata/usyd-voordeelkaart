package wd;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.adyen.threeds2.R;
import com.google.android.material.textfield.TextInputLayout;
import f70.o0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import of.ButtonComponentParams;
import of.FieldState;
import of.t;
import sf.b;
import vd.BacsDirectDebitInputData;
import vd.BacsDirectDebitOutputData;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: BacsDirectDebitInputView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b$\u0010\u0018J\u001d\u0010(\u001a\u00020\f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020\f2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002¢\u0006\u0004\b+\u0010)J\u0019\u0010.\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b.\u0010/J'\u00101\u001a\u00020\f2\u0006\u0010\u0010\u001a\u0002002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\fH\u0016¢\u0006\u0004\b3\u0010\u001aJ\u000f\u00104\u001a\u00020,H\u0016¢\u0006\u0004\b4\u00105R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lwd/l;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "x", "(Landroid/content/Context;)V", "Lud/b;", "delegate", "Lf70/o0;", "coroutineScope", "E", "(Lud/b;Lf70/o0;)V", "Lvd/b;", "bacsDirectDebitOutputData", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Lvd/b;)V", "u", "()V", "m", "B", "y", "r", "Lof/e;", "componentParams", "setAmountConsentSwitchText", "(Lof/e;)V", "outputData", "I", "Lof/l;", "", "bankAccountNumberFieldState", "F", "(Lof/l;)V", "sortCodeFieldState", "G", "Landroid/view/View;", "view", "l", "(Landroid/view/View;)V", "Lnf/b;", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "getView", "()Landroid/view/View;", "Lsd/b;", "a", "Lsd/b;", "binding", "b", "Landroid/content/Context;", "c", "Lud/b;", "bacsDelegate", "bacs_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l extends LinearLayout implements ol.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final sd.b binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ud.b bacsDelegate;

    /* JADX INFO: compiled from: BacsDirectDebitInputView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lvd/a;", "Ll30/j0;", "a", "(Lvd/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements z30.l<BacsDirectDebitInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f84031b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Editable editable) {
            super(1);
            this.f84031b = editable;
        }

        public final void a(BacsDirectDebitInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.j(this.f84031b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(BacsDirectDebitInputData bacsDirectDebitInputData) {
            a(bacsDirectDebitInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BacsDirectDebitInputView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lvd/a;", "Ll30/j0;", "a", "(Lvd/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements z30.l<BacsDirectDebitInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f84032b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z11) {
            super(1);
            this.f84032b = z11;
        }

        public final void a(BacsDirectDebitInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.i(this.f84032b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(BacsDirectDebitInputData bacsDirectDebitInputData) {
            a(bacsDirectDebitInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BacsDirectDebitInputView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lvd/a;", "Ll30/j0;", "a", "(Lvd/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends u implements z30.l<BacsDirectDebitInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f84033b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z11) {
            super(1);
            this.f84033b = z11;
        }

        public final void a(BacsDirectDebitInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.h(this.f84033b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(BacsDirectDebitInputData bacsDirectDebitInputData) {
            a(bacsDirectDebitInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BacsDirectDebitInputView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lvd/a;", "Ll30/j0;", "a", "(Lvd/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends u implements z30.l<BacsDirectDebitInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f84034b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Editable editable) {
            super(1);
            this.f84034b = editable;
        }

        public final void a(BacsDirectDebitInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.k(this.f84034b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(BacsDirectDebitInputData bacsDirectDebitInputData) {
            a(bacsDirectDebitInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BacsDirectDebitInputView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lvd/a;", "Ll30/j0;", "a", "(Lvd/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends u implements z30.l<BacsDirectDebitInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f84035b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Editable editable) {
            super(1);
            this.f84035b = editable;
        }

        public final void a(BacsDirectDebitInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.m(r.m1(this.f84035b.toString()).toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(BacsDirectDebitInputData bacsDirectDebitInputData) {
            a(bacsDirectDebitInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BacsDirectDebitInputView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lvd/a;", "Ll30/j0;", "a", "(Lvd/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class f extends u implements z30.l<BacsDirectDebitInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f84036b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Editable editable) {
            super(1);
            this.f84036b = editable;
        }

        public final void a(BacsDirectDebitInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.n(this.f84036b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(BacsDirectDebitInputData bacsDirectDebitInputData) {
            a(bacsDirectDebitInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BacsDirectDebitInputView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.bacs.internal.ui.view.BacsDirectDebitInputView$observeDelegate$1", f = "BacsDirectDebitInputView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lvd/b;", "it", "Ll30/j0;", "<anonymous>", "(Lvd/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class g extends m implements p<BacsDirectDebitOutputData, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f84037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f84038b;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(BacsDirectDebitOutputData bacsDirectDebitOutputData, Continuation<? super j0> continuation) {
            return ((g) create(bacsDirectDebitOutputData, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            g gVar = l.this.new g(continuation);
            gVar.f84038b = obj;
            return gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f84037a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            l.this.H((BacsDirectDebitOutputData) this.f84038b);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BacsDirectDebitInputView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lvd/a;", "Ll30/j0;", "a", "(Lvd/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class h extends u implements z30.l<BacsDirectDebitInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BacsDirectDebitOutputData f84040b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(BacsDirectDebitOutputData bacsDirectDebitOutputData) {
            super(1);
            this.f84040b = bacsDirectDebitOutputData;
        }

        public final void a(BacsDirectDebitInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.k(this.f84040b.b().b());
            updateInputData.j(this.f84040b.a().b());
            updateInputData.n(this.f84040b.e().b());
            updateInputData.m(this.f84040b.d().b());
            updateInputData.h(this.f84040b.getIsAccountConsentChecked());
            updateInputData.i(this.f84040b.getIsAmountConsentChecked());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(BacsDirectDebitInputData bacsDirectDebitInputData) {
            a(bacsDirectDebitInputData);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(l this$0, View view, boolean z11) {
        s.i(this$0, "this$0");
        ud.b bVar = this$0.bacsDelegate;
        Context context = null;
        if (bVar == null) {
            s.y("bacsDelegate");
            bVar = null;
        }
        t validation = bVar.b().d().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutShopperEmail = this$0.binding.f68887j;
            s.h(textInputLayoutShopperEmail, "textInputLayoutShopperEmail");
            rl.m.d(textInputLayoutShopperEmail);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutShopperEmail2 = this$0.binding.f68887j;
            s.h(textInputLayoutShopperEmail2, "textInputLayoutShopperEmail");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            rl.m.m(textInputLayoutShopperEmail2, string);
        }
    }

    private final void B() {
        AdyenTextInputEditText adyenTextInputEditText = this.binding.f68882e;
        if (adyenTextInputEditText == null) {
            adyenTextInputEditText = null;
        }
        if (adyenTextInputEditText != null) {
            adyenTextInputEditText.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: wd.f
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    l.C(this.f84022a, editable);
                }
            });
        }
        if (adyenTextInputEditText == null) {
            return;
        }
        adyenTextInputEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: wd.g
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                l.D(this.f84023a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(l this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        ud.b bVar = this$0.bacsDelegate;
        if (bVar == null) {
            s.y("bacsDelegate");
            bVar = null;
        }
        bVar.a(new f(it));
        TextInputLayout textInputLayoutSortCode = this$0.binding.f68888k;
        s.h(textInputLayoutSortCode, "textInputLayoutSortCode");
        rl.m.d(textInputLayoutSortCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(l this$0, View view, boolean z11) {
        s.i(this$0, "this$0");
        ud.b bVar = this$0.bacsDelegate;
        Context context = null;
        if (bVar == null) {
            s.y("bacsDelegate");
            bVar = null;
        }
        t validation = bVar.b().e().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutSortCode = this$0.binding.f68888k;
            s.h(textInputLayoutSortCode, "textInputLayoutSortCode");
            rl.m.d(textInputLayoutSortCode);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutSortCode2 = this$0.binding.f68888k;
            s.h(textInputLayoutSortCode2, "textInputLayoutSortCode");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            rl.m.m(textInputLayoutSortCode2, string);
        }
    }

    private final void E(ud.b delegate, o0 coroutineScope) {
        i70.i.K(i70.i.P(delegate.c(), new g(null)), coroutineScope);
    }

    private final void F(FieldState<String> bankAccountNumberFieldState) {
        if (bankAccountNumberFieldState.getValidation().a()) {
            l(this.binding.f68879b);
        }
    }

    private final void G(FieldState<String> sortCodeFieldState) {
        if (sortCodeFieldState.getValidation().a()) {
            l(this.binding.f68882e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(BacsDirectDebitOutputData bacsDirectDebitOutputData) {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = l.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "bacsDirectDebitOutputData changed", null);
        }
        F(bacsDirectDebitOutputData.a());
        G(bacsDirectDebitOutputData.e());
    }

    private final void I(BacsDirectDebitOutputData outputData) {
        ud.b bVar = this.bacsDelegate;
        if (bVar == null) {
            s.y("bacsDelegate");
            bVar = null;
        }
        bVar.a(new h(outputData));
    }

    private final void l(View view) {
        if (getRootView().findFocus() != view || view == null) {
            return;
        }
        findViewById(view.getNextFocusForwardId()).requestFocus();
    }

    private final void m() {
        AdyenTextInputEditText adyenTextInputEditText = this.binding.f68879b;
        if (adyenTextInputEditText == null) {
            adyenTextInputEditText = null;
        }
        if (adyenTextInputEditText != null) {
            adyenTextInputEditText.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: wd.b
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    l.n(this.f84018a, editable);
                }
            });
        }
        if (adyenTextInputEditText == null) {
            return;
        }
        adyenTextInputEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: wd.c
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                l.o(this.f84019a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(l this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        ud.b bVar = this$0.bacsDelegate;
        if (bVar == null) {
            s.y("bacsDelegate");
            bVar = null;
        }
        bVar.a(new a(it));
        TextInputLayout textInputLayoutBankAccountNumber = this$0.binding.f68885h;
        s.h(textInputLayoutBankAccountNumber, "textInputLayoutBankAccountNumber");
        rl.m.d(textInputLayoutBankAccountNumber);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(l this$0, View view, boolean z11) {
        s.i(this$0, "this$0");
        ud.b bVar = this$0.bacsDelegate;
        Context context = null;
        if (bVar == null) {
            s.y("bacsDelegate");
            bVar = null;
        }
        t validation = bVar.b().a().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutBankAccountNumber = this$0.binding.f68885h;
            s.h(textInputLayoutBankAccountNumber, "textInputLayoutBankAccountNumber");
            rl.m.d(textInputLayoutBankAccountNumber);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutBankAccountNumber2 = this$0.binding.f68885h;
            s.h(textInputLayoutBankAccountNumber2, "textInputLayoutBankAccountNumber");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            rl.m.m(textInputLayoutBankAccountNumber2, string);
        }
    }

    private final void r() {
        this.binding.f68884g.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: wd.j
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                l.s(this.f84026a, compoundButton, z11);
            }
        });
        this.binding.f68883f.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: wd.k
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                l.t(this.f84027a, compoundButton, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(l this$0, CompoundButton compoundButton, boolean z11) {
        s.i(this$0, "this$0");
        ud.b bVar = this$0.bacsDelegate;
        if (bVar == null) {
            s.y("bacsDelegate");
            bVar = null;
        }
        bVar.a(new b(z11));
        TextView textViewErrorConsentAmount = this$0.binding.f68890m;
        s.h(textViewErrorConsentAmount, "textViewErrorConsentAmount");
        textViewErrorConsentAmount.setVisibility(!z11 ? 0 : 8);
    }

    private final void setAmountConsentSwitchText(ButtonComponentParams componentParams) {
        Context context;
        Amount amount = componentParams.getAmount();
        Context context2 = null;
        if (amount != null) {
            String strB = pf.i.f61442a.b(amount, componentParams.getShopperLocale());
            SwitchCompat switchCompat = this.binding.f68884g;
            Context context3 = this.localizedContext;
            if (context3 == null) {
                s.y("localizedContext");
            } else {
                context2 = context3;
            }
            switchCompat.setText(context2.getString(rd.h.f65639c, strB));
            return;
        }
        SwitchCompat switchConsentAmount = this.binding.f68884g;
        s.h(switchConsentAmount, "switchConsentAmount");
        int i11 = rd.i.f65649f;
        Context context4 = this.localizedContext;
        if (context4 == null) {
            s.y("localizedContext");
            context = null;
        } else {
            context = context4;
        }
        rl.m.l(switchConsentAmount, i11, context, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(l this$0, CompoundButton compoundButton, boolean z11) {
        s.i(this$0, "this$0");
        ud.b bVar = this$0.bacsDelegate;
        if (bVar == null) {
            s.y("bacsDelegate");
            bVar = null;
        }
        bVar.a(new c(z11));
        TextView textViewErrorConsentAccount = this$0.binding.f68889l;
        s.h(textViewErrorConsentAccount, "textViewErrorConsentAccount");
        textViewErrorConsentAccount.setVisibility(!z11 ? 0 : 8);
    }

    private final void u() {
        this.binding.f68880c.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: wd.d
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                l.v(this.f84020a, editable);
            }
        });
        this.binding.f68880c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: wd.e
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                l.w(this.f84021a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(l this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        ud.b bVar = this$0.bacsDelegate;
        if (bVar == null) {
            s.y("bacsDelegate");
            bVar = null;
        }
        bVar.a(new d(it));
        TextInputLayout textInputLayoutHolderName = this$0.binding.f68886i;
        s.h(textInputLayoutHolderName, "textInputLayoutHolderName");
        rl.m.d(textInputLayoutHolderName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(l this$0, View view, boolean z11) {
        s.i(this$0, "this$0");
        ud.b bVar = this$0.bacsDelegate;
        Context context = null;
        if (bVar == null) {
            s.y("bacsDelegate");
            bVar = null;
        }
        t validation = bVar.b().b().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutHolderName = this$0.binding.f68886i;
            s.h(textInputLayoutHolderName, "textInputLayoutHolderName");
            rl.m.d(textInputLayoutHolderName);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutHolderName2 = this$0.binding.f68886i;
            s.h(textInputLayoutHolderName2, "textInputLayoutHolderName");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            rl.m.m(textInputLayoutHolderName2, string);
        }
    }

    private final void x(Context localizedContext) {
        TextInputLayout textInputLayoutHolderName = this.binding.f68886i;
        s.h(textInputLayoutHolderName, "textInputLayoutHolderName");
        rl.m.i(textInputLayoutHolderName, rd.i.f65645b, localizedContext);
        TextInputLayout textInputLayoutBankAccountNumber = this.binding.f68885h;
        s.h(textInputLayoutBankAccountNumber, "textInputLayoutBankAccountNumber");
        rl.m.i(textInputLayoutBankAccountNumber, rd.i.f65644a, localizedContext);
        TextInputLayout textInputLayoutSortCode = this.binding.f68888k;
        s.h(textInputLayoutSortCode, "textInputLayoutSortCode");
        rl.m.i(textInputLayoutSortCode, rd.i.f65647d, localizedContext);
        TextInputLayout textInputLayoutShopperEmail = this.binding.f68887j;
        s.h(textInputLayoutShopperEmail, "textInputLayoutShopperEmail");
        rl.m.i(textInputLayoutShopperEmail, rd.i.f65646c, localizedContext);
        SwitchCompat switchConsentAccount = this.binding.f68883f;
        s.h(switchConsentAccount, "switchConsentAccount");
        rl.m.l(switchConsentAccount, rd.i.f65648e, localizedContext, false, 4, null);
        ud.b bVar = this.bacsDelegate;
        if (bVar == null) {
            s.y("bacsDelegate");
            bVar = null;
        }
        setAmountConsentSwitchText(bVar.getComponentParams());
    }

    private final void y() {
        AdyenTextInputEditText adyenTextInputEditText = this.binding.f68881d;
        if (adyenTextInputEditText == null) {
            adyenTextInputEditText = null;
        }
        if (adyenTextInputEditText != null) {
            adyenTextInputEditText.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: wd.h
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    l.z(this.f84024a, editable);
                }
            });
        }
        if (adyenTextInputEditText == null) {
            return;
        }
        adyenTextInputEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: wd.i
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                l.A(this.f84025a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(l this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        ud.b bVar = this$0.bacsDelegate;
        if (bVar == null) {
            s.y("bacsDelegate");
            bVar = null;
        }
        bVar.a(new e(it));
        TextInputLayout textInputLayoutShopperEmail = this$0.binding.f68887j;
        s.h(textInputLayoutShopperEmail, "textInputLayoutShopperEmail");
        rl.m.d(textInputLayoutShopperEmail);
    }

    @Override // ol.i
    public void p() {
        boolean z11;
        ud.b bVar = this.bacsDelegate;
        Context context = null;
        if (bVar == null) {
            s.y("bacsDelegate");
            bVar = null;
        }
        BacsDirectDebitOutputData bacsDirectDebitOutputDataB = bVar.b();
        t validation = bacsDirectDebitOutputDataB.b().getValidation();
        boolean z12 = true;
        if (validation instanceof t.Invalid) {
            this.binding.f68880c.requestFocus();
            TextInputLayout textInputLayoutHolderName = this.binding.f68886i;
            s.h(textInputLayoutHolderName, "textInputLayoutHolderName");
            Context context2 = this.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
                context2 = null;
            }
            String string = context2.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            rl.m.m(textInputLayoutHolderName, string);
            z11 = true;
        } else {
            z11 = false;
        }
        t validation2 = bacsDirectDebitOutputDataB.a().getValidation();
        if (validation2 instanceof t.Invalid) {
            if (!z11) {
                this.binding.f68879b.requestFocus();
                z11 = true;
            }
            TextInputLayout textInputLayoutBankAccountNumber = this.binding.f68885h;
            s.h(textInputLayoutBankAccountNumber, "textInputLayoutBankAccountNumber");
            Context context3 = this.localizedContext;
            if (context3 == null) {
                s.y("localizedContext");
                context3 = null;
            }
            String string2 = context3.getString(((t.Invalid) validation2).getReason());
            s.h(string2, "getString(...)");
            rl.m.m(textInputLayoutBankAccountNumber, string2);
        }
        t validation3 = bacsDirectDebitOutputDataB.e().getValidation();
        if (validation3 instanceof t.Invalid) {
            if (!z11) {
                this.binding.f68882e.requestFocus();
                z11 = true;
            }
            TextInputLayout textInputLayoutSortCode = this.binding.f68888k;
            s.h(textInputLayoutSortCode, "textInputLayoutSortCode");
            Context context4 = this.localizedContext;
            if (context4 == null) {
                s.y("localizedContext");
                context4 = null;
            }
            String string3 = context4.getString(((t.Invalid) validation3).getReason());
            s.h(string3, "getString(...)");
            rl.m.m(textInputLayoutSortCode, string3);
        }
        t validation4 = bacsDirectDebitOutputDataB.d().getValidation();
        if (validation4 instanceof t.Invalid) {
            if (!z11) {
                this.binding.f68881d.requestFocus();
            }
            TextInputLayout textInputLayoutShopperEmail = this.binding.f68887j;
            s.h(textInputLayoutShopperEmail, "textInputLayoutShopperEmail");
            Context context5 = this.localizedContext;
            if (context5 == null) {
                s.y("localizedContext");
            } else {
                context = context5;
            }
            String string4 = context.getString(((t.Invalid) validation4).getReason());
            s.h(string4, "getString(...)");
            rl.m.m(textInputLayoutShopperEmail, string4);
        }
        if (!bacsDirectDebitOutputDataB.getIsAmountConsentChecked()) {
            if (z11) {
                z12 = z11;
            } else {
                this.binding.f68884g.requestFocus();
            }
            TextView textViewErrorConsentAmount = this.binding.f68890m;
            s.h(textViewErrorConsentAmount, "textViewErrorConsentAmount");
            textViewErrorConsentAmount.setVisibility(0);
            z11 = z12;
        }
        if (bacsDirectDebitOutputDataB.getIsAccountConsentChecked()) {
            return;
        }
        if (!z11) {
            this.binding.f68883f.requestFocus();
        }
        TextView textViewErrorConsentAccount = this.binding.f68889l;
        s.h(textViewErrorConsentAccount, "textViewErrorConsentAccount");
        textViewErrorConsentAccount.setVisibility(0);
    }

    @Override // ol.i
    public void q(nf.b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof ud.b)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        ud.b bVar = (ud.b) delegate;
        this.bacsDelegate = bVar;
        this.localizedContext = localizedContext;
        x(localizedContext);
        E(bVar, coroutineScope);
        ud.b bVar2 = this.bacsDelegate;
        if (bVar2 == null) {
            s.y("bacsDelegate");
            bVar2 = null;
        }
        BacsDirectDebitOutputData bacsDirectDebitOutputDataB = bVar2.b();
        I(bacsDirectDebitOutputDataB);
        this.binding.f68880c.setText(bacsDirectDebitOutputDataB.b().b());
        this.binding.f68879b.setText(bacsDirectDebitOutputDataB.a().b());
        this.binding.f68882e.setText(bacsDirectDebitOutputDataB.e().b());
        this.binding.f68881d.setText(bacsDirectDebitOutputDataB.d().b());
        this.binding.f68884g.setChecked(bacsDirectDebitOutputDataB.getIsAmountConsentChecked());
        this.binding.f68883f.setChecked(bacsDirectDebitOutputDataB.getIsAccountConsentChecked());
        u();
        m();
        B();
        y();
        r();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ l(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        sd.b bVarB = sd.b.b(LayoutInflater.from(context), this);
        s.h(bVarB, "inflate(...)");
        this.binding = bVarB;
        setOrientation(1);
        int dimension = (int) getResources().getDimension(kl.d.f44801b);
        setPadding(dimension, dimension, dimension, 0);
    }

    @Override // ol.i
    public View getView() {
        return this;
    }
}
