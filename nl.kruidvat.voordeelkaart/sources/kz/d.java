package kz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfArticle;
import com.ovolab.aswgandalf.model.GandalfContentHubTileComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: ContentHubTileMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfContentHubTileComponent;", "Lsz/d;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfContentHubTileComponent;)Lsz/d;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final sz.d a(GandalfContentHubTileComponent gandalfContentHubTileComponent) {
        s.i(gandalfContentHubTileComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = iz.k.a(gandalfContentHubTileComponent);
        GandalfArticle article = gandalfContentHubTileComponent.getArticle();
        return new sz.d(gandalfUIComponentPropertiesA, article != null ? jz.a.a(article) : null);
    }
}
