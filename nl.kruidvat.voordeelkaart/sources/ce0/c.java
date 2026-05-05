package ce0;

import b6.FontWeight;
import b6.m;
import b6.n;
import b6.t;
import b6.z;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Fonts.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\f\"\u0017\u0010\u0004\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003\"\u0017\u0010\u0007\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0003\"\u0017\u0010\t\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\b\u0010\u0003\"\u0017\u0010\u000b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u0002\u001a\u0004\b\u0005\u0010\u0003¨\u0006\f"}, d2 = {"Lb6/m;", "a", "Lb6/m;", "()Lb6/m;", "kruidvatFont", "b", "c", "robotoFont", "getArialFont", "arialFont", "d", "officinaFont", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m f12938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m f12939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final m f12940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final m f12941d;

    static {
        FontWeight.Companion companion = FontWeight.INSTANCE;
        m mVarB = n.b(t.b(nl.kruidvat.voordeelkaart.R.font.kruidvat_extra_bold, companion.c(), 0, 0, 12, null), t.b(nl.kruidvat.voordeelkaart.R.font.kruidvat_italic, null, z.INSTANCE.a(), 0, 10, null), t.b(nl.kruidvat.voordeelkaart.R.font.kruidvat_regular, null, 0, 0, 14, null));
        f12938a = mVarB;
        f12939b = n.b(t.b(nl.kruidvat.voordeelkaart.R.font.roboto_regular, null, 0, 0, 14, null), t.b(nl.kruidvat.voordeelkaart.R.font.roboto_bold, companion.b(), 0, 0, 12, null));
        f12940c = n.b(t.b(nl.kruidvat.voordeelkaart.R.font.arial_regular, null, 0, 0, 14, null), t.b(nl.kruidvat.voordeelkaart.R.font.arial_bold, companion.b(), 0, 0, 12, null));
        f12941d = mVarB;
    }

    public static final m a() {
        return f12938a;
    }

    public static final m b() {
        return f12941d;
    }

    public static final m c() {
        return f12939b;
    }
}
