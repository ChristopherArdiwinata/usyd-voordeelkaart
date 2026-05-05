package zh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.n;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import ol.p;
import yh.IssuerModel;
import z30.l;
import zh.a;

/* JADX INFO: compiled from: IssuerListRecyclerAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001d\u001eB+\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lzh/a;", "Landroidx/recyclerview/widget/n;", "Lyh/e;", "Lzh/a$b;", "", "paymentMethod", "", "hideIssuerLogo", "Lkotlin/Function1;", "Ll30/j0;", "onItemClicked", "<init>", "(Ljava/lang/String;ZLz30/l;)V", "Landroid/view/ViewGroup;", "viewGroup", "", "viewType", "G", "(Landroid/view/ViewGroup;I)Lzh/a$b;", "viewHolder", "position", "F", "(Lzh/a$b;I)V", "f", "Ljava/lang/String;", "g", "Z", "h", "Lz30/l;", "a", "b", "issuer-list_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends n<IssuerModel, b> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String paymentMethod;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean hideIssuerLogo;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final l<IssuerModel, j0> onItemClicked;

    /* JADX INFO: renamed from: zh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IssuerListRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lzh/a$a;", "Landroidx/recyclerview/widget/h$f;", "Lyh/e;", "<init>", "()V", "oldItem", "newItem", "", "e", "(Lyh/e;Lyh/e;)Z", "d", "issuer-list_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C1359a extends h.f<IssuerModel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C1359a f93393a = new C1359a();

        private C1359a() {
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(IssuerModel oldItem, IssuerModel newItem) {
            s.i(oldItem, "oldItem");
            s.i(newItem, "newItem");
            return s.e(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(IssuerModel oldItem, IssuerModel newItem) {
            s.i(oldItem, "oldItem");
            s.i(newItem, "newItem");
            return s.e(oldItem.getId(), newItem.getId());
        }
    }

    /* JADX INFO: compiled from: IssuerListRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u000f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lzh/a$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lll/h;", "binding", "", "hideIssuerLogo", "<init>", "(Lll/h;Z)V", "", "paymentMethod", "Lyh/e;", "issuerModel", "Lkotlin/Function1;", "Ll30/j0;", "onItemClicked", i.f21752m, "(Ljava/lang/String;Lyh/e;ZLz30/l;)V", "u", "Lll/h;", "issuer-list_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final ll.h binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ll.h binding, boolean z11) {
            super(binding.getRoot());
            s.i(binding, "binding");
            this.binding = binding;
            RoundCornerImageView imageViewLogo = binding.f48515b;
            s.h(imageViewLogo, "imageViewLogo");
            imageViewLogo.setVisibility(!z11 ? 0 : 8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void Q(l onItemClicked, IssuerModel issuerModel, View view) {
            s.i(onItemClicked, "$onItemClicked");
            s.i(issuerModel, "$issuerModel");
            onItemClicked.invoke(issuerModel);
        }

        public final void P(String paymentMethod, final IssuerModel issuerModel, boolean hideIssuerLogo, final l<? super IssuerModel, j0> onItemClicked) {
            s.i(paymentMethod, "paymentMethod");
            s.i(issuerModel, "issuerModel");
            s.i(onItemClicked, "onItemClicked");
            this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: zh.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.b.Q(onItemClicked, issuerModel, view);
                }
            });
            this.binding.f48516c.setText(issuerModel.getName());
            if (hideIssuerLogo) {
                return;
            }
            RoundCornerImageView imageViewLogo = this.binding.f48515b;
            s.h(imageViewLogo, "imageViewLogo");
            p.i(imageViewLogo, issuerModel.getEnvironment(), paymentMethod, issuerModel.getId(), null, null, 0, 0, R.styleable.AppCompatTheme_windowFixedHeightMajor, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a(String paymentMethod, boolean z11, l<? super IssuerModel, j0> onItemClicked) {
        super(C1359a.f93393a);
        s.i(paymentMethod, "paymentMethod");
        s.i(onItemClicked, "onItemClicked");
        this.paymentMethod = paymentMethod;
        this.hideIssuerLogo = z11;
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void q(b viewHolder, int position) {
        s.i(viewHolder, "viewHolder");
        String str = this.paymentMethod;
        IssuerModel issuerModel = B().get(position);
        s.h(issuerModel, "get(...)");
        viewHolder.P(str, issuerModel, this.hideIssuerLogo, this.onItemClicked);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public b s(ViewGroup viewGroup, int viewType) {
        s.i(viewGroup, "viewGroup");
        ll.h hVarC = ll.h.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        s.h(hVarC, "inflate(...)");
        return new b(hVarC, this.hideIssuerLogo);
    }
}
