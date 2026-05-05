package ol;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocalizedTextListAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lol/t;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/content/Context;", "localizedContext", "Lll/j;", "binding", "<init>", "(Landroid/content/Context;Lll/j;)V", "Lol/s;", "item", "Ll30/j0;", "O", "(Lol/s;)V", "u", "Landroid/content/Context;", "v", "Lll/j;", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t extends RecyclerView.g0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final Context localizedContext;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final ll.j binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context localizedContext, ll.j binding) {
        super(binding.getRoot());
        kotlin.jvm.internal.s.i(localizedContext, "localizedContext");
        kotlin.jvm.internal.s.i(binding, "binding");
        this.localizedContext = localizedContext;
        this.binding = binding;
    }

    public final void O(s item) {
        kotlin.jvm.internal.s.i(item, "item");
        this.binding.f48521b.setText(this.localizedContext.getString(item.getTextResId()));
    }
}
