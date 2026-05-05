package lg;

import android.content.Context;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import sf.b;
import x60.r;
import xf.d;

/* JADX INFO: compiled from: DropInPrefs.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Llg/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/util/Locale;", "shopperLocale", "Ll30/j0;", "b", "(Landroid/content/Context;Ljava/util/Locale;)V", "a", "(Landroid/content/Context;)Ljava/util/Locale;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f48336a = new a();

    private a() {
    }

    public final Locale a(Context context) {
        s.i(context, "context");
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "getShopperLocale", null);
        }
        String string = context.getSharedPreferences("drop-in-shared-prefs", 0).getString("drop-in-locale", null);
        sf.a aVar2 = sf.a.DEBUG;
        if (companion.a().b(aVar2)) {
            String name2 = a.class.getName();
            s.f(name2);
            String strC12 = r.c1(r.g1(name2, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = r.I0(strC12, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar2, "CO." + name2, "Fetched shopper locale tag: " + string, null);
        }
        if (string == null) {
            return null;
        }
        Locale localeA = d.a(string);
        if (companion.a().b(aVar2)) {
            String name3 = a.class.getName();
            s.f(name3);
            String strC13 = r.c1(r.g1(name3, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC13.length() != 0) {
                name3 = r.I0(strC13, "Kt");
            }
            sf.b bVarA2 = companion.a();
            bVarA2.a(aVar2, "CO." + name3, "Parsed locale: " + localeA, null);
        }
        return localeA;
    }

    public final void b(Context context, Locale shopperLocale) {
        s.i(context, "context");
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "setShopperLocale: " + shopperLocale, null);
        }
        String strC = shopperLocale != null ? d.c(shopperLocale) : null;
        sf.a aVar2 = sf.a.DEBUG;
        if (companion.a().b(aVar2)) {
            String name2 = a.class.getName();
            s.f(name2);
            String strC12 = r.c1(r.g1(name2, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = r.I0(strC12, "Kt");
            }
            sf.b bVarA2 = companion.a();
            bVarA2.a(aVar2, "CO." + name2, "Storing shopper locale tag: " + strC, null);
        }
        context.getSharedPreferences("drop-in-shared-prefs", 0).edit().putString("drop-in-locale", strC).apply();
    }
}
