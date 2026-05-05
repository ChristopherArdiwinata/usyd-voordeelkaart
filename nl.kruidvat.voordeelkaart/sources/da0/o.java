package da0;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ProductLabelInformationGroups.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lda0/o;", "", "", "code", "", "Lda0/n;", "attributes", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/List;)V", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Ljava/util/List;", "b", "()Ljava/util/List;", "GENERAL_INFORMATION", "LEGAL_NAME", "SERVINGS", "COMPOSITION", "INGREDIENTS", "ALLERGENS", "IMPORTANT", "USER_GUIDE", "OTHER", "CONTACT_INFORMATION", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ o[] $VALUES;
    private final List<n> attributes;
    private final String code;
    public static final o GENERAL_INFORMATION = new o("GENERAL_INFORMATION", 0, "generalInformation", u.q(n.HEALTH_CLAIM, n.NUTRITIONAL_CLAIM));
    public static final o LEGAL_NAME = new o("LEGAL_NAME", 1, "legalName", u.e(n.REGULATED_PRODUCT_NAME));
    public static final o SERVINGS = new o("SERVINGS", 2, "servings", u.q(n.HOUSEHOLD_SERVING_SIZE, n.NUMBER_OF_SERVINGS_PER_PACKAGE, n.SERVING_SIZE));
    public static final o COMPOSITION = new o("COMPOSITION", 3, "composition", u.q(n.DAILY_VALUE_INTAKE_REFERENCE, n.NUTRIENT_TYPE_CODE));
    public static final o INGREDIENTS = new o("INGREDIENTS", 4, "ingredients", u.e(n.INGREDIENT_STATEMENT));
    public static final o ALLERGENS = new o("ALLERGENS", 5, "allergens", u.e(n.ALLERGEN_TYPE_CODE));
    public static final o IMPORTANT = new o("IMPORTANT", 6, "important", u.q(n.COMPULSORY_ADDITIVES_LABEL_INFORMATION, n.DOSAGE_RESTRICTION_LIMITS, n.DRUG_APPLICATION, n.DRUG_COMPOSITION, n.DRUG_FILE_LOCATION, n.DRUG_GUIDELINES, n.DRUG_SIDE_EFFECTS_AND_WARNINGS, n.DRUG_TYPE_FILE));
    public static final o USER_GUIDE = new o("USER_GUIDE", 7, "userGuide", u.q(n.CONSUMER_USAGE_STORAGE_INSTRUCTION, n.OPENED_TRADE_ITEM_LIFE_SPAN, n.PREPARATION_INSTRUCTIONS, n.UNSPECIFIED_PREPARATION_TYPE_PREPARATION_INSTRUCTIONS));
    public static final o OTHER = new o("OTHER", 8, "other", u.q(n.PACKAGE_MARKS_DIET_ALLERGEN, n.PACKAGE_MARKS_ENVIRONMENT, n.PACKAGE_MARKS_ETHICAL, n.PACKAGE_MARKS_FREE_FROM));
    public static final o CONTACT_INFORMATION = new o("CONTACT_INFORMATION", 9, "contactInformation", u.q(n.COMMUNICATION_ADDRESS, n.COMMUNICATION_CHANNEL_CODE, n.COMMUNICATION_CHANNEL_NUMBER, n.CONTACT_NAME, n.CONTACT_TYPE));

    static {
        o[] oVarArrA = a();
        $VALUES = oVarArrA;
        $ENTRIES = r30.b.a(oVarArrA);
    }

    private o(String str, int i11, String str2, List list) {
        this.code = str2;
        this.attributes = list;
    }

    private static final /* synthetic */ o[] a() {
        return new o[]{GENERAL_INFORMATION, LEGAL_NAME, SERVINGS, COMPOSITION, INGREDIENTS, ALLERGENS, IMPORTANT, USER_GUIDE, OTHER, CONTACT_INFORMATION};
    }

    public static r30.a<o> d() {
        return $ENTRIES;
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) $VALUES.clone();
    }

    public final List<n> b() {
        return this.attributes;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCode() {
        return this.code;
    }
}
