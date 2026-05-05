package com.adyen.checkout.dropin.internal.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.internal.data.model.OrderPaymentMethod;
import com.adyen.threeds2.R;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kg.GiftCardPaymentConfirmationData;
import kg.GiftCardPaymentMethodModel;
import kg.OrderModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t0;
import sf.b;

/* JADX INFO: compiled from: GiftCardPaymentConfirmationDialogFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 -2\u00020\u0001:\u0002./B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\tJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003R\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u00060"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/k;", "Lcom/adyen/checkout/dropin/internal/ui/f;", "<init>", "()V", "Ll30/j0;", "K", "J", "", "O", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "B", "onDestroyView", "Lfg/g;", "d", "Lfg/g;", "_binding", "Lkg/i;", "e", "Lkg/i;", "giftCardPaymentConfirmationData", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Lfg/g;", "binding", "Lcom/adyen/checkout/dropin/internal/ui/k$b;", "I", "()Lcom/adyen/checkout/dropin/internal/ui/k$b;", "navigationSource", "f", "a", "b", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k extends f {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private fg.g _binding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private GiftCardPaymentConfirmationData giftCardPaymentConfirmationData;

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GiftCardPaymentConfirmationDialogFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/k$a;", "", "<init>", "()V", "Lkg/i;", "data", "Lcom/adyen/checkout/dropin/internal/ui/k;", "a", "(Lkg/i;)Lcom/adyen/checkout/dropin/internal/ui/k;", "", "GIFT_CARD_DATA", "Ljava/lang/String;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k a(GiftCardPaymentConfirmationData data) {
            kotlin.jvm.internal.s.i(data, "data");
            k kVar = new k();
            Bundle bundle = new Bundle();
            bundle.putParcelable("GIFT_CARD_DATA", data);
            kVar.setArguments(bundle);
            return kVar;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: GiftCardPaymentConfirmationDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/k$b;", "", "<init>", "(Ljava/lang/String;I)V", "PAYMENT_METHOD_LIST", "NO_SOURCE", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b PAYMENT_METHOD_LIST = new b("PAYMENT_METHOD_LIST", 0);
        public static final b NO_SOURCE = new b("NO_SOURCE", 1);

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = r30.b.a(bVarArrA);
        }

        private b(String str, int i11) {
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{PAYMENT_METHOD_LIST, NO_SOURCE};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: GiftCardPaymentConfirmationDialogFragment.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13688a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.PAYMENT_METHOD_LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.NO_SOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13688a = iArr;
        }
    }

    private final fg.g H() {
        fg.g gVar = this._binding;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final b I() {
        return z().z0() ? b.NO_SOURCE : b.PAYMENT_METHOD_LIST;
    }

    private final void J() {
        OrderModel orderModelK = z().K();
        GiftCardPaymentConfirmationData giftCardPaymentConfirmationData = null;
        List<OrderPaymentMethod> listE = orderModelK != null ? orderModelK.e() : null;
        if (listE == null) {
            listE = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listE, 10));
        for (OrderPaymentMethod orderPaymentMethod : listE) {
            String type = orderPaymentMethod.getType();
            String lastFour = orderPaymentMethod.getLastFour();
            Amount amount = orderPaymentMethod.getAmount();
            Amount transactionLimit = orderPaymentMethod.getTransactionLimit();
            GiftCardPaymentConfirmationData giftCardPaymentConfirmationData2 = this.giftCardPaymentConfirmationData;
            if (giftCardPaymentConfirmationData2 == null) {
                kotlin.jvm.internal.s.y("giftCardPaymentConfirmationData");
                giftCardPaymentConfirmationData2 = null;
            }
            arrayList.add(new GiftCardPaymentMethodModel(type, lastFour, amount, transactionLimit, giftCardPaymentConfirmationData2.getShopperLocale(), z().M().getEnvironment()));
        }
        GiftCardPaymentConfirmationData giftCardPaymentConfirmationData3 = this.giftCardPaymentConfirmationData;
        if (giftCardPaymentConfirmationData3 == null) {
            kotlin.jvm.internal.s.y("giftCardPaymentConfirmationData");
            giftCardPaymentConfirmationData3 = null;
        }
        String brand = giftCardPaymentConfirmationData3.getBrand();
        GiftCardPaymentConfirmationData giftCardPaymentConfirmationData4 = this.giftCardPaymentConfirmationData;
        if (giftCardPaymentConfirmationData4 == null) {
            kotlin.jvm.internal.s.y("giftCardPaymentConfirmationData");
        } else {
            giftCardPaymentConfirmationData = giftCardPaymentConfirmationData4;
        }
        List listQ0 = kotlin.collections.u.Q0(arrayList, new GiftCardPaymentMethodModel(brand, giftCardPaymentConfirmationData.getLastFourDigits(), null, null, null, z().M().getEnvironment()));
        RecyclerView recyclerView = H().f30382f;
        n nVar = new n(null, null, null, 7, null);
        nVar.E(listQ0);
        recyclerView.setAdapter(nVar);
    }

    private final void K() {
        jg.o oVar;
        DropInBottomSheetToolbar dropInBottomSheetToolbar = H().f30378b;
        GiftCardPaymentConfirmationData giftCardPaymentConfirmationData = this.giftCardPaymentConfirmationData;
        if (giftCardPaymentConfirmationData == null) {
            kotlin.jvm.internal.s.y("giftCardPaymentConfirmationData");
            giftCardPaymentConfirmationData = null;
        }
        dropInBottomSheetToolbar.setTitle(giftCardPaymentConfirmationData.getPaymentMethodName());
        dropInBottomSheetToolbar.setOnButtonClickListener(new View.OnClickListener() { // from class: jg.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.adyen.checkout.dropin.internal.ui.k.L(this.f42156a, view);
            }
        });
        int i11 = c.f13688a[I().ordinal()];
        if (i11 == 1) {
            oVar = jg.o.BACK_BUTTON;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            oVar = jg.o.CLOSE_BUTTON;
        }
        dropInBottomSheetToolbar.setMode(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(k this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(k this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(k this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.A().n();
    }

    private final boolean O() {
        int i11 = c.f13688a[I().ordinal()];
        if (i11 == 1) {
            A().w();
        } else if (i11 == 2) {
            A().u();
        }
        return true;
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f
    public boolean B() {
        return O();
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f, androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        super.onAttach(context);
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = k.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onAttach", null);
        }
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        GiftCardPaymentConfirmationData giftCardPaymentConfirmationData = arguments != null ? (GiftCardPaymentConfirmationData) arguments.getParcelable("GIFT_CARD_DATA") : null;
        if (giftCardPaymentConfirmationData == null) {
            throw new IllegalArgumentException("Gift card data not found");
        }
        this.giftCardPaymentConfirmationData = giftCardPaymentConfirmationData;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(inflater, "inflater");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = k.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onCreateView", null);
        }
        this._binding = fg.g.c(inflater, container, false);
        LinearLayout root = H().getRoot();
        kotlin.jvm.internal.s.h(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        H().f30382f.setAdapter(null);
        this._binding = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(view, "view");
        super.onViewCreated(view, savedInstanceState);
        pf.i iVar = pf.i.f61442a;
        GiftCardPaymentConfirmationData giftCardPaymentConfirmationData = this.giftCardPaymentConfirmationData;
        GiftCardPaymentConfirmationData giftCardPaymentConfirmationData2 = null;
        if (giftCardPaymentConfirmationData == null) {
            kotlin.jvm.internal.s.y("giftCardPaymentConfirmationData");
            giftCardPaymentConfirmationData = null;
        }
        Amount amountPaid = giftCardPaymentConfirmationData.getAmountPaid();
        GiftCardPaymentConfirmationData giftCardPaymentConfirmationData3 = this.giftCardPaymentConfirmationData;
        if (giftCardPaymentConfirmationData3 == null) {
            kotlin.jvm.internal.s.y("giftCardPaymentConfirmationData");
            giftCardPaymentConfirmationData3 = null;
        }
        String strB = iVar.b(amountPaid, giftCardPaymentConfirmationData3.getShopperLocale());
        MaterialButton materialButton = H().f30380d;
        t0 t0Var = t0.f45130a;
        String string = getResources().getString(kl.h.f44857k);
        kotlin.jvm.internal.s.h(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{strB}, 1));
        kotlin.jvm.internal.s.h(str, "format(...)");
        materialButton.setText(str);
        GiftCardPaymentConfirmationData giftCardPaymentConfirmationData4 = this.giftCardPaymentConfirmationData;
        if (giftCardPaymentConfirmationData4 == null) {
            kotlin.jvm.internal.s.y("giftCardPaymentConfirmationData");
            giftCardPaymentConfirmationData4 = null;
        }
        Amount remainingBalance = giftCardPaymentConfirmationData4.getRemainingBalance();
        GiftCardPaymentConfirmationData giftCardPaymentConfirmationData5 = this.giftCardPaymentConfirmationData;
        if (giftCardPaymentConfirmationData5 == null) {
            kotlin.jvm.internal.s.y("giftCardPaymentConfirmationData");
        } else {
            giftCardPaymentConfirmationData2 = giftCardPaymentConfirmationData5;
        }
        String strB2 = iVar.b(remainingBalance, giftCardPaymentConfirmationData2.getShopperLocale());
        AppCompatTextView appCompatTextView = H().f30383g;
        String string2 = getResources().getString(eg.l.f26450g);
        kotlin.jvm.internal.s.h(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{strB2}, 1));
        kotlin.jvm.internal.s.h(str2, "format(...)");
        appCompatTextView.setText(str2);
        H().f30379c.setOnClickListener(new View.OnClickListener() { // from class: jg.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                com.adyen.checkout.dropin.internal.ui.k.M(this.f42154a, view2);
            }
        });
        K();
        J();
        H().f30380d.setOnClickListener(new View.OnClickListener() { // from class: jg.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                com.adyen.checkout.dropin.internal.ui.k.N(this.f42155a, view2);
            }
        });
    }
}
