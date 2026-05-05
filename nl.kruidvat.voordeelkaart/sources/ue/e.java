package ue;

import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import ne.a;
import of.CommonComponentParams;
import of.CommonComponentParamsMapperData;
import of.DropInOverrideParams;
import of.SessionParams;
import pl.g;
import sf.CardBrand;
import sf.b;
import ue.a;
import x60.r;

/* JADX INFO: compiled from: CardComponentParamsMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J=\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JG\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c*\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b \u0010!J#\u0010#\u001a\u00020\"2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b#\u0010$J7\u0010)\u001a\u0004\u0018\u00010(2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010'\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010*J\u0013\u0010-\u001a\u00020,*\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0013\u00101\u001a\u000200*\u00020/H\u0002¢\u0006\u0004\b1\u00102J9\u00103\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b3\u0010\u0014J9\u00106\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00109¨\u0006:"}, d2 = {"Lue/e;", "", "Lof/h;", "commonComponentParamsMapper", "Lue/n;", "installmentsParamsMapper", "<init>", "(Lof/h;Lue/n;)V", "Ldf/i;", "checkoutConfiguration", "Ljava/util/Locale;", "deviceLocale", "Lof/k;", "dropInOverrideParams", "Lof/r;", "componentSessionParams", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lue/d;", "i", "(Ldf/i;Ljava/util/Locale;Lof/k;Lof/r;Lcom/adyen/checkout/components/core/PaymentMethod;)Lue/d;", "Lof/g;", "commonComponentParams", "sessionParams", "Lne/e;", "cardConfiguration", "h", "(Lof/g;Lof/r;Lof/k;Lne/e;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;)Lue/d;", "", "Lsf/c;", "c", "(Lne/e;Lcom/adyen/checkout/components/core/PaymentMethod;)Ljava/util/List;", "j", "(Ljava/util/List;)Ljava/util/List;", "", "b", "(Lof/r;Lne/e;)Z", "Lcom/adyen/checkout/components/core/Amount;", "amount", "shopperLocale", "Lue/m;", "a", "(Lof/r;Lne/e;Lcom/adyen/checkout/components/core/Amount;Ljava/util/Locale;)Lue/m;", "Lne/a;", "Lpl/g;", "d", "(Lne/a;)Lpl/g;", "Lne/a$a;", "Lpl/a;", "e", "(Lne/a$a;)Lpl/a;", "f", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "g", "(Ldf/i;Ljava/util/Locale;Lof/k;Lof/r;Lcom/adyen/checkout/components/core/StoredPaymentMethod;)Lue/d;", "Lof/h;", "Lue/n;", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final of.h commonComponentParamsMapper;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final n installmentsParamsMapper;

    public e(of.h commonComponentParamsMapper, n installmentsParamsMapper) {
        s.i(commonComponentParamsMapper, "commonComponentParamsMapper");
        s.i(installmentsParamsMapper, "installmentsParamsMapper");
        this.commonComponentParamsMapper = commonComponentParamsMapper;
        this.installmentsParamsMapper = installmentsParamsMapper;
    }

    private final InstallmentParams a(SessionParams sessionParams, ne.e cardConfiguration, Amount amount, Locale shopperLocale) {
        if (sessionParams != null) {
            return this.installmentsParamsMapper.f(sessionParams.getInstallmentConfiguration(), amount, shopperLocale);
        }
        return this.installmentsParamsMapper.e(cardConfiguration != null ? cardConfiguration.getInstallmentConfiguration() : null, amount, shopperLocale);
    }

    private final boolean b(SessionParams sessionParams, ne.e cardConfiguration) {
        Boolean enableStoreDetails;
        if (sessionParams != null && (enableStoreDetails = sessionParams.getEnableStoreDetails()) != null) {
            return enableStoreDetails.booleanValue();
        }
        Boolean isStorePaymentFieldVisible = cardConfiguration != null ? cardConfiguration.getIsStorePaymentFieldVisible() : null;
        if (isStorePaymentFieldVisible != null) {
            return isStorePaymentFieldVisible.booleanValue();
        }
        return true;
    }

    private final List<CardBrand> c(ne.e cardConfiguration, PaymentMethod paymentMethod) {
        List<CardBrand> listU = cardConfiguration != null ? cardConfiguration.u() : null;
        if (listU == null || listU.isEmpty()) {
            List<String> brands = paymentMethod != null ? paymentMethod.getBrands() : null;
            if (brands == null) {
                brands = u.n();
            }
            if (brands.isEmpty()) {
                sf.a aVar = sf.a.VERBOSE;
                b.Companion companion = sf.b.INSTANCE;
                if (companion.a().b(aVar)) {
                    String name = e.class.getName();
                    s.f(name);
                    String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC1.length() != 0) {
                        name = r.I0(strC1, "Kt");
                    }
                    companion.a().a(aVar, "CO." + name, "Falling back to CardConfiguration.DEFAULT_SUPPORTED_CARDS_LIST", null);
                }
                listU = ne.e.INSTANCE.a();
            } else {
                sf.a aVar2 = sf.a.VERBOSE;
                b.Companion companion2 = sf.b.INSTANCE;
                if (companion2.a().b(aVar2)) {
                    String name2 = e.class.getName();
                    s.f(name2);
                    String strC12 = r.c1(r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC12.length() != 0) {
                        name2 = r.I0(strC12, "Kt");
                    }
                    companion2.a().a(aVar2, "CO." + name2, "Reading supportedCardTypes from API brands", null);
                }
                List<String> brands2 = paymentMethod != null ? paymentMethod.getBrands() : null;
                if (brands2 == null) {
                    brands2 = u.n();
                }
                listU = new ArrayList<>(u.y(brands2, 10));
                Iterator<T> it = brands2.iterator();
                while (it.hasNext()) {
                    listU.add(new CardBrand((String) it.next()));
                }
            }
        } else {
            sf.a aVar3 = sf.a.VERBOSE;
            b.Companion companion3 = sf.b.INSTANCE;
            if (companion3.a().b(aVar3)) {
                String name3 = e.class.getName();
                s.f(name3);
                String strC13 = r.c1(r.g1(name3, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC13.length() != 0) {
                    name3 = r.I0(strC13, "Kt");
                }
                companion3.a().a(aVar3, "CO." + name3, "Reading supportedCardTypes from configuration", null);
            }
        }
        return j(listU);
    }

    private final pl.g d(ne.a aVar) {
        if (aVar instanceof a.FullAddress) {
            a.FullAddress fullAddress = (a.FullAddress) aVar;
            return new g.FullAddress(fullAddress.getDefaultCountryCode(), fullAddress.f(), e(fullAddress.getAddressFieldPolicy()));
        }
        if (s.e(aVar, a.d.f52480a)) {
            return g.c.f61626a;
        }
        if (aVar instanceof a.PostalCode) {
            return new g.PostalCode(e(((a.PostalCode) aVar).getAddressFieldPolicy()));
        }
        if (aVar instanceof a.c) {
            return new g.b();
        }
        throw new NoWhenBranchMatchedException();
    }

    private final pl.a e(a.AbstractC0802a abstractC0802a) {
        if (abstractC0802a instanceof a.AbstractC0802a.C0803a) {
            return a.C1135a.f76069a;
        }
        if (abstractC0802a instanceof a.AbstractC0802a.OptionalForCardTypes) {
            return new a.OptionalForCardTypes(((a.AbstractC0802a.OptionalForCardTypes) abstractC0802a).a());
        }
        if (abstractC0802a instanceof a.AbstractC0802a.c) {
            return a.c.f76071a;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final CardComponentParams h(CommonComponentParams commonComponentParams, SessionParams sessionParams, DropInOverrideParams dropInOverrideParams, ne.e cardConfiguration, PaymentMethod paymentMethod, df.i checkoutConfiguration) {
        boolean zBooleanValue;
        ne.o socialSecurityNumberVisibility;
        ne.i kcpAuthVisibility;
        pl.g gVarD;
        ne.a addressConfiguration;
        Boolean isHolderNameRequired;
        boolean zBooleanValue2 = (cardConfiguration == null || (isHolderNameRequired = cardConfiguration.getIsHolderNameRequired()) == null) ? false : isHolderNameRequired.booleanValue();
        if (dropInOverrideParams != null) {
            zBooleanValue = dropInOverrideParams.getIsSubmitButtonVisible();
        } else {
            Boolean isSubmitButtonVisible = cardConfiguration != null ? cardConfiguration.getIsSubmitButtonVisible() : null;
            zBooleanValue = (isSubmitButtonVisible == null && (isSubmitButtonVisible = checkoutConfiguration.getIsSubmitButtonVisible()) == null) ? true : isSubmitButtonVisible.booleanValue();
        }
        boolean z11 = zBooleanValue;
        List<CardBrand> listC = c(cardConfiguration, paymentMethod);
        String shopperReference = cardConfiguration != null ? cardConfiguration.getShopperReference() : null;
        boolean zB = b(sessionParams, cardConfiguration);
        if (cardConfiguration == null || (socialSecurityNumberVisibility = cardConfiguration.getSocialSecurityNumberVisibility()) == null) {
            socialSecurityNumberVisibility = ne.o.HIDE;
        }
        ne.o oVar = socialSecurityNumberVisibility;
        if (cardConfiguration == null || (kcpAuthVisibility = cardConfiguration.getKcpAuthVisibility()) == null) {
            kcpAuthVisibility = ne.i.HIDE;
        }
        ne.i iVar = kcpAuthVisibility;
        InstallmentParams installmentParamsA = a(sessionParams, cardConfiguration, commonComponentParams.getAmount(), commonComponentParams.getShopperLocale());
        if (cardConfiguration == null || (addressConfiguration = cardConfiguration.getAddressConfiguration()) == null || (gVarD = d(addressConfiguration)) == null) {
            gVarD = g.c.f61626a;
        }
        return new CardComponentParams(commonComponentParams, z11, zBooleanValue2, listC, shopperReference, zB, oVar, iVar, installmentParamsA, gVarD, cardConfiguration != null ? s.e(cardConfiguration.getIsHideCvc(), Boolean.TRUE) : false ? b.ALWAYS_HIDE : b.ALWAYS_SHOW, cardConfiguration != null ? s.e(cardConfiguration.getIsHideCvcStoredCard(), Boolean.TRUE) : false ? p.HIDE : p.SHOW);
    }

    private final CardComponentParams i(df.i checkoutConfiguration, Locale deviceLocale, DropInOverrideParams dropInOverrideParams, SessionParams componentSessionParams, PaymentMethod paymentMethod) {
        CommonComponentParamsMapperData commonComponentParamsMapperDataA = this.commonComponentParamsMapper.a(checkoutConfiguration, deviceLocale, dropInOverrideParams, componentSessionParams);
        return h(commonComponentParamsMapperDataA.getCommonComponentParams(), commonComponentParamsMapperDataA.getSessionParams(), dropInOverrideParams, ne.f.a(checkoutConfiguration), paymentMethod, checkoutConfiguration);
    }

    private final List<CardBrand> j(List<CardBrand> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!o.INSTANCE.a(((CardBrand) obj).getTxVariant())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final CardComponentParams f(df.i checkoutConfiguration, Locale deviceLocale, DropInOverrideParams dropInOverrideParams, SessionParams componentSessionParams, PaymentMethod paymentMethod) {
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(deviceLocale, "deviceLocale");
        s.i(paymentMethod, "paymentMethod");
        return i(checkoutConfiguration, deviceLocale, dropInOverrideParams, componentSessionParams, paymentMethod);
    }

    public final CardComponentParams g(df.i checkoutConfiguration, Locale deviceLocale, DropInOverrideParams dropInOverrideParams, SessionParams componentSessionParams, StoredPaymentMethod storedPaymentMethod) {
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(deviceLocale, "deviceLocale");
        s.i(storedPaymentMethod, "storedPaymentMethod");
        return i(checkoutConfiguration, deviceLocale, dropInOverrideParams, componentSessionParams, null);
    }
}
