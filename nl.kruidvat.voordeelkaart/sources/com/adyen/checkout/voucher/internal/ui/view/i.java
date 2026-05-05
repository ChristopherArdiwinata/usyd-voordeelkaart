package com.adyen.checkout.voucher.internal.ui.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.n;
import cm.VoucherInformationField;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: VoucherInformationFieldsAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0017\u0018B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/adyen/checkout/voucher/internal/ui/view/i;", "Landroidx/recyclerview/widget/n;", "Lcm/a;", "Lcom/adyen/checkout/voucher/internal/ui/view/i$a;", "Landroid/content/Context;", "context", "localizedContext", "<init>", "(Landroid/content/Context;Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "G", "(Landroid/view/ViewGroup;I)Lcom/adyen/checkout/voucher/internal/ui/view/i$a;", "holder", "position", "Ll30/j0;", "F", "(Lcom/adyen/checkout/voucher/internal/ui/view/i$a;I)V", "f", "Landroid/content/Context;", "g", "a", "b", "voucher_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i extends n<VoucherInformationField, a> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Context localizedContext;

    /* JADX INFO: compiled from: VoucherInformationFieldsAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/adyen/checkout/voucher/internal/ui/view/i$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lzl/a;", "binding", "Landroid/content/Context;", "localizedContext", "<init>", "(Lzl/a;Landroid/content/Context;)V", "Lcm/a;", "model", "Ll30/j0;", "O", "(Lcm/a;)V", "u", "Lzl/a;", "v", "Landroid/content/Context;", "voucher_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final zl.a binding;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private final Context localizedContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(zl.a binding, Context localizedContext) {
            super(binding.getRoot());
            s.i(binding, "binding");
            s.i(localizedContext, "localizedContext");
            this.binding = binding;
            this.localizedContext = localizedContext;
        }

        public final void O(VoucherInformationField model) {
            s.i(model, "model");
            this.binding.f93468c.setText(this.localizedContext.getString(model.getLabelResId()));
            this.binding.f93469d.setText(model.getValue());
        }
    }

    /* JADX INFO: compiled from: VoucherInformationFieldsAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/adyen/checkout/voucher/internal/ui/view/i$b;", "Landroidx/recyclerview/widget/h$f;", "Lcm/a;", "<init>", "()V", "oldItem", "newItem", "", "e", "(Lcm/a;Lcm/a;)Z", "d", "voucher_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends h.f<VoucherInformationField> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f13944a = new b();

        private b() {
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(VoucherInformationField oldItem, VoucherInformationField newItem) {
            s.i(oldItem, "oldItem");
            s.i(newItem, "newItem");
            return b(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(VoucherInformationField oldItem, VoucherInformationField newItem) {
            s.i(oldItem, "oldItem");
            s.i(newItem, "newItem");
            return s.e(oldItem, newItem);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, Context localizedContext) {
        super(b.f13944a);
        s.i(context, "context");
        s.i(localizedContext, "localizedContext");
        this.context = context;
        this.localizedContext = localizedContext;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void q(a holder, int position) {
        s.i(holder, "holder");
        VoucherInformationField voucherInformationField = B().get(position);
        s.f(voucherInformationField);
        holder.O(voucherInformationField);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public a s(ViewGroup parent, int viewType) {
        s.i(parent, "parent");
        zl.a aVarC = zl.a.c(LayoutInflater.from(this.context), parent, false);
        s.h(aVarC, "inflate(...)");
        return new a(aVarC, this.localizedContext);
    }
}
