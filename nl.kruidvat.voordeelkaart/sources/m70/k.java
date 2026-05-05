package m70;

import com.adyen.threeds2.R;
import f70.k0;
import kotlin.Metadata;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lm70/k;", "Lf70/k0;", "<init>", "()V", "Lp30/h;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Ll30/j0;", "S1", "(Lp30/h;Ljava/lang/Runnable;)V", "R1", "", "parallelism", "", "name", "V1", "(ILjava/lang/String;)Lf70/k0;", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class k extends k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f49572b = new k();

    private k() {
    }

    @Override // f70.k0
    public void R1(p30.h context, Runnable block) {
        c.f49556h.Z1(block, true, false);
    }

    @Override // f70.k0
    public void S1(p30.h context, Runnable block) {
        c.f49556h.Z1(block, true, true);
    }

    @Override // f70.k0
    public k0 V1(int parallelism, String name) {
        k70.l.a(parallelism);
        return parallelism >= j.f49569d ? k70.l.b(this, name) : super.V1(parallelism, name);
    }

    @Override // f70.k0
    /* JADX INFO: renamed from: toString */
    public String getName() {
        return "Dispatchers.IO";
    }
}
