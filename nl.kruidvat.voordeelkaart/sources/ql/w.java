package ql;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import pl.i;

/* JADX INFO: compiled from: LogoTextAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0017\u0018\u0019B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lql/w;", "Landroidx/recyclerview/widget/n;", "Lpl/i;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/content/Context;", "localizedContext", "<init>", "(Landroid/content/Context;)V", "", "position", "g", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "s", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "Ll30/j0;", "q", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "f", "Landroid/content/Context;", "a", "b", "c", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w extends androidx.recyclerview.widget.n<pl.i, RecyclerView.g0> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Context localizedContext;

    /* JADX INFO: compiled from: LogoTextAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lql/w$a;", "Landroidx/recyclerview/widget/h$f;", "Lpl/i;", "<init>", "()V", "oldItem", "newItem", "", "e", "(Lpl/i;Lpl/i;)Z", "d", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends h.f<pl.i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f63377a = new a();

        private a() {
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(pl.i oldItem, pl.i newItem) {
            kotlin.jvm.internal.s.i(oldItem, "oldItem");
            kotlin.jvm.internal.s.i(newItem, "newItem");
            return kotlin.jvm.internal.s.e(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(pl.i oldItem, pl.i newItem) {
            kotlin.jvm.internal.s.i(oldItem, "oldItem");
            kotlin.jvm.internal.s.i(newItem, "newItem");
            if (oldItem instanceof i.LogoItem) {
                String logoPath = ((i.LogoItem) oldItem).getLogoPath();
                i.LogoItem logoItem = newItem instanceof i.LogoItem ? (i.LogoItem) newItem : null;
                return kotlin.jvm.internal.s.e(logoPath, logoItem != null ? logoItem.getLogoPath() : null);
            }
            if (!(oldItem instanceof i.TextItem)) {
                throw new NoWhenBranchMatchedException();
            }
            i.TextItem textItem = newItem instanceof i.TextItem ? (i.TextItem) newItem : null;
            return textItem != null && ((i.TextItem) oldItem).getTextResId() == textItem.getTextResId();
        }
    }

    /* JADX INFO: compiled from: LogoTextAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lql/w$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lll/f;", "binding", "<init>", "(Lll/f;)V", "Lpl/i$a;", "item", "Ll30/j0;", "O", "(Lpl/i$a;)V", "u", "Lll/f;", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final ll.f binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ll.f binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.s.i(binding, "binding");
            this.binding = binding;
        }

        public final void O(i.LogoItem item) {
            kotlin.jvm.internal.s.i(item, "item");
            RoundCornerImageView imageViewBrandLogo = this.binding.f48510b;
            kotlin.jvm.internal.s.h(imageViewBrandLogo, "imageViewBrandLogo");
            ol.p.i(imageViewBrandLogo, item.getEnvironment(), item.getLogoPath(), null, null, null, 0, 0, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
        }
    }

    /* JADX INFO: compiled from: LogoTextAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lql/w$c;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lll/k;", "binding", "Landroid/content/Context;", "localizedContext", "<init>", "(Lll/k;Landroid/content/Context;)V", "Lpl/i$c;", "item", "Ll30/j0;", "O", "(Lpl/i$c;)V", "u", "Lll/k;", "v", "Landroid/content/Context;", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final ll.k binding;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private final Context localizedContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ll.k binding, Context localizedContext) {
            super(binding.getRoot());
            kotlin.jvm.internal.s.i(binding, "binding");
            kotlin.jvm.internal.s.i(localizedContext, "localizedContext");
            this.binding = binding;
            this.localizedContext = localizedContext;
        }

        public final void O(i.TextItem item) {
            kotlin.jvm.internal.s.i(item, "item");
            this.binding.f48523b.setText(this.localizedContext.getString(item.getTextResId()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context localizedContext) {
        super(a.f63377a);
        kotlin.jvm.internal.s.i(localizedContext, "localizedContext");
        this.localizedContext = localizedContext;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int g(int position) {
        return B().get(position).a().getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void q(RecyclerView.g0 holder, int position) {
        kotlin.jvm.internal.s.i(holder, "holder");
        pl.i iVar = B().get(position);
        if (holder instanceof b) {
            kotlin.jvm.internal.s.g(iVar, "null cannot be cast to non-null type com.adyen.checkout.ui.core.internal.ui.model.LogoTextItem.LogoItem");
            ((b) holder).O((i.LogoItem) iVar);
        } else if (holder instanceof c) {
            kotlin.jvm.internal.s.g(iVar, "null cannot be cast to non-null type com.adyen.checkout.ui.core.internal.ui.model.LogoTextItem.TextItem");
            ((c) holder).O((i.TextItem) iVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public RecyclerView.g0 s(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.s.i(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == i.b.Logo.getType()) {
            ll.f fVarC = ll.f.c(layoutInflaterFrom, parent, false);
            kotlin.jvm.internal.s.h(fVarC, "inflate(...)");
            return new b(fVarC);
        }
        if (viewType == i.b.Text.getType()) {
            ll.k kVarC = ll.k.c(layoutInflaterFrom, parent, false);
            kotlin.jvm.internal.s.h(kVarC, "inflate(...)");
            return new c(kVarC, this.localizedContext);
        }
        throw new CheckoutException("Unexpected viewType on onCreateViewHolder - " + viewType, null, 2, null);
    }
}
