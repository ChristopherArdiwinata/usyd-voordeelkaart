package rl;

import com.adyen.checkout.components.core.Address;
import com.adyen.checkout.ui.core.internal.data.model.AddressItem;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import pl.AddressListItem;
import pl.AddressOutputData;
import pl.g;

/* JADX INFO: compiled from: AddressFormUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u0019\u0010\u0010J\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\"\u0010#J\u001d\u0010&\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\b¢\u0006\u0004\b&\u0010'¨\u0006("}, d2 = {"Lrl/a;", "", "<init>", "()V", "Ljava/util/Locale;", "shopperLocale", "Lpl/g$a;", "addressParams", "", "a", "(Ljava/util/Locale;Lpl/g$a;)Ljava/lang/String;", "", "Lcom/adyen/checkout/ui/core/internal/data/model/AddressItem;", "list", "Lpl/b;", "g", "(Ljava/util/List;)Ljava/util/List;", "code", "h", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Lpl/g;", "countryList", "b", "(Ljava/util/Locale;Lpl/g;Ljava/util/List;)Ljava/util/List;", "stateList", "c", "Lol/b;", "addressFormUIState", "", "d", "(Lol/b;)Z", "Lpl/f;", "addressOutputData", "Lcom/adyen/checkout/components/core/Address;", "e", "(Lpl/f;Lol/b;)Lcom/adyen/checkout/components/core/Address;", "houseNumberOrName", "apartmentSuite", "f", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f65948a = new a();

    /* JADX INFO: renamed from: rl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AddressFormUtils.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class C1030a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f65949a;

        static {
            int[] iArr = new int[ol.b.values().length];
            try {
                iArr[ol.b.FULL_ADDRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ol.b.LOOKUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ol.b.POSTAL_CODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ol.b.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f65949a = iArr;
        }
    }

    private a() {
    }

    private final String a(Locale shopperLocale, g.FullAddress addressParams) {
        String defaultCountryCode = addressParams.getDefaultCountryCode();
        if (defaultCountryCode != null) {
            return defaultCountryCode;
        }
        String country = shopperLocale.getCountry();
        return country == null ? "" : country;
    }

    private final List<AddressListItem> g(List<AddressItem> list) {
        ArrayList arrayList = new ArrayList(u.y(list, 10));
        for (AddressItem addressItem : list) {
            String name = addressItem.getName();
            String str = "";
            if (name == null) {
                name = "";
            }
            String id2 = addressItem.getId();
            if (id2 != null) {
                str = id2;
            }
            arrayList.add(new AddressListItem(name, str, false));
        }
        return arrayList;
    }

    public static /* synthetic */ List i(a aVar, List list, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        return aVar.h(list, str);
    }

    public final List<AddressListItem> b(Locale shopperLocale, pl.g addressParams, List<AddressItem> countryList) {
        s.i(shopperLocale, "shopperLocale");
        s.i(countryList, "countryList");
        if (!(addressParams instanceof g.FullAddress)) {
            return addressParams instanceof g.b ? g(countryList) : u.n();
        }
        g.FullAddress fullAddress = (g.FullAddress) addressParams;
        if (!fullAddress.c().isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : countryList) {
                AddressItem addressItem = (AddressItem) obj;
                List<String> listC = fullAddress.c();
                if (listC == null || !listC.isEmpty()) {
                    Iterator<T> it = listC.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (s.e((String) it.next(), addressItem.getId())) {
                            arrayList.add(obj);
                            break;
                        }
                    }
                }
            }
            countryList = arrayList;
        }
        return h(g(countryList), a(shopperLocale, fullAddress));
    }

    public final List<AddressListItem> c(List<AddressItem> stateList) {
        s.i(stateList, "stateList");
        return i(this, g(stateList), null, 2, null);
    }

    public final boolean d(ol.b addressFormUIState) {
        s.i(addressFormUIState, "addressFormUIState");
        return addressFormUIState != ol.b.NONE;
    }

    public final Address e(AddressOutputData addressOutputData, ol.b addressFormUIState) {
        s.i(addressOutputData, "addressOutputData");
        s.i(addressFormUIState, "addressFormUIState");
        int i11 = C1030a.f65949a[addressFormUIState.ordinal()];
        if (i11 != 1 && i11 != 2) {
            if (i11 == 3) {
                return new Address(Address.ADDRESS_NULL_PLACEHOLDER, Address.ADDRESS_COUNTRY_NULL_PLACEHOLDER, Address.ADDRESS_NULL_PLACEHOLDER, addressOutputData.g().b(), Address.ADDRESS_NULL_PLACEHOLDER, Address.ADDRESS_NULL_PLACEHOLDER);
            }
            if (i11 == 4) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        String strB = addressOutputData.g().b();
        int length = strB.length();
        String str = Address.ADDRESS_NULL_PLACEHOLDER;
        if (length == 0) {
            strB = Address.ADDRESS_NULL_PLACEHOLDER;
        }
        String str2 = strB;
        String strB2 = addressOutputData.j().b();
        if (strB2.length() == 0) {
            strB2 = Address.ADDRESS_NULL_PLACEHOLDER;
        }
        String str3 = strB2;
        String strB3 = addressOutputData.i().b();
        if (strB3.length() == 0) {
            strB3 = Address.ADDRESS_NULL_PLACEHOLDER;
        }
        String str4 = strB3;
        String strF = f(addressOutputData.f().b(), addressOutputData.b().b());
        String str5 = strF.length() == 0 ? Address.ADDRESS_NULL_PLACEHOLDER : strF;
        String strB4 = addressOutputData.c().b();
        if (strB4.length() != 0) {
            str = strB4;
        }
        return new Address(str, addressOutputData.d().b(), str5, str2, str4, str3);
    }

    public final String f(String houseNumberOrName, String apartmentSuite) {
        s.i(houseNumberOrName, "houseNumberOrName");
        s.i(apartmentSuite, "apartmentSuite");
        List listQ = u.q(houseNumberOrName, apartmentSuite);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return u.C0(arrayList, " ", null, null, 0, null, null, 62, null);
    }

    public final List<AddressListItem> h(List<AddressListItem> list, String code) {
        s.i(list, "list");
        if (list == null || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (s.e(((AddressListItem) it.next()).getCode(), code)) {
                    if (code != null && code.length() > 0) {
                        ArrayList arrayList = new ArrayList(u.y(list, 10));
                        for (AddressListItem addressListItem : list) {
                            arrayList.add(AddressListItem.c(addressListItem, null, null, s.e(addressListItem.getCode(), code), 3, null));
                        }
                        return arrayList;
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(u.y(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(AddressListItem.c((AddressListItem) it2.next(), null, null, false, 3, null));
        }
        return arrayList2;
    }
}
