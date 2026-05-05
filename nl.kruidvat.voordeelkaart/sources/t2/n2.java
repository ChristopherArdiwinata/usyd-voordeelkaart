package t2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f*\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lt2/n2;", "Ln5/t1;", "Lo4/m$c;", "", "weight", "", "fill", "<init>", "(FZ)V", "Ll6/e;", "", "parentData", "Lt2/p3;", "Z2", "(Ll6/e;Ljava/lang/Object;)Lt2/p3;", "p", "F", "getWeight", "()F", "b3", "(F)V", "q", "Z", "getFill", "()Z", "a3", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n2 extends m.c implements n5.t1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private float weight;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean fill;

    public n2(float f11, boolean z11) {
        this.weight = f11;
        this.fill = z11;
    }

    @Override // n5.t1
    /* JADX INFO: renamed from: Z2, reason: merged with bridge method [inline-methods] */
    public RowColumnParentData u(l6.e eVar, Object obj) {
        RowColumnParentData rowColumnParentData = obj instanceof RowColumnParentData ? (RowColumnParentData) obj : null;
        if (rowColumnParentData == null) {
            rowColumnParentData = new RowColumnParentData(0.0f, false, null, null, 15, null);
        }
        rowColumnParentData.g(this.weight);
        rowColumnParentData.f(this.fill);
        return rowColumnParentData;
    }

    public final void a3(boolean z11) {
        this.fill = z11;
    }

    public final void b3(float f11) {
        this.weight = f11;
    }
}
