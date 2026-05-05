package fe;

import ae.h;
import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.adyen.threeds2.R;
import com.google.android.material.textfield.TextInputLayout;
import ee.BlikInputData;
import f70.o0;
import kl.d;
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

/* JADX INFO: compiled from: BlikView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0010J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lfe/c;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "g", "(Landroid/content/Context;)V", "d", "()V", "Lnf/b;", "delegate", "Lf70/o0;", "coroutineScope", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lbe/a;", "a", "Lbe/a;", "binding", "b", "Landroid/content/Context;", "Lde/b;", "c", "Lde/b;", "blikDelegate", "blik_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c extends LinearLayout implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final be.a binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private de.b blikDelegate;

    /* JADX INFO: compiled from: BlikView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lee/a;", "Ll30/j0;", "a", "(Lee/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements l<BlikInputData, j0> {
        a() {
            super(1);
        }

        public final void a(BlikInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.b(c.this.binding.f10293b.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(BlikInputData blikInputData) {
            a(blikInputData);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void d() {
        this.binding.f10293b.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: fe.a
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                c.e(this.f30249a, editable);
            }
        });
        this.binding.f10293b.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: fe.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                c.f(this.f30250a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(c this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        de.b bVar = this$0.blikDelegate;
        if (bVar == null) {
            s.y("blikDelegate");
            bVar = null;
        }
        bVar.a(this$0.new a());
        TextInputLayout textInputLayoutBlikCode = this$0.binding.f10294c;
        s.h(textInputLayoutBlikCode, "textInputLayoutBlikCode");
        m.d(textInputLayoutBlikCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(c this$0, View view, boolean z11) {
        s.i(this$0, "this$0");
        de.b bVar = this$0.blikDelegate;
        Context context = null;
        if (bVar == null) {
            s.y("blikDelegate");
            bVar = null;
        }
        t validation = bVar.b().a().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutBlikCode = this$0.binding.f10294c;
            s.h(textInputLayoutBlikCode, "textInputLayoutBlikCode");
            m.d(textInputLayoutBlikCode);
        } else {
            if (validation.a()) {
                return;
            }
            s.g(validation, "null cannot be cast to non-null type com.adyen.checkout.components.core.internal.ui.model.Validation.Invalid");
            int reason = ((t.Invalid) validation).getReason();
            TextInputLayout textInputLayoutBlikCode2 = this$0.binding.f10294c;
            s.h(textInputLayoutBlikCode2, "textInputLayoutBlikCode");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(reason);
            s.h(string, "getString(...)");
            m.m(textInputLayoutBlikCode2, string);
        }
    }

    private final void g(Context localizedContext) {
        TextInputLayout textInputLayoutBlikCode = this.binding.f10294c;
        s.h(textInputLayoutBlikCode, "textInputLayoutBlikCode");
        m.i(textInputLayoutBlikCode, h.f1686a, localizedContext);
        TextView textViewBlikHeader = this.binding.f10295d;
        s.h(textViewBlikHeader, "textViewBlikHeader");
        m.l(textViewBlikHeader, h.f1687b, localizedContext, false, 4, null);
    }

    @Override // ol.i
    public void p() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        Context context = null;
        if (companion.a().b(aVar)) {
            String name = c.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "highlightValidationErrors", null);
        }
        de.b bVar = this.blikDelegate;
        if (bVar == null) {
            s.y("blikDelegate");
            bVar = null;
        }
        t validation = bVar.b().a().getValidation();
        if (validation.a()) {
            return;
        }
        this.binding.f10294c.requestFocus();
        s.g(validation, "null cannot be cast to non-null type com.adyen.checkout.components.core.internal.ui.model.Validation.Invalid");
        int reason = ((t.Invalid) validation).getReason();
        TextInputLayout textInputLayoutBlikCode = this.binding.f10294c;
        s.h(textInputLayoutBlikCode, "textInputLayoutBlikCode");
        Context context2 = this.localizedContext;
        if (context2 == null) {
            s.y("localizedContext");
        } else {
            context = context2;
        }
        String string = context.getString(reason);
        s.h(string, "getString(...)");
        m.m(textInputLayoutBlikCode, string);
    }

    @Override // ol.i
    public void q(nf.b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof de.b)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        this.blikDelegate = (de.b) delegate;
        this.localizedContext = localizedContext;
        g(localizedContext);
        d();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ c(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        be.a aVarB = be.a.b(LayoutInflater.from(context), this);
        s.h(aVarB, "inflate(...)");
        this.binding = aVarB;
        setOrientation(1);
        int dimension = (int) getResources().getDimension(d.f44801b);
        setPadding(dimension, dimension, dimension, 0);
    }

    @Override // ol.i
    public View getView() {
        return this;
    }
}
