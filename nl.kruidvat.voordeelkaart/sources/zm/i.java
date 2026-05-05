package zm;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: VisitorType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lzm/i;", "", "", "hitCount", "<init>", "(Ljava/lang/String;II)V", "I", "b", "()I", "NEW_USER", "RETURNING_USER", "discovery-android-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public enum i {
    NEW_USER(1),
    RETURNING_USER(2);

    private final int hitCount;

    i(int i11) {
        this.hitCount = i11;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getHitCount() {
        return this.hitCount;
    }
}
