package n5;

import com.adyen.threeds2.R;
import java.util.Map;
import kotlin.AbstractC2370a;
import kotlin.InterfaceC2451u0;
import kotlin.Metadata;

/* JADX INFO: compiled from: LayoutNodeLayoutDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H&¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u00020\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001eÀ\u0006\u0001"}, d2 = {"Ln5/b;", "Ll5/u0;", "Ll30/j0;", m20.a.f49005b, "()V", "", "Ll5/a;", "", "u", "()Ljava/util/Map;", "Lkotlin/Function1;", "block", "V", "(Lz30/l;)V", "requestLayout", "v0", "l0", "()I", "placeOrder", "Ln5/f1;", "d0", "()Ln5/f1;", "innerCoordinator", "Ln5/a;", "l", "()Ln5/a;", "alignmentLines", "F", "()Ln5/b;", "parentAlignmentLinesOwner", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b extends InterfaceC2451u0 {
    b F();

    void S();

    void V(z30.l<? super b, l30.j0> block);

    f1 d0();

    /* JADX INFO: renamed from: l */
    a getAlignmentLines();

    /* JADX INFO: renamed from: l0 */
    int getPlaceOrder();

    void requestLayout();

    Map<AbstractC2370a, Integer> u();

    void v0();
}
