package ve;

import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.checkout.card.internal.data.model.DetectedCardType;
import com.adyen.checkout.card.internal.ui.view.CardScanningFragment;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.ui.core.internal.ui.view.AddressFormInput;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.adyen.checkout.ui.core.internal.ui.view.ExpiryDateInput;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;
import com.adyen.checkout.ui.core.internal.ui.view.SecurityCodeInput;
import com.adyen.threeds2.R;
import com.google.android.material.textfield.TextInputLayout;
import f70.o0;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import of.FieldState;
import of.t;
import pl.AddressOutputData;
import sf.CardBrand;
import ue.CardBrandItem;
import ue.CardInputData;
import ue.CardListItem;
import ue.CardOutputData;
import ue.DualBrandData;

/* JADX INFO: compiled from: CardView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB'\b\u0017\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0010J'\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u0010J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b&\u0010%J!\u0010+\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u001d\u00100\u001a\u00020\u000e2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-H\u0002¢\u0006\u0004\b0\u00101J\u0019\u00103\u001a\u00020\u000e2\b\u00102\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000eH\u0002¢\u0006\u0004\b5\u0010\u0010J\u0017\u00108\u001a\u00020\u000e2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u001b\u0010;\u001a\u00020\u000e2\n\b\u0001\u0010:\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u000eH\u0002¢\u0006\u0004\b=\u0010\u0010J\u0013\u0010?\u001a\u00020\u000e*\u00020>H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u000eH\u0002¢\u0006\u0004\bA\u0010\u0010J\u001b\u0010D\u001a\u00020\u000e*\u00020B2\u0006\u0010C\u001a\u000206H\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u000eH\u0002¢\u0006\u0004\bF\u0010\u0010J\u000f\u0010G\u001a\u00020\u000eH\u0002¢\u0006\u0004\bG\u0010\u0010J\u000f\u0010H\u001a\u00020\u000eH\u0002¢\u0006\u0004\bH\u0010\u0010J\u000f\u0010I\u001a\u00020\u000eH\u0002¢\u0006\u0004\bI\u0010\u0010J\u000f\u0010J\u001a\u00020\u000eH\u0002¢\u0006\u0004\bJ\u0010\u0010J\u000f\u0010K\u001a\u00020\u000eH\u0002¢\u0006\u0004\bK\u0010\u0010J\u0017\u0010L\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u000eH\u0002¢\u0006\u0004\bN\u0010\u0010J\u0017\u0010O\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u001fH\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\bQ\u0010%J\u000f\u0010R\u001a\u00020\u000eH\u0002¢\u0006\u0004\bR\u0010\u0010J\u0017\u0010U\u001a\u00020\u000e2\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020\u000e2\u0006\u0010W\u001a\u00020SH\u0002¢\u0006\u0004\bX\u0010VJ\u0017\u0010Z\u001a\u00020\u000e2\u0006\u0010Y\u001a\u00020SH\u0002¢\u0006\u0004\bZ\u0010VJ\u0017\u0010\\\u001a\u00020\u000e2\u0006\u0010[\u001a\u000206H\u0002¢\u0006\u0004\b\\\u00109J\u0017\u0010^\u001a\u00020\u000e2\u0006\u0010]\u001a\u000206H\u0002¢\u0006\u0004\b^\u00109J\u0017\u0010`\u001a\u00020\u000e2\u0006\u0010_\u001a\u000206H\u0002¢\u0006\u0004\b`\u00109J\u0019\u0010b\u001a\u00020\u000e2\b\u0010a\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\bb\u0010<J\u0017\u0010e\u001a\u00020\u000e2\u0006\u0010d\u001a\u00020cH\u0002¢\u0006\u0004\be\u0010fJ\u0017\u0010i\u001a\u00020\u000e2\u0006\u0010h\u001a\u00020gH\u0002¢\u0006\u0004\bi\u0010jJ\u001f\u0010l\u001a\u00020\u000e2\u0006\u0010d\u001a\u00020c2\u0006\u0010k\u001a\u000206H\u0002¢\u0006\u0004\bl\u0010mJ\u0019\u0010p\u001a\u00020\u000e2\b\u0010o\u001a\u0004\u0018\u00010nH\u0002¢\u0006\u0004\bp\u0010qJ\u0019\u0010r\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\br\u0010%J%\u0010w\u001a\u00020\u000e2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020t0s2\u0006\u0010v\u001a\u000206H\u0002¢\u0006\u0004\bw\u0010xJ\u0019\u0010y\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\by\u0010zR\u0014\u0010~\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u001b\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u0016\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0019\u0010\u008f\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u0090\u0001"}, d2 = {"Lve/z;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/view/LayoutInflater;", "layoutInflater", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/view/LayoutInflater;Landroid/util/AttributeSet;I)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ll30/j0;", "onAttachedToWindow", "()V", "onDetachedFromWindow", "Lnf/b;", "delegate", "Lf70/o0;", "coroutineScope", "localizedContext", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Y", "(Landroid/content/Context;)V", "Lte/c;", "j0", "(Lte/c;Lf70/o0;)V", "Lue/h;", "cardOutputData", "m0", "(Lue/h;)V", "k0", "Lue/i;", "dualBrandData", "Lof/t;", "validation", "p0", "(Lue/i;Lof/t;)V", "Lof/l;", "", "expiryDateState", "l0", "(Lof/l;)V", "view", "y", "(Landroid/view/View;)V", "F", "", "hasFocus", "setCardErrorState", "(Z)V", "stringResId", "setCardNumberError", "(Ljava/lang/Integer;)V", "J", "Lcom/adyen/checkout/ui/core/internal/ui/view/ExpiryDateInput;", "setAccessibilityDescription", "(Lcom/adyen/checkout/ui/core/internal/ui/view/ExpiryDateInput;)V", "c0", "Lcom/adyen/checkout/ui/core/internal/ui/view/SecurityCodeInput;", "isAmex", "n0", "(Lcom/adyen/checkout/ui/core/internal/ui/view/SecurityCodeInput;Z)V", "M", "f0", "R", m20.a.f49005b, "V", "Z", "C", "(Lf70/o0;)V", m20.a.f49006c, "I", "(Lte/c;)V", "u0", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "Lue/j;", "cvcUIState", "z", "(Lue/j;)V", "expiryDateUIState", "A", "holderNameUIState", "B", "showStorePaymentField", "setStorePaymentSwitchVisibility", "shouldShowSocialSecurityNumber", "setSocialSecurityNumberVisibility", "shouldShowKCPAuth", "setKcpAuthVisibility", "kcpBirthDateOrTaxNumberHint", "setKcpHint", "Lol/b;", "addressFormUIState", "setAddressInputVisibility", "(Lol/b;)V", "Lpl/f;", "addressOutputData", "r0", "(Lpl/f;)V", "isOptional", "q0", "(Lol/b;Z)V", "Lve/d0;", "installmentModel", "t0", "(Lve/d0;)V", "s0", "", "Lue/g;", "cards", "isCardListVisible", "o0", "(Ljava/util/List;Z)V", "setCoBadgeBrands", "(Lue/i;)V", "Loe/c;", "a", "Loe/c;", "binding", "Lve/c0;", "b", "Lve/c0;", "installmentListAdapter", "Lve/e;", "c", "Lve/e;", "cardListAdapter", "Lve/a;", "d", "Lve/a;", "cardBrandAdapter", "e", "Landroid/content/Context;", "f", "Lte/c;", "cardDelegate", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z extends LinearLayout implements ol.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final oe.c binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private c0 installmentListAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ve.e cardListAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ve.a cardBrandAdapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private te.c cardDelegate;

    /* JADX INFO: compiled from: CardView.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f80613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f80614b;

        static {
            int[] iArr = new int[ue.j.values().length];
            try {
                iArr[ue.j.REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ue.j.OPTIONAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ue.j.HIDDEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f80613a = iArr;
            int[] iArr2 = new int[ol.b.values().length];
            try {
                iArr2[ol.b.FULL_ADDRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ol.b.POSTAL_CODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ol.b.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ol.b.LOOKUP.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            f80614b = iArr2;
        }
    }

    /* JADX INFO: compiled from: CardView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lue/f;", "Ll30/j0;", "a", "(Lue/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<CardInputData, j0> {
        b() {
            super(1);
        }

        public final void a(CardInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.l(z.this.binding.f57909k.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CardInputData cardInputData) {
            a(cardInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CardView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lue/f;", "Ll30/j0;", "a", "(Lue/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.l<CardInputData, j0> {
        c() {
            super(1);
        }

        public final void a(CardInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.m(z.this.binding.f57910l.getRawValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CardInputData cardInputData) {
            a(cardInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CardView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lue/f;", "Ll30/j0;", "a", "(Lue/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.l<CardInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f80617b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Editable editable) {
            super(1);
            this.f80617b = editable;
        }

        public final void a(CardInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.n(this.f80617b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CardInputData cardInputData) {
            a(cardInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CardView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lue/f;", "Ll30/j0;", "a", "(Lue/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.l<CardInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f80618b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Editable editable) {
            super(1);
            this.f80618b = editable;
        }

        public final void a(CardInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.p(this.f80618b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CardInputData cardInputData) {
            a(cardInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CardView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lue/f;", "Ll30/j0;", "a", "(Lue/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class f extends kotlin.jvm.internal.u implements z30.l<CardInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f80619b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Editable editable) {
            super(1);
            this.f80619b = editable;
        }

        public final void a(CardInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.q(this.f80619b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CardInputData cardInputData) {
            a(cardInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CardView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lue/f;", "Ll30/j0;", "a", "(Lue/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class g extends kotlin.jvm.internal.u implements z30.l<CardInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f80620b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Editable editable) {
            super(1);
            this.f80620b = editable;
        }

        public final void a(CardInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.getAddress().r(this.f80620b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CardInputData cardInputData) {
            a(cardInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CardView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lue/f;", "Ll30/j0;", "a", "(Lue/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class h extends kotlin.jvm.internal.u implements z30.l<CardInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f80621b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Editable editable) {
            super(1);
            this.f80621b = editable;
        }

        public final void a(CardInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.r(this.f80621b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CardInputData cardInputData) {
            a(cardInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CardView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lue/f;", "Ll30/j0;", "a", "(Lue/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class i extends kotlin.jvm.internal.u implements z30.l<CardInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f80622b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Editable editable) {
            super(1);
            this.f80622b = editable;
        }

        public final void a(CardInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.t(this.f80622b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CardInputData cardInputData) {
            a(cardInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CardView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lue/f;", "Ll30/j0;", "a", "(Lue/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class j extends kotlin.jvm.internal.u implements z30.l<CardInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f80623b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(boolean z11) {
            super(1);
            this.f80623b = z11;
        }

        public final void a(CardInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.u(this.f80623b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CardInputData cardInputData) {
            a(cardInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CardView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.view.CardView$observeDelegate$1", f = "CardView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lue/h;", "it", "Ll30/j0;", "<anonymous>", "(Lue/h;)V"}, k = 3, mv = {1, 9, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements z30.p<CardOutputData, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f80624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f80625b;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CardOutputData hVar, Continuation<? super j0> continuation) {
            return ((k) create(hVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            k kVar = z.this.new k(continuation);
            kVar.f80625b = obj;
            return kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f80624a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            z.this.m0((CardOutputData) this.f80625b);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CardView.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lue/c;", "cardBrandItem", "Ll30/j0;", "a", "(Lue/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class l extends kotlin.jvm.internal.u implements z30.l<CardBrandItem, j0> {

        /* JADX INFO: compiled from: CardView.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lue/f;", "Ll30/j0;", "a", "(Lue/f;)V"}, k = 3, mv = {1, 9, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<CardInputData, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ CardBrandItem f80628b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(CardBrandItem cardBrandItem) {
                super(1);
                this.f80628b = cardBrandItem;
            }

            public final void a(CardInputData updateInputData) {
                kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
                updateInputData.s(this.f80628b.getBrand());
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(CardInputData cardInputData) {
                a(cardInputData);
                return j0.f45804a;
            }
        }

        l() {
            super(1);
        }

        public final void a(CardBrandItem cardBrandItem) {
            kotlin.jvm.internal.s.i(cardBrandItem, "cardBrandItem");
            te.c cVar = z.this.cardDelegate;
            if (cVar == null) {
                kotlin.jvm.internal.s.y("cardDelegate");
                cVar = null;
            }
            cVar.a(new a(cardBrandItem));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CardBrandItem cardBrandItem) {
            a(cardBrandItem);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CardView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lue/f;", "Ll30/j0;", "a", "(Lue/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class m extends kotlin.jvm.internal.u implements z30.l<CardInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InstallmentModel f80629b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(InstallmentModel installmentModel) {
            super(1);
            this.f80629b = installmentModel;
        }

        public final void a(CardInputData updateInputData) {
            kotlin.jvm.internal.s.i(updateInputData, "$this$updateInputData");
            updateInputData.o(this.f80629b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CardInputData cardInputData) {
            a(cardInputData);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    private final void A(ue.j expiryDateUIState) {
        int i11 = a.f80613a[expiryDateUIState.ordinal()];
        Context context = null;
        if (i11 == 1) {
            TextInputLayout textInputLayoutExpiryDate = this.binding.f57923y;
            kotlin.jvm.internal.s.h(textInputLayoutExpiryDate, "textInputLayoutExpiryDate");
            textInputLayoutExpiryDate.setVisibility(0);
            EditText editText = textInputLayoutExpiryDate.getEditText();
            if (editText != null) {
                editText.setVisibility(0);
                editText.setFocusable(true);
                editText.setFocusableInTouchMode(true);
            }
            TextInputLayout textInputLayoutExpiryDate2 = this.binding.f57923y;
            kotlin.jvm.internal.s.h(textInputLayoutExpiryDate2, "textInputLayoutExpiryDate");
            int i12 = ne.n.f52596c;
            Context context2 = this.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            rl.m.i(textInputLayoutExpiryDate2, i12, context);
            return;
        }
        if (i11 == 2) {
            TextInputLayout textInputLayoutExpiryDate3 = this.binding.f57923y;
            kotlin.jvm.internal.s.h(textInputLayoutExpiryDate3, "textInputLayoutExpiryDate");
            textInputLayoutExpiryDate3.setVisibility(0);
            EditText editText2 = textInputLayoutExpiryDate3.getEditText();
            if (editText2 != null) {
                editText2.setVisibility(0);
                editText2.setFocusable(true);
                editText2.setFocusableInTouchMode(true);
            }
            TextInputLayout textInputLayout = this.binding.f57923y;
            Context context3 = this.localizedContext;
            if (context3 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context3;
            }
            textInputLayout.setHint(context.getString(ne.m.f52575e));
            return;
        }
        if (i11 != 3) {
            return;
        }
        TextInputLayout textInputLayoutExpiryDate4 = this.binding.f57923y;
        kotlin.jvm.internal.s.h(textInputLayoutExpiryDate4, "textInputLayoutExpiryDate");
        textInputLayoutExpiryDate4.setVisibility(8);
        EditText editText3 = textInputLayoutExpiryDate4.getEditText();
        if (editText3 != null) {
            editText3.setVisibility(8);
            editText3.setFocusable(false);
            editText3.setFocusableInTouchMode(false);
        }
        ViewGroup.LayoutParams layoutParams = this.binding.D.getLayoutParams();
        kotlin.jvm.internal.s.g(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.setMarginStart(0);
        this.binding.D.setLayoutParams(layoutParams2);
    }

    private final void B(ue.j holderNameUIState) {
        TextInputLayout textInputLayoutCardHolder = this.binding.f57921w;
        kotlin.jvm.internal.s.h(textInputLayoutCardHolder, "textInputLayoutCardHolder");
        boolean z11 = holderNameUIState != ue.j.HIDDEN;
        int i11 = z11 ? 0 : 8;
        textInputLayoutCardHolder.setVisibility(i11);
        EditText editText = textInputLayoutCardHolder.getEditText();
        if (editText != null) {
            editText.setVisibility(i11);
            editText.setFocusable(z11);
            editText.setFocusableInTouchMode(z11);
        }
    }

    private final void C(o0 coroutineScope) {
        AddressFormInput addressFormInput = this.binding.f57900b;
        te.c cVar = this.cardDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        addressFormInput.r(cVar, coroutineScope);
    }

    private final void D() {
        AppCompatAutoCompleteTextView appCompatAutoCompleteTextView = this.binding.f57901c;
        appCompatAutoCompleteTextView.setInputType(0);
        appCompatAutoCompleteTextView.setSingleLine(false);
        this.binding.f57901c.setOnClickListener(new View.OnClickListener() { // from class: ve.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z.E(this.f80597a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(z this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        te.c cVar = this$0.cardDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        cVar.F();
    }

    private final void F() {
        this.binding.f57909k.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ve.m
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                z.G(this.f80594a, editable);
            }
        });
        this.binding.f57909k.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ve.n
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                z.H(this.f80595a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(z this$0, Editable it) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(it, "it");
        this$0.setCardErrorState(true);
        te.c cVar = this$0.cardDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        cVar.a(this$0.new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(z this$0, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.setCardErrorState(z11);
    }

    private final void I(te.c delegate) {
        CardScanningFragment cardScanningFragment = (CardScanningFragment) this.binding.f57916r.getFragment();
        if (cardScanningFragment != null) {
            cardScanningFragment.w(delegate);
        }
    }

    private final void J() {
        this.binding.f57910l.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ve.u
            @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
            public final void a(Editable editable) {
                z.L(this.f80602a, editable);
            }
        });
        this.binding.f57910l.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ve.v
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                z.K(this.f80603a, view, z11);
            }
        });
        ExpiryDateInput editTextExpiryDate = this.binding.f57910l;
        kotlin.jvm.internal.s.h(editTextExpiryDate, "editTextExpiryDate");
        setAccessibilityDescription(editTextExpiryDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(z this$0, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        te.c cVar = this$0.cardDelegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        of.t validation = cVar.b().h().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutExpiryDate = this$0.binding.f57923y;
            kotlin.jvm.internal.s.h(textInputLayoutExpiryDate, "textInputLayoutExpiryDate");
            rl.m.d(textInputLayoutExpiryDate);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutExpiryDate2 = this$0.binding.f57923y;
            kotlin.jvm.internal.s.h(textInputLayoutExpiryDate2, "textInputLayoutExpiryDate");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutExpiryDate2, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(z this$0, Editable it) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(it, "it");
        te.c cVar = this$0.cardDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        cVar.a(this$0.new c());
        TextInputLayout textInputLayoutExpiryDate = this$0.binding.f57923y;
        kotlin.jvm.internal.s.h(textInputLayoutExpiryDate, "textInputLayoutExpiryDate");
        rl.m.d(textInputLayoutExpiryDate);
    }

    private final void M() {
        EditText editText = this.binding.f57921w.getEditText();
        AdyenTextInputEditText adyenTextInputEditText = editText instanceof AdyenTextInputEditText ? (AdyenTextInputEditText) editText : null;
        if (adyenTextInputEditText != null) {
            adyenTextInputEditText.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ve.k
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    z.N(this.f80592a, editable);
                }
            });
        }
        if (adyenTextInputEditText == null) {
            return;
        }
        adyenTextInputEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ve.l
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                z.O(this.f80593a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(z this$0, Editable editable) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(editable, "editable");
        te.c cVar = this$0.cardDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        cVar.a(new d(editable));
        TextInputLayout textInputLayoutCardHolder = this$0.binding.f57921w;
        kotlin.jvm.internal.s.h(textInputLayoutCardHolder, "textInputLayoutCardHolder");
        rl.m.d(textInputLayoutCardHolder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(z this$0, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        te.c cVar = this$0.cardDelegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        of.t validation = cVar.b().j().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutCardHolder = this$0.binding.f57921w;
            kotlin.jvm.internal.s.h(textInputLayoutCardHolder, "textInputLayoutCardHolder");
            rl.m.d(textInputLayoutCardHolder);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutCardHolder2 = this$0.binding.f57921w;
            kotlin.jvm.internal.s.h(textInputLayoutCardHolder2, "textInputLayoutCardHolder");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutCardHolder2, string);
        }
    }

    private final void P() {
        Context context = getContext();
        kotlin.jvm.internal.s.h(context, "getContext(...)");
        Context context2 = this.localizedContext;
        if (context2 == null) {
            kotlin.jvm.internal.s.y("localizedContext");
            context2 = null;
        }
        c0 c0Var = new c0(context, context2);
        this.installmentListAdapter = c0Var;
        AppCompatAutoCompleteTextView appCompatAutoCompleteTextView = this.binding.f57902d;
        appCompatAutoCompleteTextView.setInputType(0);
        appCompatAutoCompleteTextView.setAdapter(c0Var);
        appCompatAutoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: ve.o
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
                z.Q(this.f80596a, adapterView, view, i11, j11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(z this$0, AdapterView adapterView, View view, int i11, long j11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        c0 c0Var = this$0.installmentListAdapter;
        this$0.t0(c0Var != null ? c0Var.getItem(i11) : null);
    }

    private final void R() {
        S();
        V();
    }

    private final void S() {
        EditText editText = this.binding.A.getEditText();
        AdyenTextInputEditText adyenTextInputEditText = editText instanceof AdyenTextInputEditText ? (AdyenTextInputEditText) editText : null;
        if (adyenTextInputEditText != null) {
            adyenTextInputEditText.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ve.i
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    z.T(this.f80590a, editable);
                }
            });
        }
        if (adyenTextInputEditText == null) {
            return;
        }
        adyenTextInputEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ve.j
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                z.U(this.f80591a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(z this$0, Editable it) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(it, "it");
        te.c cVar = this$0.cardDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        cVar.a(new e(it));
        TextInputLayout textInputLayoutKcpBirthDateOrTaxNumber = this$0.binding.A;
        kotlin.jvm.internal.s.h(textInputLayoutKcpBirthDateOrTaxNumber, "textInputLayoutKcpBirthDateOrTaxNumber");
        rl.m.d(textInputLayoutKcpBirthDateOrTaxNumber);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(z this$0, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        te.c cVar = this$0.cardDelegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        of.t validation = cVar.b().o().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutKcpBirthDateOrTaxNumber = this$0.binding.A;
            kotlin.jvm.internal.s.h(textInputLayoutKcpBirthDateOrTaxNumber, "textInputLayoutKcpBirthDateOrTaxNumber");
            rl.m.d(textInputLayoutKcpBirthDateOrTaxNumber);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutKcpBirthDateOrTaxNumber2 = this$0.binding.A;
            kotlin.jvm.internal.s.h(textInputLayoutKcpBirthDateOrTaxNumber2, "textInputLayoutKcpBirthDateOrTaxNumber");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutKcpBirthDateOrTaxNumber2, string);
        }
    }

    private final void V() {
        EditText editText = this.binding.B.getEditText();
        AdyenTextInputEditText adyenTextInputEditText = editText instanceof AdyenTextInputEditText ? (AdyenTextInputEditText) editText : null;
        if (adyenTextInputEditText != null) {
            adyenTextInputEditText.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ve.w
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    z.W(this.f80604a, editable);
                }
            });
        }
        if (adyenTextInputEditText == null) {
            return;
        }
        adyenTextInputEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ve.x
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                z.X(this.f80605a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(z this$0, Editable it) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(it, "it");
        te.c cVar = this$0.cardDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        cVar.a(new f(it));
        TextInputLayout textInputLayoutKcpCardPassword = this$0.binding.B;
        kotlin.jvm.internal.s.h(textInputLayoutKcpCardPassword, "textInputLayoutKcpCardPassword");
        rl.m.d(textInputLayoutKcpCardPassword);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(z this$0, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        te.c cVar = this$0.cardDelegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        of.t validation = cVar.b().p().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutKcpCardPassword = this$0.binding.B;
            kotlin.jvm.internal.s.h(textInputLayoutKcpCardPassword, "textInputLayoutKcpCardPassword");
            rl.m.d(textInputLayoutKcpCardPassword);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutKcpCardPassword2 = this$0.binding.B;
            kotlin.jvm.internal.s.h(textInputLayoutKcpCardPassword2, "textInputLayoutKcpCardPassword");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutKcpCardPassword2, string);
        }
    }

    private final void Y(Context localizedContext) {
        TextInputLayout textInputLayoutCardNumber = this.binding.f57922x;
        kotlin.jvm.internal.s.h(textInputLayoutCardNumber, "textInputLayoutCardNumber");
        rl.m.i(textInputLayoutCardNumber, ne.n.f52595b, localizedContext);
        TextInputLayout textInputLayoutExpiryDate = this.binding.f57923y;
        kotlin.jvm.internal.s.h(textInputLayoutExpiryDate, "textInputLayoutExpiryDate");
        rl.m.i(textInputLayoutExpiryDate, ne.n.f52596c, localizedContext);
        TextInputLayout textInputLayoutSecurityCode = this.binding.D;
        kotlin.jvm.internal.s.h(textInputLayoutSecurityCode, "textInputLayoutSecurityCode");
        rl.m.i(textInputLayoutSecurityCode, ne.n.f52600g, localizedContext);
        TextInputLayout textInputLayoutCardHolder = this.binding.f57921w;
        kotlin.jvm.internal.s.h(textInputLayoutCardHolder, "textInputLayoutCardHolder");
        rl.m.i(textInputLayoutCardHolder, ne.n.f52597d, localizedContext);
        TextInputLayout textInputLayoutPostalCode = this.binding.C;
        kotlin.jvm.internal.s.h(textInputLayoutPostalCode, "textInputLayoutPostalCode");
        rl.m.i(textInputLayoutPostalCode, kl.i.f44882y, localizedContext);
        TextInputLayout textInputLayoutAddressLookup = this.binding.f57920v;
        kotlin.jvm.internal.s.h(textInputLayoutAddressLookup, "textInputLayoutAddressLookup");
        rl.m.i(textInputLayoutAddressLookup, ne.n.f52594a, localizedContext);
        TextInputLayout textInputLayoutSocialSecurityNumber = this.binding.E;
        kotlin.jvm.internal.s.h(textInputLayoutSocialSecurityNumber, "textInputLayoutSocialSecurityNumber");
        rl.m.i(textInputLayoutSocialSecurityNumber, ne.n.f52601h, localizedContext);
        TextInputLayout textInputLayoutKcpBirthDateOrTaxNumber = this.binding.A;
        kotlin.jvm.internal.s.h(textInputLayoutKcpBirthDateOrTaxNumber, "textInputLayoutKcpBirthDateOrTaxNumber");
        rl.m.i(textInputLayoutKcpBirthDateOrTaxNumber, ne.n.f52598e, localizedContext);
        TextInputLayout textInputLayoutKcpCardPassword = this.binding.B;
        kotlin.jvm.internal.s.h(textInputLayoutKcpCardPassword, "textInputLayoutKcpCardPassword");
        rl.m.i(textInputLayoutKcpCardPassword, ne.n.f52599f, localizedContext);
        TextInputLayout textInputLayoutInstallments = this.binding.f57924z;
        kotlin.jvm.internal.s.h(textInputLayoutInstallments, "textInputLayoutInstallments");
        rl.m.i(textInputLayoutInstallments, ne.n.f52603j, localizedContext);
        SwitchCompat switchStorePaymentMethod = this.binding.f57919u;
        kotlin.jvm.internal.s.h(switchStorePaymentMethod, "switchStorePaymentMethod");
        rl.m.l(switchStorePaymentMethod, ne.n.f52602i, localizedContext, false, 4, null);
        this.binding.f57900b.F(localizedContext);
    }

    private final void Z() {
        EditText editText = this.binding.C.getEditText();
        AdyenTextInputEditText adyenTextInputEditText = editText instanceof AdyenTextInputEditText ? (AdyenTextInputEditText) editText : null;
        if (adyenTextInputEditText != null) {
            adyenTextInputEditText.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ve.y
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    z.a0(this.f80606a, editable);
                }
            });
        }
        if (adyenTextInputEditText == null) {
            return;
        }
        adyenTextInputEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ve.h
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                z.b0(this.f80582a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(z this$0, Editable it) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(it, "it");
        te.c cVar = this$0.cardDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        cVar.a(new g(it));
        TextInputLayout textInputLayoutPostalCode = this$0.binding.C;
        kotlin.jvm.internal.s.h(textInputLayoutPostalCode, "textInputLayoutPostalCode");
        rl.m.d(textInputLayoutPostalCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(z this$0, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        te.c cVar = this$0.cardDelegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        of.t validation = cVar.b().getAddressState().g().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutPostalCode = this$0.binding.C;
            kotlin.jvm.internal.s.h(textInputLayoutPostalCode, "textInputLayoutPostalCode");
            rl.m.d(textInputLayoutPostalCode);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutPostalCode2 = this$0.binding.C;
            kotlin.jvm.internal.s.h(textInputLayoutPostalCode2, "textInputLayoutPostalCode");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutPostalCode2, string);
        }
    }

    private final void c0() {
        EditText editText = this.binding.D.getEditText();
        SecurityCodeInput securityCodeInput = editText instanceof SecurityCodeInput ? (SecurityCodeInput) editText : null;
        if (securityCodeInput != null) {
            securityCodeInput.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ve.s
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    z.d0(this.f80600a, editable);
                }
            });
        }
        if (securityCodeInput != null) {
            securityCodeInput.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ve.t
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z11) {
                    z.e0(this.f80601a, view, z11);
                }
            });
        }
        SecurityCodeInput editTextSecurityCode = this.binding.f57914p;
        kotlin.jvm.internal.s.h(editTextSecurityCode, "editTextSecurityCode");
        n0(editTextSecurityCode, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d0(z this$0, Editable editable) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(editable, "editable");
        te.c cVar = this$0.cardDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        cVar.a(new h(editable));
        TextInputLayout textInputLayoutSecurityCode = this$0.binding.D;
        kotlin.jvm.internal.s.h(textInputLayoutSecurityCode, "textInputLayoutSecurityCode");
        rl.m.d(textInputLayoutSecurityCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(z this$0, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        te.c cVar = this$0.cardDelegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        of.t validation = cVar.b().q().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutSecurityCode = this$0.binding.D;
            kotlin.jvm.internal.s.h(textInputLayoutSecurityCode, "textInputLayoutSecurityCode");
            rl.m.d(textInputLayoutSecurityCode);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutSecurityCode2 = this$0.binding.D;
            kotlin.jvm.internal.s.h(textInputLayoutSecurityCode2, "textInputLayoutSecurityCode");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutSecurityCode2, string);
        }
    }

    private final void f0() {
        EditText editText = this.binding.E.getEditText();
        AdyenTextInputEditText adyenTextInputEditText = editText instanceof AdyenTextInputEditText ? (AdyenTextInputEditText) editText : null;
        if (adyenTextInputEditText != null) {
            adyenTextInputEditText.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ve.q
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    z.g0(this.f80598a, editable);
                }
            });
        }
        if (adyenTextInputEditText == null) {
            return;
        }
        adyenTextInputEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ve.r
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                z.h0(this.f80599a, view, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g0(z this$0, Editable editable) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(editable, "editable");
        te.c cVar = this$0.cardDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        cVar.a(new i(editable));
        TextInputLayout textInputLayoutSocialSecurityNumber = this$0.binding.E;
        kotlin.jvm.internal.s.h(textInputLayoutSocialSecurityNumber, "textInputLayoutSocialSecurityNumber");
        rl.m.d(textInputLayoutSocialSecurityNumber);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(z this$0, View view, boolean z11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        te.c cVar = this$0.cardDelegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        of.t validation = cVar.b().t().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutSocialSecurityNumber = this$0.binding.E;
            kotlin.jvm.internal.s.h(textInputLayoutSocialSecurityNumber, "textInputLayoutSocialSecurityNumber");
            rl.m.d(textInputLayoutSocialSecurityNumber);
        } else if (validation instanceof t.Invalid) {
            TextInputLayout textInputLayoutSocialSecurityNumber2 = this$0.binding.E;
            kotlin.jvm.internal.s.h(textInputLayoutSocialSecurityNumber2, "textInputLayoutSocialSecurityNumber");
            Context context2 = this$0.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            String string = context.getString(((t.Invalid) validation).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutSocialSecurityNumber2, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(nf.b delegate, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.s.i(delegate, "$delegate");
        ((te.c) delegate).a(new j(z11));
    }

    private final void j0(te.c delegate, o0 coroutineScope) {
        i70.i.K(i70.i.P(delegate.c(), new k(null)), coroutineScope);
    }

    private final void k0(CardOutputData cardOutputData) {
        if (!kotlin.jvm.internal.s.e(this.binding.f57909k.getRawValue(), cardOutputData.d().b())) {
            this.binding.f57909k.setText(cardOutputData.d().b());
        }
        List<DetectedCardType> listF = cardOutputData.f();
        boolean z11 = false;
        if (listF.isEmpty()) {
            RoundCornerImageView roundCornerImageView = this.binding.f57906h;
            roundCornerImageView.setStrokeWidth(0.0f);
            roundCornerImageView.setImageResource(ne.j.f52538a);
            FrameLayout cardBrandLogoContainerSecondary = this.binding.f57905g;
            kotlin.jvm.internal.s.h(cardBrandLogoContainerSecondary, "cardBrandLogoContainerSecondary");
            cardBrandLogoContainerSecondary.setVisibility(8);
            this.binding.f57909k.setAmexCardFormat(false);
            SecurityCodeInput editTextSecurityCode = this.binding.f57914p;
            kotlin.jvm.internal.s.h(editTextSecurityCode, "editTextSecurityCode");
            n0(editTextSecurityCode, false);
            return;
        }
        DetectedCardType detectedCardType = (DetectedCardType) kotlin.collections.u.s0(listF);
        this.binding.f57906h.setStrokeWidth(4.0f);
        RoundCornerImageView cardBrandLogoImageViewPrimary = this.binding.f57906h;
        kotlin.jvm.internal.s.h(cardBrandLogoImageViewPrimary, "cardBrandLogoImageViewPrimary");
        te.c cVar = this.cardDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        Environment environment = cVar.getComponentParams().getEnvironment();
        String txVariant = listF.get(0).getCardBrand().getTxVariant();
        int i11 = ne.j.f52538a;
        ol.p.i(cardBrandLogoImageViewPrimary, environment, txVariant, null, null, null, i11, i11, 28, null);
        p0(cardOutputData.getDualBrandData(), cardOutputData.d().getValidation());
        if (!listF.isEmpty()) {
            Iterator<T> it = listF.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (kotlin.jvm.internal.s.e(((DetectedCardType) it.next()).getCardBrand(), new CardBrand(sf.d.AMERICAN_EXPRESS))) {
                    z11 = true;
                    break;
                }
            }
        }
        this.binding.f57909k.setAmexCardFormat(z11);
        SecurityCodeInput editTextSecurityCode2 = this.binding.f57914p;
        kotlin.jvm.internal.s.h(editTextSecurityCode2, "editTextSecurityCode");
        n0(editTextSecurityCode2, z11);
        if (listF.size() == 1) {
            Integer panLength = detectedCardType.getPanLength();
            int length = this.binding.f57909k.getRawValue().length();
            if (panLength != null && panLength.intValue() == length) {
                of.t validation = cardOutputData.d().getValidation();
                if (validation instanceof t.Invalid) {
                    setCardNumberError(Integer.valueOf(((t.Invalid) validation).getReason()));
                } else {
                    y(this.binding.f57909k);
                }
            }
        }
    }

    private final void l0(FieldState<String> expiryDateState) {
        if (!kotlin.jvm.internal.s.e(this.binding.f57910l.getRawValue(), expiryDateState.b())) {
            this.binding.f57910l.setText(expiryDateState.b());
        }
        if (expiryDateState.getValidation().a()) {
            y(this.binding.f57910l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(CardOutputData cardOutputData) {
        k0(cardOutputData);
        l0(cardOutputData.h());
        setSocialSecurityNumberVisibility(cardOutputData.getIsSocialSecurityNumberRequired());
        setKcpAuthVisibility(cardOutputData.getIsKCPAuthRequired());
        setKcpHint(cardOutputData.getKcpBirthDateOrTaxNumberHint());
        setAddressInputVisibility(cardOutputData.getAddressUIState());
        z(cardOutputData.getCvcUIState());
        A(cardOutputData.getExpiryDateUIState());
        B(cardOutputData.getHolderNameUIState());
        setStorePaymentSwitchVisibility(cardOutputData.getShowStorePaymentField());
        u0(cardOutputData);
        q0(cardOutputData.getAddressUIState(), cardOutputData.getAddressState().getIsOptional());
        o0(cardOutputData.c(), cardOutputData.getIsCardListVisible());
        setCoBadgeBrands(cardOutputData.getDualBrandData());
        r0(cardOutputData.getAddressState());
    }

    private final void n0(SecurityCodeInput securityCodeInput, boolean z11) {
        String str;
        Context context = this.localizedContext;
        Context context2 = null;
        if (context == null) {
            kotlin.jvm.internal.s.y("localizedContext");
            context = null;
        }
        String string = context.getString(ne.m.f52583m);
        kotlin.jvm.internal.s.h(string, "getString(...)");
        if (z11) {
            Context context3 = this.localizedContext;
            if (context3 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context2 = context3;
            }
            String string2 = context2.getString(ne.m.f52582l);
            kotlin.jvm.internal.s.h(string2, "getString(...)");
            str = string + ", " + string2;
        } else {
            Context context4 = this.localizedContext;
            if (context4 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context2 = context4;
            }
            String string3 = context2.getString(ne.m.f52581k);
            kotlin.jvm.internal.s.h(string3, "getString(...)");
            str = string + ", " + string3;
        }
        rl.m.h(securityCodeInput, str);
    }

    private final void o0(List<CardListItem> cards, boolean isCardListVisible) {
        RecyclerView recyclerViewCardList = this.binding.f57917s;
        kotlin.jvm.internal.s.h(recyclerViewCardList, "recyclerViewCardList");
        recyclerViewCardList.setVisibility(isCardListVisible ? 0 : 8);
        if (isCardListVisible) {
            if (this.cardListAdapter == null) {
                ve.e eVar = new ve.e();
                this.cardListAdapter = eVar;
                this.binding.f57917s.setAdapter(eVar);
            }
            ve.e eVar2 = this.cardListAdapter;
            if (eVar2 != null) {
                eVar2.E(cards);
            }
        }
    }

    private final void p0(DualBrandData dualBrandData, of.t validation) {
        List<CardBrandItem> listA;
        CardBrandItem cardBrandItem;
        boolean zHasFocus = this.binding.f57922x.hasFocus();
        if ((validation instanceof t.Invalid) && !zHasFocus) {
            setCardNumberError(Integer.valueOf(((t.Invalid) validation).getReason()));
            return;
        }
        j0 j0Var = null;
        te.c cVar = null;
        j0Var = null;
        j0Var = null;
        if (dualBrandData != null && (listA = dualBrandData.a()) != null && (cardBrandItem = (CardBrandItem) kotlin.collections.u.v0(listA, 1)) != null) {
            FrameLayout cardBrandLogoContainerSecondary = this.binding.f57905g;
            kotlin.jvm.internal.s.h(cardBrandLogoContainerSecondary, "cardBrandLogoContainerSecondary");
            cardBrandLogoContainerSecondary.setVisibility(0);
            this.binding.f57907i.setStrokeWidth(4.0f);
            RoundCornerImageView cardBrandLogoImageViewSecondary = this.binding.f57907i;
            kotlin.jvm.internal.s.h(cardBrandLogoImageViewSecondary, "cardBrandLogoImageViewSecondary");
            te.c cVar2 = this.cardDelegate;
            if (cVar2 == null) {
                kotlin.jvm.internal.s.y("cardDelegate");
            } else {
                cVar = cVar2;
            }
            Environment environment = cVar.getComponentParams().getEnvironment();
            String txVariant = cardBrandItem.getBrand().getTxVariant();
            int i11 = ne.j.f52538a;
            ol.p.i(cardBrandLogoImageViewSecondary, environment, txVariant, null, null, null, i11, i11, 28, null);
            j0Var = j0.f45804a;
        }
        if (j0Var == null) {
            FrameLayout cardBrandLogoContainerSecondary2 = this.binding.f57905g;
            kotlin.jvm.internal.s.h(cardBrandLogoContainerSecondary2, "cardBrandLogoContainerSecondary");
            cardBrandLogoContainerSecondary2.setVisibility(8);
        }
    }

    private final void q0(ol.b addressFormUIState, boolean isOptional) {
        int i11 = a.f80614b[addressFormUIState.ordinal()];
        if (i11 == 1) {
            this.binding.f57900b.U(isOptional);
            return;
        }
        if (i11 != 2) {
            return;
        }
        int i12 = isOptional ? kl.i.f44883z : kl.i.f44882y;
        TextInputLayout textInputLayoutPostalCode = this.binding.C;
        kotlin.jvm.internal.s.h(textInputLayoutPostalCode, "textInputLayoutPostalCode");
        Context context = this.localizedContext;
        if (context == null) {
            kotlin.jvm.internal.s.y("localizedContext");
            context = null;
        }
        rl.m.i(textInputLayoutPostalCode, i12, context);
    }

    private final void r0(AddressOutputData addressOutputData) {
        this.binding.f57901c.setText(addressOutputData.a());
    }

    private final void s0(CardOutputData cardOutputData) {
        if (cardOutputData != null) {
            this.binding.f57909k.setText(cardOutputData.d().b());
            this.binding.f57910l.setText(cardOutputData.h().b());
            this.binding.f57914p.setText(cardOutputData.q().b());
            this.binding.f57908j.setText(cardOutputData.j().b());
            this.binding.f57915q.setSocialSecurityNumber(cardOutputData.t().b());
            this.binding.f57911m.setText(cardOutputData.o().b());
            this.binding.f57912n.setText(cardOutputData.p().b());
            AppCompatAutoCompleteTextView appCompatAutoCompleteTextView = this.binding.f57902d;
            we.j jVar = we.j.f84102a;
            Context context = this.localizedContext;
            if (context == null) {
                kotlin.jvm.internal.s.y("localizedContext");
                context = null;
            }
            appCompatAutoCompleteTextView.setText(jVar.b(context, cardOutputData.m().b()));
        }
    }

    private final void setAccessibilityDescription(ExpiryDateInput expiryDateInput) {
        Context context = this.localizedContext;
        Context context2 = null;
        if (context == null) {
            kotlin.jvm.internal.s.y("localizedContext");
            context = null;
        }
        String string = context.getString(ne.m.f52574d);
        kotlin.jvm.internal.s.h(string, "getString(...)");
        Context context3 = this.localizedContext;
        if (context3 == null) {
            kotlin.jvm.internal.s.y("localizedContext");
        } else {
            context2 = context3;
        }
        String string2 = context2.getString(ne.m.f52573c);
        kotlin.jvm.internal.s.h(string2, "getString(...)");
        rl.m.h(expiryDateInput, string + ", " + string2);
    }

    private final void setAddressInputVisibility(ol.b addressFormUIState) {
        int i11 = a.f80614b[addressFormUIState.ordinal()];
        if (i11 == 1) {
            TextInputLayout textInputLayoutPostalCode = this.binding.C;
            kotlin.jvm.internal.s.h(textInputLayoutPostalCode, "textInputLayoutPostalCode");
            textInputLayoutPostalCode.setVisibility(8);
            EditText editText = textInputLayoutPostalCode.getEditText();
            if (editText != null) {
                editText.setVisibility(8);
                editText.setFocusable(false);
                editText.setFocusableInTouchMode(false);
            }
            TextInputLayout textInputLayoutAddressLookup = this.binding.f57920v;
            kotlin.jvm.internal.s.h(textInputLayoutAddressLookup, "textInputLayoutAddressLookup");
            textInputLayoutAddressLookup.setVisibility(8);
            EditText editText2 = textInputLayoutAddressLookup.getEditText();
            if (editText2 != null) {
                editText2.setVisibility(8);
                editText2.setFocusable(false);
                editText2.setFocusableInTouchMode(false);
            }
            AddressFormInput addressFormInput = this.binding.f57900b;
            kotlin.jvm.internal.s.h(addressFormInput, "addressFormInput");
            addressFormInput.setVisibility(0);
            return;
        }
        if (i11 == 2) {
            AddressFormInput addressFormInput2 = this.binding.f57900b;
            kotlin.jvm.internal.s.h(addressFormInput2, "addressFormInput");
            addressFormInput2.setVisibility(8);
            TextInputLayout textInputLayoutAddressLookup2 = this.binding.f57920v;
            kotlin.jvm.internal.s.h(textInputLayoutAddressLookup2, "textInputLayoutAddressLookup");
            textInputLayoutAddressLookup2.setVisibility(8);
            EditText editText3 = textInputLayoutAddressLookup2.getEditText();
            if (editText3 != null) {
                editText3.setVisibility(8);
                editText3.setFocusable(false);
                editText3.setFocusableInTouchMode(false);
            }
            TextInputLayout textInputLayoutPostalCode2 = this.binding.C;
            kotlin.jvm.internal.s.h(textInputLayoutPostalCode2, "textInputLayoutPostalCode");
            textInputLayoutPostalCode2.setVisibility(0);
            EditText editText4 = textInputLayoutPostalCode2.getEditText();
            if (editText4 != null) {
                editText4.setVisibility(0);
                editText4.setFocusable(true);
                editText4.setFocusableInTouchMode(true);
                return;
            }
            return;
        }
        if (i11 == 3) {
            AddressFormInput addressFormInput3 = this.binding.f57900b;
            kotlin.jvm.internal.s.h(addressFormInput3, "addressFormInput");
            addressFormInput3.setVisibility(8);
            TextInputLayout textInputLayoutPostalCode3 = this.binding.C;
            kotlin.jvm.internal.s.h(textInputLayoutPostalCode3, "textInputLayoutPostalCode");
            textInputLayoutPostalCode3.setVisibility(8);
            EditText editText5 = textInputLayoutPostalCode3.getEditText();
            if (editText5 != null) {
                editText5.setVisibility(8);
                editText5.setFocusable(false);
                editText5.setFocusableInTouchMode(false);
            }
            TextInputLayout textInputLayoutAddressLookup3 = this.binding.f57920v;
            kotlin.jvm.internal.s.h(textInputLayoutAddressLookup3, "textInputLayoutAddressLookup");
            textInputLayoutAddressLookup3.setVisibility(8);
            EditText editText6 = textInputLayoutAddressLookup3.getEditText();
            if (editText6 != null) {
                editText6.setVisibility(8);
                editText6.setFocusable(false);
                editText6.setFocusableInTouchMode(false);
                return;
            }
            return;
        }
        if (i11 != 4) {
            return;
        }
        AddressFormInput addressFormInput4 = this.binding.f57900b;
        kotlin.jvm.internal.s.h(addressFormInput4, "addressFormInput");
        addressFormInput4.setVisibility(8);
        TextInputLayout textInputLayoutPostalCode4 = this.binding.C;
        kotlin.jvm.internal.s.h(textInputLayoutPostalCode4, "textInputLayoutPostalCode");
        textInputLayoutPostalCode4.setVisibility(8);
        EditText editText7 = textInputLayoutPostalCode4.getEditText();
        if (editText7 != null) {
            editText7.setVisibility(8);
            editText7.setFocusable(false);
            editText7.setFocusableInTouchMode(false);
        }
        TextInputLayout textInputLayoutAddressLookup4 = this.binding.f57920v;
        kotlin.jvm.internal.s.h(textInputLayoutAddressLookup4, "textInputLayoutAddressLookup");
        textInputLayoutAddressLookup4.setVisibility(0);
        EditText editText8 = textInputLayoutAddressLookup4.getEditText();
        if (editText8 != null) {
            editText8.setVisibility(0);
            editText8.setFocusable(true);
            editText8.setFocusableInTouchMode(true);
        }
    }

    private final void setCardErrorState(boolean hasFocus) {
        te.c cVar = this.cardDelegate;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        of.t validation = cVar.b().d().getValidation();
        boolean z11 = validation instanceof t.Invalid;
        t.Invalid invalid = z11 ? (t.Invalid) validation : null;
        boolean showErrorWhileEditing = invalid != null ? invalid.getShowErrorWhileEditing() : false;
        if (hasFocus && !showErrorWhileEditing) {
            setCardNumberError(null);
        } else if (z11) {
            setCardNumberError(Integer.valueOf(((t.Invalid) validation).getReason()));
        }
    }

    private final void setCardNumberError(Integer stringResId) {
        if (stringResId == null) {
            TextInputLayout textInputLayoutCardNumber = this.binding.f57922x;
            kotlin.jvm.internal.s.h(textInputLayoutCardNumber, "textInputLayoutCardNumber");
            rl.m.d(textInputLayoutCardNumber);
            LinearLayout cardBrandLogoContainer = this.binding.f57903e;
            kotlin.jvm.internal.s.h(cardBrandLogoContainer, "cardBrandLogoContainer");
            cardBrandLogoContainer.setVisibility(0);
            return;
        }
        TextInputLayout textInputLayoutCardNumber2 = this.binding.f57922x;
        kotlin.jvm.internal.s.h(textInputLayoutCardNumber2, "textInputLayoutCardNumber");
        Context context = this.localizedContext;
        if (context == null) {
            kotlin.jvm.internal.s.y("localizedContext");
            context = null;
        }
        String string = context.getString(stringResId.intValue());
        kotlin.jvm.internal.s.h(string, "getString(...)");
        rl.m.m(textInputLayoutCardNumber2, string);
        LinearLayout cardBrandLogoContainer2 = this.binding.f57903e;
        kotlin.jvm.internal.s.h(cardBrandLogoContainer2, "cardBrandLogoContainer");
        cardBrandLogoContainer2.setVisibility(8);
    }

    private final void setCoBadgeBrands(DualBrandData dualBrandData) {
        boolean z11 = dualBrandData != null && dualBrandData.getSelectable();
        RecyclerView recyclerViewCobadgeBrands = this.binding.f57918t;
        kotlin.jvm.internal.s.h(recyclerViewCobadgeBrands, "recyclerViewCobadgeBrands");
        recyclerViewCobadgeBrands.setVisibility(z11 ? 0 : 8);
        TextView textViewCobadgeBrandsHeader = this.binding.G;
        kotlin.jvm.internal.s.h(textViewCobadgeBrandsHeader, "textViewCobadgeBrandsHeader");
        textViewCobadgeBrandsHeader.setVisibility(z11 ? 0 : 8);
        TextView textViewCobadgeBrandsDescription = this.binding.F;
        kotlin.jvm.internal.s.h(textViewCobadgeBrandsDescription, "textViewCobadgeBrandsDescription");
        textViewCobadgeBrandsDescription.setVisibility(z11 ? 0 : 8);
        if (z11) {
            if (this.cardBrandAdapter == null) {
                ve.a aVar = new ve.a(new l());
                this.cardBrandAdapter = aVar;
                this.binding.f57918t.setAdapter(aVar);
            }
            ve.a aVar2 = this.cardBrandAdapter;
            if (aVar2 != null) {
                aVar2.E(dualBrandData != null ? dualBrandData.a() : null);
            }
        }
    }

    private final void setKcpAuthVisibility(boolean shouldShowKCPAuth) {
        TextInputLayout textInputLayoutKcpBirthDateOrTaxNumber = this.binding.A;
        kotlin.jvm.internal.s.h(textInputLayoutKcpBirthDateOrTaxNumber, "textInputLayoutKcpBirthDateOrTaxNumber");
        int i11 = shouldShowKCPAuth ? 0 : 8;
        textInputLayoutKcpBirthDateOrTaxNumber.setVisibility(i11);
        EditText editText = textInputLayoutKcpBirthDateOrTaxNumber.getEditText();
        if (editText != null) {
            editText.setVisibility(i11);
            editText.setFocusable(shouldShowKCPAuth);
            editText.setFocusableInTouchMode(shouldShowKCPAuth);
        }
        TextInputLayout textInputLayoutKcpCardPassword = this.binding.B;
        kotlin.jvm.internal.s.h(textInputLayoutKcpCardPassword, "textInputLayoutKcpCardPassword");
        int i12 = shouldShowKCPAuth ? 0 : 8;
        textInputLayoutKcpCardPassword.setVisibility(i12);
        EditText editText2 = textInputLayoutKcpCardPassword.getEditText();
        if (editText2 != null) {
            editText2.setVisibility(i12);
            editText2.setFocusable(shouldShowKCPAuth);
            editText2.setFocusableInTouchMode(shouldShowKCPAuth);
        }
    }

    private final void setKcpHint(Integer kcpBirthDateOrTaxNumberHint) {
        if (kcpBirthDateOrTaxNumberHint != null) {
            TextInputLayout textInputLayout = this.binding.A;
            Context context = this.localizedContext;
            if (context == null) {
                kotlin.jvm.internal.s.y("localizedContext");
                context = null;
            }
            textInputLayout.setHint(context.getString(kcpBirthDateOrTaxNumberHint.intValue()));
        }
    }

    private final void setSocialSecurityNumberVisibility(boolean shouldShowSocialSecurityNumber) {
        TextInputLayout textInputLayoutSocialSecurityNumber = this.binding.E;
        kotlin.jvm.internal.s.h(textInputLayoutSocialSecurityNumber, "textInputLayoutSocialSecurityNumber");
        int i11 = shouldShowSocialSecurityNumber ? 0 : 8;
        textInputLayoutSocialSecurityNumber.setVisibility(i11);
        EditText editText = textInputLayoutSocialSecurityNumber.getEditText();
        if (editText != null) {
            editText.setVisibility(i11);
            editText.setFocusable(shouldShowSocialSecurityNumber);
            editText.setFocusableInTouchMode(shouldShowSocialSecurityNumber);
        }
    }

    private final void setStorePaymentSwitchVisibility(boolean showStorePaymentField) {
        SwitchCompat switchStorePaymentMethod = this.binding.f57919u;
        kotlin.jvm.internal.s.h(switchStorePaymentMethod, "switchStorePaymentMethod");
        switchStorePaymentMethod.setVisibility(showStorePaymentField ? 0 : 8);
    }

    private final void t0(InstallmentModel installmentModel) {
        if (installmentModel != null) {
            te.c cVar = this.cardDelegate;
            if (cVar == null) {
                kotlin.jvm.internal.s.y("cardDelegate");
                cVar = null;
            }
            cVar.a(new m(installmentModel));
        }
    }

    private final void u0(CardOutputData cardOutputData) {
        TextInputLayout textInputLayoutInstallments = this.binding.f57924z;
        kotlin.jvm.internal.s.h(textInputLayoutInstallments, "textInputLayoutInstallments");
        AppCompatAutoCompleteTextView autoCompleteTextViewInstallments = this.binding.f57902d;
        kotlin.jvm.internal.s.h(autoCompleteTextViewInstallments, "autoCompleteTextViewInstallments");
        if (cardOutputData.l().isEmpty()) {
            textInputLayoutInstallments.setVisibility(8);
            EditText editText = textInputLayoutInstallments.getEditText();
            if (editText != null) {
                editText.setVisibility(8);
                editText.setFocusable(false);
                editText.setFocusableInTouchMode(false);
                return;
            }
            return;
        }
        if (this.installmentListAdapter == null) {
            P();
        }
        if (cardOutputData.m().b() == null) {
            t0((InstallmentModel) kotlin.collections.u.s0(cardOutputData.l()));
            we.j jVar = we.j.f84102a;
            Context context = this.localizedContext;
            if (context == null) {
                kotlin.jvm.internal.s.y("localizedContext");
                context = null;
            }
            autoCompleteTextViewInstallments.setText(jVar.b(context, (InstallmentModel) kotlin.collections.u.s0(cardOutputData.l())));
        }
        c0 c0Var = this.installmentListAdapter;
        if (c0Var != null) {
            c0Var.b(cardOutputData.l());
        }
        textInputLayoutInstallments.setVisibility(0);
        EditText editText2 = textInputLayoutInstallments.getEditText();
        if (editText2 != null) {
            editText2.setVisibility(0);
            editText2.setFocusable(true);
            editText2.setFocusableInTouchMode(true);
        }
    }

    private final void y(View view) {
        if (getRootView().findFocus() != view || view == null) {
            return;
        }
        findViewById(view.getNextFocusForwardId()).requestFocus();
    }

    private final void z(ue.j cvcUIState) {
        int i11 = a.f80613a[cvcUIState.ordinal()];
        Context context = null;
        if (i11 == 1) {
            TextInputLayout textInputLayoutSecurityCode = this.binding.D;
            kotlin.jvm.internal.s.h(textInputLayoutSecurityCode, "textInputLayoutSecurityCode");
            textInputLayoutSecurityCode.setVisibility(0);
            EditText editText = textInputLayoutSecurityCode.getEditText();
            if (editText != null) {
                editText.setVisibility(0);
                editText.setFocusable(true);
                editText.setFocusableInTouchMode(true);
            }
            TextInputLayout textInputLayoutSecurityCode2 = this.binding.D;
            kotlin.jvm.internal.s.h(textInputLayoutSecurityCode2, "textInputLayoutSecurityCode");
            int i12 = ne.n.f52600g;
            Context context2 = this.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context2;
            }
            rl.m.i(textInputLayoutSecurityCode2, i12, context);
            return;
        }
        if (i11 == 2) {
            TextInputLayout textInputLayoutSecurityCode3 = this.binding.D;
            kotlin.jvm.internal.s.h(textInputLayoutSecurityCode3, "textInputLayoutSecurityCode");
            textInputLayoutSecurityCode3.setVisibility(0);
            EditText editText2 = textInputLayoutSecurityCode3.getEditText();
            if (editText2 != null) {
                editText2.setVisibility(0);
                editText2.setFocusable(true);
                editText2.setFocusableInTouchMode(true);
            }
            TextInputLayout textInputLayout = this.binding.D;
            Context context3 = this.localizedContext;
            if (context3 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
            } else {
                context = context3;
            }
            textInputLayout.setHint(context.getString(ne.m.f52584n));
            return;
        }
        if (i11 != 3) {
            return;
        }
        TextInputLayout textInputLayoutSecurityCode4 = this.binding.D;
        kotlin.jvm.internal.s.h(textInputLayoutSecurityCode4, "textInputLayoutSecurityCode");
        textInputLayoutSecurityCode4.setVisibility(8);
        EditText editText3 = textInputLayoutSecurityCode4.getEditText();
        if (editText3 != null) {
            editText3.setVisibility(8);
            editText3.setFocusable(false);
            editText3.setFocusableInTouchMode(false);
        }
        ViewGroup.LayoutParams layoutParams = this.binding.f57923y.getLayoutParams();
        kotlin.jvm.internal.s.g(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.setMarginEnd(0);
        this.binding.f57923y.setLayoutParams(layoutParams2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a0.b(this, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a0.b(this, false);
    }

    @Override // ol.i
    public void p() {
        boolean z11;
        te.c cVar = this.cardDelegate;
        Context context = null;
        if (cVar == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar = null;
        }
        CardOutputData hVarB = cVar.b();
        of.t validation = hVarB.d().getValidation();
        boolean z12 = true;
        if (validation instanceof t.Invalid) {
            this.binding.f57909k.requestFocus();
            setCardNumberError(Integer.valueOf(((t.Invalid) validation).getReason()));
            z11 = true;
        } else {
            z11 = false;
        }
        of.t validation2 = hVarB.h().getValidation();
        if (validation2 instanceof t.Invalid) {
            if (!z11) {
                this.binding.f57923y.requestFocus();
                z11 = true;
            }
            TextInputLayout textInputLayoutExpiryDate = this.binding.f57923y;
            kotlin.jvm.internal.s.h(textInputLayoutExpiryDate, "textInputLayoutExpiryDate");
            Context context2 = this.localizedContext;
            if (context2 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
                context2 = null;
            }
            String string = context2.getString(((t.Invalid) validation2).getReason());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            rl.m.m(textInputLayoutExpiryDate, string);
        }
        of.t validation3 = hVarB.q().getValidation();
        if (validation3 instanceof t.Invalid) {
            if (!z11) {
                this.binding.D.requestFocus();
                z11 = true;
            }
            TextInputLayout textInputLayoutSecurityCode = this.binding.D;
            kotlin.jvm.internal.s.h(textInputLayoutSecurityCode, "textInputLayoutSecurityCode");
            Context context3 = this.localizedContext;
            if (context3 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
                context3 = null;
            }
            String string2 = context3.getString(((t.Invalid) validation3).getReason());
            kotlin.jvm.internal.s.h(string2, "getString(...)");
            rl.m.m(textInputLayoutSecurityCode, string2);
        }
        of.t validation4 = hVarB.j().getValidation();
        TextInputLayout textInputLayoutCardHolder = this.binding.f57921w;
        kotlin.jvm.internal.s.h(textInputLayoutCardHolder, "textInputLayoutCardHolder");
        if (textInputLayoutCardHolder.getVisibility() == 0 && (validation4 instanceof t.Invalid)) {
            if (!z11) {
                this.binding.f57921w.requestFocus();
                z11 = true;
            }
            TextInputLayout textInputLayoutCardHolder2 = this.binding.f57921w;
            kotlin.jvm.internal.s.h(textInputLayoutCardHolder2, "textInputLayoutCardHolder");
            Context context4 = this.localizedContext;
            if (context4 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
                context4 = null;
            }
            String string3 = context4.getString(((t.Invalid) validation4).getReason());
            kotlin.jvm.internal.s.h(string3, "getString(...)");
            rl.m.m(textInputLayoutCardHolder2, string3);
        }
        of.t validation5 = hVarB.getAddressState().g().getValidation();
        TextInputLayout textInputLayoutPostalCode = this.binding.C;
        kotlin.jvm.internal.s.h(textInputLayoutPostalCode, "textInputLayoutPostalCode");
        if (textInputLayoutPostalCode.getVisibility() == 0 && (validation5 instanceof t.Invalid)) {
            if (!z11) {
                this.binding.C.requestFocus();
                z11 = true;
            }
            TextInputLayout textInputLayoutPostalCode2 = this.binding.C;
            kotlin.jvm.internal.s.h(textInputLayoutPostalCode2, "textInputLayoutPostalCode");
            Context context5 = this.localizedContext;
            if (context5 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
                context5 = null;
            }
            String string4 = context5.getString(((t.Invalid) validation5).getReason());
            kotlin.jvm.internal.s.h(string4, "getString(...)");
            rl.m.m(textInputLayoutPostalCode2, string4);
        }
        of.t validation6 = hVarB.t().getValidation();
        TextInputLayout textInputLayoutSocialSecurityNumber = this.binding.E;
        kotlin.jvm.internal.s.h(textInputLayoutSocialSecurityNumber, "textInputLayoutSocialSecurityNumber");
        if (textInputLayoutSocialSecurityNumber.getVisibility() == 0 && (validation6 instanceof t.Invalid)) {
            if (!z11) {
                this.binding.E.requestFocus();
                z11 = true;
            }
            TextInputLayout textInputLayoutSocialSecurityNumber2 = this.binding.E;
            kotlin.jvm.internal.s.h(textInputLayoutSocialSecurityNumber2, "textInputLayoutSocialSecurityNumber");
            Context context6 = this.localizedContext;
            if (context6 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
                context6 = null;
            }
            String string5 = context6.getString(((t.Invalid) validation6).getReason());
            kotlin.jvm.internal.s.h(string5, "getString(...)");
            rl.m.m(textInputLayoutSocialSecurityNumber2, string5);
        }
        of.t validation7 = hVarB.o().getValidation();
        TextInputLayout textInputLayoutKcpBirthDateOrTaxNumber = this.binding.A;
        kotlin.jvm.internal.s.h(textInputLayoutKcpBirthDateOrTaxNumber, "textInputLayoutKcpBirthDateOrTaxNumber");
        if (textInputLayoutKcpBirthDateOrTaxNumber.getVisibility() == 0 && (validation7 instanceof t.Invalid)) {
            if (!z11) {
                this.binding.A.requestFocus();
                z11 = true;
            }
            TextInputLayout textInputLayoutKcpBirthDateOrTaxNumber2 = this.binding.A;
            kotlin.jvm.internal.s.h(textInputLayoutKcpBirthDateOrTaxNumber2, "textInputLayoutKcpBirthDateOrTaxNumber");
            Context context7 = this.localizedContext;
            if (context7 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
                context7 = null;
            }
            String string6 = context7.getString(((t.Invalid) validation7).getReason());
            kotlin.jvm.internal.s.h(string6, "getString(...)");
            rl.m.m(textInputLayoutKcpBirthDateOrTaxNumber2, string6);
        }
        of.t validation8 = hVarB.p().getValidation();
        TextInputLayout textInputLayoutKcpCardPassword = this.binding.B;
        kotlin.jvm.internal.s.h(textInputLayoutKcpCardPassword, "textInputLayoutKcpCardPassword");
        if (textInputLayoutKcpCardPassword.getVisibility() == 0 && (validation8 instanceof t.Invalid)) {
            if (z11) {
                z12 = z11;
            } else {
                this.binding.B.requestFocus();
            }
            TextInputLayout textInputLayoutKcpCardPassword2 = this.binding.B;
            kotlin.jvm.internal.s.h(textInputLayoutKcpCardPassword2, "textInputLayoutKcpCardPassword");
            Context context8 = this.localizedContext;
            if (context8 == null) {
                kotlin.jvm.internal.s.y("localizedContext");
                context8 = null;
            }
            String string7 = context8.getString(((t.Invalid) validation8).getReason());
            kotlin.jvm.internal.s.h(string7, "getString(...)");
            rl.m.m(textInputLayoutKcpCardPassword2, string7);
            z11 = z12;
        }
        AddressFormInput addressFormInput = this.binding.f57900b;
        kotlin.jvm.internal.s.h(addressFormInput, "addressFormInput");
        if (addressFormInput.getVisibility() == 0 && !hVarB.getAddressState().l()) {
            this.binding.f57900b.s(z11);
        }
        TextInputLayout textInputLayoutAddressLookup = this.binding.f57920v;
        kotlin.jvm.internal.s.h(textInputLayoutAddressLookup, "textInputLayoutAddressLookup");
        if (textInputLayoutAddressLookup.getVisibility() != 0 || hVarB.getAddressState().l()) {
            return;
        }
        TextInputLayout textInputLayoutAddressLookup2 = this.binding.f57920v;
        kotlin.jvm.internal.s.h(textInputLayoutAddressLookup2, "textInputLayoutAddressLookup");
        Context context9 = this.localizedContext;
        if (context9 == null) {
            kotlin.jvm.internal.s.y("localizedContext");
        } else {
            context = context9;
        }
        String string8 = context.getString(kl.h.f44850d);
        kotlin.jvm.internal.s.h(string8, "getString(...)");
        rl.m.m(textInputLayoutAddressLookup2, string8);
    }

    @Override // ol.i
    public void q(final nf.b delegate, o0 coroutineScope, Context localizedContext) {
        kotlin.jvm.internal.s.i(delegate, "delegate");
        kotlin.jvm.internal.s.i(coroutineScope, "coroutineScope");
        kotlin.jvm.internal.s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof te.c)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        te.c cVar = (te.c) delegate;
        this.cardDelegate = cVar;
        this.localizedContext = localizedContext;
        Y(localizedContext);
        j0(cVar, coroutineScope);
        te.c cVar2 = this.cardDelegate;
        if (cVar2 == null) {
            kotlin.jvm.internal.s.y("cardDelegate");
            cVar2 = null;
        }
        s0(cVar2.b());
        F();
        J();
        c0();
        M();
        f0();
        R();
        Z();
        C(coroutineScope);
        D();
        I(cVar);
        this.binding.f57919u.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ve.g
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                z.i0(delegate, compoundButton, z11);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    public /* synthetic */ z(LayoutInflater layoutInflater, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(layoutInflater, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(LayoutInflater layoutInflater, AttributeSet attributeSet, int i11) {
        super(layoutInflater.getContext(), attributeSet, i11);
        kotlin.jvm.internal.s.i(layoutInflater, "layoutInflater");
        oe.c cVarB = oe.c.b(layoutInflater, this);
        kotlin.jvm.internal.s.h(cVarB, "inflate(...)");
        this.binding = cVarB;
        setOrientation(1);
        int dimension = (int) getResources().getDimension(kl.d.f44801b);
        setPadding(dimension, dimension, dimension, 0);
        if (Build.VERSION.SDK_INT >= 26) {
            cVarB.f57910l.setAutofillHints(new String[]{"creditCardExpirationDate"});
        }
    }

    public /* synthetic */ z(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public z(Context context, AttributeSet attributeSet, int i11) {
        kotlin.jvm.internal.s.i(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        kotlin.jvm.internal.s.h(layoutInflaterFrom, "from(...)");
        this(layoutInflaterFrom, attributeSet, i11);
    }

    @Override // ol.i
    public View getView() {
        return this;
    }
}
