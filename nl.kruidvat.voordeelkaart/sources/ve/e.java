package ve;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import ue.CardListItem;

/* JADX INFO: compiled from: CardListAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0012\u0013\u0014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lve/e;", "Landroidx/recyclerview/widget/n;", "Lue/g;", "Lve/e$c;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "G", "(Landroid/view/ViewGroup;I)Lve/e$c;", "holder", "position", "Ll30/j0;", "F", "(Lve/e$c;I)V", "f", "a", "b", "c", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e extends androidx.recyclerview.widget.n<CardListItem, c> {

    /* JADX INFO: compiled from: CardListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lve/e$a;", "Landroidx/recyclerview/widget/h$f;", "Lue/g;", "<init>", "()V", "oldItem", "newItem", "", "e", "(Lue/g;Lue/g;)Z", "d", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends h.f<CardListItem> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f80574a = new a();

        private a() {
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(CardListItem oldItem, CardListItem newItem) {
            kotlin.jvm.internal.s.i(oldItem, "oldItem");
            kotlin.jvm.internal.s.i(newItem, "newItem");
            return kotlin.jvm.internal.s.e(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(CardListItem oldItem, CardListItem newItem) {
            kotlin.jvm.internal.s.i(oldItem, "oldItem");
            kotlin.jvm.internal.s.i(newItem, "newItem");
            return kotlin.jvm.internal.s.e(oldItem.getCardBrand().getTxVariant(), newItem.getCardBrand().getTxVariant());
        }
    }

    /* JADX INFO: compiled from: CardListAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lve/e$c;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Loe/a;", "binding", "<init>", "(Loe/a;)V", "Lue/g;", "card", "", "alpha", "Ll30/j0;", "O", "(Lue/g;F)V", "u", "Loe/a;", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final oe.a binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(oe.a binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.s.i(binding, "binding");
            this.binding = binding;
        }

        public final void O(CardListItem card, float alpha) {
            kotlin.jvm.internal.s.i(card, "card");
            this.binding.f57894b.setAlpha(alpha);
            RoundCornerImageView imageViewBrandLogo = this.binding.f57894b;
            kotlin.jvm.internal.s.h(imageViewBrandLogo, "imageViewBrandLogo");
            ol.p.i(imageViewBrandLogo, card.getEnvironment(), card.getCardBrand().getTxVariant(), null, null, null, 0, 0, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
        }
    }

    public e() {
        super(a.f80574a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void q(c holder, int position) {
        kotlin.jvm.internal.s.i(holder, "holder");
        CardListItem cardListItem = B().get(position);
        float f11 = cardListItem.getIsDetected() ? 1.0f : 0.2f;
        kotlin.jvm.internal.s.f(cardListItem);
        holder.O(cardListItem, f11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public c s(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.s.i(parent, "parent");
        oe.a aVarC = oe.a.c(LayoutInflater.from(parent.getContext()), parent, false);
        kotlin.jvm.internal.s.h(aVarC, "inflate(...)");
        return new c(aVarC);
    }
}
