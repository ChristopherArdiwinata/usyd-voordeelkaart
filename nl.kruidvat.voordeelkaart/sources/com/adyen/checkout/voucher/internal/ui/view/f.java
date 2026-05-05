package com.adyen.checkout.voucher.internal.ui.view;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import cm.VoucherInformationField;
import cm.VoucherOutputData;
import cm.e;
import cm.f;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.ui.core.internal.ui.LogoSize;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;
import com.adyen.threeds2.R;
import com.google.android.material.button.MaterialButton;
import f70.o0;
import java.util.List;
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

/* JADX INFO: compiled from: FullVoucherView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 W2\u00020\u00012\u00020\u0002:\u0001FB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u00020\f2\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b%\u0010\u001cJ\u0019\u0010(\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020\f2\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\fH\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u00100J\u0019\u00103\u001a\u00020\f2\b\u00102\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b3\u0010\u001cJ\u0017\u00105\u001a\u00020\f2\u0006\u00104\u001a\u00020\u0019H\u0002¢\u0006\u0004\b5\u0010\u001cJ\u000f\u00106\u001a\u00020\fH\u0002¢\u0006\u0004\b6\u00100J\u000f\u00107\u001a\u00020\fH\u0002¢\u0006\u0004\b7\u00100J\u0019\u00108\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b8\u0010\u001cJ\u0017\u00109\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u0019H\u0002¢\u0006\u0004\b9\u0010\u001cJ\u0017\u0010<\u001a\u00020\f2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J'\u0010?\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020>2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\fH\u0016¢\u0006\u0004\bA\u00100J\u000f\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006X"}, d2 = {"Lcom/adyen/checkout/voucher/internal/ui/view/f;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "v", "(Landroid/content/Context;)V", "Lbm/c;", "delegate", "Lf70/o0;", "coroutineScope", "A", "(Lbm/c;Lf70/o0;)V", "Lcm/b;", "outputData", "F", "(Lcm/b;)V", "", Action.PAYMENT_METHOD_TYPE, "z", "(Ljava/lang/String;)V", "introductionTextResource", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Ljava/lang/Integer;)V", "Lcom/adyen/checkout/components/core/Amount;", "amount", "I", "(Lcom/adyen/checkout/components/core/Amount;)V", "codeReference", "J", "Lcm/e;", "storeAction", "O", "(Lcm/e;)V", "", "Lcm/a;", "informationFields", "K", "(Ljava/util/List;)V", "C", "()V", "E", "instructionUrl", "M", "url", m20.a.f49006c, "u", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "B", "s", "Lcm/f;", "event", "t", "(Lcm/f;)V", "Lnf/b;", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lzl/b;", "a", "Lzl/b;", "binding", "b", "Landroid/content/Context;", "c", "Lbm/c;", "Lcom/adyen/checkout/voucher/internal/ui/view/i;", "d", "Lcom/adyen/checkout/voucher/internal/ui/view/i;", "informationFieldsAdapter", "e", "Lf70/o0;", "Ljava/lang/Runnable;", "f", "Ljava/lang/Runnable;", "resetCopyButtonTextRunnable", "g", "voucher_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f extends ConstraintLayout implements ol.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final zl.b binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private bm.c delegate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private i informationFieldsAdapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private o0 coroutineScope;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Runnable resetCopyButtonTextRunnable;

    /* JADX INFO: compiled from: FullVoucherView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.voucher.internal.ui.view.FullVoucherView$observeDelegate$1", f = "FullVoucherView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcm/b;", "it", "Ll30/j0;", "<anonymous>", "(Lcm/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends m implements p<VoucherOutputData, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13926b;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(VoucherOutputData voucherOutputData, Continuation<? super j0> continuation) {
            return ((b) create(voucherOutputData, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = f.this.new b(continuation);
            bVar.f13926b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f13925a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            f.this.F((VoucherOutputData) this.f13926b);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FullVoucherView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.voucher.internal.ui.view.FullVoucherView$observeDelegate$2", f = "FullVoucherView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcm/f;", "it", "Ll30/j0;", "<anonymous>", "(Lcm/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<cm.f, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13929b;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(cm.f fVar, Continuation<? super j0> continuation) {
            return ((c) create(fVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = f.this.new c(continuation);
            cVar.f13929b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f13928a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            f.this.t((cm.f) this.f13929b);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/adyen/checkout/voucher/internal/ui/view/f$d", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "Ll30/j0;", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements View.OnLayoutChangeListener {
        public d() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            bm.c cVar = f.this.delegate;
            if (cVar == null) {
                s.y("delegate");
                cVar = null;
            }
            Context context = f.this.getContext();
            s.h(context, "getContext(...)");
            cVar.R(context, f.this);
            f.this.H();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void A(bm.c delegate, o0 coroutineScope) {
        i70.i.K(i70.i.P(delegate.c(), new b(null)), coroutineScope);
        i70.i.K(i70.i.P(delegate.m(), new c(null)), coroutineScope);
    }

    private final void B(String codeReference) {
        if (codeReference == null) {
            return;
        }
        MaterialButton materialButton = this.binding.f93471b;
        Context context = this.localizedContext;
        if (context == null) {
            s.y("localizedContext");
            context = null;
        }
        materialButton.setText(context.getString(yl.c.f90875b));
        s(codeReference);
        this.binding.f93471b.removeCallbacks(this.resetCopyButtonTextRunnable);
        this.binding.f93471b.postDelayed(this.resetCopyButtonTextRunnable, 2000L);
    }

    private final void C() {
        bm.c cVar = this.delegate;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        Context context = getContext();
        s.h(context, "getContext(...)");
        cVar.N(context);
    }

    private final void D(String url) {
        rl.d dVar = rl.d.f65953a;
        Context context = getContext();
        s.h(context, "getContext(...)");
        Uri uri = Uri.parse(url);
        s.h(uri, "parse(...)");
        if (dVar.c(context, uri)) {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = f.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Successfully opened instructions in custom tab", null);
                return;
            }
            return;
        }
        sf.a aVar2 = sf.a.ERROR;
        b.Companion companion2 = sf.b.INSTANCE;
        if (companion2.a().b(aVar2)) {
            String name2 = f.class.getName();
            s.f(name2);
            String strC12 = r.c1(r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = r.I0(strC12, "Kt");
            }
            companion2.a().a(aVar2, "CO." + name2, "Couldn't open instructions in custom tab", null);
        }
    }

    private final void E() {
        u();
        addOnLayoutChangeListener(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(VoucherOutputData outputData) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = f.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "outputDataChanged", null);
        }
        z(outputData.getPaymentMethodType());
        L(outputData.getIntroductionTextResource());
        I(outputData.getTotalAmount());
        J(outputData.getReference());
        O(outputData.getStoreAction());
        K(outputData.a());
        M(outputData.getInstructionUrl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(f this$0) {
        s.i(this$0, "this$0");
        MaterialButton materialButton = this$0.binding.f93471b;
        Context context = this$0.localizedContext;
        if (context == null) {
            s.y("localizedContext");
            context = null;
        }
        materialButton.setText(context.getString(yl.c.f90876c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H() {
        MaterialButton buttonCopyCode = this.binding.f93471b;
        s.h(buttonCopyCode, "buttonCopyCode");
        buttonCopyCode.setVisibility(0);
        bm.c cVar = this.delegate;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        O(cVar.b().getStoreAction());
    }

    private final void I(Amount amount) {
        zl.b bVar = this.binding;
        if (amount == null || pf.a.a(amount)) {
            TextView textViewAmount = bVar.f93481l;
            s.h(textViewAmount, "textViewAmount");
            textViewAmount.setVisibility(8);
            return;
        }
        pf.i iVar = pf.i.f61442a;
        bm.c cVar = this.delegate;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        String strB = iVar.b(amount, cVar.e().getShopperLocale());
        TextView textViewAmount2 = bVar.f93481l;
        s.h(textViewAmount2, "textViewAmount");
        textViewAmount2.setVisibility(0);
        bVar.f93481l.setText(strB);
    }

    private final void J(String codeReference) {
        zl.b bVar = this.binding;
        bVar.f93485p.setText(codeReference);
        boolean z11 = codeReference == null || codeReference.length() == 0;
        TextView textViewReferenceCode = bVar.f93485p;
        s.h(textViewReferenceCode, "textViewReferenceCode");
        textViewReferenceCode.setVisibility(!z11 ? 0 : 8);
        MaterialButton buttonCopyCode = bVar.f93471b;
        s.h(buttonCopyCode, "buttonCopyCode");
        buttonCopyCode.setVisibility(z11 ? 8 : 0);
    }

    private final void K(List<VoucherInformationField> informationFields) {
        if (informationFields == null || informationFields.isEmpty()) {
            return;
        }
        if (this.informationFieldsAdapter == null) {
            Context context = getContext();
            s.h(context, "getContext(...)");
            Context context2 = this.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
                context2 = null;
            }
            i iVar = new i(context, context2);
            this.informationFieldsAdapter = iVar;
            this.binding.f93478i.setAdapter(iVar);
        }
        i iVar2 = this.informationFieldsAdapter;
        if (iVar2 != null) {
            iVar2.E(informationFields);
        }
    }

    private final void L(Integer introductionTextResource) {
        if (introductionTextResource == null) {
            return;
        }
        TextView textView = this.binding.f93482m;
        Context context = this.localizedContext;
        if (context == null) {
            s.y("localizedContext");
            context = null;
        }
        textView.setText(context.getString(introductionTextResource.intValue()));
    }

    private final void M(final String instructionUrl) {
        TextView textViewReadInstructions = this.binding.f93484o;
        s.h(textViewReadInstructions, "textViewReadInstructions");
        textViewReadInstructions.setVisibility(instructionUrl != null ? 0 : 8);
        if (instructionUrl != null) {
            TextView textView = this.binding.f93484o;
            Context context = this.localizedContext;
            if (context == null) {
                s.y("localizedContext");
                context = null;
            }
            String string = context.getString(yl.c.f90886m);
            s.h(string, "getString(...)");
            textView.setText(rl.m.a(string));
            this.binding.f93484o.setOnClickListener(new View.OnClickListener() { // from class: com.adyen.checkout.voucher.internal.ui.view.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    f.N(this.f13916a, instructionUrl, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(f this$0, String str, View view) {
        s.i(this$0, "this$0");
        this$0.D(str);
    }

    private final void O(cm.e storeAction) {
        zl.b bVar = this.binding;
        MaterialButton buttonDownloadPdf = bVar.f93472c;
        s.h(buttonDownloadPdf, "buttonDownloadPdf");
        buttonDownloadPdf.setVisibility(storeAction instanceof e.DownloadPdf ? 0 : 8);
        MaterialButton buttonSaveImage = bVar.f93473d;
        s.h(buttonSaveImage, "buttonSaveImage");
        buttonSaveImage.setVisibility(storeAction instanceof e.b ? 0 : 8);
    }

    private final void s(String codeReference) {
        Context context = getContext();
        s.h(context, "getContext(...)");
        pf.f.a(context, "Voucher code reference", codeReference);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(cm.f event) {
        if (s.e(event, f.c.f13125a)) {
            Context context = getContext();
            s.h(context, "getContext(...)");
            Context context2 = this.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
                context2 = null;
            }
            String string = context2.getString(yl.c.f90880g);
            s.h(string, "getString(...)");
            pf.f.d(context, string, 0, 2, null);
            return;
        }
        if (s.e(event, f.b.f13124a)) {
            Context context3 = getContext();
            s.h(context3, "getContext(...)");
            Context context4 = this.localizedContext;
            if (context4 == null) {
                s.y("localizedContext");
                context4 = null;
            }
            String string2 = context4.getString(yl.c.f90884k);
            s.h(string2, "getString(...)");
            pf.f.d(context3, string2, 0, 2, null);
            return;
        }
        if (event instanceof f.Failure) {
            Context context5 = getContext();
            s.h(context5, "getContext(...)");
            Context context6 = this.localizedContext;
            if (context6 == null) {
                s.y("localizedContext");
                context6 = null;
            }
            String string3 = context6.getString(yl.c.f90879f);
            s.h(string3, "getString(...)");
            pf.f.d(context5, string3, 0, 2, null);
        }
    }

    private final void u() {
        MaterialButton buttonCopyCode = this.binding.f93471b;
        s.h(buttonCopyCode, "buttonCopyCode");
        buttonCopyCode.setVisibility(8);
        O(null);
    }

    private final void v(Context localizedContext) {
        zl.b bVar = this.binding;
        TextView textViewPaymentReference = bVar.f93483n;
        s.h(textViewPaymentReference, "textViewPaymentReference");
        rl.m.l(textViewPaymentReference, yl.d.f90892e, localizedContext, false, 4, null);
        MaterialButton buttonCopyCode = bVar.f93471b;
        s.h(buttonCopyCode, "buttonCopyCode");
        rl.m.l(buttonCopyCode, yl.d.f90888a, localizedContext, false, 4, null);
        MaterialButton buttonDownloadPdf = bVar.f93472c;
        s.h(buttonDownloadPdf, "buttonDownloadPdf");
        rl.m.l(buttonDownloadPdf, yl.d.f90889b, localizedContext, false, 4, null);
        MaterialButton buttonSaveImage = bVar.f93473d;
        s.h(buttonSaveImage, "buttonSaveImage");
        rl.m.l(buttonSaveImage, yl.d.f90890c, localizedContext, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(f this$0, nf.b delegate, View view) {
        s.i(this$0, "this$0");
        s.i(delegate, "$delegate");
        this$0.B(((bm.c) delegate).b().getReference());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(f this$0, View view) {
        s.i(this$0, "this$0");
        this$0.C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(f this$0, View view) {
        s.i(this$0, "this$0");
        this$0.E();
    }

    private final void z(String paymentMethodType) {
        if (paymentMethodType == null || paymentMethodType.length() == 0) {
            return;
        }
        RoundCornerImageView imageViewLogo = this.binding.f93474e;
        s.h(imageViewLogo, "imageViewLogo");
        bm.c cVar = this.delegate;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        ol.p.i(imageViewLogo, cVar.e().getEnvironment(), paymentMethodType, null, LogoSize.MEDIUM, null, 0, 0, R.styleable.AppCompatTheme_viewInflaterClass, null);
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
        v(localizedContext);
        A(cVar, coroutineScope);
        this.coroutineScope = coroutineScope;
        this.binding.f93471b.setOnClickListener(new View.OnClickListener() { // from class: com.adyen.checkout.voucher.internal.ui.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.w(this.f13912a, delegate, view);
            }
        });
        this.binding.f93472c.setOnClickListener(new View.OnClickListener() { // from class: com.adyen.checkout.voucher.internal.ui.view.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.x(this.f13914a, view);
            }
        });
        this.binding.f93473d.setOnClickListener(new View.OnClickListener() { // from class: com.adyen.checkout.voucher.internal.ui.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.y(this.f13915a, view);
            }
        });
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
        zl.b bVarB = zl.b.b(LayoutInflater.from(context), this);
        s.h(bVarB, "inflate(...)");
        this.binding = bVarB;
        this.resetCopyButtonTextRunnable = new Runnable() { // from class: com.adyen.checkout.voucher.internal.ui.view.a
            @Override // java.lang.Runnable
            public final void run() {
                f.G(this.f13911a);
            }
        };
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
