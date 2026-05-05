package t2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsetsPadding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u0005R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lt2/h4;", "Lt2/v1;", "Lt2/o4;", "insets", "<init>", "(Lt2/o4;)V", "ancestorConsumedInsets", "b3", "(Lt2/o4;)Lt2/o4;", "Ll30/j0;", "j3", "r", "Lt2/o4;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class h4 extends v1 {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private o4 insets;

    public h4(o4 o4Var) {
        this.insets = o4Var;
    }

    @Override // t2.v1
    public o4 b3(o4 ancestorConsumedInsets) {
        return r4.j(ancestorConsumedInsets, this.insets);
    }

    public final void j3(o4 insets) {
        if (kotlin.jvm.internal.s.e(insets, this.insets)) {
            return;
        }
        this.insets = insets;
        e3();
    }
}
