package zb0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfDigitalSavings;
import j$.time.ZoneOffset;
import j$.time.ZonedDateTime;
import j$.time.temporal.ChronoUnit;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import x5.SpanStyle;
import x5.e;

/* JADX INFO: compiled from: DigitalSavingsUiState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00072\u00020\u0001:\u0004\u0007\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0003\f\r\u000e¨\u0006\u000f"}, d2 = {"Lzb0/k2;", "", "<init>", "()V", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "digitalSavings", "Lx5/e;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;)Lx5/e;", "c", "d", "b", "Lzb0/k2$a;", "Lzb0/k2$c;", "Lzb0/k2$d;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: zb0.k2$a, reason: from toString */
    /* JADX INFO: compiled from: DigitalSavingsUiState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lzb0/k2$a;", "Lzb0/k2;", "", "daysLeft", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "J", "()J", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Active extends k2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final long daysLeft;

        public Active(long j11) {
            super(null);
            this.daysLeft = j11;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getDaysLeft() {
            return this.daysLeft;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Active) && this.daysLeft == ((Active) other).daysLeft;
        }

        public int hashCode() {
            return Long.hashCode(this.daysLeft);
        }

        public String toString() {
            return "Active(daysLeft=" + this.daysLeft + ")";
        }
    }

    /* JADX INFO: renamed from: zb0.k2$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DigitalSavingsUiState.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lzb0/k2$b;", "", "<init>", "()V", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "digitalSavings", "Lzb0/k2;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;)Lzb0/k2;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k2 a(GandalfDigitalSavings digitalSavings) {
            ZonedDateTime zonedDateTimeP;
            ZonedDateTime zonedDateTimeP2;
            ZoneOffset zoneOffset = ZoneOffset.UTC;
            ZonedDateTime zonedDateTimeNow = ZonedDateTime.now(zoneOffset);
            ZonedDateTime zonedDateTime = ZonedDateTime.parse(digitalSavings != null ? digitalSavings.getEarningEndDate() : null);
            if (zonedDateTime == null || (zonedDateTimeP = zonedDateTime.p(zoneOffset)) == null) {
                return d.f92661b;
            }
            if (zonedDateTimeNow.isBefore(zonedDateTimeP) || zonedDateTimeNow.isEqual(zonedDateTimeP)) {
                return new Active(f40.k.g(ChronoUnit.DAYS.between(zonedDateTimeNow, zonedDateTimeP), 1L));
            }
            ZonedDateTime zonedDateTime2 = ZonedDateTime.parse(digitalSavings != null ? digitalSavings.getCampaignEndDate() : null);
            return (zonedDateTime2 == null || (zonedDateTimeP2 = zonedDateTime2.p(zoneOffset)) == null) ? d.f92661b : (zonedDateTimeNow.isBefore(zonedDateTimeP2) || zonedDateTimeNow.isEqual(zonedDateTimeP2)) ? new Hybrid(f40.k.g(ChronoUnit.DAYS.between(zonedDateTimeNow, zonedDateTimeP2), 1L)) : d.f92661b;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: zb0.k2$c, reason: from toString */
    /* JADX INFO: compiled from: DigitalSavingsUiState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lzb0/k2$c;", "Lzb0/k2;", "", "daysLeft", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "J", "()J", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Hybrid extends k2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final long daysLeft;

        public Hybrid(long j11) {
            super(null);
            this.daysLeft = j11;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getDaysLeft() {
            return this.daysLeft;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Hybrid) && this.daysLeft == ((Hybrid) other).daysLeft;
        }

        public int hashCode() {
            return Long.hashCode(this.daysLeft);
        }

        public String toString() {
            return "Hybrid(daysLeft=" + this.daysLeft + ")";
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsUiState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lzb0/k2$d;", "Lzb0/k2;", "<init>", "()V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends k2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f92661b = new d();

        private d() {
            super(null);
        }
    }

    public /* synthetic */ k2(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final x5.e a(GandalfDigitalSavings digitalSavings) {
        String str;
        String str2;
        String strValueOf;
        String countdownCampaignDateOneDay;
        if (this instanceof Active) {
            Active active = (Active) this;
            strValueOf = String.valueOf(active.getDaysLeft());
            if (active.getDaysLeft() > 1) {
                if (digitalSavings != null) {
                    countdownCampaignDateOneDay = digitalSavings.getCountdownEarningDateMultipleDay();
                    String str3 = strValueOf;
                    str2 = countdownCampaignDateOneDay;
                    str = str3;
                }
                str = strValueOf;
                str2 = null;
            } else {
                if (digitalSavings != null) {
                    countdownCampaignDateOneDay = digitalSavings.getCountdownEarningDateOneDay();
                    String str32 = strValueOf;
                    str2 = countdownCampaignDateOneDay;
                    str = str32;
                }
                str = strValueOf;
                str2 = null;
            }
        } else if (this instanceof Hybrid) {
            Hybrid hybrid = (Hybrid) this;
            strValueOf = String.valueOf(hybrid.getDaysLeft());
            if (hybrid.getDaysLeft() > 1) {
                if (digitalSavings != null) {
                    countdownCampaignDateOneDay = digitalSavings.getCountdownCampaignDateMultipleDay();
                    String str322 = strValueOf;
                    str2 = countdownCampaignDateOneDay;
                    str = str322;
                }
                str = strValueOf;
                str2 = null;
            } else {
                if (digitalSavings != null) {
                    countdownCampaignDateOneDay = digitalSavings.getCountdownCampaignDateOneDay();
                    String str3222 = strValueOf;
                    str2 = countdownCampaignDateOneDay;
                    str = str3222;
                }
                str = strValueOf;
                str2 = null;
            }
        } else {
            if (!kotlin.jvm.internal.s.e(this, d.f92661b)) {
                throw new NoWhenBranchMatchedException();
            }
            str = null;
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        List listP0 = x60.r.P0(str2, new String[]{"{{leftdays}}"}, false, 0, 6, null);
        e.b bVar = new e.b(0, 1, null);
        bVar.h((String) (listP0.size() > 0 ? listP0.get(0) : ""));
        int iQ = bVar.q(new SpanStyle(0L, 0L, FontWeight.INSTANCE.b(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
        try {
            bVar.append(str);
            bVar.n(iQ);
            bVar.h((String) (1 < listP0.size() ? listP0.get(1) : ""));
            return bVar.r();
        } catch (Throwable th2) {
            bVar.n(iQ);
            throw th2;
        }
    }

    private k2() {
    }
}
