package sc;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import mc.Size;
import mc.a;

/* JADX INFO: compiled from: hardwareBitmaps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\tB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\r¨\u0006\u000e"}, d2 = {"Lsc/s;", "Lsc/n;", "Lsc/t;", "logger", "<init>", "(Lsc/t;)V", "Lmc/g;", "size", "", "a", "(Lmc/g;)Z", "b", "()Z", "Lsc/t;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class s implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final t logger;

    public s(t tVar) {
        this.logger = tVar;
    }

    @Override // sc.n
    public boolean a(Size size) {
        mc.a width = size.getWidth();
        if ((width instanceof a.C0743a ? ((a.C0743a) width).getPx() : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        mc.a height = size.getHeight();
        return (height instanceof a.C0743a ? ((a.C0743a) height).getPx() : Integer.MAX_VALUE) > 100;
    }

    @Override // sc.n
    /* JADX INFO: renamed from: b */
    public boolean getAllowHardware() {
        return j.f68809a.b(this.logger);
    }
}
