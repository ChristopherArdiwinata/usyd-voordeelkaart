package n2;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import kotlin.InterfaceC3860k0;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidOverscroll.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u000e¨\u0006\u0010"}, d2 = {"Lz3/k0;", "Ln2/i2;", "b", "(Lz3/k0;)Ln2/i2;", "Lg5/g;", "source", "", "c", "(I)F", "Lv4/r1;", "a", "J", "DefaultGlowColor", "Lt2/h3;", "Lt2/h3;", "DefaultGlowPaddingValues", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f50603a = v4.t1.d(4284900966L);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t2.h3 f50604b = t2.e3.g(0.0f, 0.0f, 3, null);

    public static final i2 b(InterfaceC3860k0 interfaceC3860k0) {
        Context context = (Context) interfaceC3860k0.a(AndroidCompositionLocals_androidKt.d());
        l6.e eVar = (l6.e) interfaceC3860k0.a(androidx.compose.ui.platform.c1.h());
        OverscrollConfiguration overscrollConfiguration = (OverscrollConfiguration) interfaceC3860k0.a(g2.c());
        if (overscrollConfiguration == null) {
            return null;
        }
        return new f(context, eVar, overscrollConfiguration.getGlowColor(), overscrollConfiguration.getDrawPadding(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float c(int i11) {
        return g5.g.d(i11, g5.g.INSTANCE.a()) ? 4.0f : 1.0f;
    }
}
