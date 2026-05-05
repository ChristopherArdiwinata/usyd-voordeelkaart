package ve;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;
import ue.CardBrandItem;

/* JADX INFO: compiled from: CardBrandAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lve/d;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Loe/b;", "binding", "<init>", "(Loe/b;)V", "Lue/c;", "cardBrandItem", "Lkotlin/Function1;", "Ll30/j0;", "onItemClicked", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Lue/c;Lz30/l;)V", "", "isSelected", "R", "(Z)V", "u", "Loe/b;", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d extends RecyclerView.g0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final oe.b binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(oe.b binding) {
        super(binding.getRoot());
        kotlin.jvm.internal.s.i(binding, "binding");
        this.binding = binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(z30.l onItemClicked, CardBrandItem cardBrandItem, View view) {
        kotlin.jvm.internal.s.i(onItemClicked, "$onItemClicked");
        kotlin.jvm.internal.s.i(cardBrandItem, "$cardBrandItem");
        onItemClicked.invoke(cardBrandItem);
    }

    public final void P(final CardBrandItem cardBrandItem, final z30.l<? super CardBrandItem, j0> onItemClicked) {
        kotlin.jvm.internal.s.i(cardBrandItem, "cardBrandItem");
        kotlin.jvm.internal.s.i(onItemClicked, "onItemClicked");
        this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: ve.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.Q(onItemClicked, cardBrandItem, view);
            }
        });
        RoundCornerImageView imageViewCardBrandLogo = this.binding.f57896b;
        kotlin.jvm.internal.s.h(imageViewCardBrandLogo, "imageViewCardBrandLogo");
        ol.p.i(imageViewCardBrandLogo, cardBrandItem.getEnvironment(), cardBrandItem.getBrand().getTxVariant(), null, null, null, 0, 0, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
        this.binding.f57898d.setText(cardBrandItem.getName());
        this.binding.f57897c.setChecked(cardBrandItem.getIsSelected());
    }

    public final void R(boolean isSelected) {
        this.binding.f57897c.setChecked(isSelected);
    }
}
