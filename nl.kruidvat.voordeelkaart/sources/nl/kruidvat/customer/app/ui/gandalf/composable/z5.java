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
import nl.kruidvat.customer.app.ui.gandalf.composable.z5;

/* JADX INFO: compiled from: QuickLinksComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002 !B3\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lnl/kruidvat/customer/app/ui/gandalf/composable/z5;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "", "Lcom/ovolab/aswgandalf/model/GandalfIconLinkComponent;", "items", "", "isFeatured", "Lkotlin/Function1;", "Ll30/j0;", "listener", "<init>", "(Ljava/util/List;ZLz30/l;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "s", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "position", "q", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "g", "(I)I", "e", "()I", "d", "Ljava/util/List;", "Z", "f", "Lz30/l;", "b", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z5 extends RecyclerView.h<RecyclerView.g0> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<GandalfIconLinkComponent> items;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean isFeatured;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final z30.l<GandalfIconLinkComponent, l30.j0> listener;

    /* JADX INFO: compiled from: QuickLinksComponent.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lnl/kruidvat/customer/app/ui/gandalf/composable/z5$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lme0/e;", "binding", "<init>", "(Lme0/e;)V", "Lcom/ovolab/aswgandalf/model/GandalfIconLinkComponent;", "item", "Lkotlin/Function1;", "Ll30/j0;", "listener", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Lcom/ovolab/aswgandalf/model/GandalfIconLinkComponent;Lz30/l;)V", "u", "Lme0/e;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final me0.e binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(me0.e binding) {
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
                this.binding.f49742b.setVisibility(4);
            } else {
                com.bumptech.glide.b.t(this.binding.getRoot().getContext()).s(KVUtils.b(this.binding.getRoot().getContext(), url)).I0(this.binding.f49742b);
                this.binding.f49742b.setVisibility(0);
            }
            this.binding.f49744d.setText(item.getLinkName());
            if (item.getLocalizedUrl() != null) {
                this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.y5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        z5.a.Q(listener, item, view);
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: QuickLinksComponent.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lnl/kruidvat/customer/app/ui/gandalf/composable/z5$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lme0/l;", "binding", "<init>", "(Lme0/l;)V", "Lcom/ovolab/aswgandalf/model/GandalfIconLinkComponent;", "item", "Lkotlin/Function1;", "Ll30/j0;", "listener", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Lcom/ovolab/aswgandalf/model/GandalfIconLinkComponent;Lz30/l;)V", "u", "Lme0/l;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final me0.l binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(me0.l binding) {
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
                this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.a6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        z5.b.Q(listener, item, view);
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public z5(List<GandalfIconLinkComponent> items, boolean z11, z30.l<? super GandalfIconLinkComponent, l30.j0> listener) {
        kotlin.jvm.internal.s.i(items, "items");
        kotlin.jvm.internal.s.i(listener, "listener");
        this.items = items;
        this.isFeatured = z11;
        this.listener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int g(int position) {
        return this.isFeatured ? nl.kruidvat.voordeelkaart.R.layout.item_featured : nl.kruidvat.voordeelkaart.R.layout.item_quick_link;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void q(RecyclerView.g0 holder, int position) {
        kotlin.jvm.internal.s.i(holder, "holder");
        GandalfIconLinkComponent gandalfIconLinkComponent = this.items.get(position);
        if (holder instanceof b) {
            ((b) holder).P(gandalfIconLinkComponent, this.listener);
        } else if (holder instanceof a) {
            ((a) holder).P(gandalfIconLinkComponent, this.listener);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public RecyclerView.g0 s(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.s.i(parent, "parent");
        if (viewType == nl.kruidvat.voordeelkaart.R.layout.item_quick_link) {
            me0.l lVarC = me0.l.c(LayoutInflater.from(parent.getContext()), parent, false);
            kotlin.jvm.internal.s.h(lVarC, "inflate(...)");
            return new b(lVarC);
        }
        me0.e eVarC = me0.e.c(LayoutInflater.from(parent.getContext()), parent, false);
        kotlin.jvm.internal.s.h(eVarC, "inflate(...)");
        return new a(eVarC);
    }
}
