package a80;

import com.adyen.threeds2.R;
import kotlin.C2547g3;
import kotlin.Metadata;

/* JADX INFO: compiled from: DetectZoomableGestures.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"La80/e;", "", "", "threshold", "<init>", "(F)V", "Lh5/n;", "event", "", "a", "(Lh5/n;)Z", "F", "Lu4/e;", "b", "J", "pan", "c", "Z", "past", "zoomable"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float threshold;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long pan = u4.e.INSTANCE.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean past;

    public e(float f11) {
        this.threshold = f11;
    }

    public final boolean a(h5.n event) {
        kotlin.jvm.internal.s.i(event, "event");
        if (this.past) {
            return true;
        }
        if (event.c().size() > 1) {
            this.past = true;
        } else {
            long jQ = u4.e.q(this.pan, C2547g3.d(event));
            this.pan = jQ;
            this.past = u4.e.k(jQ) > this.threshold;
        }
        return this.past;
    }
}
