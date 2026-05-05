package yc;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.adyen.checkout.ui.core.internal.ui.view.AddressFormInput;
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
import of.t;
import ol.i;
import xc.ACHDirectDebitInputData;
import xc.ACHDirectDebitOutputData;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: ACHDirectDebitView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J'\u0010(\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020'2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\fH\u0016¢\u0006\u0004\b*\u0010\u0010J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105¨\u00066"}, d2 = {"Lyc/h;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "u", "(Landroid/content/Context;)V", "r", "()V", "i", "l", "Lf70/o0;", "coroutineScope", "o", "(Lf70/o0;)V", "Lwc/b;", "delegate", "w", "(Lwc/b;Lf70/o0;)V", "Lxc/d;", "achOutputData", "x", "(Lxc/d;)V", "Lol/b;", "addressFormUIState", "setAddressInputVisibility", "(Lol/b;)V", "", "showStorePaymentField", "setStorePaymentSwitchVisibility", "(Z)V", "Lnf/b;", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Luc/a;", "a", "Luc/a;", "binding", "b", "Lwc/b;", "c", "Landroid/content/Context;", "ach_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h extends LinearLayout implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final uc.a binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private wc.b delegate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: compiled from: ACHDirectDebitView.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f90416a;

        static {
            int[] iArr = new int[ol.b.values().length];
            try {
                iArr[ol.b.FULL_ADDRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f90416a = iArr;
        }
    }

    /* JADX INFO: compiled from: ACHDirectDebitView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lxc/c;", "Ll30/j0;", "a", "(Lxc/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements l<ACHDirectDebitInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uc.a f90417b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(uc.a aVar) {
            super(1);
            this.f90417b = aVar;
        }

        public final void a(ACHDirectDebitInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.g(this.f90417b.f75649c.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(ACHDirectDebitInputData aCHDirectDebitInputData) {
            a(aCHDirectDebitInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ACHDirectDebitView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lxc/c;", "Ll30/j0;", "a", "(Lxc/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends u implements l<ACHDirectDebitInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uc.a f90418b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(uc.a aVar) {
            super(1);
            this.f90418b = aVar;
        }

        public final void a(ACHDirectDebitInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.h(this.f90418b.f75650d.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(ACHDirectDebitInputData aCHDirectDebitInputData) {
            a(aCHDirectDebitInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ACHDirectDebitView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lxc/c;", "Ll30/j0;", "a", "(Lxc/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends u implements l<ACHDirectDebitInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uc.a f90419b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(uc.a aVar) {
            super(1);
            this.f90419b = aVar;
        }

        public final void a(ACHDirectDebitInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.f(this.f90419b.f75651e.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(ACHDirectDebitInputData aCHDirectDebitInputData) {
            a(aCHDirectDebitInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ACHDirectDebitView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lxc/c;", "Ll30/j0;", "a", "(Lxc/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends u implements l<ACHDirectDebitInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f90420b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(boolean z11) {
            super(1);
            this.f90420b = z11;
        }

        public final void a(ACHDirectDebitInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.i(this.f90420b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(ACHDirectDebitInputData aCHDirectDebitInputData) {
            a(aCHDirectDebitInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ACHDirectDebitView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ach.internal.ui.view.ACHDirectDebitView$observeDelegate$1", f = "ACHDirectDebitView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lxc/d;", "it", "Ll30/j0;", "<anonymous>", "(Lxc/d;)V"}, k = 3, mv = {1, 9, 0})
    static final class f extends m implements p<ACHDirectDebitOutputData, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f90422b;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ACHDirectDebitOutputData dVar, Continuation<? super j0> continuation) {
            return ((f) create(dVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            f fVar = h.this.new f(continuation);
            fVar.f90422b = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f90421a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            h.this.x((ACHDirectDebitOutputData) this.f90422b);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void i() {
        final uc.a aVar = this.binding;
        aVar.f75649c.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: yc.d
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                h.j(this.f90405a, aVar, editable);
            }
        });
        aVar.f75649c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: yc.e
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                h.k(this.f90407a, aVar, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(h this$0, uc.a this_with, Editable it) {
        s.i(this$0, "this$0");
        s.i(this_with, "$this_with");
        s.i(it, "it");
        wc.b bVar = this$0.delegate;
        if (bVar == null) {
            s.y("delegate");
            bVar = null;
        }
        bVar.a(new b(this_with));
        TextInputLayout textInputLayoutAbaRoutingNumber = this_with.f75653g;
        s.h(textInputLayoutAbaRoutingNumber, "textInputLayoutAbaRoutingNumber");
        rl.m.d(textInputLayoutAbaRoutingNumber);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(h this$0, uc.a this_with, View view, boolean z11) {
        s.i(this$0, "this$0");
        s.i(this_with, "$this_with");
        wc.b bVar = this$0.delegate;
        Context context = null;
        if (bVar == null) {
            s.y("delegate");
            bVar = null;
        }
        t validation = bVar.b().d().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutAbaRoutingNumber = this_with.f75653g;
            s.h(textInputLayoutAbaRoutingNumber, "textInputLayoutAbaRoutingNumber");
            rl.m.d(textInputLayoutAbaRoutingNumber);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutAbaRoutingNumber2 = this_with.f75653g;
            s.h(textInputLayoutAbaRoutingNumber2, "textInputLayoutAbaRoutingNumber");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            rl.m.m(textInputLayoutAbaRoutingNumber2, string);
        }
    }

    private final void l() {
        final uc.a aVar = this.binding;
        aVar.f75650d.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: yc.f
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                h.n(this.f90409a, aVar, editable);
            }
        });
        aVar.f75650d.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: yc.g
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                h.m(this.f90411a, aVar, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(h this$0, uc.a this_with, View view, boolean z11) {
        s.i(this$0, "this$0");
        s.i(this_with, "$this_with");
        wc.b bVar = this$0.delegate;
        Context context = null;
        if (bVar == null) {
            s.y("delegate");
            bVar = null;
        }
        t validation = bVar.b().e().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutAccountHolderName = this_with.f75654h;
            s.h(textInputLayoutAccountHolderName, "textInputLayoutAccountHolderName");
            rl.m.d(textInputLayoutAccountHolderName);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutAccountHolderName2 = this_with.f75654h;
            s.h(textInputLayoutAccountHolderName2, "textInputLayoutAccountHolderName");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            rl.m.m(textInputLayoutAccountHolderName2, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(h this$0, uc.a this_with, Editable it) {
        s.i(this$0, "this$0");
        s.i(this_with, "$this_with");
        s.i(it, "it");
        wc.b bVar = this$0.delegate;
        if (bVar == null) {
            s.y("delegate");
            bVar = null;
        }
        bVar.a(new c(this_with));
        TextInputLayout textInputLayoutAccountHolderName = this_with.f75654h;
        s.h(textInputLayoutAccountHolderName, "textInputLayoutAccountHolderName");
        rl.m.d(textInputLayoutAccountHolderName);
    }

    private final void o(o0 coroutineScope) {
        AddressFormInput addressFormInput = this.binding.f75648b;
        wc.b bVar = this.delegate;
        if (bVar == null) {
            s.y("delegate");
            bVar = null;
        }
        addressFormInput.r(bVar, coroutineScope);
    }

    private final void r() {
        final uc.a aVar = this.binding;
        aVar.f75651e.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: yc.b
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                h.s(this.f90401a, aVar, editable);
            }
        });
        aVar.f75651e.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: yc.c
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                h.t(this.f90403a, aVar, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(h this$0, uc.a this_with, Editable it) {
        s.i(this$0, "this$0");
        s.i(this_with, "$this_with");
        s.i(it, "it");
        wc.b bVar = this$0.delegate;
        if (bVar == null) {
            s.y("delegate");
            bVar = null;
        }
        bVar.a(new d(this_with));
        TextInputLayout textInputLayoutAccountNumber = this_with.f75655i;
        s.h(textInputLayoutAccountNumber, "textInputLayoutAccountNumber");
        rl.m.d(textInputLayoutAccountNumber);
    }

    private final void setAddressInputVisibility(ol.b addressFormUIState) {
        if (a.f90416a[addressFormUIState.ordinal()] == 1) {
            AddressFormInput addressFormInput = this.binding.f75648b;
            s.h(addressFormInput, "addressFormInput");
            addressFormInput.setVisibility(0);
        } else {
            AddressFormInput addressFormInput2 = this.binding.f75648b;
            s.h(addressFormInput2, "addressFormInput");
            addressFormInput2.setVisibility(8);
        }
    }

    private final void setStorePaymentSwitchVisibility(boolean showStorePaymentField) {
        SwitchCompat switchStorePaymentMethod = this.binding.f75652f;
        s.h(switchStorePaymentMethod, "switchStorePaymentMethod");
        switchStorePaymentMethod.setVisibility(showStorePaymentField ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(h this$0, uc.a this_with, View view, boolean z11) {
        s.i(this$0, "this$0");
        s.i(this_with, "$this_with");
        wc.b bVar = this$0.delegate;
        Context context = null;
        if (bVar == null) {
            s.y("delegate");
            bVar = null;
        }
        t validation = bVar.b().c().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutAccountNumber = this_with.f75655i;
            s.h(textInputLayoutAccountNumber, "textInputLayoutAccountNumber");
            rl.m.d(textInputLayoutAccountNumber);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutAccountNumber2 = this_with.f75655i;
            s.h(textInputLayoutAccountNumber2, "textInputLayoutAccountNumber");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            rl.m.m(textInputLayoutAccountNumber2, string);
        }
    }

    private final void u(Context localizedContext) {
        uc.a aVar = this.binding;
        TextView textviewAchHeader = aVar.f75656j;
        s.h(textviewAchHeader, "textviewAchHeader");
        rl.m.l(textviewAchHeader, tc.i.f73498d, localizedContext, false, 4, null);
        TextInputLayout textInputLayoutAccountHolderName = aVar.f75654h;
        s.h(textInputLayoutAccountHolderName, "textInputLayoutAccountHolderName");
        rl.m.i(textInputLayoutAccountHolderName, tc.i.f73496b, localizedContext);
        TextInputLayout textInputLayoutAccountNumber = aVar.f75655i;
        s.h(textInputLayoutAccountNumber, "textInputLayoutAccountNumber");
        rl.m.i(textInputLayoutAccountNumber, tc.i.f73497c, localizedContext);
        TextInputLayout textInputLayoutAbaRoutingNumber = aVar.f75653g;
        s.h(textInputLayoutAbaRoutingNumber, "textInputLayoutAbaRoutingNumber");
        rl.m.i(textInputLayoutAbaRoutingNumber, tc.i.f73495a, localizedContext);
        SwitchCompat switchStorePaymentMethod = aVar.f75652f;
        s.h(switchStorePaymentMethod, "switchStorePaymentMethod");
        rl.m.l(switchStorePaymentMethod, tc.i.f73499e, localizedContext, false, 4, null);
        aVar.f75648b.F(localizedContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(nf.b delegate, CompoundButton compoundButton, boolean z11) {
        s.i(delegate, "$delegate");
        ((wc.b) delegate).a(new e(z11));
    }

    private final void w(wc.b delegate, o0 coroutineScope) {
        i70.i.K(i70.i.P(delegate.c(), new f(null)), coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(ACHDirectDebitOutputData achOutputData) {
        setAddressInputVisibility(achOutputData.getAddressUIState());
        setStorePaymentSwitchVisibility(achOutputData.getShowStorePaymentField());
    }

    @Override // ol.i
    public void p() {
        boolean z11;
        wc.b bVar = this.delegate;
        Context context = null;
        if (bVar == null) {
            s.y("delegate");
            bVar = null;
        }
        ACHDirectDebitOutputData dVarB = bVar.b();
        t validation = dVarB.e().getValidation();
        boolean z12 = true;
        if (validation instanceof t.Invalid) {
            this.binding.f75650d.requestFocus();
            TextInputLayout textInputLayoutAccountHolderName = this.binding.f75654h;
            s.h(textInputLayoutAccountHolderName, "textInputLayoutAccountHolderName");
            Context context2 = this.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
                context2 = null;
            }
            String string = context2.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            rl.m.m(textInputLayoutAccountHolderName, string);
            z11 = true;
        } else {
            z11 = false;
        }
        t validation2 = dVarB.c().getValidation();
        if (validation2 instanceof t.Invalid) {
            if (!z11) {
                this.binding.f75655i.requestFocus();
                z11 = true;
            }
            TextInputLayout textInputLayoutAccountNumber = this.binding.f75655i;
            s.h(textInputLayoutAccountNumber, "textInputLayoutAccountNumber");
            Context context3 = this.localizedContext;
            if (context3 == null) {
                s.y("localizedContext");
                context3 = null;
            }
            String string2 = context3.getString(((t.Invalid) validation2).getReason());
            s.h(string2, "getString(...)");
            rl.m.m(textInputLayoutAccountNumber, string2);
        }
        t validation3 = dVarB.d().getValidation();
        if (validation3 instanceof t.Invalid) {
            if (z11) {
                z12 = z11;
            } else {
                this.binding.f75653g.requestFocus();
            }
            TextInputLayout textInputLayoutAbaRoutingNumber = this.binding.f75653g;
            s.h(textInputLayoutAbaRoutingNumber, "textInputLayoutAbaRoutingNumber");
            Context context4 = this.localizedContext;
            if (context4 == null) {
                s.y("localizedContext");
            } else {
                context = context4;
            }
            String string3 = context.getString(((t.Invalid) validation3).getReason());
            s.h(string3, "getString(...)");
            rl.m.m(textInputLayoutAbaRoutingNumber, string3);
            z11 = z12;
        }
        AddressFormInput addressFormInput = this.binding.f75648b;
        s.h(addressFormInput, "addressFormInput");
        if (addressFormInput.getVisibility() != 0 || dVarB.getAddressState().l()) {
            return;
        }
        this.binding.f75648b.s(z11);
    }

    @Override // ol.i
    public void q(final nf.b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof wc.b)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        wc.b bVar = (wc.b) delegate;
        this.delegate = bVar;
        this.localizedContext = localizedContext;
        u(localizedContext);
        o(coroutineScope);
        w(bVar, coroutineScope);
        r();
        i();
        l();
        this.binding.f75652f.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: yc.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                h.v(delegate, compoundButton, z11);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ h(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        uc.a aVarB = uc.a.b(LayoutInflater.from(context), this);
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
