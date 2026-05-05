package rl;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import pf.CountryInfo;
import pl.CountryModel;

/* JADX INFO: compiled from: CountryUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lrl/c;", "", "<init>", "()V", "Ljava/util/Locale;", "shopperLocale", "", "", "allowedISOCodes", "Ljava/util/Comparator;", "Lpl/h;", "Lkotlin/Comparator;", "comparator", "a", "(Ljava/util/Locale;Ljava/util/List;Ljava/util/Comparator;)Ljava/util/List;", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f65952a = new c();

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(((CountryModel) t11).getCountryName(), ((CountryModel) t12).getCountryName());
        }
    }

    private c() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List b(c cVar, Locale locale, List list, Comparator comparator, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            list = null;
        }
        if ((i11 & 4) != 0) {
            comparator = new a();
        }
        return cVar.a(locale, list, comparator);
    }

    public final List<CountryModel> a(Locale shopperLocale, List<String> allowedISOCodes, Comparator<CountryModel> comparator) {
        s.i(shopperLocale, "shopperLocale");
        s.i(comparator, "comparator");
        List<CountryInfo> listA = pf.h.a(allowedISOCodes);
        ArrayList arrayList = new ArrayList(u.y(listA, 10));
        for (CountryInfo countryInfo : listA) {
            arrayList.add(new CountryModel(countryInfo.getIsoCode(), pf.h.b(countryInfo.getIsoCode(), shopperLocale), countryInfo.getCallingCode()));
        }
        return u.Y0(arrayList, comparator);
    }
}
