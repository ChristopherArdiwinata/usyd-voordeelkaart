package i00;

import b6.FontWeight;
import b6.l;
import b6.m;
import b6.n;
import b6.t;
import b6.z;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: KVFonts.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\b¨\u0006\u0013"}, d2 = {"Li00/b;", "", "<init>", "()V", "Lb6/m;", "b", "Lb6/m;", "a", "()Lb6/m;", "kruidvatFont", "c", "getKruidvatFontRegular", "kruidvatFontRegular", "d", "getRobotoFont", "robotoFont", "e", "getArialFont", "arialFont", "kv_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f35819a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final m kruidvatFont;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final m kruidvatFontRegular;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final m robotoFont;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final m arialFont;

    static {
        int i11 = zz.b.f93888c;
        FontWeight.Companion companion = FontWeight.INSTANCE;
        l lVarB = t.b(i11, companion.c(), 0, 0, 12, null);
        l lVarB2 = t.b(zz.b.f93889d, null, z.INSTANCE.a(), 0, 10, null);
        int i12 = zz.b.f93890e;
        kruidvatFont = n.b(lVarB, lVarB2, t.b(i12, null, 0, 0, 14, null));
        kruidvatFontRegular = n.b(t.b(i12, null, 0, 0, 14, null));
        robotoFont = n.b(t.b(zz.b.f93892g, null, 0, 0, 14, null), t.b(zz.b.f93891f, companion.b(), 0, 0, 12, null));
        arialFont = n.b(t.b(zz.b.f93887b, null, 0, 0, 14, null), t.b(zz.b.f93886a, companion.b(), 0, 0, 12, null));
    }

    private b() {
    }

    public final m a() {
        return kruidvatFont;
    }
}
