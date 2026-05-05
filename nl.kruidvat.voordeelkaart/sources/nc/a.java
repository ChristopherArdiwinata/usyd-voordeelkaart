package nc;

import ac.j;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import jf0.h;
import kotlin.Metadata;

/* JADX INFO: compiled from: decodeUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007\"\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007¨\u0006\u000b"}, d2 = {"Lac/j;", "Ljf0/g;", "source", "", "a", "(Lac/j;Ljf0/g;)Z", "Ljf0/h;", "Ljf0/h;", "SVG_TAG", "b", "LEFT_ANGLE_BRACKET", "coil-svg_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final jf0.h f52172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final jf0.h f52173b;

    static {
        h.Companion companion = jf0.h.INSTANCE;
        f52172a = companion.c("<svg");
        f52173b = companion.c("<");
    }

    public static final boolean a(j jVar, jf0.g gVar) {
        return gVar.G(0L, f52173b) && gVar.F1(f52172a, 0L, ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) != -1;
    }
}
