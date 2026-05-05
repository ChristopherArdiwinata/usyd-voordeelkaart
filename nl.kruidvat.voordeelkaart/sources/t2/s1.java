package t2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.e;
import o4.m;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n*\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, d2 = {"Lt2/s1;", "Ln5/t1;", "Lo4/m$c;", "Lo4/e$b;", "horizontal", "<init>", "(Lo4/e$b;)V", "Ll6/e;", "", "parentData", "Lt2/p3;", "Z2", "(Ll6/e;Ljava/lang/Object;)Lt2/p3;", "p", "Lo4/e$b;", "getHorizontal", "()Lo4/e$b;", "a3", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s1 extends m.c implements n5.t1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private e.b horizontal;

    public s1(e.b bVar) {
        this.horizontal = bVar;
    }

    @Override // n5.t1
    /* JADX INFO: renamed from: Z2, reason: merged with bridge method [inline-methods] */
    public RowColumnParentData u(l6.e eVar, Object obj) {
        RowColumnParentData rowColumnParentData = obj instanceof RowColumnParentData ? (RowColumnParentData) obj : null;
        if (rowColumnParentData == null) {
            rowColumnParentData = new RowColumnParentData(0.0f, false, null, null, 15, null);
        }
        rowColumnParentData.e(n0.INSTANCE.b(this.horizontal));
        return rowColumnParentData;
    }

    public final void a3(e.b bVar) {
        this.horizontal = bVar;
    }
}
