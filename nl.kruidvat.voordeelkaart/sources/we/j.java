package we;

import android.content.Context;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.Installments;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import ne.InstallmentConfiguration;
import ne.h;
import ne.m;
import pf.n;
import sf.CardBrand;
import ue.InstallmentParams;
import ue.l;
import ve.InstallmentModel;

/* JADX INFO: compiled from: InstallmentUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0019\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\n2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\f¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'¨\u0006("}, d2 = {"Lwe/j;", "", "<init>", "()V", "Lue/l;", "installmentOptions", "Lcom/adyen/checkout/components/core/Amount;", "amount", "Ljava/util/Locale;", "shopperLocale", "", "showAmount", "", "Lve/d0;", "d", "(Lue/l;Lcom/adyen/checkout/components/core/Amount;Ljava/util/Locale;Z)Ljava/util/List;", "Lue/m;", "installmentParams", "Lsf/c;", "cardBrand", "isCardTypeReliable", "f", "(Lue/m;Lsf/c;Z)Ljava/util/List;", "Landroid/content/Context;", "context", "installmentModel", "", "b", "(Landroid/content/Context;Lve/d0;)Ljava/lang/String;", "Lcom/adyen/checkout/components/core/Installments;", "e", "(Lve/d0;)Lcom/adyen/checkout/components/core/Installments;", "Lne/h$a;", "cardBasedInstallmentOptions", "c", "(Ljava/util/List;)Z", "Lne/g;", "installmentConfiguration", "a", "(Lne/g;)Z", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f84102a = new j();

    /* JADX INFO: compiled from: InstallmentUtils.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f84103a;

        static {
            int[] iArr = new int[ue.k.values().length];
            try {
                iArr[ue.k.ONE_TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ue.k.REVOLVING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ue.k.REGULAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f84103a = iArr;
        }
    }

    private j() {
    }

    private final List<InstallmentModel> d(l installmentOptions, Amount amount, Locale shopperLocale, boolean showAmount) {
        if (installmentOptions == null) {
            return u.n();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InstallmentModel(null, ue.k.ONE_TIME, amount, shopperLocale, showAmount));
        if (installmentOptions.getIncludeRevolving()) {
            arrayList.add(new InstallmentModel(1, ue.k.REVOLVING, amount, shopperLocale, showAmount));
        }
        List<Integer> listB = installmentOptions.b();
        ArrayList arrayList2 = new ArrayList(u.y(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            arrayList2.add(new InstallmentModel(Integer.valueOf(((Number) it.next()).intValue()), ue.k.REGULAR, amount, shopperLocale, showAmount));
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public final boolean a(InstallmentConfiguration installmentConfiguration) {
        s.i(installmentConfiguration, "installmentConfiguration");
        ArrayList arrayList = new ArrayList();
        arrayList.add(installmentConfiguration.getDefaultOptions());
        arrayList.addAll(installmentConfiguration.a());
        List listP0 = u.p0(arrayList);
        boolean z11 = false;
        if (listP0 == null || !listP0.isEmpty()) {
            Iterator it = listP0.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    break;
                }
                List<Integer> listA = ((ne.h) it.next()).a();
                if (listA == null || !listA.isEmpty()) {
                    Iterator<T> it2 = listA.iterator();
                    while (it2.hasNext()) {
                        if (((Number) it2.next()).intValue() <= 1) {
                            z11 = true;
                            break loop0;
                        }
                    }
                }
            }
        }
        return !z11;
    }

    public final String b(Context context, InstallmentModel installmentModel) {
        s.i(context, "context");
        ue.k option = installmentModel != null ? installmentModel.getOption() : null;
        int i11 = option == null ? -1 : a.f84103a[option.ordinal()];
        if (i11 == 1) {
            String string = context.getString(m.f52576f);
            s.h(string, "getString(...)");
            return string;
        }
        if (i11 == 2) {
            String string2 = context.getString(m.f52579i);
            s.h(string2, "getString(...)");
            return string2;
        }
        if (i11 != 3) {
            return "";
        }
        Integer numberOfInstallments = installmentModel.getNumberOfInstallments();
        int iIntValue = numberOfInstallments != null ? numberOfInstallments.intValue() : 1;
        Amount amount = installmentModel.getAmount();
        Amount amountCopy$default = amount != null ? Amount.copy$default(amount, null, installmentModel.getAmount().getValue() / ((long) iIntValue), 1, null) : null;
        String strA = n.a(iIntValue, installmentModel.getShopperLocale());
        String string3 = (!installmentModel.getShowAmount() || amountCopy$default == null) ? context.getString(m.f52577g, strA) : context.getString(m.f52578h, strA, pf.i.f61442a.b(amountCopy$default, installmentModel.getShopperLocale()));
        s.f(string3);
        return string3;
    }

    public final boolean c(List<h.CardBasedInstallmentOptions> cardBasedInstallmentOptions) {
        boolean z11 = false;
        if (cardBasedInstallmentOptions != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : cardBasedInstallmentOptions) {
                CardBrand cardBrand = ((h.CardBasedInstallmentOptions) obj).getCardBrand();
                Object arrayList = linkedHashMap.get(cardBrand);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(cardBrand, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            Collection collectionValues = linkedHashMap.values();
            if (collectionValues != null) {
                Collection collection = collectionValues;
                if (!collection.isEmpty()) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (((List) it.next()).size() > 1) {
                            z11 = true;
                            break;
                        }
                    }
                }
            }
        }
        return !z11;
    }

    public final Installments e(InstallmentModel installmentModel) {
        ue.k option = installmentModel != null ? installmentModel.getOption() : null;
        int i11 = option == null ? -1 : a.f84103a[option.ordinal()];
        if (i11 == 2 || i11 == 3) {
            return new Installments(installmentModel.getOption().getType(), installmentModel.getNumberOfInstallments());
        }
        return null;
    }

    public final List<InstallmentModel> f(InstallmentParams installmentParams, CardBrand cardBrand, boolean isCardTypeReliable) {
        List<l.CardBasedInstallmentOptions> listB;
        if (installmentParams == null) {
            return u.n();
        }
        boolean zIsEmpty = installmentParams.b().isEmpty();
        l.DefaultInstallmentOptions defaultOptions = installmentParams.getDefaultOptions();
        Object obj = null;
        List<Integer> listB2 = defaultOptions != null ? defaultOptions.b() : null;
        boolean z11 = listB2 == null || listB2.isEmpty();
        if (!zIsEmpty && isCardTypeReliable && ((listB = installmentParams.b()) == null || !listB.isEmpty())) {
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                if (s.e(((l.CardBasedInstallmentOptions) it.next()).getCardBrand(), cardBrand)) {
                    j jVar = f84102a;
                    Iterator<T> it2 = installmentParams.b().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (s.e(((l.CardBasedInstallmentOptions) next).getCardBrand(), cardBrand)) {
                            obj = next;
                            break;
                        }
                    }
                    return jVar.d((l) obj, installmentParams.getAmount(), installmentParams.getShopperLocale(), installmentParams.getShowInstallmentAmount());
                }
            }
        }
        return !z11 ? f84102a.d(installmentParams.getDefaultOptions(), installmentParams.getAmount(), installmentParams.getShopperLocale(), installmentParams.getShowInstallmentAmount()) : u.n();
    }
}
