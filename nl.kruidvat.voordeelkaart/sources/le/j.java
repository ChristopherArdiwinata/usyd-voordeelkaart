package le;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.adyen.checkout.ui.core.internal.ui.view.AddressFormInput;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.adyen.threeds2.R;
import com.google.android.material.textfield.TextInputLayout;
import f70.o0;
import ke.BoletoInputData;
import ke.BoletoOutputData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import of.t;
import rl.m;
import x60.r;
import z30.l;

/* JADX INFO: compiled from: BoletoView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u0010J'\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010\u0010J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lle/j;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "x", "(Landroid/content/Context;)V", "r", "()V", "u", "y", "Lf70/o0;", "coroutineScope", "j", "(Lf70/o0;)V", "", "isEmailVisible", "k", "(Z)V", "m", "Lnf/b;", "delegate", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lhe/a;", "a", "Lhe/a;", "binding", "b", "Landroid/content/Context;", "Lje/b;", "c", "Lje/b;", "boletoDelegate", "boleto_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j extends LinearLayout implements ol.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final he.a binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private je.b boletoDelegate;

    /* JADX INFO: compiled from: BoletoView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lke/d;", "Ll30/j0;", "a", "(Lke/d;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements l<BoletoInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f48087b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z11) {
            super(1);
            this.f48087b = z11;
        }

        public final void a(BoletoInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.i(this.f48087b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(BoletoInputData boletoInputData) {
            a(boletoInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BoletoView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lke/d;", "Ll30/j0;", "a", "(Lke/d;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements l<BoletoInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f48088b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Editable editable) {
            super(1);
            this.f48088b = editable;
        }

        public final void a(BoletoInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.j(r.m1(this.f48088b.toString()).toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(BoletoInputData boletoInputData) {
            a(boletoInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BoletoView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lke/d;", "Ll30/j0;", "a", "(Lke/d;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends u implements l<BoletoInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f48089b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Editable editable) {
            super(1);
            this.f48089b = editable;
        }

        public final void a(BoletoInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.g(this.f48089b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(BoletoInputData boletoInputData) {
            a(boletoInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BoletoView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lke/d;", "Ll30/j0;", "a", "(Lke/d;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends u implements l<BoletoInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f48090b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Editable editable) {
            super(1);
            this.f48090b = editable;
        }

        public final void a(BoletoInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.h(this.f48090b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(BoletoInputData boletoInputData) {
            a(boletoInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BoletoView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lke/d;", "Ll30/j0;", "a", "(Lke/d;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends u implements l<BoletoInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f48091b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Editable editable) {
            super(1);
            this.f48091b = editable;
        }

        public final void a(BoletoInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.k(this.f48091b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(BoletoInputData boletoInputData) {
            a(boletoInputData);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(j this$0, View view, boolean z11) {
        s.i(this$0, "this$0");
        je.b bVar = this$0.boletoDelegate;
        Context context = null;
        if (bVar == null) {
            s.y("boletoDelegate");
            bVar = null;
        }
        t validation = bVar.b().f().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutSocialSecurityNumber = this$0.binding.f34937k;
            s.h(textInputLayoutSocialSecurityNumber, "textInputLayoutSocialSecurityNumber");
            m.d(textInputLayoutSocialSecurityNumber);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutSocialSecurityNumber2 = this$0.binding.f34937k;
            s.h(textInputLayoutSocialSecurityNumber2, "textInputLayoutSocialSecurityNumber");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            m.m(textInputLayoutSocialSecurityNumber2, string);
        }
    }

    private final void j(o0 coroutineScope) {
        AddressFormInput addressFormInput = this.binding.f34928b;
        je.b bVar = this.boletoDelegate;
        if (bVar == null) {
            s.y("boletoDelegate");
            bVar = null;
        }
        addressFormInput.r(bVar, coroutineScope);
    }

    private final void k(boolean isEmailVisible) {
        SwitchCompat switchSendEmailCopy = this.binding.f34933g;
        s.h(switchSendEmailCopy, "switchSendEmailCopy");
        switchSendEmailCopy.setVisibility(isEmailVisible ? 0 : 8);
        if (isEmailVisible) {
            this.binding.f34933g.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: le.c
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    j.l(this.f48077a, compoundButton, z11);
                }
            });
            m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(j this$0, CompoundButton compoundButton, boolean z11) {
        s.i(this$0, "this$0");
        TextInputLayout textInputLayoutShopperEmail = this$0.binding.f34936j;
        s.h(textInputLayoutShopperEmail, "textInputLayoutShopperEmail");
        int i11 = z11 ? 0 : 8;
        textInputLayoutShopperEmail.setVisibility(i11);
        EditText editText = textInputLayoutShopperEmail.getEditText();
        if (editText != null) {
            editText.setVisibility(i11);
            editText.setFocusable(z11);
            editText.setFocusableInTouchMode(z11);
        }
        if (z11) {
            this$0.binding.f34931e.requestFocus();
            AdyenTextInputEditText editTextShopperEmail = this$0.binding.f34931e;
            s.h(editTextShopperEmail, "editTextShopperEmail");
            m.n(editTextShopperEmail);
        } else {
            this$0.binding.f34931e.clearFocus();
            m.e(this$0);
        }
        je.b bVar = this$0.boletoDelegate;
        if (bVar == null) {
            s.y("boletoDelegate");
            bVar = null;
        }
        bVar.a(new a(z11));
    }

    private final void m() {
        this.binding.f34931e.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: le.h
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                j.n(this.f48082a, editable);
            }
        });
        this.binding.f34931e.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: le.i
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                j.o(this.f48083a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(j this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        je.b bVar = this$0.boletoDelegate;
        if (bVar == null) {
            s.y("boletoDelegate");
            bVar = null;
        }
        bVar.a(new b(it));
        TextInputLayout textInputLayoutShopperEmail = this$0.binding.f34936j;
        s.h(textInputLayoutShopperEmail, "textInputLayoutShopperEmail");
        m.d(textInputLayoutShopperEmail);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(j this$0, View view, boolean z11) {
        s.i(this$0, "this$0");
        je.b bVar = this$0.boletoDelegate;
        Context context = null;
        if (bVar == null) {
            s.y("boletoDelegate");
            bVar = null;
        }
        t validation = bVar.b().e().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutShopperEmail = this$0.binding.f34936j;
            s.h(textInputLayoutShopperEmail, "textInputLayoutShopperEmail");
            m.d(textInputLayoutShopperEmail);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutShopperEmail2 = this$0.binding.f34936j;
            s.h(textInputLayoutShopperEmail2, "textInputLayoutShopperEmail");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            m.m(textInputLayoutShopperEmail2, string);
        }
    }

    private final void r() {
        this.binding.f34929c.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: le.f
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                j.s(this.f48080a, editable);
            }
        });
        this.binding.f34929c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: le.g
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                j.t(this.f48081a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(j this$0, Editable editable) {
        s.i(this$0, "this$0");
        s.i(editable, "editable");
        je.b bVar = this$0.boletoDelegate;
        if (bVar == null) {
            s.y("boletoDelegate");
            bVar = null;
        }
        bVar.a(new c(editable));
        TextInputLayout textInputLayoutFirstName = this$0.binding.f34934h;
        s.h(textInputLayoutFirstName, "textInputLayoutFirstName");
        m.d(textInputLayoutFirstName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(j this$0, View view, boolean z11) {
        s.i(this$0, "this$0");
        je.b bVar = this$0.boletoDelegate;
        Context context = null;
        if (bVar == null) {
            s.y("boletoDelegate");
            bVar = null;
        }
        t validation = bVar.b().c().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutFirstName = this$0.binding.f34934h;
            s.h(textInputLayoutFirstName, "textInputLayoutFirstName");
            m.d(textInputLayoutFirstName);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutFirstName2 = this$0.binding.f34934h;
            s.h(textInputLayoutFirstName2, "textInputLayoutFirstName");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            m.m(textInputLayoutFirstName2, string);
        }
    }

    private final void u() {
        this.binding.f34930d.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: le.a
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                j.v(this.f48075a, editable);
            }
        });
        this.binding.f34930d.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: le.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                j.w(this.f48076a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(j this$0, Editable editable) {
        s.i(this$0, "this$0");
        s.i(editable, "editable");
        je.b bVar = this$0.boletoDelegate;
        if (bVar == null) {
            s.y("boletoDelegate");
            bVar = null;
        }
        bVar.a(new d(editable));
        TextInputLayout textInputLayoutLastName = this$0.binding.f34935i;
        s.h(textInputLayoutLastName, "textInputLayoutLastName");
        m.d(textInputLayoutLastName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(j this$0, View view, boolean z11) {
        s.i(this$0, "this$0");
        je.b bVar = this$0.boletoDelegate;
        Context context = null;
        if (bVar == null) {
            s.y("boletoDelegate");
            bVar = null;
        }
        t validation = bVar.b().d().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutLastName = this$0.binding.f34935i;
            s.h(textInputLayoutLastName, "textInputLayoutLastName");
            m.d(textInputLayoutLastName);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutLastName2 = this$0.binding.f34935i;
            s.h(textInputLayoutLastName2, "textInputLayoutLastName");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            m.m(textInputLayoutLastName2, string);
        }
    }

    private final void x(Context localizedContext) {
        TextView textViewPersonalInformationHeader = this.binding.f34938l;
        s.h(textViewPersonalInformationHeader, "textViewPersonalInformationHeader");
        m.l(textViewPersonalInformationHeader, ge.h.f32187d, localizedContext, false, 4, null);
        TextInputLayout textInputLayoutFirstName = this.binding.f34934h;
        s.h(textInputLayoutFirstName, "textInputLayoutFirstName");
        m.i(textInputLayoutFirstName, ge.h.f32185b, localizedContext);
        TextInputLayout textInputLayoutLastName = this.binding.f34935i;
        s.h(textInputLayoutLastName, "textInputLayoutLastName");
        m.i(textInputLayoutLastName, ge.h.f32186c, localizedContext);
        TextInputLayout textInputLayoutSocialSecurityNumber = this.binding.f34937k;
        s.h(textInputLayoutSocialSecurityNumber, "textInputLayoutSocialSecurityNumber");
        m.i(textInputLayoutSocialSecurityNumber, ge.h.f32189f, localizedContext);
        this.binding.f34928b.F(localizedContext);
        SwitchCompat switchSendEmailCopy = this.binding.f34933g;
        s.h(switchSendEmailCopy, "switchSendEmailCopy");
        m.l(switchSendEmailCopy, ge.h.f32184a, localizedContext, false, 4, null);
        TextInputLayout textInputLayoutShopperEmail = this.binding.f34936j;
        s.h(textInputLayoutShopperEmail, "textInputLayoutShopperEmail");
        m.i(textInputLayoutShopperEmail, ge.h.f32188e, localizedContext);
    }

    private final void y() {
        this.binding.f34932f.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: le.d
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                j.z(this.f48078a, editable);
            }
        });
        this.binding.f34932f.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: le.e
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                j.A(this.f48079a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(j this$0, Editable editable) {
        s.i(this$0, "this$0");
        s.i(editable, "editable");
        je.b bVar = this$0.boletoDelegate;
        if (bVar == null) {
            s.y("boletoDelegate");
            bVar = null;
        }
        bVar.a(new e(editable));
        TextInputLayout textInputLayoutSocialSecurityNumber = this$0.binding.f34937k;
        s.h(textInputLayoutSocialSecurityNumber, "textInputLayoutSocialSecurityNumber");
        m.d(textInputLayoutSocialSecurityNumber);
    }

    @Override // ol.i
    public void p() {
        boolean z11;
        je.b bVar = this.boletoDelegate;
        Context context = null;
        if (bVar == null) {
            s.y("boletoDelegate");
            bVar = null;
        }
        BoletoOutputData eVarB = bVar.b();
        t validation = eVarB.c().getValidation();
        TextInputLayout textInputLayoutFirstName = this.binding.f34934h;
        s.h(textInputLayoutFirstName, "textInputLayoutFirstName");
        boolean z12 = true;
        if (textInputLayoutFirstName.getVisibility() == 0 && (validation instanceof t.Invalid)) {
            this.binding.f34934h.requestFocus();
            TextInputLayout textInputLayoutFirstName2 = this.binding.f34934h;
            s.h(textInputLayoutFirstName2, "textInputLayoutFirstName");
            Context context2 = this.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
                context2 = null;
            }
            String string = context2.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            m.m(textInputLayoutFirstName2, string);
            z11 = true;
        } else {
            z11 = false;
        }
        t validation2 = eVarB.d().getValidation();
        TextInputLayout textInputLayoutLastName = this.binding.f34935i;
        s.h(textInputLayoutLastName, "textInputLayoutLastName");
        if (textInputLayoutLastName.getVisibility() == 0 && (validation2 instanceof t.Invalid)) {
            if (!z11) {
                this.binding.f34935i.requestFocus();
                z11 = true;
            }
            TextInputLayout textInputLayoutLastName2 = this.binding.f34935i;
            s.h(textInputLayoutLastName2, "textInputLayoutLastName");
            Context context3 = this.localizedContext;
            if (context3 == null) {
                s.y("localizedContext");
                context3 = null;
            }
            String string2 = context3.getString(((t.Invalid) validation2).getReason());
            s.h(string2, "getString(...)");
            m.m(textInputLayoutLastName2, string2);
        }
        t validation3 = eVarB.f().getValidation();
        TextInputLayout textInputLayoutSocialSecurityNumber = this.binding.f34937k;
        s.h(textInputLayoutSocialSecurityNumber, "textInputLayoutSocialSecurityNumber");
        if (textInputLayoutSocialSecurityNumber.getVisibility() == 0 && (validation3 instanceof t.Invalid)) {
            if (z11) {
                z12 = z11;
            } else {
                this.binding.f34937k.requestFocus();
            }
            TextInputLayout textInputLayoutSocialSecurityNumber2 = this.binding.f34937k;
            s.h(textInputLayoutSocialSecurityNumber2, "textInputLayoutSocialSecurityNumber");
            Context context4 = this.localizedContext;
            if (context4 == null) {
                s.y("localizedContext");
                context4 = null;
            }
            String string3 = context4.getString(((t.Invalid) validation3).getReason());
            s.h(string3, "getString(...)");
            m.m(textInputLayoutSocialSecurityNumber2, string3);
            z11 = z12;
        }
        AddressFormInput addressFormInput = this.binding.f34928b;
        s.h(addressFormInput, "addressFormInput");
        if (addressFormInput.getVisibility() == 0 && !eVarB.getAddressState().l()) {
            this.binding.f34928b.s(z11);
        }
        t validation4 = eVarB.e().getValidation();
        if (validation4 instanceof t.Invalid) {
            TextInputLayout textInputLayoutShopperEmail = this.binding.f34936j;
            s.h(textInputLayoutShopperEmail, "textInputLayoutShopperEmail");
            if (textInputLayoutShopperEmail.getVisibility() == 0) {
                if (!z11) {
                    this.binding.f34936j.requestFocus();
                }
                TextInputLayout textInputLayoutShopperEmail2 = this.binding.f34936j;
                s.h(textInputLayoutShopperEmail2, "textInputLayoutShopperEmail");
                Context context5 = this.localizedContext;
                if (context5 == null) {
                    s.y("localizedContext");
                } else {
                    context = context5;
                }
                String string4 = context.getString(((t.Invalid) validation4).getReason());
                s.h(string4, "getString(...)");
                m.m(textInputLayoutShopperEmail2, string4);
            }
        }
    }

    @Override // ol.i
    public void q(nf.b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof je.b)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        je.b bVar = (je.b) delegate;
        this.boletoDelegate = bVar;
        this.localizedContext = localizedContext;
        x(localizedContext);
        r();
        u();
        y();
        j(coroutineScope);
        k(bVar.b().getIsEmailVisible());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ j(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        he.a aVarB = he.a.b(LayoutInflater.from(context), this);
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
