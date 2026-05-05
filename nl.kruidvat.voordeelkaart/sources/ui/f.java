package ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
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
import ol.x;
import rl.m;
import sf.b;
import vi.OnlineBankingInputData;
import vi.OnlineBankingModel;
import x60.r;
import z30.l;

/* JADX INFO: compiled from: OnlineBankingView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010'R\u001e\u0010+\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lui/f;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "c", "(Landroid/content/Context;)V", "Lnf/b;", "delegate", "Lf70/o0;", "coroutineScope", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "()V", "", "enabled", "setEnabled", "(Z)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lri/a;", "a", "Lri/a;", "binding", "Lol/x;", "Lvi/b;", "b", "Lol/x;", "issuersAdapter", "Landroid/content/Context;", "Lui/c;", "d", "Lui/c;", "onlineBankingDelegate", "online-banking-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f extends LinearLayout implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ri.a binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final x<OnlineBankingModel> issuersAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private c<?, ?> onlineBankingDelegate;

    /* JADX INFO: compiled from: OnlineBankingView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lvi/a;", "Ll30/j0;", "a", "(Lvi/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements l<OnlineBankingInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OnlineBankingModel f76210b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(OnlineBankingModel onlineBankingModel) {
            super(1);
            this.f76210b = onlineBankingModel;
        }

        public final void a(OnlineBankingInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.b(this.f76210b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(OnlineBankingInputData onlineBankingInputData) {
            a(onlineBankingInputData);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void c(Context localizedContext) {
        TextInputLayout textInputLayoutOnlineBanking = this.binding.f65908c;
        s.h(textInputLayoutOnlineBanking, "textInputLayoutOnlineBanking");
        m.i(textInputLayoutOnlineBanking, qi.d.f63288a, localizedContext);
        TextView textviewTermsAndConditions = this.binding.f65909d;
        s.h(textviewTermsAndConditions, "textviewTermsAndConditions");
        m.k(textviewTermsAndConditions, qi.d.f63289b, localizedContext, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(f this$0, AppCompatAutoCompleteTextView this_apply, AdapterView adapterView, View view, int i11, long j11) {
        s.i(this$0, "this$0");
        s.i(this_apply, "$this_apply");
        OnlineBankingModel onlineBankingModel = (OnlineBankingModel) this$0.issuersAdapter.getItem(i11);
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        c<?, ?> cVar = null;
        if (companion.a().b(aVar)) {
            String name = this_apply.getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "onItemSelected - " + onlineBankingModel.getName(), null);
        }
        c<?, ?> cVar2 = this$0.onlineBankingDelegate;
        if (cVar2 == null) {
            s.y("onlineBankingDelegate");
        } else {
            cVar = cVar2;
        }
        cVar.a(new a(onlineBankingModel));
        TextInputLayout textInputLayoutOnlineBanking = this$0.binding.f65908c;
        s.h(textInputLayoutOnlineBanking, "textInputLayoutOnlineBanking");
        m.d(textInputLayoutOnlineBanking);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(f this$0, View view) {
        s.i(this$0, "this$0");
        c<?, ?> cVar = this$0.onlineBankingDelegate;
        if (cVar == null) {
            s.y("onlineBankingDelegate");
            cVar = null;
        }
        Context context = this$0.getContext();
        s.h(context, "getContext(...)");
        cVar.U(context);
    }

    @Override // ol.i
    public void p() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        Context context = null;
        if (companion.a().b(aVar)) {
            String name = f.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "highlightValidationErrors", null);
        }
        c<?, ?> cVar = this.onlineBankingDelegate;
        if (cVar == null) {
            s.y("onlineBankingDelegate");
            cVar = null;
        }
        t validation = cVar.b().b().getValidation();
        if (validation.a()) {
            return;
        }
        s.g(validation, "null cannot be cast to non-null type com.adyen.checkout.components.core.internal.ui.model.Validation.Invalid");
        int reason = ((t.Invalid) validation).getReason();
        TextInputLayout textInputLayout = this.binding.f65908c;
        textInputLayout.requestFocus();
        s.f(textInputLayout);
        Context context2 = this.localizedContext;
        if (context2 == null) {
            s.y("localizedContext");
        } else {
            context = context2;
        }
        String string = context.getString(reason);
        s.h(string, "getString(...)");
        m.m(textInputLayout, string);
    }

    @Override // ol.i
    public void q(nf.b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof c)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        this.onlineBankingDelegate = (c) delegate;
        this.localizedContext = localizedContext;
        c(localizedContext);
        x<OnlineBankingModel> xVar = this.issuersAdapter;
        c<?, ?> cVar = this.onlineBankingDelegate;
        if (cVar == null) {
            s.y("onlineBankingDelegate");
            cVar = null;
        }
        xVar.c(cVar.g());
        final AppCompatAutoCompleteTextView appCompatAutoCompleteTextView = this.binding.f65907b;
        appCompatAutoCompleteTextView.setInputType(0);
        appCompatAutoCompleteTextView.setAdapter(this.issuersAdapter);
        appCompatAutoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: ui.d
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
                f.d(this.f76203a, appCompatAutoCompleteTextView, adapterView, view, i11, j11);
            }
        });
        this.binding.f65909d.setOnClickListener(new View.OnClickListener() { // from class: ui.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.e(this.f76205a, view);
            }
        });
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.binding.f65907b.setEnabled(enabled);
        this.binding.f65908c.setEnabled(enabled);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ f(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        ri.a aVarB = ri.a.b(LayoutInflater.from(context), this);
        s.h(aVarB, "inflate(...)");
        this.binding = aVarB;
        this.issuersAdapter = new x<>(context);
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    }

    @Override // ol.i
    public View getView() {
        return this;
    }
}
