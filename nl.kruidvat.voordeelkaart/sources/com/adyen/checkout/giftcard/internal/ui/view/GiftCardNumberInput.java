package com.adyen.checkout.giftcard.internal.ui.view;

import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.text.method.DigitsKeyListener;
import android.util.AttributeSet;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.adyen.threeds2.R;
import fh.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GiftCardNumberInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/adyen/checkout/giftcard/internal/ui/view/GiftCardNumberInput;", "Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenTextInputEditText;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/text/Editable;", "editable", "Ll30/j0;", "f", "(Landroid/text/Editable;)V", "", "getRawValue", "()Ljava/lang/String;", "rawValue", "k", "a", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GiftCardNumberInput extends AdyenTextInputEditText {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftCardNumberInput(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText
    protected void f(Editable editable) {
        s.i(editable, "editable");
        String string = editable.toString();
        String strA = d.f30450a.a(string);
        if (!s.e(strA, string)) {
            editable.replace(0, string.length(), strA);
        }
        super.f(editable);
    }

    @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText
    public String getRawValue() {
        return d.f30450a.b(String.valueOf(getText()));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftCardNumberInput(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ GiftCardNumberInput(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftCardNumberInput(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        g(39);
        setInputType(2);
        setKeyListener(DigitsKeyListener.getInstance("0123456789 "));
        if (Build.VERSION.SDK_INT >= 26) {
            setAutofillHints(new String[]{"giftCardNumber"});
        }
    }
}
