package ve;

import androidx.recyclerview.widget.h;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import ue.CardBrandItem;

/* JADX INFO: compiled from: CardBrandAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\tJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lve/b;", "Landroidx/recyclerview/widget/h$f;", "Lue/c;", "<init>", "()V", "oldItem", "newItem", "", "e", "(Lue/c;Lue/c;)Z", "d", "", "f", "(Lue/c;Lue/c;)Ljava/lang/Object;", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends h.f<CardBrandItem> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f80558a = new b();

    private b() {
    }

    @Override // androidx.recyclerview.widget.h.f
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(CardBrandItem oldItem, CardBrandItem newItem) {
        kotlin.jvm.internal.s.i(oldItem, "oldItem");
        kotlin.jvm.internal.s.i(newItem, "newItem");
        return kotlin.jvm.internal.s.e(oldItem, newItem);
    }

    @Override // androidx.recyclerview.widget.h.f
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean b(CardBrandItem oldItem, CardBrandItem newItem) {
        kotlin.jvm.internal.s.i(oldItem, "oldItem");
        kotlin.jvm.internal.s.i(newItem, "newItem");
        return kotlin.jvm.internal.s.e(oldItem.getBrand().getTxVariant(), newItem.getBrand().getTxVariant());
    }

    @Override // androidx.recyclerview.widget.h.f
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Object c(CardBrandItem oldItem, CardBrandItem newItem) {
        kotlin.jvm.internal.s.i(oldItem, "oldItem");
        kotlin.jvm.internal.s.i(newItem, "newItem");
        if (oldItem.getIsSelected() != newItem.getIsSelected()) {
            return Boolean.TRUE;
        }
        return null;
    }
}
