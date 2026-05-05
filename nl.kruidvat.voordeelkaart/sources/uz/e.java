package uz;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.PromotionType;
import com.ovolab.asw.consumer2.network.model.product.RewardType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfUIRewardType.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/RewardType;", "Luz/d;", "b", "(Lcom/ovolab/asw/consumer2/network/model/product/RewardType;)Luz/d;", "Lcom/ovolab/asw/consumer2/network/model/product/PromotionType;", "Luz/a;", "a", "(Lcom/ovolab/asw/consumer2/network/model/product/PromotionType;)Luz/a;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: compiled from: GandalfUIRewardType.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f76606b;

        static {
            int[] iArr = new int[RewardType.values().length];
            try {
                iArr[RewardType.NEW_PRICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RewardType.AMOUNT_OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RewardType.PERCENT_DISCOUNT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RewardType.PERCENT_OFF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RewardType.FREE_ITEM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RewardType.EARN_POINTS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RewardType.COUPON.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[RewardType.TARGET_MESSAGE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[RewardType.GWP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[RewardType.XPLUSONE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[RewardType.DISCOUNT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f76605a = iArr;
            int[] iArr2 = new int[PromotionType.values().length];
            try {
                iArr2[PromotionType.FREE_GIFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[PromotionType.TRY_ME.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            f76606b = iArr2;
        }
    }

    public static final uz.a a(PromotionType promotionType) {
        s.i(promotionType, "<this>");
        int i11 = a.f76606b[promotionType.ordinal()];
        if (i11 == 1) {
            return uz.a.FREE_GIFT;
        }
        if (i11 == 2) {
            return uz.a.TRY_ME;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final d b(RewardType rewardType) {
        s.i(rewardType, "<this>");
        switch (a.f76605a[rewardType.ordinal()]) {
            case 1:
                return d.NEW_PRICE;
            case 2:
                return d.AMOUNT_OFF;
            case 3:
                return d.PERCENT_DISCOUNT;
            case 4:
                return d.PERCENT_OFF;
            case 5:
                return d.FREE_ITEM;
            case 6:
                return d.EARN_POINTS;
            case 7:
                return d.COUPON;
            case 8:
                return d.TARGET_MESSAGE;
            case 9:
                return d.GWP;
            case 10:
                return d.XPLUSONE;
            case 11:
                return d.DISCOUNT;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
