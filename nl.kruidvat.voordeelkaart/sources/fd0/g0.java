package fd0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PaymentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B#\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lfd0/g0;", "", "", OTUXParamsKeys.OT_UX_TITLE, "", "subtitles", "<init>", "(Ljava/lang/String;IILjava/util/List;)V", "I", "c", "()I", "Ljava/util/List;", "b", "()Ljava/util/List;", "NEWSLETTER", "MEMBER_NEWSLETTER", "FP_TERMS_AND_CONDITIONS", "TP_TERMS_AND_CONDITIONS", "MIXED_TERMS_AND_CONDITIONS", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ g0[] $VALUES;
    private final List<Integer> subtitles;
    private final int title;
    public static final g0 NEWSLETTER = new g0("NEWSLETTER", 0, nl.kruidvat.voordeelkaart.R.string.newsletter_consent_title, kotlin.collections.u.e(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.newsletter_consent_subtitle)));
    public static final g0 MEMBER_NEWSLETTER = new g0("MEMBER_NEWSLETTER", 1, nl.kruidvat.voordeelkaart.R.string.member_newsletter_consent_title, kotlin.collections.u.e(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.member_newsletter_consent_subtitle)));
    public static final g0 FP_TERMS_AND_CONDITIONS = new g0("FP_TERMS_AND_CONDITIONS", 2, nl.kruidvat.voordeelkaart.R.string.fp_terms_consent_title, kotlin.collections.u.q(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.fp_terms_consent_subtitle), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.fp_privacy_consent_subtitle), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.fp_age_verification_consent_subtitle)));
    public static final g0 TP_TERMS_AND_CONDITIONS = new g0("TP_TERMS_AND_CONDITIONS", 3, nl.kruidvat.voordeelkaart.R.string.tp_terms_consent_title, kotlin.collections.u.q(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.tp_terms_consent_subtitle), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.tp_privacy_consent_subtitle), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.tp_age_verification_consent_subtitle)));
    public static final g0 MIXED_TERMS_AND_CONDITIONS = new g0("MIXED_TERMS_AND_CONDITIONS", 4, nl.kruidvat.voordeelkaart.R.string.mixed_terms_consent_title, kotlin.collections.u.q(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.mixed_terms_consent_subtitle), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.mixed_privacy_consent_subtitle), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.mixed_age_verification_consent_subtitle)));

    static {
        g0[] g0VarArrA = a();
        $VALUES = g0VarArrA;
        $ENTRIES = r30.b.a(g0VarArrA);
    }

    private g0(String str, int i11, int i12, List list) {
        this.title = i12;
        this.subtitles = list;
    }

    private static final /* synthetic */ g0[] a() {
        return new g0[]{NEWSLETTER, MEMBER_NEWSLETTER, FP_TERMS_AND_CONDITIONS, TP_TERMS_AND_CONDITIONS, MIXED_TERMS_AND_CONDITIONS};
    }

    public static g0 valueOf(String str) {
        return (g0) Enum.valueOf(g0.class, str);
    }

    public static g0[] values() {
        return (g0[]) $VALUES.clone();
    }

    public final List<Integer> b() {
        return this.subtitles;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getTitle() {
        return this.title;
    }
}
