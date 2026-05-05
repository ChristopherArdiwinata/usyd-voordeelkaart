package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: GandalfNavigationTabWithPromoBannersComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfNavigationTabWithPromoBannersComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "gandalfBanners", "", "<init>", "(Ljava/util/List;)V", "getGandalfBanners", "()Ljava/util/List;", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GandalfNavigationTabWithPromoBannersComponent extends GandalfComponent {

    @SerializedName("gandalfBanners")
    private final List<GandalfComponent> gandalfBanners;

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfNavigationTabWithPromoBannersComponent(List<? extends GandalfComponent> list) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.gandalfBanners = list;
    }

    public final List<GandalfComponent> getGandalfBanners() {
        return this.gandalfBanners;
    }
}
