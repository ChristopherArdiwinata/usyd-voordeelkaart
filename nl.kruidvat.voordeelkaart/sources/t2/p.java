package t2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: Box.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u0000*\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lt2/p;", "Ln5/t1;", "Lo4/m$c;", "Lo4/e;", "alignment", "", "matchParentSize", "<init>", "(Lo4/e;Z)V", "Ll6/e;", "", "parentData", "b3", "(Ll6/e;Ljava/lang/Object;)Lt2/p;", "p", "Lo4/e;", "Z2", "()Lo4/e;", "c3", "(Lo4/e;)V", "q", "Z", "a3", "()Z", "d3", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class p extends m.c implements n5.t1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private o4.e alignment;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean matchParentSize;

    public p(o4.e eVar, boolean z11) {
        this.alignment = eVar;
        this.matchParentSize = z11;
    }

    /* JADX INFO: renamed from: Z2, reason: from getter */
    public final o4.e getAlignment() {
        return this.alignment;
    }

    /* JADX INFO: renamed from: a3, reason: from getter */
    public final boolean getMatchParentSize() {
        return this.matchParentSize;
    }

    public final void c3(o4.e eVar) {
        this.alignment = eVar;
    }

    public final void d3(boolean z11) {
        this.matchParentSize = z11;
    }

    @Override // n5.t1
    /* JADX INFO: renamed from: b3, reason: merged with bridge method [inline-methods] */
    public p u(l6.e eVar, Object obj) {
        return this;
    }
}
