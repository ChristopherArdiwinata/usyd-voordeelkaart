package zd;

import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.threeds2.R;
import df.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import ne.o;
import of.CommonComponentParams;
import of.CommonComponentParamsMapperData;
import of.DropInOverrideParams;
import of.SessionParams;
import of.h;
import pl.g;
import sf.CardBrand;
import sf.d;
import ue.CardComponentParams;
import ue.p;
import xd.b;
import xd.c;

/* JADX INFO: compiled from: BcmcComponentParamsMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JE\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u00020\u00152\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ9\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010!¨\u0006\""}, d2 = {"Lzd/a;", "", "Lof/h;", "commonComponentParamsMapper", "<init>", "(Lof/h;)V", "Lof/g;", "commonComponentParams", "Lof/r;", "sessionParams", "Lof/k;", "dropInOverrideParams", "Lxd/b;", "bcmcConfiguration", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Ldf/i;", "checkoutConfiguration", "Lue/d;", "d", "(Lof/g;Lof/r;Lof/k;Lxd/b;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;)Lue/d;", "", "a", "(Lof/r;Lxd/b;)Z", "", "Lsf/c;", "b", "(Lcom/adyen/checkout/components/core/PaymentMethod;)Ljava/util/List;", "Ljava/util/Locale;", "deviceLocale", "componentSessionParams", "c", "(Ldf/i;Ljava/util/Locale;Lof/k;Lof/r;Lcom/adyen/checkout/components/core/PaymentMethod;)Lue/d;", "Lof/h;", "bcmc_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<CardBrand> f92962c = u.q(new CardBrand(d.BCMC), new CardBrand(d.MAESTRO), new CardBrand(d.VISA));

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h commonComponentParamsMapper;

    public a(h commonComponentParamsMapper) {
        s.i(commonComponentParamsMapper, "commonComponentParamsMapper");
        this.commonComponentParamsMapper = commonComponentParamsMapper;
    }

    private final boolean a(SessionParams sessionParams, b bcmcConfiguration) {
        Boolean enableStoreDetails;
        if (sessionParams != null && (enableStoreDetails = sessionParams.getEnableStoreDetails()) != null) {
            return enableStoreDetails.booleanValue();
        }
        Boolean isStorePaymentFieldVisible = bcmcConfiguration != null ? bcmcConfiguration.getIsStorePaymentFieldVisible() : null;
        if (isStorePaymentFieldVisible != null) {
            return isStorePaymentFieldVisible.booleanValue();
        }
        return false;
    }

    private final List<CardBrand> b(PaymentMethod paymentMethod) {
        List<String> brands = paymentMethod.getBrands();
        if (brands == null) {
            return f92962c;
        }
        ArrayList arrayList = new ArrayList(u.y(brands, 10));
        Iterator<T> it = brands.iterator();
        while (it.hasNext()) {
            arrayList.add(new CardBrand((String) it.next()));
        }
        return arrayList;
    }

    private final CardComponentParams d(CommonComponentParams commonComponentParams, SessionParams sessionParams, DropInOverrideParams dropInOverrideParams, b bcmcConfiguration, PaymentMethod paymentMethod, i checkoutConfiguration) {
        boolean zBooleanValue;
        Boolean isHolderNameRequired;
        if (dropInOverrideParams != null) {
            zBooleanValue = dropInOverrideParams.getIsSubmitButtonVisible();
        } else {
            Boolean isSubmitButtonVisible = bcmcConfiguration != null ? bcmcConfiguration.getIsSubmitButtonVisible() : null;
            zBooleanValue = (isSubmitButtonVisible == null && (isSubmitButtonVisible = checkoutConfiguration.getIsSubmitButtonVisible()) == null) ? true : isSubmitButtonVisible.booleanValue();
        }
        boolean z11 = zBooleanValue;
        boolean zBooleanValue2 = (bcmcConfiguration == null || (isHolderNameRequired = bcmcConfiguration.getIsHolderNameRequired()) == null) ? false : isHolderNameRequired.booleanValue();
        String shopperReference = bcmcConfiguration != null ? bcmcConfiguration.getShopperReference() : null;
        boolean zA = a(sessionParams, bcmcConfiguration);
        g.c cVar = g.c.f61626a;
        return new CardComponentParams(commonComponentParams, z11, zBooleanValue2, b(paymentMethod), shopperReference, zA, o.HIDE, ne.i.HIDE, null, cVar, ue.b.HIDE_FIRST, p.HIDE);
    }

    public final CardComponentParams c(i checkoutConfiguration, Locale deviceLocale, DropInOverrideParams dropInOverrideParams, SessionParams componentSessionParams, PaymentMethod paymentMethod) {
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(deviceLocale, "deviceLocale");
        s.i(paymentMethod, "paymentMethod");
        CommonComponentParamsMapperData commonComponentParamsMapperDataA = this.commonComponentParamsMapper.a(checkoutConfiguration, deviceLocale, dropInOverrideParams, componentSessionParams);
        return d(commonComponentParamsMapperDataA.getCommonComponentParams(), commonComponentParamsMapperDataA.getSessionParams(), dropInOverrideParams, c.a(checkoutConfiguration), paymentMethod, checkoutConfiguration);
    }
}
