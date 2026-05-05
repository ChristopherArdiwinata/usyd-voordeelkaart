package nl.kruidvat.customer.app.ui.gandalf.composable;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfIconComponent;
import com.ovolab.aswgandalf.model.GandalfIconLinkComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import java.util.List;
import kotlin.Metadata;
import nl.kruidvat.customer.app.core.KVUtils;
import nl.kruidvat.customer.app.ui.gandalf.composable.c6;

/* JADX INFO: compiled from: QuickLinksBoxedComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001b¨\u0006\u001d"}, d2 = {"Lnl/kruidvat/customer/app/ui/gandalf/composable/c6;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "", "Lcom/ovolab/aswgandalf/model/GandalfIconLinkComponent;", "items", "Lkotlin/Function1;", "Ll30/j0;", "listener", "<init>", "(Ljava/util/List;Lz30/l;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "s", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "position", "q", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "g", "(I)I", "e", "()I", "d", "Ljava/util/List;", "Lz30/l;", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c6 extends RecyclerView.h<RecyclerView.g0> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<GandalfIconLinkComponent> items;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z30.l<GandalfIconLinkComponent, l30.j0> listener;

    /* JADX INFO: compiled from: QuickLinksBoxedComponent.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lnl/kruidvat/customer/app/ui/gandalf/composable/c6$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lme0/l;", "binding", "<init>", "(Lme0/l;)V", "Lcom/ovolab/aswgandalf/model/GandalfIconLinkComponent;", "item", "Lkotlin/Function1;", "Ll30/j0;", "listener", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Lcom/ovolab/aswgandalf/model/GandalfIconLinkComponent;Lz30/l;)V", "u", "Lme0/l;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final me0.l binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(me0.l binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.s.i(binding, "binding");
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void Q(z30.l lVar, GandalfIconLinkComponent gandalfIconLinkComponent, View view) {
            lVar.invoke(gandalfIconLinkComponent);
        }

        public final void P(final GandalfIconLinkComponent item, final z30.l<? super GandalfIconLinkComponent, l30.j0> listener) {
            GandalfImage image;
            String url;
            kotlin.jvm.internal.s.i(item, "item");
            kotlin.jvm.internal.s.i(listener, "listener");
            GandalfIconComponent icon = item.getIcon();
            if (icon == null || (image = icon.getImage()) == null || (url = image.getUrl()) == null) {
                this.binding.f49772b.setVisibility(4);
            } else {
                com.bumptech.glide.b.t(this.binding.getRoot().getContext()).s(KVUtils.b(this.binding.getRoot().getContext(), url)).I0(this.binding.f49772b);
                this.binding.f49772b.setVisibility(0);
            }
            this.binding.f49774d.setText(item.getLinkName());
            if (item.getLocalizedUrl() != null) {
                this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.b6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c6.a.Q(listener, item, view);
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c6(List<GandalfIconLinkComponent> items, z30.l<? super GandalfIconLinkComponent, l30.j0> listener) {
        kotlin.jvm.internal.s.i(items, "items");
        kotlin.jvm.internal.s.i(listener, "listener");
        this.items = items;
        this.listener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int g(int position) {
        return nl.kruidvat.voordeelkaart.R.layout.item_quick_link;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void q(RecyclerView.g0 holder, int position) {
        kotlin.jvm.internal.s.i(holder, "holder");
        GandalfIconLinkComponent gandalfIconLinkComponent = this.items.get(position);
        if (holder instanceof a) {
            ((a) holder).P(gandalfIconLinkComponent, this.listener);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public RecyclerView.g0 s(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.s.i(parent, "parent");
        me0.l lVarC = me0.l.c(LayoutInflater.from(parent.getContext()), parent, false);
        kotlin.jvm.internal.s.h(lVarC, "inflate(...)");
        return new a(lVarC);
    }
}
