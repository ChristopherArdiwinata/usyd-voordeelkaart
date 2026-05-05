package mj;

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
import com.modiface.mfecommon.utils.h;
import f70.o0;
import hj.e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import lj.PayByBankOutputData;
import ol.i;
import sf.b;
import x60.r;
import yh.IssuerModel;
import z30.l;

/* JADX INFO: compiled from: PayByBankView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ'\u0010!\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020 2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010\u001eJ\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\u0016\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00100¨\u00062"}, d2 = {"Lmj/d;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkj/c;", "delegate", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "h", "(Lkj/c;Lf70/o0;)V", "Llj/b;", "outputData", "j", "(Llj/b;)V", "localizedContext", "e", "(Landroid/content/Context;)V", "Lyh/e;", "issuerModel", "i", "(Lyh/e;)V", "f", "()V", "d", "Lnf/b;", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lij/a;", "a", "Lij/a;", "binding", "b", "Landroid/content/Context;", "c", "Lkj/c;", "Lmj/a;", "Lmj/a;", "payByBankRecyclerAdapter", "paybybank_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d extends LinearLayout implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ij.a binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private kj.c delegate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private mj.a payByBankRecyclerAdapter;

    /* JADX INFO: compiled from: PayByBankView.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class a extends p implements l<IssuerModel, j0> {
        a(Object obj) {
            super(1, obj, d.class, "onItemClicked", "onItemClicked(Lcom/adyen/checkout/issuerlist/internal/ui/model/IssuerModel;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(IssuerModel issuerModel) {
            m(issuerModel);
            return j0.f45804a;
        }

        public final void m(IssuerModel p02) {
            s.i(p02, "p0");
            ((d) this.receiver).i(p02);
        }
    }

    /* JADX INFO: compiled from: PayByBankView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Llj/a;", "Ll30/j0;", "a", "(Llj/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements l<lj.a, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f49902b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Editable editable) {
            super(1);
            this.f49902b = editable;
        }

        public final void a(lj.a updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.c(this.f49902b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(lj.a aVar) {
            a(aVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayByBankView.kt */
    @f(c = "com.adyen.checkout.paybybank.internal.ui.view.PayByBankView$observeDelegate$1", f = "PayByBankView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Llj/b;", "it", "Ll30/j0;", "<anonymous>", "(Llj/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements z30.p<PayByBankOutputData, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f49903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f49904b;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(PayByBankOutputData payByBankOutputData, Continuation<? super j0> continuation) {
            return ((c) create(payByBankOutputData, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = d.this.new c(continuation);
            cVar.f49904b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f49903a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            d.this.j((PayByBankOutputData) this.f49904b);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: mj.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayByBankView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Llj/a;", "Ll30/j0;", "a", "(Llj/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class C0747d extends u implements l<lj.a, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ IssuerModel f49906b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0747d(IssuerModel issuerModel) {
            super(1);
            this.f49906b = issuerModel;
        }

        public final void a(lj.a updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.d(this.f49906b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(lj.a aVar) {
            a(aVar);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void d() {
        kj.c cVar = this.delegate;
        kj.c cVar2 = null;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        mj.a aVar = new mj.a(cVar.X(), new a(this));
        kj.c cVar3 = this.delegate;
        if (cVar3 == null) {
            s.y("delegate");
        } else {
            cVar2 = cVar3;
        }
        aVar.E(cVar2.g());
        this.payByBankRecyclerAdapter = aVar;
        this.binding.f38546c.setAdapter(aVar);
    }

    private final void e(Context localizedContext) {
        TextInputLayout textInputLayoutSearchQuery = this.binding.f38547d;
        s.h(textInputLayoutSearchQuery, "textInputLayoutSearchQuery");
        rl.m.i(textInputLayoutSearchQuery, e.f35313b, localizedContext);
        TextView textViewNoMatchingIssuers = this.binding.f38548e;
        s.h(textViewNoMatchingIssuers, "textViewNoMatchingIssuers");
        rl.m.l(textViewNoMatchingIssuers, e.f35312a, localizedContext, false, 4, null);
    }

    private final void f() {
        this.binding.f38545b.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: mj.c
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                d.g(this.f49897a, editable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(d this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        kj.c cVar = this$0.delegate;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        cVar.a(new b(it));
    }

    private final void h(kj.c delegate, o0 coroutineScope) {
        i70.i.K(i70.i.P(delegate.c(), new c(null)), coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(IssuerModel issuerModel) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        kj.c cVar = null;
        if (companion.a().b(aVar)) {
            String name = d.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "onItemClicked - " + issuerModel.getName(), null);
        }
        kj.c cVar2 = this.delegate;
        if (cVar2 == null) {
            s.y("delegate");
            cVar2 = null;
        }
        cVar2.a(new C0747d(issuerModel));
        kj.c cVar3 = this.delegate;
        if (cVar3 == null) {
            s.y("delegate");
        } else {
            cVar = cVar3;
        }
        cVar.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(PayByBankOutputData outputData) {
        mj.a aVar = this.payByBankRecyclerAdapter;
        if (aVar != null) {
            aVar.E(outputData.a());
        }
        TextView textViewNoMatchingIssuers = this.binding.f38548e;
        s.h(textViewNoMatchingIssuers, "textViewNoMatchingIssuers");
        textViewNoMatchingIssuers.setVisibility(outputData.a().isEmpty() ? 0 : 8);
    }

    @Override // ol.i
    public void q(nf.b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof kj.c)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        kj.c cVar = (kj.c) delegate;
        this.delegate = cVar;
        this.localizedContext = localizedContext;
        e(localizedContext);
        h(cVar, coroutineScope);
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
        ij.a aVarB = ij.a.b(LayoutInflater.from(context), this);
        s.h(aVarB, "inflate(...)");
        this.binding = aVarB;
        setOrientation(1);
        setPadding(0, (int) getResources().getDimension(kl.d.f44801b), 0, 0);
    }

    @Override // ol.i
    public View getView() {
        return this;
    }

    @Override // ol.i
    public void p() {
    }
}
