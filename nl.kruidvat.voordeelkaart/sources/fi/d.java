package fi;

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
import com.modiface.mfecommon.utils.h;
import ei.MBWayInputData;
import f70.o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import of.t;
import ol.i;
import ol.k;
import pl.CountryModel;
import rl.m;
import sf.b;
import x60.r;
import z30.l;

/* JADX INFO: compiled from: MbWayView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\rJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u0017\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\u0014\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lfi/d;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ll30/j0;", "f", "()V", "d", "Lpl/h;", "countryModel", "i", "(Lpl/h;)V", "Lnf/b;", "delegate", "Lf70/o0;", "coroutineScope", "localizedContext", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lbi/a;", "a", "Lbi/a;", "binding", "b", "Landroid/content/Context;", "Ldi/b;", "c", "Ldi/b;", "mbway_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d extends LinearLayout implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final bi.a binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private di.b delegate;

    /* JADX INFO: compiled from: MbWayView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lei/a;", "Ll30/j0;", "a", "(Lei/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements l<MBWayInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f30473b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Editable editable) {
            super(1);
            this.f30473b = editable;
        }

        public final void a(MBWayInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.d(this.f30473b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(MBWayInputData mBWayInputData) {
            a(mBWayInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MbWayView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lei/a;", "Ll30/j0;", "a", "(Lei/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements l<MBWayInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CountryModel f30474b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(CountryModel countryModel) {
            super(1);
            this.f30474b = countryModel;
        }

        public final void a(MBWayInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.c(this.f30474b.getCallingCode());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(MBWayInputData mBWayInputData) {
            a(mBWayInputData);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void d() {
        di.b bVar = this.delegate;
        di.b bVar2 = null;
        if (bVar == null) {
            s.y("delegate");
            bVar = null;
        }
        List<CountryModel> listJ = bVar.j();
        Context context = getContext();
        s.h(context, "getContext(...)");
        Context context2 = this.localizedContext;
        if (context2 == null) {
            s.y("localizedContext");
            context2 = null;
        }
        final k kVar = new k(context, context2);
        kVar.b(listJ);
        AppCompatAutoCompleteTextView appCompatAutoCompleteTextView = this.binding.f10514b;
        appCompatAutoCompleteTextView.setInputType(0);
        appCompatAutoCompleteTextView.setAdapter(kVar);
        appCompatAutoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: fi.c
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
                d.e(kVar, this, adapterView, view, i11, j11);
            }
        });
        di.b bVar3 = this.delegate;
        if (bVar3 == null) {
            s.y("delegate");
        } else {
            bVar2 = bVar3;
        }
        CountryModel countryModelI = bVar2.i();
        if (countryModelI != null) {
            this.binding.f10514b.setText(countryModelI.d());
            i(countryModelI);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(k adapter, d this$0, AdapterView adapterView, View view, int i11, long j11) {
        s.i(adapter, "$adapter");
        s.i(this$0, "this$0");
        this$0.i(adapter.getItem(i11));
    }

    private final void f() {
        this.binding.f10515c.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: fi.a
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                d.g(this.f30466a, editable);
            }
        });
        this.binding.f10515c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: fi.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                d.h(this.f30467a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(d this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        di.b bVar = this$0.delegate;
        if (bVar == null) {
            s.y("delegate");
            bVar = null;
        }
        bVar.a(new a(it));
        TextInputLayout textInputLayoutMobileNumber = this$0.binding.f10518f;
        s.h(textInputLayoutMobileNumber, "textInputLayoutMobileNumber");
        m.d(textInputLayoutMobileNumber);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(d this$0, View view, boolean z11) {
        s.i(this$0, "this$0");
        di.b bVar = this$0.delegate;
        Context context = null;
        if (bVar == null) {
            s.y("delegate");
            bVar = null;
        }
        t validation = bVar.b().a().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutMobileNumber = this$0.binding.f10518f;
            s.h(textInputLayoutMobileNumber, "textInputLayoutMobileNumber");
            m.d(textInputLayoutMobileNumber);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutMobileNumber2 = this$0.binding.f10518f;
            s.h(textInputLayoutMobileNumber2, "textInputLayoutMobileNumber");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            m.m(textInputLayoutMobileNumber2, string);
        }
    }

    private final void i(CountryModel countryModel) {
        di.b bVar = this.delegate;
        if (bVar == null) {
            s.y("delegate");
            bVar = null;
        }
        bVar.a(new b(countryModel));
    }

    @Override // ol.i
    public void p() {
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
        di.b bVar = this.delegate;
        if (bVar == null) {
            s.y("delegate");
            bVar = null;
        }
        t validation = bVar.b().a().getValidation();
        if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutMobileNumber = this.binding.f10518f;
            s.h(textInputLayoutMobileNumber, "textInputLayoutMobileNumber");
            Context context2 = this.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            s.h(string, "getString(...)");
            m.m(textInputLayoutMobileNumber, string);
        }
    }

    @Override // ol.i
    public void q(nf.b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof di.b)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        this.delegate = (di.b) delegate;
        this.localizedContext = localizedContext;
        f();
        d();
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
        bi.a aVarB = bi.a.b(LayoutInflater.from(context), this);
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
