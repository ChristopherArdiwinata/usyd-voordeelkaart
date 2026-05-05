package nl.kruidvat.customer.app.model.gses;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r30.b;
import x60.r;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: GSESScore.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lnl/kruidvat/customer/app/model/gses/GSESScoreEnum;", "", "", "score", "", "res", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "Ljava/lang/String;", "getScore", "()Ljava/lang/String;", "I", "getRes", "()I", "Companion", "a", "A", "B", "C", m20.a.f49006c, "E", "F", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GSESScoreEnum {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ GSESScoreEnum[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int res;
    private final String score;
    public static final GSESScoreEnum A = new GSESScoreEnum("A", 0, "A", nl.kruidvat.voordeelkaart.R.drawable.ic_nature_impact_score_step_a);
    public static final GSESScoreEnum B = new GSESScoreEnum("B", 1, "B", nl.kruidvat.voordeelkaart.R.drawable.ic_nature_impact_score_step_b);
    public static final GSESScoreEnum C = new GSESScoreEnum("C", 2, "C", nl.kruidvat.voordeelkaart.R.drawable.ic_nature_impact_score_step_c);
    public static final GSESScoreEnum D = new GSESScoreEnum(m20.a.f49006c, 3, m20.a.f49006c, nl.kruidvat.voordeelkaart.R.drawable.ic_nature_impact_score_step_d);
    public static final GSESScoreEnum E = new GSESScoreEnum("E", 4, "E", nl.kruidvat.voordeelkaart.R.drawable.ic_nature_impact_score_step_e);
    public static final GSESScoreEnum F = new GSESScoreEnum("F", 5, "F", nl.kruidvat.voordeelkaart.R.drawable.ic_nature_impact_score_step_f);

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.model.gses.GSESScoreEnum$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GSESScore.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnl/kruidvat/customer/app/model/gses/GSESScoreEnum$a;", "", "<init>", "()V", "", "value", "Lnl/kruidvat/customer/app/model/gses/GSESScoreEnum;", "a", "(Ljava/lang/String;)Lnl/kruidvat/customer/app/model/gses/GSESScoreEnum;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GSESScoreEnum a(String value) {
            GSESScoreEnum next;
            Iterator<GSESScoreEnum> it = GSESScoreEnum.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (r.H(next.getScore(), value, true)) {
                    break;
                }
            }
            GSESScoreEnum gSESScoreEnum = next;
            return gSESScoreEnum == null ? GSESScoreEnum.F : gSESScoreEnum;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ GSESScoreEnum[] $values() {
        return new GSESScoreEnum[]{A, B, C, D, E, F};
    }

    static {
        GSESScoreEnum[] gSESScoreEnumArr$values = $values();
        $VALUES = gSESScoreEnumArr$values;
        $ENTRIES = b.a(gSESScoreEnumArr$values);
        INSTANCE = new Companion(null);
    }

    private GSESScoreEnum(String str, int i11, String str2, int i12) {
        this.score = str2;
        this.res = i12;
    }

    public static r30.a<GSESScoreEnum> getEntries() {
        return $ENTRIES;
    }

    public static GSESScoreEnum valueOf(String str) {
        return (GSESScoreEnum) Enum.valueOf(GSESScoreEnum.class, str);
    }

    public static GSESScoreEnum[] values() {
        return (GSESScoreEnum[]) $VALUES.clone();
    }

    public final int getRes() {
        return this.res;
    }

    public final String getScore() {
        return this.score;
    }
}
