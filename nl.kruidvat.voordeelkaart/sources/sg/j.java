package sg;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.adyen.threeds2.R;
import com.google.android.material.textfield.TextInputLayout;
import f70.o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import of.t;
import ol.k;
import pl.CountryModel;
import rg.EContextInputData;
import rg.EContextOutputData;
import rl.m;
import z30.l;

/* JADX INFO: compiled from: EContextView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0010J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0010J'\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010\u0010J\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u001e\u0010\u001a\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, d2 = {"Lsg/j;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "w", "(Landroid/content/Context;)V", "o", "()V", "t", "j", "Lpl/h;", "country", "A", "(Lpl/h;)V", "x", "l", "Lnf/b;", "delegate", "Lf70/o0;", "coroutineScope", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lng/a;", "a", "Lng/a;", "binding", "Lol/k;", "b", "Lol/k;", "countryAdapter", "c", "Landroid/content/Context;", "Lqg/c;", "d", "Lqg/c;", "econtext_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j extends LinearLayout implements ol.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ng.a binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private k countryAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private qg.c<?, ?> delegate;

    /* JADX INFO: compiled from: EContextView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrg/a;", "Ll30/j0;", "a", "(Lrg/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements l<EContextInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f69136b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Editable editable) {
            super(1);
            this.f69136b = editable;
        }

        public final void a(EContextInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.g(this.f69136b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(EContextInputData eContextInputData) {
            a(eContextInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: EContextView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrg/a;", "Ll30/j0;", "a", "(Lrg/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements l<EContextInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f69137b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Editable editable) {
            super(1);
            this.f69137b = editable;
        }

        public final void a(EContextInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.h(this.f69137b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(EContextInputData eContextInputData) {
            a(eContextInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: EContextView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrg/a;", "Ll30/j0;", "a", "(Lrg/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends u implements l<EContextInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f69138b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Editable editable) {
            super(1);
            this.f69138b = editable;
        }

        public final void a(EContextInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.i(this.f69138b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(EContextInputData eContextInputData) {
            a(eContextInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: EContextView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrg/a;", "Ll30/j0;", "a", "(Lrg/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends u implements l<EContextInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f69139b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Editable editable) {
            super(1);
            this.f69139b = editable;
        }

        public final void a(EContextInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.j(this.f69139b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(EContextInputData eContextInputData) {
            a(eContextInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: EContextView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrg/a;", "Ll30/j0;", "a", "(Lrg/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends u implements l<EContextInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CountryModel f69140b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(CountryModel countryModel) {
            super(1);
            this.f69140b = countryModel;
        }

        public final void a(EContextInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.f(this.f69140b.getCallingCode());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(EContextInputData eContextInputData) {
            a(eContextInputData);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void A(CountryModel country) {
        qg.c<?, ?> cVar = this.delegate;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        cVar.a(new e(country));
    }

    private final void j() {
        AppCompatAutoCompleteTextView autoCompleteTextViewCountry = this.binding.f52691b;
        s.h(autoCompleteTextViewCountry, "autoCompleteTextViewCountry");
        qg.c<?, ?> cVar = this.delegate;
        qg.c<?, ?> cVar2 = null;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        List<CountryModel> listJ = cVar.j();
        Context context = getContext();
        s.h(context, "getContext(...)");
        Context context2 = this.localizedContext;
        if (context2 == null) {
            s.y("localizedContext");
            context2 = null;
        }
        k kVar = new k(context, context2);
        kVar.b(listJ);
        this.countryAdapter = kVar;
        autoCompleteTextViewCountry.setInputType(0);
        autoCompleteTextViewCountry.setAdapter(this.countryAdapter);
        autoCompleteTextViewCountry.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: sg.c
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
                j.k(this.f69125a, adapterView, view, i11, j11);
            }
        });
        qg.c<?, ?> cVar3 = this.delegate;
        if (cVar3 == null) {
            s.y("delegate");
        } else {
            cVar2 = cVar3;
        }
        CountryModel countryModelI = cVar2.i();
        if (countryModelI != null) {
            autoCompleteTextViewCountry.setText(countryModelI.d());
            A(countryModelI);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(j this$0, AdapterView adapterView, View view, int i11, long j11) {
        CountryModel item;
        s.i(this$0, "this$0");
        k kVar = this$0.countryAdapter;
        if (kVar == null || (item = kVar.getItem(i11)) == null) {
            return;
        }
        this$0.A(item);
    }

    private final void l() {
        AdyenTextInputEditText adyenTextInputEditText = this.binding.f52692c;
        if (adyenTextInputEditText == null) {
            adyenTextInputEditText = null;
        }
        if (adyenTextInputEditText != null) {
            adyenTextInputEditText.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: sg.h
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    j.m(this.f69130a, editable);
                }
            });
        }
        if (adyenTextInputEditText == null) {
            return;
        }
        adyenTextInputEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: sg.i
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                j.n(this.f69131a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(j this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        qg.c<?, ?> cVar = this$0.delegate;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        cVar.a(new a(it));
        this$0.binding.f52698i.setError(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(j this$0, View view, boolean z11) {
        s.i(this$0, "this$0");
        qg.c<?, ?> cVar = this$0.delegate;
        Context context = null;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        t validation = cVar.b().a().getValidation();
        if (z11) {
            this$0.binding.f52698i.setError(null);
            return;
        }
        if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayout = this$0.binding.f52698i;
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            textInputLayout.setError(context.getString(((t.Invalid) validation).getReason()));
        }
    }

    private final void o() {
        this.binding.f52693d.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: sg.f
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                j.r(this.f69128a, editable);
            }
        });
        this.binding.f52693d.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: sg.g
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                j.s(this.f69129a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(j this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        qg.c<?, ?> cVar = this$0.delegate;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        cVar.a(new b(it));
        this$0.binding.f52699j.setError(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(j this$0, View view, boolean z11) {
        s.i(this$0, "this$0");
        qg.c<?, ?> cVar = this$0.delegate;
        Context context = null;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        t validation = cVar.b().b().getValidation();
        if (z11) {
            this$0.binding.f52699j.setError(null);
            return;
        }
        if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayout = this$0.binding.f52699j;
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            textInputLayout.setError(context.getString(((t.Invalid) validation).getReason()));
        }
    }

    private final void t() {
        AdyenTextInputEditText adyenTextInputEditText = this.binding.f52694e;
        if (adyenTextInputEditText == null) {
            adyenTextInputEditText = null;
        }
        if (adyenTextInputEditText != null) {
            adyenTextInputEditText.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: sg.d
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    j.u(this.f69126a, editable);
                }
            });
        }
        if (adyenTextInputEditText == null) {
            return;
        }
        adyenTextInputEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: sg.e
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                j.v(this.f69127a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(j this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        qg.c<?, ?> cVar = this$0.delegate;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        cVar.a(new c(it));
        this$0.binding.f52700k.setError(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(j this$0, View view, boolean z11) {
        s.i(this$0, "this$0");
        qg.c<?, ?> cVar = this$0.delegate;
        Context context = null;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        t validation = cVar.b().c().getValidation();
        if (z11) {
            this$0.binding.f52700k.setError(null);
            return;
        }
        if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayout = this$0.binding.f52700k;
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            textInputLayout.setError(context.getString(((t.Invalid) validation).getReason()));
        }
    }

    private final void w(Context localizedContext) {
        TextInputLayout textInputLayoutFirstName = this.binding.f52699j;
        s.h(textInputLayoutFirstName, "textInputLayoutFirstName");
        m.i(textInputLayoutFirstName, mg.d.f49844a, localizedContext);
        TextInputLayout textInputLayoutLastName = this.binding.f52700k;
        s.h(textInputLayoutLastName, "textInputLayoutLastName");
        m.i(textInputLayoutLastName, mg.d.f49845b, localizedContext);
        TextInputLayout textInputLayoutMobileNumber = this.binding.f52701l;
        s.h(textInputLayoutMobileNumber, "textInputLayoutMobileNumber");
        m.i(textInputLayoutMobileNumber, mg.d.f49846c, localizedContext);
        TextInputLayout textInputLayoutEmailAddress = this.binding.f52698i;
        s.h(textInputLayoutEmailAddress, "textInputLayoutEmailAddress");
        m.i(textInputLayoutEmailAddress, mg.d.f49847d, localizedContext);
    }

    private final void x() {
        AdyenTextInputEditText adyenTextInputEditText = this.binding.f52695f;
        if (adyenTextInputEditText == null) {
            adyenTextInputEditText = null;
        }
        if (adyenTextInputEditText != null) {
            adyenTextInputEditText.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: sg.a
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    j.y(this.f69123a, editable);
                }
            });
        }
        if (adyenTextInputEditText == null) {
            return;
        }
        adyenTextInputEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: sg.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                j.z(this.f69124a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(j this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        qg.c<?, ?> cVar = this$0.delegate;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        cVar.a(new d(it));
        this$0.binding.f52701l.setError(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(j this$0, View view, boolean z11) {
        s.i(this$0, "this$0");
        qg.c<?, ?> cVar = this$0.delegate;
        Context context = null;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        t validation = cVar.b().d().getValidation();
        if (z11) {
            this$0.binding.f52701l.setError(null);
            return;
        }
        if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayout = this$0.binding.f52701l;
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            textInputLayout.setError(context.getString(((t.Invalid) validation).getReason()));
        }
    }

    @Override // ol.i
    public void p() {
        boolean z11;
        qg.c<?, ?> cVar = this.delegate;
        Context context = null;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        EContextOutputData eContextOutputDataB = cVar.b();
        t validation = eContextOutputDataB.b().getValidation();
        boolean z12 = true;
        if (validation instanceof t.Invalid) {
            this.binding.f52693d.requestFocus();
            TextInputLayout textInputLayout = this.binding.f52699j;
            Context context2 = this.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
                context2 = null;
            }
            textInputLayout.setError(context2.getString(((t.Invalid) validation).getReason()));
            z11 = true;
        } else {
            z11 = false;
        }
        t validation2 = eContextOutputDataB.c().getValidation();
        if (validation2 instanceof t.Invalid) {
            if (!z11) {
                this.binding.f52694e.requestFocus();
                z11 = true;
            }
            TextInputLayout textInputLayout2 = this.binding.f52700k;
            Context context3 = this.localizedContext;
            if (context3 == null) {
                s.y("localizedContext");
                context3 = null;
            }
            textInputLayout2.setError(context3.getString(((t.Invalid) validation2).getReason()));
        }
        t validation3 = eContextOutputDataB.d().getValidation();
        if (validation3 instanceof t.Invalid) {
            if (z11) {
                z12 = z11;
            } else {
                this.binding.f52695f.requestFocus();
            }
            TextInputLayout textInputLayout3 = this.binding.f52701l;
            Context context4 = this.localizedContext;
            if (context4 == null) {
                s.y("localizedContext");
                context4 = null;
            }
            textInputLayout3.setError(context4.getString(((t.Invalid) validation3).getReason()));
            z11 = z12;
        }
        t validation4 = eContextOutputDataB.a().getValidation();
        if (validation4 instanceof t.Invalid) {
            if (!z11) {
                this.binding.f52692c.requestFocus();
            }
            TextInputLayout textInputLayout4 = this.binding.f52698i;
            Context context5 = this.localizedContext;
            if (context5 == null) {
                s.y("localizedContext");
            } else {
                context = context5;
            }
            textInputLayout4.setError(context.getString(((t.Invalid) validation4).getReason()));
        }
    }

    @Override // ol.i
    public void q(nf.b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof qg.c)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        this.delegate = (qg.c) delegate;
        this.localizedContext = localizedContext;
        w(localizedContext);
        o();
        t();
        j();
        x();
        l();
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
        ng.a aVarB = ng.a.b(LayoutInflater.from(context), this);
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
