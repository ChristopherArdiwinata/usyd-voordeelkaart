package aa0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.lang.locale.SupportedEnvironment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: Flavors.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Laa0/e;", "", "Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;", "b", "(Laa0/e;)Ljava/util/List;", "Ljava/util/Locale;", "locale", "Lnl/kruidvat/customer/app/core/a;", "a", "(Laa0/e;Ljava/util/Locale;)Lnl/kruidvat/customer/app/core/a;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: compiled from: Flavors.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1297a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.kvn.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.kvb.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f1297a = iArr;
        }
    }

    public static final nl.kruidvat.customer.app.core.a a(e eVar, Locale locale) {
        kotlin.jvm.internal.s.i(eVar, "<this>");
        kotlin.jvm.internal.s.i(locale, "locale");
        int i11 = a.f1297a[eVar.ordinal()];
        if (i11 == 1) {
            return nl.kruidvat.customer.app.core.a.NL;
        }
        if (i11 == 2) {
            return x60.r.H(locale.getLanguage(), "fr", true) ? nl.kruidvat.customer.app.core.a.BE_FR : nl.kruidvat.customer.app.core.a.BE_NL;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final List<SupportedEnvironment> b(e eVar) {
        Iterable iterableB;
        int i11 = eVar == null ? -1 : a.f1297a[eVar.ordinal()];
        if (i11 == -1) {
            iterableB = nl.kruidvat.customer.app.core.a.b();
        } else if (i11 == 1) {
            iterableB = kotlin.collections.u.e(nl.kruidvat.customer.app.core.a.NL);
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iterableB = kotlin.collections.u.q(nl.kruidvat.customer.app.core.a.BE_NL, nl.kruidvat.customer.app.core.a.BE_FR);
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(iterableB, 10));
        Iterator it = iterableB.iterator();
        while (it.hasNext()) {
            arrayList.add(((nl.kruidvat.customer.app.core.a) it.next()).getSupportedEnvironment());
        }
        return arrayList;
    }
}
