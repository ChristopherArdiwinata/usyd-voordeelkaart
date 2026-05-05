package ql;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.adyen.threeds2.R;
import df.LookupAddress;
import kotlin.Metadata;
import l30.j0;
import ql.o;

/* JADX INFO: compiled from: AddressLookupOptionsAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0016\u0017B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lql/o;", "Landroidx/recyclerview/widget/n;", "Lql/x;", "Lql/o$b;", "Lkotlin/Function1;", "Ldf/n;", "Ll30/j0;", "onItemClicked", "<init>", "(Lz30/l;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "G", "(Landroid/view/ViewGroup;I)Lql/o$b;", "holder", "position", "F", "(Lql/o$b;I)V", "f", "Lz30/l;", "a", "b", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o extends androidx.recyclerview.widget.n<LookupOption, b> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final z30.l<LookupAddress, j0> onItemClicked;

    /* JADX INFO: compiled from: AddressLookupOptionsAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lql/o$a;", "Landroidx/recyclerview/widget/h$f;", "Lql/x;", "<init>", "()V", "oldItem", "newItem", "", "e", "(Lql/x;Lql/x;)Z", "d", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends h.f<LookupOption> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f63355a = new a();

        private a() {
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(LookupOption oldItem, LookupOption newItem) {
            kotlin.jvm.internal.s.i(oldItem, "oldItem");
            kotlin.jvm.internal.s.i(newItem, "newItem");
            return kotlin.jvm.internal.s.e(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(LookupOption oldItem, LookupOption newItem) {
            kotlin.jvm.internal.s.i(oldItem, "oldItem");
            kotlin.jvm.internal.s.i(newItem, "newItem");
            return kotlin.jvm.internal.s.e(oldItem.getLookupAddress().getId(), newItem.getLookupAddress().getId());
        }
    }

    /* JADX INFO: compiled from: AddressLookupOptionsAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lql/o$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lll/a;", "binding", "Lkotlin/Function1;", "Ldf/n;", "Ll30/j0;", "onItemClicked", "<init>", "(Lll/a;Lz30/l;)V", "Lql/x;", "lookupOption", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Lql/x;)V", "u", "Lll/a;", "v", "Lz30/l;", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final ll.a binding;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private final z30.l<LookupAddress, j0> onItemClicked;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(ll.a binding, z30.l<? super LookupAddress, j0> onItemClicked) {
            super(binding.getRoot());
            kotlin.jvm.internal.s.i(binding, "binding");
            kotlin.jvm.internal.s.i(onItemClicked, "onItemClicked");
            this.binding = binding;
            this.onItemClicked = onItemClicked;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void Q(b this$0, LookupOption lookupOption, View view) {
            kotlin.jvm.internal.s.i(this$0, "this$0");
            kotlin.jvm.internal.s.i(lookupOption, "$lookupOption");
            this$0.onItemClicked.invoke(lookupOption.getLookupAddress());
        }

        public final void P(final LookupOption lookupOption) {
            kotlin.jvm.internal.s.i(lookupOption, "lookupOption");
            this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: ql.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    o.b.Q(this.f63358a, lookupOption, view);
                }
            });
            ProgressBar progressBar = this.binding.f48486c;
            kotlin.jvm.internal.s.h(progressBar, "progressBar");
            progressBar.setVisibility(lookupOption.getIsLoading() ? 0 : 8);
            this.binding.f48488e.setText(lookupOption.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_TITLE java.lang.String());
            this.binding.f48487d.setText(lookupOption.getSubtitle());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o(z30.l<? super LookupAddress, j0> onItemClicked) {
        super(a.f63355a);
        kotlin.jvm.internal.s.i(onItemClicked, "onItemClicked");
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void q(b holder, int position) {
        kotlin.jvm.internal.s.i(holder, "holder");
        LookupOption lookupOption = B().get(position);
        kotlin.jvm.internal.s.h(lookupOption, "get(...)");
        holder.P(lookupOption);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public b s(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.s.i(parent, "parent");
        ll.a aVarC = ll.a.c(LayoutInflater.from(parent.getContext()), parent, false);
        kotlin.jvm.internal.s.h(aVarC, "inflate(...)");
        return new b(aVarC, this.onItemClicked);
    }
}
