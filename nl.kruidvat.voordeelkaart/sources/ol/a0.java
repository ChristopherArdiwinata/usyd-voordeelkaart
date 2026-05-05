package ol;

import androidx.recyclerview.widget.RecyclerView;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextListAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lol/a0;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lll/j;", "binding", "<init>", "(Lll/j;)V", "Lol/z;", "item", "Ll30/j0;", "O", "(Lol/z;)V", "u", "Lll/j;", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a0 extends RecyclerView.g0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final ll.j binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(ll.j binding) {
        super(binding.getRoot());
        kotlin.jvm.internal.s.i(binding, "binding");
        this.binding = binding;
    }

    public final void O(z item) {
        kotlin.jvm.internal.s.i(item, "item");
        this.binding.f48521b.setText(item.getText());
    }
}
