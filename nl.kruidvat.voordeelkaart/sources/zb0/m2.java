package zb0;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfDigitalSavings;
import kotlin.Metadata;
import zb0.k2;

/* JADX INFO: compiled from: DigitalSavingsUiState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "Lzb0/k2;", "status", "Lzb0/o2;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;Lzb0/k2;)Lzb0/o2;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m2 {
    public static final DigitalSavingsWarningDialogInfo a(GandalfDigitalSavings gandalfDigitalSavings, k2 status) {
        kotlin.jvm.internal.s.i(gandalfDigitalSavings, "<this>");
        kotlin.jvm.internal.s.i(status, "status");
        return new DigitalSavingsWarningDialogInfo(status instanceof k2.Hybrid ? gandalfDigitalSavings.getAlternativeTitle() : gandalfDigitalSavings.getTitle(), gandalfDigitalSavings.getButton(), gandalfDigitalSavings.getImageWide());
    }
}
