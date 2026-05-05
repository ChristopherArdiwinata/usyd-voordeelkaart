package com.adyen.checkout.dropin.internal.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.b;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.dropin.internal.ui.n;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenSwipeToRevealLayout;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kg.GiftCardPaymentMethodModel;
import kg.PaymentMethodHeader;
import kg.PaymentMethodModel;
import kg.PaymentMethodNote;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;

/* JADX INFO: compiled from: PaymentMethodAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\t#$%&\u001c\u001e\u0010!'B9\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010 R\"\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006("}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/n;", "Landroidx/recyclerview/widget/n;", "Lkg/m;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/adyen/checkout/dropin/internal/ui/n$d;", "onPaymentMethodSelectedCallback", "Lcom/adyen/checkout/dropin/internal/ui/n$e;", "onStoredPaymentRemovedCallback", "Lkotlin/Function1;", "Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout;", "Ll30/j0;", "onUnderlayExpandListener", "<init>", "(Lcom/adyen/checkout/dropin/internal/ui/n$d;Lcom/adyen/checkout/dropin/internal/ui/n$e;Lz30/l;)V", "", "position", "g", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "s", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "q", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "x", "(Landroidx/recyclerview/widget/RecyclerView$g0;)V", "e", "()I", "f", "Lcom/adyen/checkout/dropin/internal/ui/n$d;", "Lcom/adyen/checkout/dropin/internal/ui/n$e;", "h", "Lz30/l;", "a", "b", "c", "d", "i", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n extends androidx.recyclerview.widget.n<kg.m, RecyclerView.g0> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final d onPaymentMethodSelectedCallback;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final e onStoredPaymentRemovedCallback;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final z30.l<AdyenSwipeToRevealLayout, j0> onUnderlayExpandListener;

    /* JADX INFO: compiled from: PaymentMethodAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/n$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lfg/m;", "binding", "<init>", "(Lfg/m;)V", "Lkg/j;", "model", "Ll30/j0;", "O", "(Lkg/j;)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "()V", "u", "Lfg/m;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final fg.m binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(fg.m binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.s.i(binding, "binding");
            this.binding = binding;
        }

        public final void O(GiftCardPaymentMethodModel model) {
            kotlin.jvm.internal.s.i(model, "model");
            fg.m mVar = this.binding;
            Context context = mVar.getRoot().getContext();
            mVar.f30407f.setText(context.getString(eg.l.f26465v, model.getLastFour()));
            RoundCornerImageView imageViewLogo = mVar.f30403b;
            kotlin.jvm.internal.s.h(imageViewLogo, "imageViewLogo");
            ol.p.i(imageViewLogo, model.getEnvironment(), model.getImageId(), null, null, null, 0, 0, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
            if (model.getTransactionLimit() == null || model.getShopperLocale() == null) {
                AppCompatTextView textViewDetail = mVar.f30406e;
                kotlin.jvm.internal.s.h(textViewDetail, "textViewDetail");
                textViewDetail.setVisibility(8);
            } else {
                String strB = pf.i.f61442a.b(model.getTransactionLimit(), model.getShopperLocale());
                AppCompatTextView appCompatTextView = mVar.f30406e;
                kotlin.jvm.internal.s.f(appCompatTextView);
                appCompatTextView.setVisibility(0);
                appCompatTextView.setText(context.getString(eg.l.f26447d, strB));
            }
            if (model.getAmount() == null || model.getShopperLocale() == null) {
                AppCompatTextView textViewAmount = mVar.f30405d;
                kotlin.jvm.internal.s.h(textViewAmount, "textViewAmount");
                textViewAmount.setVisibility(8);
            } else {
                String strB2 = pf.i.f61442a.b(model.getAmount(), model.getShopperLocale());
                AppCompatTextView appCompatTextView2 = mVar.f30405d;
                kotlin.jvm.internal.s.f(appCompatTextView2);
                appCompatTextView2.setVisibility(0);
                appCompatTextView2.setText(context.getString(eg.l.f26456m, strB2));
            }
            this.f8100a.setOnClickListener(null);
        }

        public final void P() {
            this.f8100a.setOnClickListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: PaymentMethodAdapter.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/n$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lfg/l;", "binding", "<init>", "(Lfg/l;)V", "Lkg/l;", "model", "Lcom/adyen/checkout/dropin/internal/ui/n$d;", "onPaymentMethodSelectedCallback", "", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Lkg/l;Lcom/adyen/checkout/dropin/internal/ui/n$d;)Ljava/lang/Object;", "Ll30/j0;", "R", "()V", "u", "Lfg/l;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final fg.l binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(fg.l binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.s.i(binding, "binding");
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void Q(d dVar, PaymentMethodHeader model, View view) {
            kotlin.jvm.internal.s.i(model, "$model");
            if (dVar != null) {
                dVar.h(model);
            }
        }

        public final Object P(final PaymentMethodHeader model, final d onPaymentMethodSelectedCallback) {
            kotlin.jvm.internal.s.i(model, "model");
            fg.l lVar = this.binding;
            lVar.f30401c.setText(model.getTitleResId());
            if (model.getActionResId() == null) {
                TextView paymentMethodHeaderAction = lVar.f30400b;
                kotlin.jvm.internal.s.h(paymentMethodHeaderAction, "paymentMethodHeaderAction");
                paymentMethodHeaderAction.setVisibility(8);
                return j0.f45804a;
            }
            TextView textView = lVar.f30400b;
            kotlin.jvm.internal.s.f(textView);
            textView.setVisibility(0);
            textView.setText(model.getActionResId().intValue());
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.adyen.checkout.dropin.internal.ui.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    n.b.Q(onPaymentMethodSelectedCallback, model, view);
                }
            });
            kotlin.jvm.internal.s.f(textView);
            return textView;
        }

        public final void R() {
            this.binding.f30400b.setOnClickListener(null);
        }
    }

    /* JADX INFO: compiled from: PaymentMethodAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/n$d;", "", "Lkg/u;", "storedPaymentMethodModel", "Ll30/j0;", "f", "(Lkg/u;)V", "Lkg/n;", "paymentMethod", "n", "(Lkg/n;)V", "Lkg/l;", "header", "h", "(Lkg/l;)V", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface d {
        void f(kg.u storedPaymentMethodModel);

        void h(PaymentMethodHeader header);

        void n(PaymentMethodModel paymentMethod);
    }

    /* JADX INFO: compiled from: PaymentMethodAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/n$e;", "", "Lkg/u;", "storedPaymentMethodModel", "Ll30/j0;", "g", "(Lkg/u;)V", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface e {
        void g(kg.u storedPaymentMethodModel);
    }

    /* JADX INFO: compiled from: PaymentMethodAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/n$f;", "Landroidx/recyclerview/widget/h$f;", "Lkg/m;", "<init>", "()V", "oldItem", "newItem", "", "e", "(Lkg/m;Lkg/m;)Z", "d", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f extends h.f<kg.m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f13708a = new f();

        private f() {
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(kg.m oldItem, kg.m newItem) {
            kotlin.jvm.internal.s.i(oldItem, "oldItem");
            kotlin.jvm.internal.s.i(newItem, "newItem");
            return b(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(kg.m oldItem, kg.m newItem) {
            kotlin.jvm.internal.s.i(oldItem, "oldItem");
            kotlin.jvm.internal.s.i(newItem, "newItem");
            return kotlin.jvm.internal.s.e(oldItem, newItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: PaymentMethodAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/n$g;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lfg/m;", "binding", "<init>", "(Lfg/m;)V", "Lkg/n;", "model", "Lcom/adyen/checkout/dropin/internal/ui/n$d;", "onPaymentMethodSelectedCallback", "Ll30/j0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Lkg/n;Lcom/adyen/checkout/dropin/internal/ui/n$d;)V", "R", "()V", "u", "Lfg/m;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final fg.m binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(fg.m binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.s.i(binding, "binding");
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void Q(d dVar, PaymentMethodModel model, View view) {
            kotlin.jvm.internal.s.i(model, "$model");
            if (dVar != null) {
                dVar.n(model);
            }
        }

        public final void P(final PaymentMethodModel model, final d onPaymentMethodSelectedCallback) {
            kotlin.jvm.internal.s.i(model, "model");
            fg.m mVar = this.binding;
            mVar.f30407f.setText(model.getName());
            AppCompatTextView textViewDetail = mVar.f30406e;
            kotlin.jvm.internal.s.h(textViewDetail, "textViewDetail");
            textViewDetail.setVisibility(8);
            mVar.f30403b.setBorderEnabled(model.getDrawIconBorder());
            RoundCornerImageView imageViewLogo = mVar.f30403b;
            kotlin.jvm.internal.s.h(imageViewLogo, "imageViewLogo");
            ol.p.i(imageViewLogo, model.getEnvironment(), model.getIcon(), null, null, null, 0, 0, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
            this.f8100a.setOnClickListener(new View.OnClickListener() { // from class: com.adyen.checkout.dropin.internal.ui.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    n.g.Q(onPaymentMethodSelectedCallback, model, view);
                }
            });
            AppCompatTextView textViewAmount = mVar.f30405d;
            kotlin.jvm.internal.s.h(textViewAmount, "textViewAmount");
            textViewAmount.setVisibility(8);
            RecyclerView recyclerViewBrandList = mVar.f30404c;
            kotlin.jvm.internal.s.h(recyclerViewBrandList, "recyclerViewBrandList");
            recyclerViewBrandList.setVisibility(model.b().isEmpty() ? 8 : 0);
            Context context = this.binding.getRoot().getContext();
            kotlin.jvm.internal.s.h(context, "getContext(...)");
            ql.w wVar = new ql.w(context);
            mVar.f30404c.setAdapter(wVar);
            wVar.E(model.b());
        }

        public final void R() {
            this.f8100a.setOnClickListener(null);
        }
    }

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.n$h, reason: from toString */
    /* JADX INFO: compiled from: PaymentMethodAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0014\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0019\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/n$h;", "", "", OTUXParamsKeys.OT_UX_TITLE, "subtitle", "imageId", "Lcom/adyen/checkout/core/Environment;", "environment", "popUpMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "b", "d", "c", "Lcom/adyen/checkout/core/Environment;", "()Lcom/adyen/checkout/core/Environment;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class StoredPaymentMethodItem {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String title;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String subtitle;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final String imageId;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final Environment environment;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final String popUpMessage;

        public StoredPaymentMethodItem(String title, String str, String imageId, Environment environment, String str2) {
            kotlin.jvm.internal.s.i(title, "title");
            kotlin.jvm.internal.s.i(imageId, "imageId");
            kotlin.jvm.internal.s.i(environment, "environment");
            this.title = title;
            this.subtitle = str;
            this.imageId = imageId;
            this.environment = environment;
            this.popUpMessage = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Environment getEnvironment() {
            return this.environment;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getImageId() {
            return this.imageId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPopUpMessage() {
            return this.popUpMessage;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StoredPaymentMethodItem)) {
                return false;
            }
            StoredPaymentMethodItem storedPaymentMethodItem = (StoredPaymentMethodItem) other;
            return kotlin.jvm.internal.s.e(this.title, storedPaymentMethodItem.title) && kotlin.jvm.internal.s.e(this.subtitle, storedPaymentMethodItem.subtitle) && kotlin.jvm.internal.s.e(this.imageId, storedPaymentMethodItem.imageId) && kotlin.jvm.internal.s.e(this.environment, storedPaymentMethodItem.environment) && kotlin.jvm.internal.s.e(this.popUpMessage, storedPaymentMethodItem.popUpMessage);
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            String str = this.subtitle;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.imageId.hashCode()) * 31) + this.environment.hashCode()) * 31;
            String str2 = this.popUpMessage;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "StoredPaymentMethodItem(title=" + this.title + ", subtitle=" + this.subtitle + ", imageId=" + this.imageId + ", environment=" + this.environment + ", popUpMessage=" + this.popUpMessage + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: PaymentMethodAdapter.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/n$i;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lfg/o;", "binding", "Lkotlin/Function1;", "Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout;", "Ll30/j0;", "onUnderlayExpandListener", "<init>", "(Lfg/o;Lz30/l;)V", "Lcom/adyen/checkout/dropin/internal/ui/n$h;", "model", "X", "(Lcom/adyen/checkout/dropin/internal/ui/n$h;)V", "Lkg/u;", "Lcom/adyen/checkout/dropin/internal/ui/n$e;", "onStoredPaymentRemovedCallback", "Y", "(Lkg/u;Lcom/adyen/checkout/dropin/internal/ui/n$e;)V", "Lcom/adyen/checkout/dropin/internal/ui/n$d;", "onPaymentMethodSelectedCallback", "T", "(Lkg/u;Lcom/adyen/checkout/dropin/internal/ui/n$e;Lcom/adyen/checkout/dropin/internal/ui/n$d;)V", "b0", "()V", "u", "Lfg/o;", "v", "Lz30/l;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final fg.o binding;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private final z30.l<AdyenSwipeToRevealLayout, j0> onUnderlayExpandListener;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(fg.o binding, z30.l<? super AdyenSwipeToRevealLayout, j0> lVar) {
            super(binding.getRoot());
            kotlin.jvm.internal.s.i(binding, "binding");
            this.binding = binding;
            this.onUnderlayExpandListener = lVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void U(i this$0, kg.u model, e eVar, View view) {
            kotlin.jvm.internal.s.i(this$0, "this$0");
            kotlin.jvm.internal.s.i(model, "$model");
            this$0.Y(model, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void V(i this$0, AdyenSwipeToRevealLayout view) {
            kotlin.jvm.internal.s.i(this$0, "this$0");
            kotlin.jvm.internal.s.i(view, "view");
            z30.l<AdyenSwipeToRevealLayout, j0> lVar = this$0.onUnderlayExpandListener;
            if (lVar != null) {
                lVar.invoke(view);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void W(d dVar, kg.u model) {
            kotlin.jvm.internal.s.i(model, "$model");
            if (dVar != null) {
                dVar.f(model);
            }
        }

        private final void X(StoredPaymentMethodItem model) {
            fg.o oVar = this.binding;
            oVar.f30416g.setText(model.getTitle());
            RoundCornerImageView imageViewLogo = oVar.f30411b;
            kotlin.jvm.internal.s.h(imageViewLogo, "imageViewLogo");
            ol.p.i(imageViewLogo, model.getEnvironment(), model.getImageId(), null, null, null, 0, 0, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
            AppCompatTextView appCompatTextView = oVar.f30415f;
            appCompatTextView.setText(model.getSubtitle());
            kotlin.jvm.internal.s.f(appCompatTextView);
            String subtitle = model.getSubtitle();
            appCompatTextView.setVisibility(subtitle == null || subtitle.length() == 0 ? 8 : 0);
            AppCompatTextView textViewAmount = oVar.f30414e;
            kotlin.jvm.internal.s.h(textViewAmount, "textViewAmount");
            textViewAmount.setVisibility(8);
        }

        private final void Y(final kg.u model, final e onStoredPaymentRemovedCallback) {
            new b.a(this.binding.getRoot().getContext()).p(eg.l.f26455l).h(eg.l.f26461r).m(eg.l.f26454k, new DialogInterface.OnClickListener() { // from class: com.adyen.checkout.dropin.internal.ui.t
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    n.i.Z(onStoredPaymentRemovedCallback, model, dialogInterface, i11);
                }
            }).j(eg.l.f26453j, new DialogInterface.OnClickListener() { // from class: com.adyen.checkout.dropin.internal.ui.u
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    n.i.a0(this.f13729a, dialogInterface, i11);
                }
            }).s();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void Z(e eVar, kg.u model, DialogInterface dialogInterface, int i11) {
            kotlin.jvm.internal.s.i(model, "$model");
            if (eVar != null) {
                eVar.g(model);
            }
            dialogInterface.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a0(i this$0, DialogInterface dialogInterface, int i11) {
            kotlin.jvm.internal.s.i(this$0, "this$0");
            this$0.binding.getRoot().j();
            dialogInterface.dismiss();
        }

        public final void T(final kg.u model, final e onStoredPaymentRemovedCallback, final d onPaymentMethodSelectedCallback) {
            kotlin.jvm.internal.s.i(model, "model");
            fg.o oVar = this.binding;
            Context context = oVar.getRoot().getContext();
            kotlin.jvm.internal.s.h(context, "getContext(...)");
            X(kg.v.a(model, context));
            oVar.f30412c.setOnClickListener(new View.OnClickListener() { // from class: com.adyen.checkout.dropin.internal.ui.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    n.i.U(this.f13721a, model, onStoredPaymentRemovedCallback, view);
                }
            });
            AdyenSwipeToRevealLayout adyenSwipeToRevealLayout = oVar.f30413d;
            adyenSwipeToRevealLayout.setUnderlayListener(new AdyenSwipeToRevealLayout.b() { // from class: com.adyen.checkout.dropin.internal.ui.r
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenSwipeToRevealLayout.b
                public final void a(AdyenSwipeToRevealLayout adyenSwipeToRevealLayout2) {
                    n.i.V(this.f13724a, adyenSwipeToRevealLayout2);
                }
            });
            adyenSwipeToRevealLayout.setOnMainClickListener(new AdyenSwipeToRevealLayout.a() { // from class: com.adyen.checkout.dropin.internal.ui.s
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenSwipeToRevealLayout.a
                public final void a() {
                    n.i.W(onPaymentMethodSelectedCallback, model);
                }
            });
            adyenSwipeToRevealLayout.setDragLocked(!model.getIsRemovable());
        }

        public final void b0() {
            this.binding.f30412c.setOnClickListener(null);
            AdyenSwipeToRevealLayout adyenSwipeToRevealLayout = this.binding.f30413d;
            adyenSwipeToRevealLayout.m();
            adyenSwipeToRevealLayout.setOnMainClickListener(null);
        }
    }

    public /* synthetic */ n(d dVar, e eVar, z30.l lVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : dVar, (i11 & 2) != 0 ? null : eVar, (i11 & 4) != 0 ? null : lVar);
    }

    @Override // androidx.recyclerview.widget.n, androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return B().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int g(int position) {
        List<kg.m> listB = B();
        kotlin.jvm.internal.s.h(listB, "getCurrentList(...)");
        kg.m mVar = (kg.m) kotlin.collections.u.v0(listB, position);
        if (mVar != null) {
            return mVar.a();
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void q(RecyclerView.g0 holder, int position) {
        kotlin.jvm.internal.s.i(holder, "holder");
        List<kg.m> listB = B();
        kotlin.jvm.internal.s.h(listB, "getCurrentList(...)");
        kg.m mVar = (kg.m) kotlin.collections.u.v0(listB, position);
        if (holder instanceof b) {
            kotlin.jvm.internal.s.g(mVar, "null cannot be cast to non-null type com.adyen.checkout.dropin.internal.ui.model.PaymentMethodHeader");
            ((b) holder).P((PaymentMethodHeader) mVar, this.onPaymentMethodSelectedCallback);
            return;
        }
        if (holder instanceof i) {
            kotlin.jvm.internal.s.g(mVar, "null cannot be cast to non-null type com.adyen.checkout.dropin.internal.ui.model.StoredPaymentMethodModel");
            ((i) holder).T((kg.u) mVar, this.onStoredPaymentRemovedCallback, this.onPaymentMethodSelectedCallback);
            return;
        }
        if (holder instanceof g) {
            kotlin.jvm.internal.s.g(mVar, "null cannot be cast to non-null type com.adyen.checkout.dropin.internal.ui.model.PaymentMethodModel");
            ((g) holder).P((PaymentMethodModel) mVar, this.onPaymentMethodSelectedCallback);
        } else if (holder instanceof a) {
            kotlin.jvm.internal.s.g(mVar, "null cannot be cast to non-null type com.adyen.checkout.dropin.internal.ui.model.GiftCardPaymentMethodModel");
            ((a) holder).O((GiftCardPaymentMethodModel) mVar);
        } else if (holder instanceof c) {
            kotlin.jvm.internal.s.g(mVar, "null cannot be cast to non-null type com.adyen.checkout.dropin.internal.ui.model.PaymentMethodNote");
            ((c) holder).O((PaymentMethodNote) mVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public RecyclerView.g0 s(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.s.i(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == 1) {
            fg.l lVarC = fg.l.c(layoutInflaterFrom, parent, false);
            kotlin.jvm.internal.s.h(lVarC, "inflate(...)");
            return new b(lVarC);
        }
        if (viewType == 2) {
            fg.o oVarC = fg.o.c(layoutInflaterFrom, parent, false);
            kotlin.jvm.internal.s.h(oVarC, "inflate(...)");
            return new i(oVarC, this.onUnderlayExpandListener);
        }
        if (viewType == 3) {
            fg.m mVarC = fg.m.c(layoutInflaterFrom, parent, false);
            kotlin.jvm.internal.s.h(mVarC, "inflate(...)");
            return new g(mVarC);
        }
        if (viewType == 4) {
            fg.m mVarC2 = fg.m.c(layoutInflaterFrom, parent, false);
            kotlin.jvm.internal.s.h(mVarC2, "inflate(...)");
            return new a(mVarC2);
        }
        if (viewType == 5) {
            fg.n nVarC = fg.n.c(layoutInflaterFrom, parent, false);
            kotlin.jvm.internal.s.h(nVarC, "inflate(...)");
            return new c(nVarC);
        }
        throw new CheckoutException("Unexpected viewType on onCreateViewHolder - " + viewType, null, 2, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void x(RecyclerView.g0 holder) {
        kotlin.jvm.internal.s.i(holder, "holder");
        super.x(holder);
        if (holder instanceof i) {
            ((i) holder).b0();
            return;
        }
        if (holder instanceof g) {
            ((g) holder).R();
            return;
        }
        if (holder instanceof a) {
            ((a) holder).P();
        } else if (holder instanceof b) {
            ((b) holder).R();
        } else if (holder instanceof c) {
            ((c) holder).P();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n(d dVar, e eVar, z30.l<? super AdyenSwipeToRevealLayout, j0> lVar) {
        super(f.f13708a);
        this.onPaymentMethodSelectedCallback = dVar;
        this.onStoredPaymentRemovedCallback = eVar;
        this.onUnderlayExpandListener = lVar;
    }

    /* JADX INFO: compiled from: PaymentMethodAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/n$c;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lfg/n;", "binding", "<init>", "(Lfg/n;)V", "Lkg/o;", "model", "Ll30/j0;", "O", "(Lkg/o;)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "()V", "u", "Lfg/n;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class c extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final fg.n binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(fg.n binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.s.i(binding, "binding");
            this.binding = binding;
        }

        public final void O(PaymentMethodNote model) {
            kotlin.jvm.internal.s.i(model, "model");
            this.binding.f30409b.setText(model.getNote());
        }

        public final void P() {
        }
    }
}
