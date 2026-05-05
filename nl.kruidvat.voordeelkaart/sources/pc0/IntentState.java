package pc0;

import android.content.Intent;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: pc0.a, reason: from toString */
/* JADX INFO: compiled from: MainViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lpc0/a;", "", "", "isConsumerReady", "Landroid/content/Intent;", "pendingIntent", "<init>", "(ZLandroid/content/Intent;)V", "a", "(ZLandroid/content/Intent;)Lpc0/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "b", "Landroid/content/Intent;", "c", "()Landroid/content/Intent;", "intent", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class IntentState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isConsumerReady;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Intent pendingIntent;

    /* JADX WARN: Multi-variable type inference failed */
    public IntentState() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ IntentState b(IntentState intentState, boolean z11, Intent intent, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = intentState.isConsumerReady;
        }
        if ((i11 & 2) != 0) {
            intent = intentState.pendingIntent;
        }
        return intentState.a(z11, intent);
    }

    public final IntentState a(boolean isConsumerReady, Intent pendingIntent) {
        return new IntentState(isConsumerReady, pendingIntent);
    }

    public final Intent c() {
        Intent intent = this.pendingIntent;
        if (intent == null || !this.isConsumerReady) {
            return null;
        }
        return intent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IntentState)) {
            return false;
        }
        IntentState intentState = (IntentState) other;
        return this.isConsumerReady == intentState.isConsumerReady && kotlin.jvm.internal.s.e(this.pendingIntent, intentState.pendingIntent);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isConsumerReady) * 31;
        Intent intent = this.pendingIntent;
        return iHashCode + (intent == null ? 0 : intent.hashCode());
    }

    public String toString() {
        return "IntentState(isConsumerReady=" + this.isConsumerReady + ", pendingIntent=" + this.pendingIntent + ")";
    }

    public IntentState(boolean z11, Intent intent) {
        this.isConsumerReady = z11;
        this.pendingIntent = intent;
    }

    public /* synthetic */ IntentState(boolean z11, Intent intent, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : intent);
    }
}
