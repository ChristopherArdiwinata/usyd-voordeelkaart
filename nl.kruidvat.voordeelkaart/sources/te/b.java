package te;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTBannerHeightRatio;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.z;
import ne.i;
import ne.o;
import pl.g;
import sf.CardBrand;
import ue.CardComponentParams;
import ue.p;
import z30.l;

/* JADX INFO: compiled from: CardConfigDataGenerator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00172\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lte/b;", "", "<init>", "()V", "Lpl/g;", "addressParams", "", "c", "(Lpl/g;)Ljava/lang/String;", "Lue/d;", "configuration", "", "isStored", "d", "(Lue/d;Z)Ljava/lang/String;", "Lne/i;", "kcpAuthVisibility", "e", "(Lne/i;)Ljava/lang/String;", "Lne/o;", "socialSecurityNumberVisibility", "f", "(Lne/o;)Ljava/lang/String;", "", "a", "(Lue/d;Z)Ljava/util/Map;", "", "brandOptions", "b", "(Ljava/util/List;)Ljava/util/Map;", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: compiled from: CardConfigDataGenerator.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f73570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f73571b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f73572c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f73573d;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.SHOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.HIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f73570a = iArr;
            int[] iArr2 = new int[ue.b.values().length];
            try {
                iArr2[ue.b.ALWAYS_SHOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ue.b.ALWAYS_HIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ue.b.HIDE_FIRST.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f73571b = iArr2;
            int[] iArr3 = new int[i.values().length];
            try {
                iArr3[i.SHOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[i.HIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f73572c = iArr3;
            int[] iArr4 = new int[o.values().length];
            try {
                iArr4[o.SHOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr4[o.HIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            f73573d = iArr4;
        }
    }

    /* JADX INFO: renamed from: te.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CardConfigDataGenerator.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lsf/c;", "it", "", "a", "(Lsf/c;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 9, 0})
    static final class C1098b extends u implements l<CardBrand, CharSequence> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C1098b f73574b = new C1098b();

        C1098b() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(CardBrand it) {
            s.i(it, "it");
            return it.getTxVariant();
        }
    }

    private final String c(pl.g addressParams) {
        if (addressParams instanceof g.FullAddress) {
            return OTBannerHeightRatio.FULL;
        }
        if (addressParams instanceof g.b) {
            return "lookup";
        }
        if (s.e(addressParams, g.c.f61626a)) {
            return "none";
        }
        if (addressParams instanceof g.PostalCode) {
            return "partial";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String d(CardComponentParams configuration, boolean isStored) {
        if (isStored) {
            int i11 = a.f73570a[configuration.getStoredCVCVisibility().ordinal()];
            if (i11 == 1) {
                return "show";
            }
            if (i11 == 2) {
                return "hide";
            }
            throw new NoWhenBranchMatchedException();
        }
        int i12 = a.f73571b[configuration.getCvcVisibility().ordinal()];
        if (i12 == 1) {
            return "show";
        }
        if (i12 == 2) {
            return "hide";
        }
        if (i12 == 3) {
            return "auto";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String e(i kcpAuthVisibility) {
        int i11 = a.f73572c[kcpAuthVisibility.ordinal()];
        if (i11 == 1) {
            return "show";
        }
        if (i11 == 2) {
            return "hide";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String f(o socialSecurityNumberVisibility) {
        int i11 = a.f73573d[socialSecurityNumberVisibility.ordinal()];
        if (i11 == 1) {
            return "show";
        }
        if (i11 == 2) {
            return "hide";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Map<String, String> a(CardComponentParams configuration, boolean isStored) {
        s.i(configuration, "configuration");
        Map mapC = r0.c();
        if (configuration.getAddressParams() instanceof g.FullAddress) {
            mapC.put("billingAddressAllowedCountries", kotlin.collections.u.C0(((g.FullAddress) configuration.getAddressParams()).c(), ",", null, null, 0, null, null, 62, null));
        }
        mapC.put("billingAddressMode", c(configuration.getAddressParams()));
        mapC.put("billingAddressRequired", String.valueOf(!(configuration.getAddressParams() instanceof g.c)));
        mapC.put("brands", kotlin.collections.u.C0(configuration.n(), ",", null, null, 0, null, C1098b.f73574b, 30, null));
        mapC.put("enableStoreDetails", String.valueOf(configuration.getIsStorePaymentFieldVisible()));
        mapC.put("hasHolderName", String.valueOf(configuration.getIsHolderNameRequired()));
        mapC.put("hasInstallmentOptions", String.valueOf(configuration.getInstallmentParams() != null));
        mapC.put("hideCVC", d(configuration, isStored));
        mapC.put("holderNameRequired", String.valueOf(configuration.getIsHolderNameRequired()));
        if (configuration.getInstallmentParams() != null) {
            mapC.put("showInstallmentAmounts", String.valueOf(configuration.getInstallmentParams().getShowInstallmentAmount()));
        }
        mapC.put("showKCPType", e(configuration.getKcpAuthVisibility()));
        mapC.put("showPayButton", String.valueOf(configuration.getIsSubmitButtonVisible()));
        mapC.put("socialSecurityNumberMode", f(configuration.getSocialSecurityNumberVisibility()));
        return r0.b(mapC);
    }

    public final Map<String, String> b(List<String> brandOptions) {
        s.i(brandOptions, "brandOptions");
        return r0.f(z.a("dualBrands", kotlin.collections.u.C0(brandOptions, ",", null, null, 0, null, null, 62, null)));
    }
}
