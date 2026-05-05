package ve;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import l30.j0;
import ue.CardBrandItem;

/* JADX INFO: compiled from: CardBrandAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lve/a;", "Landroidx/recyclerview/widget/n;", "Lue/c;", "Lve/d;", "Lkotlin/Function1;", "Ll30/j0;", "onItemClicked", "<init>", "(Lz30/l;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Landroid/view/ViewGroup;I)Lve/d;", "holder", "position", "F", "(Lve/d;I)V", "", "", "payloads", "G", "(Lve/d;ILjava/util/List;)V", "f", "Lz30/l;", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends androidx.recyclerview.widget.n<CardBrandItem, d> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final z30.l<CardBrandItem, j0> onItemClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a(z30.l<? super CardBrandItem, j0> onItemClicked) {
        super(b.f80558a);
        kotlin.jvm.internal.s.i(onItemClicked, "onItemClicked");
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void q(d holder, int position) {
        kotlin.jvm.internal.s.i(holder, "holder");
        CardBrandItem cardBrandItem = B().get(position);
        kotlin.jvm.internal.s.f(cardBrandItem);
        holder.P(cardBrandItem, this.onItemClicked);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void r(d holder, int position, List<Object> payloads) {
        kotlin.jvm.internal.s.i(holder, "holder");
        kotlin.jvm.internal.s.i(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.r(holder, position, payloads);
        } else if (kotlin.jvm.internal.s.e(kotlin.collections.u.u0(payloads), Boolean.TRUE)) {
            holder.R(B().get(position).getIsSelected());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public d s(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.s.i(parent, "parent");
        oe.b bVarC = oe.b.c(LayoutInflater.from(parent.getContext()), parent, false);
        kotlin.jvm.internal.s.h(bVarC, "inflate(...)");
        return new d(bVarC);
    }
}
