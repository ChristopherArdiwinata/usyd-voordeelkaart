package com.adyen.checkout.ui.core.internal.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adyen.checkout.core.exception.CancellationException;
import com.adyen.checkout.ui.core.internal.ui.view.PaymentInProgressView;
import com.adyen.threeds2.R;
import com.google.android.material.button.MaterialButton;
import f70.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import ll.l;
import nf.a;
import nf.b;
import ol.i;
import rl.m;

/* JADX INFO: compiled from: PaymentInProgressView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/adyen/checkout/ui/core/internal/ui/view/PaymentInProgressView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "c", "(Landroid/content/Context;)V", "Lnf/b;", "delegate", "Lf70/o0;", "coroutineScope", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "()V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lll/l;", "a", "Lll/l;", "binding", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class PaymentInProgressView extends ConstraintLayout implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaymentInProgressView(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void c(Context localizedContext) {
        l lVar = this.binding;
        TextView textViewPaymentInProgressTitle = lVar.f48528e;
        s.h(textViewPaymentInProgressTitle, "textViewPaymentInProgressTitle");
        m.l(textViewPaymentInProgressTitle, kl.i.f44881x, localizedContext, false, 4, null);
        TextView textViewPaymentInProgressDescription = lVar.f48527d;
        s.h(textViewPaymentInProgressDescription, "textViewPaymentInProgressDescription");
        m.l(textViewPaymentInProgressDescription, kl.i.f44880w, localizedContext, false, 4, null);
        MaterialButton buttonPaymentInProgressCancel = lVar.f48525b;
        s.h(buttonPaymentInProgressCancel, "buttonPaymentInProgressCancel");
        m.l(buttonPaymentInProgressCancel, kl.i.f44879v, localizedContext, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(b delegate, View view) {
        s.i(delegate, "$delegate");
        ((a) delegate).Z(new CancellationException("Payment in progress was cancelled"));
    }

    @Override // ol.i
    public void q(final b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof a)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        c(localizedContext);
        this.binding.f48525b.setOnClickListener(new View.OnClickListener() { // from class: ql.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaymentInProgressView.d(delegate, view);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaymentInProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ PaymentInProgressView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentInProgressView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        l lVarB = l.b(LayoutInflater.from(context), this);
        s.h(lVarB, "inflate(...)");
        this.binding = lVarB;
    }

    @Override // ol.i
    public View getView() {
        return this;
    }

    @Override // ol.i
    public void p() {
    }
}
