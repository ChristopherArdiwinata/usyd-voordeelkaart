package zh;

import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ll.i;
import ol.p;
import yh.IssuerModel;

/* JADX INFO: compiled from: IssuerListSpinnerAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lzh/f;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lll/i;", "binding", "", "paymentMethod", "", "hideIssuerLogo", "<init>", "(Lll/i;Ljava/lang/String;Z)V", "Lyh/e;", "model", "Ll30/j0;", "O", "(Lyh/e;)V", "u", "Lll/i;", "v", "Ljava/lang/String;", "w", "Z", "issuer-list_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f extends RecyclerView.g0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final i binding;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final String paymentMethod;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final boolean hideIssuerLogo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i binding, String paymentMethod, boolean z11) {
        super(binding.getRoot());
        s.i(binding, "binding");
        s.i(paymentMethod, "paymentMethod");
        this.binding = binding;
        this.paymentMethod = paymentMethod;
        this.hideIssuerLogo = z11;
    }

    public final void O(IssuerModel model) {
        s.i(model, "model");
        this.binding.f48519c.setText(model.getName());
        if (this.hideIssuerLogo) {
            AppCompatImageView imageViewLogo = this.binding.f48518b;
            s.h(imageViewLogo, "imageViewLogo");
            imageViewLogo.setVisibility(8);
        } else {
            AppCompatImageView imageViewLogo2 = this.binding.f48518b;
            s.h(imageViewLogo2, "imageViewLogo");
            p.i(imageViewLogo2, model.getEnvironment(), this.paymentMethod, model.getId(), null, null, 0, 0, R.styleable.AppCompatTheme_windowFixedHeightMajor, null);
        }
    }
}
