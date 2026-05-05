package com.adyen.checkout.voucher.internal.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import cm.VoucherOutputData;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.ui.core.internal.ui.LogoSize;
import com.adyen.threeds2.R;
import f70.o0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import sf.b;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: SimpleVoucherView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u00020\f2\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010!\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020 2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\u001a\u0010-\u001a\u00020(8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u00100¨\u00061"}, d2 = {"Lcom/adyen/checkout/voucher/internal/ui/view/h;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "c", "(Landroid/content/Context;)V", "Lbm/c;", "delegate", "Lf70/o0;", "coroutineScope", "f", "(Lbm/c;Lf70/o0;)V", "Lcm/b;", "outputData", "g", "(Lcm/b;)V", "", Action.PAYMENT_METHOD_TYPE, "e", "(Ljava/lang/String;)V", "introductionTextResource", "h", "(Ljava/lang/Integer;)V", "Lnf/b;", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "()V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lzl/c;", "a", "Lzl/c;", "getBinding", "()Lzl/c;", "binding", "b", "Landroid/content/Context;", "Lbm/c;", "voucher_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class h extends LinearLayout implements ol.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final zl.c binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private bm.c delegate;

    /* JADX INFO: compiled from: SimpleVoucherView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.voucher.internal.ui.view.SimpleVoucherView$observeDelegate$1", f = "SimpleVoucherView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcm/b;", "it", "Ll30/j0;", "<anonymous>", "(Lcm/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends m implements p<VoucherOutputData, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13938b;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(VoucherOutputData voucherOutputData, Continuation<? super j0> continuation) {
            return ((a) create(voucherOutputData, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = h.this.new a(continuation);
            aVar.f13938b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f13937a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            h.this.g((VoucherOutputData) this.f13938b);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void c(Context localizedContext) {
        TextView textViewDownload = this.binding.f93489d;
        s.h(textViewDownload, "textViewDownload");
        rl.m.l(textViewDownload, yl.d.f90891d, localizedContext, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(nf.b delegate, h this$0, View view) {
        s.i(delegate, "$delegate");
        s.i(this$0, "this$0");
        Context context = this$0.getContext();
        s.h(context, "getContext(...)");
        ((bm.c) delegate).N(context);
    }

    private final void e(String paymentMethodType) {
        if (paymentMethodType == null || paymentMethodType.length() == 0) {
            return;
        }
        ImageView imageViewLogo = this.binding.f93487b;
        s.h(imageViewLogo, "imageViewLogo");
        bm.c cVar = this.delegate;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        ol.p.i(imageViewLogo, cVar.e().getEnvironment(), paymentMethodType, null, LogoSize.MEDIUM, null, 0, 0, R.styleable.AppCompatTheme_viewInflaterClass, null);
    }

    private final void f(bm.c delegate, o0 coroutineScope) {
        i70.i.K(i70.i.P(delegate.c(), new a(null)), coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(VoucherOutputData outputData) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "outputDataChanged", null);
        }
        e(outputData.getPaymentMethodType());
        h(outputData.getIntroductionTextResource());
    }

    private final void h(Integer introductionTextResource) {
        if (introductionTextResource == null) {
            return;
        }
        TextView textView = this.binding.f93488c;
        Context context = this.localizedContext;
        if (context == null) {
            s.y("localizedContext");
            context = null;
        }
        textView.setText(context.getString(introductionTextResource.intValue()));
    }

    protected final zl.c getBinding() {
        return this.binding;
    }

    @Override // ol.i
    public void q(final nf.b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof bm.c)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        bm.c cVar = (bm.c) delegate;
        this.delegate = cVar;
        this.localizedContext = localizedContext;
        c(localizedContext);
        f(cVar, coroutineScope);
        this.binding.f93489d.setOnClickListener(new View.OnClickListener() { // from class: com.adyen.checkout.voucher.internal.ui.view.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.d(delegate, this, view);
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
        zl.c cVarB = zl.c.b(LayoutInflater.from(context), this);
        s.h(cVarB, "inflate(...)");
        this.binding = cVarB;
        setOrientation(1);
        int dimension = (int) getResources().getDimension(kl.d.f44801b);
        setPadding(dimension, dimension, dimension, dimension);
    }

    @Override // ol.i
    public View getView() {
        return this;
    }

    @Override // ol.i
    public void p() {
    }
}
