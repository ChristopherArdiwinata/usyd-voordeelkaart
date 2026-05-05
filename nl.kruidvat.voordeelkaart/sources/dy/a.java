package dy;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import l6.i;

/* JADX INFO: compiled from: WalletButton.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001c\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR \u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000f\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0010"}, d2 = {"Ldy/a;", "", "", "resourceId", "Ll6/i;", OTUXParamsKeys.OT_UX_WIDTH, "<init>", "(Ljava/lang/String;IIF)V", "I", "b", "()I", "F", "c", "()F", "Add", "AddCondensed", "compose-wallet-button_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public enum a {
    Add(b.f24602a, i.j(280)),
    AddCondensed(b.f24603b, i.j(240));

    private final int resourceId;
    private final float width;

    a(int i11, float f11) {
        this.resourceId = i11;
        this.width = f11;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getResourceId() {
        return this.resourceId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getWidth() {
        return this.width;
    }
}
