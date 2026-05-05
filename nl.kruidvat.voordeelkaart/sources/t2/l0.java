package t2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsetsPadding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u000b\u0010\u0007R\"\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lt2/l0;", "Lt2/v1;", "Lkotlin/Function1;", "Lt2/o4;", "Ll30/j0;", "block", "<init>", "(Lz30/l;)V", "ancestorConsumedInsets", "b3", "(Lt2/o4;)Lt2/o4;", "j3", "r", "Lz30/l;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class l0 extends v1 {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super o4, l30.j0> block;

    public l0(z30.l<? super o4, l30.j0> lVar) {
        this.block = lVar;
    }

    @Override // t2.v1
    public o4 b3(o4 ancestorConsumedInsets) {
        this.block.invoke(ancestorConsumedInsets);
        return ancestorConsumedInsets;
    }

    public final void j3(z30.l<? super o4, l30.j0> block) {
        if (block != this.block) {
            this.block = block;
        }
    }
}
